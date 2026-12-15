package com.fuint.module.diy.service;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fuint.repository.mapper.MtBannerMapper;
import com.fuint.repository.mapper.MtCouponMapper;
import com.fuint.repository.mapper.MtGoodsMapper;
import com.fuint.repository.mapper.MtUserCouponMapper;
import com.fuint.repository.model.MtBanner;
import com.fuint.repository.model.MtCoupon;
import com.fuint.repository.model.MtGoods;
import com.fuint.repository.model.MtUserCoupon;
import com.fuint.repository.model.upgrade.DiyComponentMeta;
import com.fuint.repository.model.upgrade.DiyPageBinding;
import com.fuint.repository.model.upgrade.DiyPageTemplate;
import com.fuint.repository.model.upgrade.DiyPageVersion;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.upgrade.mapper.DiyComponentMetaMapper;
import com.fuint.repository.upgrade.mapper.DiyPageBindingMapper;
import com.fuint.repository.upgrade.mapper.DiyPageTemplateMapper;
import com.fuint.repository.upgrade.mapper.DiyPageVersionMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

/**
 * 微信小程序首页 DIY 可视化组件模型核心服务
 * 涵盖：组件物料元数据、模板草稿与版本快照回滚、多门店/皮肤/定时绑定、JDK 21 虚拟线程并行 BFF 数据水合
 */
@Slf4j
@Service
public class DiyPageService {

    private static final String DIY_SCHEMA_CACHE_PREFIX = "diy:page:schema:";
    private static final String DIY_PREVIEW_TOKEN_PREFIX = "diy:preview:token:";

    @Resource
    private DiyComponentMetaMapper componentMetaMapper;
    @Resource
    private DiyPageTemplateMapper templateMapper;
    @Resource
    private DiyPageVersionMapper versionMapper;
    @Resource
    private DiyPageBindingMapper bindingMapper;
    @Resource
    private MtBannerMapper bannerMapper;
    @Resource
    private MtGoodsMapper goodsMapper;
    @Resource
    private MtCouponMapper couponMapper;
    @Resource
    private MtUserCouponMapper userCouponMapper;
    @Resource
    private TzGiftCardGroupMapper giftCardGroupMapper;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private ObjectMapper objectMapper;

    // ==================== 1. 组件物料库与模板管理 ====================

    public List<DiyComponentMeta> listComponentMetas() {
        return componentMetaMapper.selectList(new LambdaQueryWrapper<DiyComponentMeta>()
            .eq(DiyComponentMeta::getStatus, 1)
            .orderByAsc(DiyComponentMeta::getSortOrder));
    }

