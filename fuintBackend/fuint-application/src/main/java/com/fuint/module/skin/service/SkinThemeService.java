package com.fuint.module.skin.service;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fuint.repository.model.upgrade.SysSkinBindingRule;
import com.fuint.repository.model.upgrade.SysSkinTheme;
import com.fuint.repository.model.upgrade.SysUserSkinPref;
import com.fuint.repository.upgrade.mapper.SysSkinBindingRuleMapper;
import com.fuint.repository.upgrade.mapper.SysSkinThemeMapper;
import com.fuint.repository.upgrade.mapper.SysUserSkinPrefMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.*;

/**
 * 双端混合热插拔皮肤主题服务
 * 支持 5 级优先级路由仲裁（P1 用户偏好 > P2 节日定时 > P3 门店皮肤 > P4 商户默认 > P5 平台基准）
 */
@Slf4j
@Service
public class SkinThemeService {

    private static final String SKIN_CACHE_PREFIX = "skin:resolved:";
    private static final String DEFAULT_SKIN_CODE = "xingchuang-teal";

    @Resource
    private SysSkinThemeMapper skinThemeMapper;
    @Resource
    private SysSkinBindingRuleMapper bindingRuleMapper;
    @Resource
    private SysUserSkinPrefMapper userSkinPrefMapper;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public Page<SysSkinTheme> pageThemes(Integer merchantId, String category, Integer status, String keyword, int page, int pageSize) {
        LambdaQueryWrapper<SysSkinTheme> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.and(w -> w.eq(SysSkinTheme::getMerchantId, 0).or().eq(SysSkinTheme::getMerchantId, merchantId));
        }
        if (StrUtil.isNotBlank(category)) {
            qw.eq(SysSkinTheme::getCategory, category);
        }
        if (status != null) {
            qw.eq(SysSkinTheme::getStatus, status);
        }
        if (StrUtil.isNotBlank(keyword)) {
            qw.and(w -> w.like(SysSkinTheme::getSkinName, keyword).or().like(SysSkinTheme::getSkinCode, keyword));
        }
        qw.orderByAsc(SysSkinTheme::getSortOrder).orderByDesc(SysSkinTheme::getId);
        return skinThemeMapper.selectPage(new Page<>(page, pageSize), qw);
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinTheme createTheme(SysSkinTheme req, String operator) {
        validateSkinJson(req.getSkinConfigJson());
        if (req.getMerchantId() == null) {
            req.setMerchantId(0);
        }
        if (StrUtil.isBlank(req.getSkinCode())) {
            req.setSkinCode("skin-" + System.currentTimeMillis());
        }
        if (StrUtil.isBlank(req.getCategory())) {
            req.setCategory("BRAND");
        }
        if (StrUtil.isBlank(req.getMode())) {
            req.setMode("light");
        }
        if (StrUtil.isBlank(req.getVersion())) {
            req.setVersion("1.0.0");
        }
        req.setIsBuiltin(0);
        if (req.getStatus() == null) {
            req.setStatus(0);
        }
        if (req.getAllowUserSelect() == null) {
            req.setAllowUserSelect(1);
        }
        if (req.getSortOrder() == null) {
            req.setSortOrder(100);
        }
        req.setConfigSha256(DigestUtil.sha256Hex(req.getSkinConfigJson()));
        req.setCreateBy(operator);
        req.setUpdateBy(operator);
        req.setCreateTime(new Date());
        req.setUpdateTime(new Date());
        req.setDeleted(0);
        skinThemeMapper.insert(req);
        return req;
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinTheme updateTheme(SysSkinTheme req, String operator) {
        SysSkinTheme existing = skinThemeMapper.selectById(req.getId());
        if (existing == null) {
            throw new IllegalArgumentException("皮肤主题不存在: " + req.getId());
        }
        if (StrUtil.isNotBlank(req.getSkinConfigJson())) {
            validateSkinJson(req.getSkinConfigJson());
            existing.setSkinConfigJson(req.getSkinConfigJson());
            existing.setConfigSha256(DigestUtil.sha256Hex(req.getSkinConfigJson()));
        }
        if (StrUtil.isNotBlank(req.getSkinName())) {
            existing.setSkinName(req.getSkinName());
        }
        if (StrUtil.isNotBlank(req.getCategory())) {
            existing.setCategory(req.getCategory());
        }
        if (StrUtil.isNotBlank(req.getMode())) {
            existing.setMode(req.getMode());
        }
        if (req.getPreviewCover() != null) {
            existing.setPreviewCover(req.getPreviewCover());
        }
        if (req.getAllowUserSelect() != null) {
            existing.setAllowUserSelect(req.getAllowUserSelect());
        }
        if (req.getSortOrder() != null) {
            existing.setSortOrder(req.getSortOrder());
        }
        if (StrUtil.isNotBlank(req.getVersion())) {
            existing.setVersion(req.getVersion());
        }
        existing.setUpdateBy(operator);
        existing.setUpdateTime(new Date());
        skinThemeMapper.updateById(existing);
        evictSkinCaches();
        return existing;
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinTheme publishTheme(Long id, String operator) {
        SysSkinTheme existing = skinThemeMapper.selectById(id);
        if (existing == null) {
            throw new IllegalArgumentException("皮肤主题不存在: " + id);
        }
        validateSkinJson(existing.getSkinConfigJson());
        existing.setStatus(1);
        existing.setConfigSha256(DigestUtil.sha256Hex(existing.getSkinConfigJson() + ":" + System.currentTimeMillis()));
        existing.setUpdateBy(operator);
        existing.setUpdateTime(new Date());
        skinThemeMapper.updateById(existing);
        evictSkinCaches();
        return existing;
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinTheme cloneTheme(Long id, String newName, Integer merchantId, String operator) {
        SysSkinTheme source = skinThemeMapper.selectById(id);
        if (source == null) {
            throw new IllegalArgumentException("源皮肤不存在: " + id);
        }
        SysSkinTheme copy = new SysSkinTheme();
        copy.setMerchantId(merchantId != null ? merchantId : source.getMerchantId());
        copy.setSkinCode(source.getSkinCode() + "-copy-" + (System.currentTimeMillis() % 100000));
        copy.setSkinName(StrUtil.isNotBlank(newName) ? newName : source.getSkinName() + "（副本）");
        copy.setCategory("BRAND");
        copy.setMode(source.getMode());
        copy.setPreviewCover(source.getPreviewCover());
        copy.setSkinConfigJson(source.getSkinConfigJson());
        copy.setVersion("1.0.0");
        copy.setAllowUserSelect(1);
        copy.setStatus(0);
        return createTheme(copy, operator);
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinTheme importSkinPack(String rawSkinJson, Integer merchantId, String operator) {
        JsonNode root = validateSkinJson(rawSkinJson);
        String skinCode = root.path("skinCode").asText("imported-" + System.currentTimeMillis());
        String skinName = root.path("skinName").asText("导入皮肤");
        String mode = root.path("mode").asText("light");
        String version = root.path("version").asText("1.0.0");

        SysSkinTheme existing = skinThemeMapper.selectOne(new LambdaQueryWrapper<SysSkinTheme>()
            .eq(SysSkinTheme::getMerchantId, merchantId != null ? merchantId : 0)
            .eq(SysSkinTheme::getSkinCode, skinCode)
            .last("LIMIT 1"));
        if (existing != null) {
            existing.setSkinName(skinName);
            existing.setMode(mode);
            existing.setVersion(version);
            existing.setSkinConfigJson(rawSkinJson);
            return updateTheme(existing, operator);
        }
        SysSkinTheme theme = new SysSkinTheme();
        theme.setMerchantId(merchantId != null ? merchantId : 0);
        theme.setSkinCode(skinCode);
        theme.setSkinName(skinName);
        theme.setCategory("BRAND");
        theme.setMode(mode);
        theme.setVersion(version);
        theme.setSkinConfigJson(rawSkinJson);
        theme.setStatus(1);
        return createTheme(theme, operator);
    }

    public SysSkinTheme getThemeById(Long id) {
        return skinThemeMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public SysSkinBindingRule saveBindingRule(SysSkinBindingRule rule) {
        if (rule.getMerchantId() == null) {
            rule.setMerchantId(0);
        }
        if (rule.getStoreId() == null) {
            rule.setStoreId(0);
        }
        if (rule.getAllowUserSwitch() == null) {
            rule.setAllowUserSwitch(1);
        }
        if (rule.getPriority() == null) {
            rule.setPriority(100);
        }
        if (rule.getStatus() == null) {
            rule.setStatus(1);
        }
        rule.setUpdateTime(new Date());
        if (rule.getId() == null) {
            rule.setCreateTime(new Date());
            bindingRuleMapper.insert(rule);
        } else {
            bindingRuleMapper.updateById(rule);
        }
        evictSkinCaches();
        return rule;
    }

    public List<SysSkinBindingRule> listBindingRules(Integer merchantId) {
        LambdaQueryWrapper<SysSkinBindingRule> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.and(w -> w.eq(SysSkinBindingRule::getMerchantId, 0).or().eq(SysSkinBindingRule::getMerchantId, merchantId));
        }
        qw.orderByDesc(SysSkinBindingRule::getPriority).orderByDesc(SysSkinBindingRule::getId);
        return bindingRuleMapper.selectList(qw);
    }

    /**
     * 核心：5 级优先级仲裁当前生效皮肤
     */
    public Map<String, Object> resolveActiveSkin(Integer merchantId, Integer storeId, Integer userId) {
        int mId = merchantId == null ? 0 : merchantId;
        int sId = storeId == null ? 0 : storeId;
        int uId = userId == null ? 0 : userId;

        String cacheKey = SKIN_CACHE_PREFIX + mId + ":" + sId + ":" + uId;
        try {
            String cached = stringRedisTemplate.opsForValue().get(cacheKey);
            if (StrUtil.isNotBlank(cached)) {
                return objectMapper.readValue(cached, Map.class);
            }
        } catch (Exception e) {
            log.debug("Redis read skipped for skin cache: {}", e.getMessage());
        }

        Date now = new Date();
        SysSkinBindingRule matchedRule = findHighestOperationalRule(mId, sId, now);
        boolean allowUserSwitch = matchedRule == null || Integer.valueOf(1).equals(matchedRule.getAllowUserSwitch());

        SysSkinTheme resolvedTheme = null;
        String resolvedSource = "PLATFORM";

        // P1: C 端用户个人偏好
        if (allowUserSwitch && uId > 0) {
            SysUserSkinPref pref = userSkinPrefMapper.selectOne(new LambdaQueryWrapper<SysUserSkinPref>()
                .eq(SysUserSkinPref::getUserId, uId)
                .in(SysUserSkinPref::getMerchantId, Arrays.asList(mId, 0))
                .orderByDesc(SysUserSkinPref::getMerchantId)
                .last("LIMIT 1"));
            if (pref != null) {
                SysSkinTheme userTheme = skinThemeMapper.selectById(pref.getSkinId());
                if (userTheme != null && Integer.valueOf(1).equals(userTheme.getStatus())
                    && Integer.valueOf(1).equals(userTheme.getAllowUserSelect())) {
                    resolvedTheme = userTheme;
                    resolvedSource = "USER_PREF";
                }
            }
        }

        // P2 ~ P5: 命中运营仲裁规则
        if (resolvedTheme == null && matchedRule != null) {
            SysSkinTheme ruleTheme = skinThemeMapper.selectById(matchedRule.getSkinId());
            if (ruleTheme != null && Integer.valueOf(1).equals(ruleTheme.getStatus())) {
                resolvedTheme = ruleTheme;
                resolvedSource = matchedRule.getScopeType();
            }
        }

        // 兜底：默认兴创青绿
        if (resolvedTheme == null) {
            resolvedTheme = skinThemeMapper.selectOne(new LambdaQueryWrapper<SysSkinTheme>()
                .eq(SysSkinTheme::getSkinCode, DEFAULT_SKIN_CODE)
                .last("LIMIT 1"));
            if (resolvedTheme == null) {
                resolvedTheme = skinThemeMapper.selectOne(new LambdaQueryWrapper<SysSkinTheme>()
                    .eq(SysSkinTheme::getStatus, 1)
                    .orderByAsc(SysSkinTheme::getSortOrder)
                    .last("LIMIT 1"));
            }
            resolvedSource = "FALLBACK_BUILTIN";
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("resolvedSource", resolvedSource);
        result.put("allowUserSwitch", allowUserSwitch);
        result.put("bindDiyPageId", matchedRule != null ? matchedRule.getBindDiyPageId() : null);
        if (resolvedTheme != null) {
            result.put("skinId", resolvedTheme.getId());
            result.put("skinCode", resolvedTheme.getSkinCode());
            result.put("skinName", resolvedTheme.getSkinName());
            result.put("mode", resolvedTheme.getMode());
            result.put("version", resolvedTheme.getVersion());
            result.put("etag", resolvedTheme.getConfigSha256());
            try {
                result.put("config", objectMapper.readValue(resolvedTheme.getSkinConfigJson(), Map.class));
            } catch (Exception e) {
                result.put("config", Collections.emptyMap());
            }
        }

        try {
            stringRedisTemplate.opsForValue().set(cacheKey, objectMapper.writeValueAsString(result), Duration.ofMinutes(30));
        } catch (Exception e) {
            log.debug("Redis write skipped for skin cache: {}", e.getMessage());
        }
        return result;
    }

    public List<Map<String, Object>> listAvailableForClient(Integer merchantId) {
        int mId = merchantId == null ? 0 : merchantId;
        List<SysSkinTheme> list = skinThemeMapper.selectList(new LambdaQueryWrapper<SysSkinTheme>()
            .in(SysSkinTheme::getMerchantId, Arrays.asList(0, mId))
            .eq(SysSkinTheme::getStatus, 1)
            .eq(SysSkinTheme::getAllowUserSelect, 1)
            .orderByAsc(SysSkinTheme::getSortOrder));
        List<Map<String, Object>> out = new ArrayList<>();
        for (SysSkinTheme t : list) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", t.getId());
            item.put("skinCode", t.getSkinCode());
            item.put("skinName", t.getSkinName());
            item.put("category", t.getCategory());
            item.put("mode", t.getMode());
            item.put("previewCover", t.getPreviewCover());
            item.put("version", t.getVersion());
            try {
                item.put("config", objectMapper.readValue(t.getSkinConfigJson(), Map.class));
            } catch (Exception ignore) {
                item.put("config", Collections.emptyMap());
            }
            out.add(item);
        }
        return out;
    }

    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveUserPreference(Integer merchantId, Integer userId, Long skinId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("请先登录后再保存个人皮肤偏好");
        }
        int mId = merchantId == null ? 0 : merchantId;
        if (skinId == null || skinId <= 0) {
            // Reset to system default
            userSkinPrefMapper.delete(new LambdaQueryWrapper<SysUserSkinPref>()
                .eq(SysUserSkinPref::getMerchantId, mId)
                .eq(SysUserSkinPref::getUserId, userId));
        } else {
            SysSkinTheme theme = skinThemeMapper.selectById(skinId);
            if (theme == null || !Integer.valueOf(1).equals(theme.getStatus()) || !Integer.valueOf(1).equals(theme.getAllowUserSelect())) {
                throw new IllegalArgumentException("目标皮肤不可用或未开放 C 端切换");
            }
            SysUserSkinPref pref = userSkinPrefMapper.selectOne(new LambdaQueryWrapper<SysUserSkinPref>()
                .eq(SysUserSkinPref::getMerchantId, mId)
                .eq(SysUserSkinPref::getUserId, userId)
                .last("LIMIT 1"));
            if (pref == null) {
                pref = new SysUserSkinPref();
                pref.setMerchantId(mId);
                pref.setUserId(userId);
                pref.setSkinId(skinId);
                pref.setUpdateTime(new Date());
                userSkinPrefMapper.insert(pref);
            } else {
                pref.setSkinId(skinId);
                pref.setUpdateTime(new Date());
                userSkinPrefMapper.updateById(pref);
            }
        }
        evictSkinCaches();
        return resolveActiveSkin(mId, 0, userId);
    }

    private SysSkinBindingRule findHighestOperationalRule(int mId, int sId, Date now) {
        // P2: SCHEDULE
        List<SysSkinBindingRule> schedules = bindingRuleMapper.selectList(new LambdaQueryWrapper<SysSkinBindingRule>()
            .eq(SysSkinBindingRule::getScopeType, "SCHEDULE")
            .eq(SysSkinBindingRule::getStatus, 1)
            .in(SysSkinBindingRule::getMerchantId, Arrays.asList(mId, 0))
            .le(SysSkinBindingRule::getStartTime, now)
            .ge(SysSkinBindingRule::getEndTime, now)
            .orderByDesc(SysSkinBindingRule::getPriority)
            .orderByDesc(SysSkinBindingRule::getId));
        for (SysSkinBindingRule r : schedules) {
            if (r.getStoreId() == null || r.getStoreId() == 0 || r.getStoreId() == sId) {
                return r;
            }
        }
        // P3: STORE
        if (sId > 0) {
            SysSkinBindingRule storeRule = bindingRuleMapper.selectOne(new LambdaQueryWrapper<SysSkinBindingRule>()
                .eq(SysSkinBindingRule::getScopeType, "STORE")
                .eq(SysSkinBindingRule::getStatus, 1)
                .eq(SysSkinBindingRule::getStoreId, sId)
                .orderByDesc(SysSkinBindingRule::getPriority)
                .last("LIMIT 1"));
            if (storeRule != null) {
                return storeRule;
            }
        }
        // P4: MERCHANT
        if (mId > 0) {
            SysSkinBindingRule merchantRule = bindingRuleMapper.selectOne(new LambdaQueryWrapper<SysSkinBindingRule>()
                .eq(SysSkinBindingRule::getScopeType, "MERCHANT")
                .eq(SysSkinBindingRule::getStatus, 1)
                .eq(SysSkinBindingRule::getMerchantId, mId)
                .orderByDesc(SysSkinBindingRule::getPriority)
                .last("LIMIT 1"));
            if (merchantRule != null) {
                return merchantRule;
            }
        }
        // P5: PLATFORM
        return bindingRuleMapper.selectOne(new LambdaQueryWrapper<SysSkinBindingRule>()
            .eq(SysSkinBindingRule::getScopeType, "PLATFORM")
            .eq(SysSkinBindingRule::getStatus, 1)
            .orderByDesc(SysSkinBindingRule::getPriority)
            .last("LIMIT 1"));
    }

    private JsonNode validateSkinJson(String json) {
        if (StrUtil.isBlank(json)) {
            throw new IllegalArgumentException("skinConfigJson 不能为空");
        }
        try {
            JsonNode root = objectMapper.readTree(json);
            if (!root.has("tokens") || !root.get("tokens").isObject()) {
                throw new IllegalArgumentException(".skin.json 缺少必需的 tokens 对象");
            }
            return root;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("非法 .skin.json 格式: " + e.getMessage());
        }
    }

    private void evictSkinCaches() {
        try {
            Set<String> keys = stringRedisTemplate.keys(SKIN_CACHE_PREFIX + "*");
            if (keys != null && !keys.isEmpty()) {
                stringRedisTemplate.delete(keys);
            }
        } catch (Exception e) {
            log.debug("Redis evict skipped: {}", e.getMessage());
        }
    }
}