    public Page<DiyPageTemplate> listPages(Integer merchantId, String pageType, String keyword, int page, int pageSize) {
        LambdaQueryWrapper<DiyPageTemplate> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.and(w -> w.eq(DiyPageTemplate::getMerchantId, 0).or().eq(DiyPageTemplate::getMerchantId, merchantId));
        }
        if (StrUtil.isNotBlank(pageType)) {
            qw.eq(DiyPageTemplate::getPageType, pageType);
        }
        if (StrUtil.isNotBlank(keyword)) {
            qw.and(w -> w.like(DiyPageTemplate::getPageName, keyword).or().like(DiyPageTemplate::getPageCode, keyword));
        }
        qw.orderByDesc(DiyPageTemplate::getIsDefault).orderByDesc(DiyPageTemplate::getId);
        return templateMapper.selectPage(new Page<>(page, pageSize), qw);
    }

    public DiyPageTemplate getPageDetail(Long id) {
        return templateMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageTemplate createPage(DiyPageTemplate req, String operator) {
        if (req.getMerchantId() == null) req.setMerchantId(0);
        if (StrUtil.isBlank(req.getPageType())) req.setPageType("TOPIC");
        if (StrUtil.isBlank(req.getPageCode())) req.setPageCode(req.getPageType().toLowerCase() + "_" + (System.currentTimeMillis() % 1000000));
        if (StrUtil.isBlank(req.getDraftSchemaJson())) {
            req.setDraftSchemaJson("{\"schemaVersion\":\"1.0.0\",\"pageType\":\"" + req.getPageType() + "\",\"pageConfig\":{\"title\":\"" + StrUtil.nullToEmpty(req.getPageName()) + "\",\"followSkin\":true},\"components\":[]}");
        }
        validatePageSchema(req.getDraftSchemaJson());
        if (req.getIsDefault() == null) req.setIsDefault(0);
        req.setStatus(0);
        req.setCreateBy(operator);
        req.setUpdateBy(operator);
        req.setCreateTime(new Date());
        req.setUpdateTime(new Date());
        req.setDeleted(0);
        templateMapper.insert(req);
        return req;
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageTemplate saveDraft(Long id, String pageName, String draftSchemaJson, String coverPreviewUrl, String operator) {
        DiyPageTemplate tpl = templateMapper.selectById(id);
        if (tpl == null) {
            throw new IllegalArgumentException("DIY 页面模板不存在: " + id);
        }
        validatePageSchema(draftSchemaJson);
        if (StrUtil.isNotBlank(pageName)) {
            tpl.setPageName(pageName);
        }
        tpl.setDraftSchemaJson(draftSchemaJson);
        if (coverPreviewUrl != null) {
            tpl.setCoverPreviewUrl(coverPreviewUrl);
        }
        tpl.setUpdateBy(operator);
        tpl.setUpdateTime(new Date());
        templateMapper.updateById(tpl);
        return tpl;
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageVersion publishPage(Long id, String changeLog, String operator) {
        DiyPageTemplate tpl = templateMapper.selectById(id);
        if (tpl == null) {
            throw new IllegalArgumentException("DIY 页面模板不存在: " + id);
        }
        validatePageSchema(tpl.getDraftSchemaJson());

        DiyPageVersion latest = versionMapper.selectOne(new LambdaQueryWrapper<DiyPageVersion>()
            .eq(DiyPageVersion::getPageId, id)
            .orderByDesc(DiyPageVersion::getVersionNo)
            .last("LIMIT 1"));
        int nextVer = latest == null ? 1 : latest.getVersionNo() + 1;

        DiyPageVersion ver = new DiyPageVersion();
        ver.setPageId(id);
        ver.setVersionNo(nextVer);
        ver.setSchemaJson(tpl.getDraftSchemaJson());
        ver.setSchemaHash(DigestUtil.sha256Hex(tpl.getDraftSchemaJson()));
        ver.setChangeLog(StrUtil.isNotBlank(changeLog) ? changeLog : "发布版本 v" + nextVer);
        ver.setPublishBy(operator);
        ver.setPublishTime(new Date());
        versionMapper.insert(ver);

        tpl.setPublishedVerId(ver.getId());
        tpl.setStatus(1);
        tpl.setUpdateBy(operator);
        tpl.setUpdateTime(new Date());
        templateMapper.updateById(tpl);

        evictDiyCaches();
        return ver;
    }

    public List<DiyPageVersion> listVersions(Long pageId) {
        return versionMapper.selectList(new LambdaQueryWrapper<DiyPageVersion>()
            .eq(DiyPageVersion::getPageId, pageId)
            .orderByDesc(DiyPageVersion::getVersionNo));
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageTemplate rollbackVersion(Long pageId, Long versionId, String operator) {
        DiyPageTemplate tpl = templateMapper.selectById(pageId);
        DiyPageVersion ver = versionMapper.selectById(versionId);
        if (tpl == null || ver == null || !pageId.equals(ver.getPageId())) {
            throw new IllegalArgumentException("页面或目标历史版本无效");
        }
        tpl.setPublishedVerId(ver.getId());
        tpl.setDraftSchemaJson(ver.getSchemaJson());
        tpl.setStatus(1);
        tpl.setUpdateBy(operator);
        tpl.setUpdateTime(new Date());
        templateMapper.updateById(tpl);
        evictDiyCaches();
        return tpl;
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageTemplate clonePage(Long sourceId, String newName, Integer merchantId, String operator) {
        DiyPageTemplate src = templateMapper.selectById(sourceId);
        if (src == null) {
            throw new IllegalArgumentException("源页面模板不存在: " + sourceId);
        }
        DiyPageTemplate copy = new DiyPageTemplate();
        copy.setMerchantId(merchantId != null ? merchantId : src.getMerchantId());
        copy.setPageCode(src.getPageCode() + "_copy_" + (System.currentTimeMillis() % 100000));
        copy.setPageName(StrUtil.isNotBlank(newName) ? newName : src.getPageName() + "（副本）");
        copy.setPageType(src.getPageType());
        copy.setDraftSchemaJson(src.getDraftSchemaJson());
        copy.setCoverPreviewUrl(src.getCoverPreviewUrl());
        copy.setIsDefault(0);
        return createPage(copy, operator);
    }

    @Transactional(rollbackFor = Exception.class)
    public DiyPageBinding saveBinding(DiyPageBinding binding) {
        if (binding.getMerchantId() == null) binding.setMerchantId(0);
        if (binding.getStoreId() == null) binding.setStoreId(0);
        if (binding.getSkinId() == null) binding.setSkinId(0L);
        if (binding.getPriority() == null) binding.setPriority(100);
        if (binding.getStatus() == null) binding.setStatus(1);
        if (binding.getId() == null) {
            binding.setCreateTime(new Date());
            bindingMapper.insert(binding);
        } else {
            bindingMapper.updateById(binding);
        }
        evictDiyCaches();
        return binding;
    }

    public List<DiyPageBinding> listBindings(Integer merchantId, Long pageId) {
        LambdaQueryWrapper<DiyPageBinding> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.and(w -> w.eq(DiyPageBinding::getMerchantId, 0).or().eq(DiyPageBinding::getMerchantId, merchantId));
        }
        if (pageId != null) {
            qw.eq(DiyPageBinding::getPageId, pageId);
        }
        qw.orderByDesc(DiyPageBinding::getPriority).orderByDesc(DiyPageBinding::getId);
        return bindingMapper.selectList(qw);
    }

    public Map<String, Object> createPreviewToken(Long pageId) {
        DiyPageTemplate tpl = templateMapper.selectById(pageId);
        if (tpl == null) {
            throw new IllegalArgumentException("页面不存在: " + pageId);
        }
        String token = IdUtil.fastSimpleUUID();
        try {
            stringRedisTemplate.opsForValue().set(DIY_PREVIEW_TOKEN_PREFIX + token, String.valueOf(pageId), Duration.ofMinutes(30));
        } catch (Exception e) {
            log.debug("Redis preview token write skipped: {}", e.getMessage());
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("previewToken", token);
        out.put("pageId", pageId);
        out.put("miniappPath", "/subPackages/diy/page?previewToken=" + token);
        out.put("expireMinutes", 30);
        return out;
    }

    // ==================== 2. 小程序渲染 + JDK 21 虚拟线程并行水合 ====================

    public Map<String, Object> renderPage(Integer merchantId, Integer storeId, Long skinId,
                                          String pageType, String pageCode, Integer userId) {
        int mId = merchantId == null ? 0 : merchantId;
        int sId = storeId == null ? 0 : storeId;
        long skId = skinId == null ? 0L : skinId;
        String pType = StrUtil.isBlank(pageType) ? "HOME" : pageType;

        DiyPageTemplate tpl = null;
        if (StrUtil.isNotBlank(pageCode)) {
            tpl = templateMapper.selectOne(new LambdaQueryWrapper<DiyPageTemplate>()
                .eq(DiyPageTemplate::getPageCode, pageCode)
                .in(DiyPageTemplate::getMerchantId, Arrays.asList(mId, 0))
                .orderByDesc(DiyPageTemplate::getMerchantId)
                .last("LIMIT 1"));
        } else {
            tpl = resolveBoundTemplate(mId, sId, skId, pType);
        }

        if (tpl == null) {
            tpl = templateMapper.selectOne(new LambdaQueryWrapper<DiyPageTemplate>()
                .eq(DiyPageTemplate::getPageType, pType)
                .eq(DiyPageTemplate::getStatus, 1)
                .orderByDesc(DiyPageTemplate::getIsDefault)
                .orderByDesc(DiyPageTemplate::getId)
                .last("LIMIT 1"));
        }

        String rawSchema = null;
        Integer versionNo = 1;
        if (tpl != null) {
            if (tpl.getPublishedVerId() != null) {
                DiyPageVersion ver = versionMapper.selectById(tpl.getPublishedVerId());
                if (ver != null) {
                    rawSchema = ver.getSchemaJson();
                    versionNo = ver.getVersionNo();
                }
            }
            if (StrUtil.isBlank(rawSchema)) {
                rawSchema = tpl.getDraftSchemaJson();
            }
        }
        return buildHydratedResponse(tpl, versionNo, rawSchema, mId, sId, userId);
    }

    public Map<String, Object> previewByToken(String previewToken, Integer merchantId, Integer storeId, Integer userId) {
        String pageIdStr = null;
        try {
            pageIdStr = stringRedisTemplate.opsForValue().get(DIY_PREVIEW_TOKEN_PREFIX + previewToken);
        } catch (Exception ignore) {
        }
        if (StrUtil.isBlank(pageIdStr)) {
            throw new IllegalArgumentException("预览凭证已过期或无效");
        }
        DiyPageTemplate tpl = templateMapper.selectById(Long.valueOf(pageIdStr));
        if (tpl == null) {
            throw new IllegalArgumentException("预览页面不存在");
        }
        return buildHydratedResponse(tpl, 0, tpl.getDraftSchemaJson(),
            merchantId == null ? 0 : merchantId, storeId == null ? 0 : storeId, userId);
    }

    public Map<String, Object> hydrateSingleBlock(String blockType, Map<String, Object> props, Integer storeId, Integer userId) {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("blockType", blockType);
        res.put("data", fetchBlockData(blockType, props != null ? props : Collections.emptyMap(), storeId == null ? 0 : storeId, userId == null ? 0 : userId));
        return res;
    }

    /**
     * 核心：利用 JDK 21 虚拟线程并发为页面全部动态业务组件注入实时数据
     */
    private Map<String, Object> buildHydratedResponse(DiyPageTemplate tpl, Integer versionNo, String rawSchema,
                                                      int merchantId, int storeId, Integer userId) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("pageId", tpl != null ? tpl.getId() : 0L);
        out.put("pageCode", tpl != null ? tpl.getPageCode() : "fallback_home");
        out.put("pageName", tpl != null ? tpl.getPageName() : "兴创默认首页");
        out.put("versionNo", versionNo);

        if (StrUtil.isBlank(rawSchema)) {
            out.put("schema", Collections.emptyMap());
            out.put("hydratedData", Collections.emptyMap());
            return out;
        }

        try {
            Map<String, Object> schemaMap = objectMapper.readValue(rawSchema, Map.class);
            out.put("schema", schemaMap);

            Map<String, Object> hydratedData = new ConcurrentHashMap<>();
            Object compsObj = schemaMap.get("components");
            if (compsObj instanceof List<?> comps && !comps.isEmpty()) {
                int uId = userId == null ? 0 : userId;
                try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                    List<Future<?>> futures = new ArrayList<>();
                    for (Object item : comps) {
                        if (!(item instanceof Map<?, ?> block)) continue;
                        if (Boolean.FALSE.equals(block.get("visible"))) continue;
                        String blockId = String.valueOf(block.get("id"));
                        String blockType = String.valueOf(block.get("type"));
                        Map<String, Object> props = block.get("props") instanceof Map<?, ?> pm
                            ? (Map<String, Object>) pm : Collections.emptyMap();

                        if (needsHydration(blockType)) {
                            futures.add(executor.submit(() -> {
                                try {
                                    Object data = fetchBlockData(blockType, props, storeId, uId);
                                    if (data != null) {
                                        hydratedData.put(blockId, data);
                                    }
                                } catch (Exception ex) {
                                    log.warn("Hydration failed for block {} ({}): {}", blockId, blockType, ex.getMessage());
                                }
                            }));
                        }
                    }
                    for (Future<?> f : futures) {
                        f.get();
                    }
                }
            }
            out.put("hydratedData", hydratedData);
        } catch (Exception e) {
            log.error("Failed to build hydrated DIY page response", e);
            out.put("schema", Collections.emptyMap());
            out.put("hydratedData", Collections.emptyMap());
        }
        return out;
    }

    private boolean needsHydration(String type) {
        return "DiyBanner".equals(type) || "DiyGoodsList".equals(type)
            || "DiyCouponZone".equals(type) || "DiyGiftCardZone".equals(type) || "DiySeckill".equals(type);
    }

    private Object fetchBlockData(String blockType, Map<String, Object> props, int storeId, int userId) {
        int limit = props.get("limit") != null ? Integer.parseInt(props.get("limit").toString()) : 10;
        switch (blockType) {
            case "DiyBanner": {
                Object itemsObj = props.get("items");
                if (itemsObj instanceof List<?> items && !items.isEmpty()) {
                    return items;
                }
                // 回退读取现网 mt_banner
                return bannerMapper.selectList(new LambdaQueryWrapper<MtBanner>()
                    .eq(MtBanner::getStatus, "A")
                    .orderByAsc(MtBanner::getSort)
                    .last("LIMIT 8"));
            }
            case "DiyGoodsList":
            case "DiySeckill": {
                LambdaQueryWrapper<MtGoods> qw = new LambdaQueryWrapper<MtGoods>()
                    .eq(MtGoods::getStatus, "A");
                if (props.get("categoryId") != null) {
                    int cateId = Integer.parseInt(props.get("categoryId").toString());
                    if (cateId > 0) qw.eq(MtGoods::getCateId, cateId);
                }
                if (storeId > 0) {
                    qw.and(w -> w.eq(MtGoods::getStoreId, 0).or().eq(MtGoods::getStoreId, storeId));
                }
                qw.orderByDesc(MtGoods::getId).last("LIMIT " + Math.min(limit, 30));
                return goodsMapper.selectList(qw);
            }
            case "DiyCouponZone": {
                List<MtCoupon> coupons = couponMapper.selectList(new LambdaQueryWrapper<MtCoupon>()
                    .eq(MtCoupon::getStatus, "A")
                    .orderByDesc(MtCoupon::getId)
                    .last("LIMIT " + Math.min(limit, 20)));
                Set<Integer> ownedCouponIds = Collections.emptySet();
                if (userId > 0 && !coupons.isEmpty()) {
                    List<Integer> cIds = coupons.stream().map(MtCoupon::getId).collect(Collectors.toList());
                    ownedCouponIds = userCouponMapper.selectList(new LambdaQueryWrapper<MtUserCoupon>()
                            .eq(MtUserCoupon::getUserId, userId)
                            .eq(MtUserCoupon::getStatus, "A")
                            .in(MtUserCoupon::getCouponId, cIds))
                        .stream().map(MtUserCoupon::getCouponId).collect(Collectors.toSet());
                }
                List<Map<String, Object>> out = new ArrayList<>();
                for (MtCoupon c : coupons) {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("id", c.getId());
                    m.put("name", c.getName());
                    m.put("type", c.getType());
                    m.put("amount", c.getAmount());
                    m.put("description", c.getDescription());
                    m.put("received", ownedCouponIds.contains(c.getId()));
                    out.add(m);
                }
                return out;
            }
            case "DiyGiftCardZone": {
                return giftCardGroupMapper.selectList(new LambdaQueryWrapper<TzGiftCardGroupDO>()
                    .eq(TzGiftCardGroupDO::getStatus, 0)
                    .orderByDesc(TzGiftCardGroupDO::getId)
                    .last("LIMIT " + Math.min(limit, 12)));
            }
            default:
                return null;
        }
    }

    private DiyPageTemplate resolveBoundTemplate(int mId, int sId, long skId, String pageType) {
        Date now = new Date();
        // 1. SKIN binding
        if (skId > 0) {
            DiyPageBinding b = bindingMapper.selectOne(new LambdaQueryWrapper<DiyPageBinding>()
                .eq(DiyPageBinding::getBindType, "SKIN")
                .eq(DiyPageBinding::getSkinId, skId)
                .eq(DiyPageBinding::getStatus, 1)
                .orderByDesc(DiyPageBinding::getPriority)
                .last("LIMIT 1"));
            if (b != null) {
                DiyPageTemplate t = templateMapper.selectById(b.getPageId());
                if (t != null && pageType.equals(t.getPageType())) return t;
            }
        }
        // 2. SCHEDULE binding
        List<DiyPageBinding> schedules = bindingMapper.selectList(new LambdaQueryWrapper<DiyPageBinding>()
            .eq(DiyPageBinding::getBindType, "SCHEDULE")
            .eq(DiyPageBinding::getStatus, 1)
            .le(DiyPageBinding::getStartTime, now)
            .ge(DiyPageBinding::getEndTime, now)
            .orderByDesc(DiyPageBinding::getPriority));
        for (DiyPageBinding b : schedules) {
            DiyPageTemplate t = templateMapper.selectById(b.getPageId());
            if (t != null && pageType.equals(t.getPageType())) return t;
        }
        // 3. STORE binding
        if (sId > 0) {
            DiyPageBinding b = bindingMapper.selectOne(new LambdaQueryWrapper<DiyPageBinding>()
                .eq(DiyPageBinding::getBindType, "STORE")
                .eq(DiyPageBinding::getStoreId, sId)
                .eq(DiyPageBinding::getStatus, 1)
                .orderByDesc(DiyPageBinding::getPriority)
                .last("LIMIT 1"));
            if (b != null) {
                DiyPageTemplate t = templateMapper.selectById(b.getPageId());
                if (t != null && pageType.equals(t.getPageType())) return t;
            }
        }
        // 4. MERCHANT binding
        DiyPageBinding mb = bindingMapper.selectOne(new LambdaQueryWrapper<DiyPageBinding>()
            .eq(DiyPageBinding::getBindType, "MERCHANT")
            .in(DiyPageBinding::getMerchantId, Arrays.asList(mId, 0))
            .eq(DiyPageBinding::getStatus, 1)
            .orderByDesc(DiyPageBinding::getMerchantId)
            .orderByDesc(DiyPageBinding::getPriority)
            .last("LIMIT 1"));
        if (mb != null) {
            DiyPageTemplate t = templateMapper.selectById(mb.getPageId());
            if (t != null && pageType.equals(t.getPageType())) return t;
        }
        return null;
    }

    private void validatePageSchema(String json) {
        if (StrUtil.isBlank(json)) {
            throw new IllegalArgumentException("PageSchema 不能为空");
        }
        try {
            JsonNode root = objectMapper.readTree(json);
            if (!root.has("components") || !root.get("components").isArray()) {
                throw new IllegalArgumentException("PageSchema 缺少必需的 components 数组");
            }
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("非法 PageSchema JSON: " + e.getMessage());
        }
    }

    private void evictDiyCaches() {
        try {
            Set<String> keys = stringRedisTemplate.keys(DIY_SCHEMA_CACHE_PREFIX + "*");
            if (keys != null && !keys.isEmpty()) {
                stringRedisTemplate.delete(keys);
            }
        } catch (Exception ignore) {
        }
    }
}
