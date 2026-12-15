package com.fuint.module.exchange.service;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fuint.common.dto.AccountInfo;
import com.fuint.repository.mapper.MtConfirmLogMapper;
import com.fuint.repository.mapper.MtCouponMapper;
import com.fuint.repository.mapper.MtUserCouponMapper;
import com.fuint.repository.mapper.MtUserMapper;
import com.fuint.repository.model.MtConfirmLog;
import com.fuint.repository.model.MtCoupon;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.model.MtUserCoupon;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeAudit;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeItem;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeOrder;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeRule;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.upgrade.mapper.TzCardCouponExchangeAuditMapper;
import com.fuint.repository.upgrade.mapper.TzCardCouponExchangeItemMapper;
import com.fuint.repository.upgrade.mapper.TzCardCouponExchangeOrderMapper;
import com.fuint.repository.upgrade.mapper.TzCardCouponExchangeRuleMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 线上卡券与线下礼品卡双向兑换核心服务
 * 支持：白名单映射规则、单笔扫码、批量卡段/Excel、二级审批、分布式锁 + CAS 乐观锁、24h 可控一键冲正、财务对账
 */
@Slf4j
@Service
public class CardCouponExchangeService {

    public static final String DIR_ONLINE_TO_OFFLINE = "ONLINE_TO_OFFLINE";
    public static final String DIR_OFFLINE_TO_ONLINE = "OFFLINE_TO_ONLINE";
    public static final String DIR_BIDIRECTIONAL = "BIDIRECTIONAL";

    private static final int PUTON_ACTIVE = 1;
    private static final int PUTON_IN_STOCK = 6;
    private static final int PUTON_OUT_STOCK = 9;
    private static final int PUTON_CONVERTED_ONLINE = 15;

    private final ConcurrentHashMap<String, ReentrantLock> localLocks = new ConcurrentHashMap<>();

    @Resource
    private TzCardCouponExchangeRuleMapper ruleMapper;
    @Resource
    private TzCardCouponExchangeOrderMapper orderMapper;
    @Resource
    private TzCardCouponExchangeItemMapper itemMapper;
    @Resource
    private TzCardCouponExchangeAuditMapper auditMapper;
    @Resource
    private MtCouponMapper couponMapper;
    @Resource
    private MtUserCouponMapper userCouponMapper;
    @Resource
    private MtConfirmLogMapper confirmLogMapper;
    @Resource
    private MtUserMapper userMapper;
    @Resource
    private TzGiftCardMapper giftCardMapper;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private ObjectMapper objectMapper;

    // ==================== 1. 兑换映射规则白名单 ====================

    public Page<TzCardCouponExchangeRule> pageRules(Integer merchantId, String direction, Integer status, String keyword, int page, int pageSize) {
        LambdaQueryWrapper<TzCardCouponExchangeRule> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.and(w -> w.eq(TzCardCouponExchangeRule::getMerchantId, 0).or().eq(TzCardCouponExchangeRule::getMerchantId, merchantId));
        }
        if (StrUtil.isNotBlank(direction)) {
            qw.eq(TzCardCouponExchangeRule::getDirection, direction);
        }
        if (status != null) {
            qw.eq(TzCardCouponExchangeRule::getStatus, status);
        }
        if (StrUtil.isNotBlank(keyword)) {
            qw.and(w -> w.like(TzCardCouponExchangeRule::getRuleName, keyword).or().like(TzCardCouponExchangeRule::getRuleCode, keyword));
        }
        qw.orderByDesc(TzCardCouponExchangeRule::getId);
        return ruleMapper.selectPage(new Page<>(page, pageSize), qw);
    }

    @Transactional(rollbackFor = Exception.class)
    public TzCardCouponExchangeRule saveRule(TzCardCouponExchangeRule rule, String operator) {
        if (rule.getMerchantId() == null) rule.setMerchantId(0);
        if (rule.getStoreId() == null) rule.setStoreId(0);
        if (StrUtil.isBlank(rule.getRuleCode())) rule.setRuleCode("EXR-" + (System.currentTimeMillis() % 1000000));
        if (StrUtil.isBlank(rule.getDirection())) rule.setDirection(DIR_BIDIRECTIONAL);
        if (rule.getCouponQty() == null || rule.getCouponQty() <= 0) rule.setCouponQty(1);
        if (rule.getGiftCardQty() == null || rule.getGiftCardQty() <= 0) rule.setGiftCardQty(1);
        if (StrUtil.isBlank(rule.getAmountCheckMode())) rule.setAmountCheckMode("STRICT_EQUAL");
        if (rule.getRequireCardPass() == null) rule.setRequireCardPass(0);
        if (rule.getAuditAmountLimit() == null) rule.setAuditAmountLimit(new BigDecimal("5000.00"));
        if (rule.getAuditCountLimit() == null) rule.setAuditCountLimit(10);
        if (rule.getReverseHoursLimit() == null) rule.setReverseHoursLimit(24);
        if (rule.getStatus() == null) rule.setStatus(1);
        if (StrUtil.isBlank(rule.getCouponType()) && rule.getCouponId() != null) {
            MtCoupon c = couponMapper.selectById(rule.getCouponId());
            rule.setCouponType(c != null && StrUtil.isNotBlank(c.getType()) ? c.getType() : "C");
        }
        rule.setUpdateTime(new Date());
        if (rule.getId() == null) {
            rule.setCreateBy(operator);
            rule.setCreateTime(new Date());
            rule.setDeleted(0);
            ruleMapper.insert(rule);
        } else {
            ruleMapper.updateById(rule);
        }
        return rule;
    }

    // ==================== 2. 单笔预检与原子兑换 ====================

    public Map<String, Object> precheckSingle(Map<String, Object> req) {
        String direction = String.valueOf(req.getOrDefault("direction", DIR_ONLINE_TO_OFFLINE));
        String couponCode = req.get("couponCode") != null ? req.get("couponCode").toString().trim() : "";
        Long cardNo = req.get("giftCardNo") != null && StrUtil.isNotBlank(req.get("giftCardNo").toString())
            ? Long.valueOf(req.get("giftCardNo").toString().trim()) : null;
        String memberMobile = req.get("memberMobile") != null ? req.get("memberMobile").toString().trim() : "";
        Long ruleId = req.get("ruleId") != null && StrUtil.isNotBlank(req.get("ruleId").toString())
            ? Long.valueOf(req.get("ruleId").toString()) : null;

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("direction", direction);
        out.put("valid", false);

        if (DIR_ONLINE_TO_OFFLINE.equals(direction)) {
            MtUserCoupon uc = findUserCouponByCode(couponCode);
            if (uc == null) {
                out.put("message", "未找到线上卡券核销码: " + couponCode);
                return out;
            }
            if (!"A".equals(uc.getStatus())) {
                out.put("message", "该线上卡券当前不可用（状态=" + uc.getStatus() + "）");
                return out;
            }
            if (uc.getExpireTime() != null && uc.getExpireTime().before(new Date())) {
                out.put("message", "该线上卡券已过期");
                return out;
            }
            TzGiftCardDO card = findGiftCardByNo(cardNo);
            if (card == null) {
                out.put("message", "未找到线下礼品卡号: " + cardNo);
                return out;
            }
            if (!isCardAssignable(card)) {
                out.put("message", "目标礼品卡状态不可发放（需为已入库6或已出库9且未使用，当前putonStatus=" + card.getPutonStatus() + ", useStatus=" + card.getUseStatus() + "）");
                return out;
            }
            TzCardCouponExchangeRule rule = resolveMatchingRule(ruleId, direction, uc.getCouponId(), card.getGroupId(), uc.getAmount(), card.getTotalAmount());
            if (rule == null) {
                out.put("message", "未命中有效的兑换白名单规则（请检查卡券模板与礼品卡分组及面额匹配关系）");
                return out;
            }
            boolean needAudit = isNeedAudit(rule, uc.getAmount(), 1);
            out.put("valid", true);
            out.put("needAudit", needAudit);
            out.put("rule", rule);
            out.put("userCoupon", uc);
            out.put("giftCard", card);
            out.put("message", needAudit ? "预检通过（达到审批阈值，提交后将进入二级审批）" : "预检通过，可执行即时兑换");
            return out;
        } else if (DIR_OFFLINE_TO_ONLINE.equals(direction)) {
            TzGiftCardDO card = findGiftCardByNo(cardNo);
            if (card == null) {
                out.put("message", "未找到线下礼品卡号: " + cardNo);
                return out;
            }
            if (!isCardRedeemableToOnline(card)) {
                out.put("message", "该线下礼品卡不可转线上（需为已投放1、未使用0、未过期1，当前putonStatus=" + card.getPutonStatus() + ", useStatus=" + card.getUseStatus() + "）");
                return out;
            }
            MtUser member = findMemberByMobileOrId(memberMobile, req.get("memberUserId"));
            if (member == null) {
                out.put("message", "未定位到目标接收会员（请确认手机号或会员ID）");
                return out;
            }
            Integer targetCouponId = req.get("targetCouponId") != null && StrUtil.isNotBlank(req.get("targetCouponId").toString())
                ? Integer.valueOf(req.get("targetCouponId").toString()) : null;
            TzCardCouponExchangeRule rule = resolveMatchingRule(ruleId, direction, targetCouponId, card.getGroupId(), null, card.getTotalAmount());
            if (rule == null) {
                out.put("message", "未命中有效的「线下转线上」兑换白名单规则");
                return out;
            }
            MtCoupon targetCoupon = couponMapper.selectById(rule.getCouponId());
            if (targetCoupon == null) {
                out.put("message", "规则绑定的线上卡券模板不存在: " + rule.getCouponId());
                return out;
            }
            boolean needAudit = isNeedAudit(rule, card.getTotalAmount(), rule.getCouponQty());
            out.put("valid", true);
            out.put("needAudit", needAudit);
            out.put("rule", rule);
            out.put("giftCard", card);
            out.put("targetCoupon", targetCoupon);
            out.put("member", member);
            out.put("message", needAudit ? "预检通过（达到审批阈值，提交后将进入二级审批）" : "预检通过，可执行线下转线上兑换");
            return out;
        }
        out.put("message", "不支持的兑换方向: " + direction);
        return out;
    }

    @Transactional(rollbackFor = Exception.class)
    public TzCardCouponExchangeOrder executeSingle(Map<String, Object> req, AccountInfo operator, String clientIp) {
        String idempotentKey = req.get("idempotentKey") != null && StrUtil.isNotBlank(req.get("idempotentKey").toString())
            ? req.get("idempotentKey").toString().trim()
            : "SINGLE-" + IdUtil.fastSimpleUUID();

        // Idempotency guard
        TzCardCouponExchangeOrder existing = orderMapper.selectOne(new LambdaQueryWrapper<TzCardCouponExchangeOrder>()
            .eq(TzCardCouponExchangeOrder::getIdempotentKey, idempotentKey)
            .last("LIMIT 1"));
        if (existing != null) {
            return existing;
        }

        String direction = String.valueOf(req.getOrDefault("direction", DIR_ONLINE_TO_OFFLINE));
        String couponCode = req.get("couponCode") != null ? req.get("couponCode").toString().trim() : "";
        Long cardNo = req.get("giftCardNo") != null ? Long.valueOf(req.get("giftCardNo").toString().trim()) : null;
        String cardPass = req.get("cardPass") != null ? req.get("cardPass").toString().trim() : "";
        String memberMobile = req.get("memberMobile") != null ? req.get("memberMobile").toString().trim() : "";
        Long ruleId = req.get("ruleId") != null && StrUtil.isNotBlank(req.get("ruleId").toString())
            ? Long.valueOf(req.get("ruleId").toString()) : null;
        String remark = req.get("remark") != null ? req.get("remark").toString() : "";

        List<String> lockKeys = new ArrayList<>();
        if (StrUtil.isNotBlank(couponCode)) lockKeys.add("lock:exchange:coupon:" + couponCode);
        if (cardNo != null) lockKeys.add("lock:exchange:card:" + cardNo);
        Collections.sort(lockKeys);

        return withLocks(lockKeys, () -> {
            if (DIR_ONLINE_TO_OFFLINE.equals(direction)) {
                return doExecuteOnlineToOffline(idempotentKey, ruleId, couponCode, cardNo, remark, operator, clientIp, "SINGLE");
            } else if (DIR_OFFLINE_TO_ONLINE.equals(direction)) {
                Integer targetCouponId = req.get("targetCouponId") != null && StrUtil.isNotBlank(req.get("targetCouponId").toString())
                    ? Integer.valueOf(req.get("targetCouponId").toString()) : null;
                return doExecuteOfflineToOnline(idempotentKey, ruleId, cardNo, cardPass, memberMobile, req.get("memberUserId"), targetCouponId, remark, operator, clientIp, "SINGLE");
            }
            throw new IllegalArgumentException("不支持的兑换方向: " + direction);
        });
    }

    private TzCardCouponExchangeOrder doExecuteOnlineToOffline(String idempotentKey, Long ruleId, String couponCode,
                                                               Long cardNo, String remark, AccountInfo operator,
                                                               String clientIp, String execMode) {
        MtUserCoupon uc = findUserCouponByCode(couponCode);
        if (uc == null || !"A".equals(uc.getStatus())) {
            throw new IllegalStateException("线上卡券不存在或已不可用: " + couponCode);
        }
        if (uc.getExpireTime() != null && uc.getExpireTime().before(new Date())) {
            throw new IllegalStateException("线上卡券已过期: " + couponCode);
        }
        TzGiftCardDO card = findGiftCardByNo(cardNo);
        if (card == null || !isCardAssignable(card)) {
            throw new IllegalStateException("线下礼品卡不存在或状态不可发放: " + cardNo);
        }
        TzCardCouponExchangeRule rule = resolveMatchingRule(ruleId, DIR_ONLINE_TO_OFFLINE, uc.getCouponId(), card.getGroupId(), uc.getAmount(), card.getTotalAmount());
        if (rule == null) {
            throw new IllegalStateException("未命中有效的线上转线下白名单规则");
        }

        String exchangeNo = generateExchangeNo();
        Date now = new Date();
        boolean needAudit = isNeedAudit(rule, uc.getAmount(), 1);

        Map<String, Object> beforeSnap = snapshotPair(uc, card);

        TzCardCouponExchangeOrder order = new TzCardCouponExchangeOrder();
        order.setExchangeNo(exchangeNo);
        order.setIdempotentKey(idempotentKey);
        order.setMerchantId(operator != null && operator.getMerchantId() != null ? operator.getMerchantId() : 0);
        order.setStoreId(operator != null && operator.getStoreId() != null ? operator.getStoreId() : 0);
        order.setRuleId(rule.getId());
        order.setDirection(DIR_ONLINE_TO_OFFLINE);
        order.setExecMode(execMode);
        order.setMemberUserId(uc.getUserId() != null ? uc.getUserId() : 0);
        order.setMemberMobile(uc.getMobile());
        order.setSourceCount(1);
        order.setSourceTotalAmt(safeAmt(uc.getAmount()));
        order.setTargetCount(1);
        order.setTargetTotalAmt(safeAmt(card.getTotalAmount()));
        order.setOrderStatus(needAudit ? "PENDING_AUDIT" : "SUCCESS");
        order.setOperatorId(operator != null && operator.getId() != null ? operator.getId().longValue() : 0L);
        order.setOperatorName(operator != null ? operator.getAccountName() : "giftcard_admin");
        order.setReverseDeadline(addHours(now, rule.getReverseHoursLimit()));
        order.setRemark(remark);
        order.setCreateTime(now);
        order.setUpdateTime(now);
        orderMapper.insert(order);

        if (!needAudit) {
            applyOnlineToOfflineAtomic(uc, card, order, now);
        }

        Map<String, Object> afterSnap = snapshotPair(uc, card);
        TzCardCouponExchangeItem item = new TzCardCouponExchangeItem();
        item.setOrderId(order.getId());
        item.setExchangeNo(exchangeNo);
        item.setUserCouponId(uc.getId());
        item.setUserCouponCode(uc.getCode());
        item.setCouponAmount(safeAmt(uc.getAmount()));
        item.setGiftCardId(card.getGiftCardId());
        item.setGiftCardNo(card.getCardNo());
        item.setGiftCardAmount(safeAmt(card.getTotalAmount()));
        item.setBeforeSnapshotJson(toJson(beforeSnap));
        item.setAfterSnapshotJson(toJson(afterSnap));
        item.setItemStatus(needAudit ? "FROZEN" : "SUCCESS");
        item.setCreateTime(now);
        itemMapper.insert(item);

        recordAudit(order, needAudit ? "SUBMIT" : "EXECUTE", operator,
            needAudit ? "触发审批阈值，等待二级审批" : "单笔线上卡券兑换线下实体礼品卡完成", clientIp);
        return order;
    }

    private void applyOnlineToOfflineAtomic(MtUserCoupon uc, TzGiftCardDO card, TzCardCouponExchangeOrder order, Date now) {
        // 1. 核销线上卡券 A -> B
        int ucRows = userCouponMapper.update(null, new LambdaUpdateWrapper<MtUserCoupon>()
            .eq(MtUserCoupon::getId, uc.getId())
            .eq(MtUserCoupon::getStatus, "A")
            .set(MtUserCoupon::getStatus, "B")
            .set(MtUserCoupon::getUsedTime, now)
            .set(MtUserCoupon::getUpdateTime, now)
            .set(MtUserCoupon::getOperator, order.getOperatorName()));
        if (ucRows == 0) {
            throw new IllegalStateException("并发冲突：线上卡券已被核销 " + uc.getCode());
        }
        uc.setStatus("B");
        uc.setUsedTime(now);

        // 写核销日志 mt_confirm_log
        MtConfirmLog logRow = new MtConfirmLog();
        logRow.setCode(uc.getCode());
        logRow.setAmount(safeAmt(uc.getAmount()));
        logRow.setCouponId(uc.getCouponId());
        logRow.setMerchantId(uc.getMerchantId() != null ? uc.getMerchantId() : order.getMerchantId());
        logRow.setUserCouponId(uc.getId());
        logRow.setUserId(uc.getUserId());
        logRow.setOperatorUserId(order.getOperatorId() != null ? order.getOperatorId().intValue() : 0);
        logRow.setStoreId(order.getStoreId());
        logRow.setStatus("A");
        logRow.setOperator(order.getOperatorName());
        logRow.setOperatorFrom("t_account");
        logRow.setRemark("兑换线下礼品卡单号:" + order.getExchangeNo() + ", 卡号:" + card.getCardNo());
        logRow.setCreateTime(now);
        logRow.setUpdateTime(now);
        confirmLogMapper.insert(logRow);

        // 2. CAS 激活线下礼品卡 6/9 -> 1
        Integer curVer = card.getVersion() == null ? 0 : card.getVersion();
        int cardRows = giftCardMapper.update(null, new LambdaUpdateWrapper<TzGiftCardDO>()
            .eq(TzGiftCardDO::getGiftCardId, card.getGiftCardId())
            .in(TzGiftCardDO::getPutonStatus, Arrays.asList(PUTON_IN_STOCK, PUTON_OUT_STOCK))
            .eq(TzGiftCardDO::getUseStatus, 0)
            .set(TzGiftCardDO::getPutonStatus, PUTON_ACTIVE)
            .set(TzGiftCardDO::getUserId, uc.getUserId() != null ? String.valueOf(uc.getUserId()) : null)
            .set(TzGiftCardDO::getBindMobile, uc.getMobile())
            .set(TzGiftCardDO::getEnableTime, now)
            .set(TzGiftCardDO::getReceiveTime, now)
            .set(TzGiftCardDO::getVersion, curVer + 1));
        if (cardRows == 0) {
            throw new IllegalStateException("并发冲突：目标线下礼品卡状态已变更 " + card.getCardNo());
        }
        card.setPutonStatus(PUTON_ACTIVE);
        card.setVersion(curVer + 1);
    }

    private TzCardCouponExchangeOrder doExecuteOfflineToOnline(String idempotentKey, Long ruleId, Long cardNo,
                                                               String cardPass, String memberMobile, Object memberUserIdObj,
                                                               Integer targetCouponId, String remark, AccountInfo operator,
                                                               String clientIp, String execMode) {
        TzGiftCardDO card = findGiftCardByNo(cardNo);
        if (card == null || !isCardRedeemableToOnline(card)) {
            throw new IllegalStateException("线下礼品卡不存在或状态不可转线上: " + cardNo);
        }
        MtUser member = findMemberByMobileOrId(memberMobile, memberUserIdObj);
        if (member == null) {
            throw new IllegalStateException("未定位到目标会员");
        }
        TzCardCouponExchangeRule rule = resolveMatchingRule(ruleId, DIR_OFFLINE_TO_ONLINE, targetCouponId, card.getGroupId(), null, card.getTotalAmount());
        if (rule == null) {
            throw new IllegalStateException("未命中有效的线下转线上白名单规则");
        }
        if (Integer.valueOf(1).equals(rule.getRequireCardPass()) && StrUtil.isNotBlank(card.getCardPass())) {
            if (!verifyCardPass(card, cardPass)) {
                throw new IllegalArgumentException("礼品卡密码校验失败");
            }
        }
        MtCoupon couponTpl = couponMapper.selectById(rule.getCouponId());
        if (couponTpl == null) {
            throw new IllegalStateException("目标线上卡券模板不存在: " + rule.getCouponId());
        }

        String exchangeNo = generateExchangeNo();
        Date now = new Date();
        int targetQty = rule.getCouponQty() != null && rule.getCouponQty() > 0 ? rule.getCouponQty() : 1;
        BigDecimal targetTotalAmt = safeAmt(couponTpl.getAmount()).multiply(BigDecimal.valueOf(targetQty));
        boolean needAudit = isNeedAudit(rule, card.getTotalAmount(), targetQty);

        Map<String, Object> beforeSnap = snapshotPair(null, card);

        TzCardCouponExchangeOrder order = new TzCardCouponExchangeOrder();
        order.setExchangeNo(exchangeNo);
        order.setIdempotentKey(idempotentKey);
        order.setMerchantId(operator != null && operator.getMerchantId() != null ? operator.getMerchantId() : 0);
        order.setStoreId(operator != null && operator.getStoreId() != null ? operator.getStoreId() : 0);
        order.setRuleId(rule.getId());
        order.setDirection(DIR_OFFLINE_TO_ONLINE);
        order.setExecMode(execMode);
        order.setMemberUserId(member.getId());
        order.setMemberMobile(member.getMobile());
        order.setSourceCount(1);
        order.setSourceTotalAmt(safeAmt(card.getTotalAmount()));
        order.setTargetCount(targetQty);
        order.setTargetTotalAmt(targetTotalAmt);
        order.setOrderStatus(needAudit ? "PENDING_AUDIT" : "SUCCESS");
        order.setOperatorId(operator != null && operator.getId() != null ? operator.getId().longValue() : 0L);
        order.setOperatorName(operator != null ? operator.getAccountName() : "giftcard_admin");
        order.setReverseDeadline(addHours(now, rule.getReverseHoursLimit()));
        order.setRemark(remark);
        order.setCreateTime(now);
        order.setUpdateTime(now);
        orderMapper.insert(order);

        if (!needAudit) {
            List<MtUserCoupon> issued = applyOfflineToOnlineAtomic(card, couponTpl, member, targetQty, order, now);
            for (MtUserCoupon uc : issued) {
                TzCardCouponExchangeItem item = new TzCardCouponExchangeItem();
                item.setOrderId(order.getId());
                item.setExchangeNo(exchangeNo);
                item.setUserCouponId(uc.getId());
                item.setUserCouponCode(uc.getCode());
                item.setCouponAmount(safeAmt(uc.getAmount()));
                item.setGiftCardId(card.getGiftCardId());
                item.setGiftCardNo(card.getCardNo());
                item.setGiftCardAmount(safeAmt(card.getTotalAmount()));
                item.setBeforeSnapshotJson(toJson(beforeSnap));
                item.setAfterSnapshotJson(toJson(snapshotPair(uc, card)));
                item.setItemStatus("SUCCESS");
                item.setCreateTime(now);
                itemMapper.insert(item);
            }
        } else {
            TzCardCouponExchangeItem item = new TzCardCouponExchangeItem();
            item.setOrderId(order.getId());
            item.setExchangeNo(exchangeNo);
            item.setGiftCardId(card.getGiftCardId());
            item.setGiftCardNo(card.getCardNo());
            item.setGiftCardAmount(safeAmt(card.getTotalAmount()));
            item.setBeforeSnapshotJson(toJson(beforeSnap));
            item.setAfterSnapshotJson("{}");
            item.setItemStatus("FROZEN");
            item.setCreateTime(now);
            itemMapper.insert(item);
        }

        recordAudit(order, needAudit ? "SUBMIT" : "EXECUTE", operator,
            needAudit ? "触发审批阈值，等待二级审批" : "单笔线下礼品卡兑换转为线上卡券完成（共发放 " + targetQty + " 张）", clientIp);
        return order;
    }

    private List<MtUserCoupon> applyOfflineToOnlineAtomic(TzGiftCardDO card, MtCoupon couponTpl, MtUser member,
                                                          int targetQty, TzCardCouponExchangeOrder order, Date now) {
        Integer curVer = card.getVersion() == null ? 0 : card.getVersion();
        int cardRows = giftCardMapper.update(null, new LambdaUpdateWrapper<TzGiftCardDO>()
            .eq(TzGiftCardDO::getGiftCardId, card.getGiftCardId())
            .eq(TzGiftCardDO::getPutonStatus, PUTON_ACTIVE)
            .eq(TzGiftCardDO::getUseStatus, 0)
            .set(TzGiftCardDO::getUseStatus, 1)
            .set(TzGiftCardDO::getUseAmount, safeAmt(card.getTotalAmount()))
            .set(TzGiftCardDO::getPutonStatus, PUTON_CONVERTED_ONLINE)
            .set(TzGiftCardDO::getVersion, curVer + 1));
        if (cardRows == 0) {
            throw new IllegalStateException("并发冲突：线下礼品卡已被核销或状态变更 " + card.getCardNo());
        }
        card.setUseStatus(1);
        card.setUseAmount(safeAmt(card.getTotalAmount()));
        card.setPutonStatus(PUTON_CONVERTED_ONLINE);
        card.setVersion(curVer + 1);

        List<MtUserCoupon> issuedList = new ArrayList<>();
        Date expireAt = couponTpl.getEndTime();
        if (expireAt == null && couponTpl.getExpireTime() != null && couponTpl.getExpireTime() > 0) {
            expireAt = addHours(now, couponTpl.getExpireTime() * 24);
        }
        for (int i = 0; i < targetQty; i++) {
            MtUserCoupon uc = new MtUserCoupon();
            uc.setCode("EXC" + System.currentTimeMillis() % 100000000L + String.format("%03d", i) + (new Random().nextInt(90) + 10));
            uc.setType(StrUtil.isNotBlank(couponTpl.getType()) ? couponTpl.getType() : "C");
            uc.setImage(couponTpl.getImage());
            uc.setGroupId(couponTpl.getGroupId());
            uc.setCouponId(couponTpl.getId());
            uc.setMobile(member.getMobile());
            uc.setUserId(member.getId());
            uc.setMerchantId(order.getMerchantId());
            uc.setStoreId(order.getStoreId());
            uc.setAmount(safeAmt(couponTpl.getAmount()));
            uc.setBalance(safeAmt(couponTpl.getAmount()));
            uc.setStatus("A");
            uc.setCreateTime(now);
            uc.setUpdateTime(now);
            uc.setExpireTime(expireAt);
            uc.setOperator(order.getOperatorName());
            uc.setUuid(order.getExchangeNo());
            userCouponMapper.insert(uc);
            issuedList.add(uc);
        }
        return issuedList;
    }

    // ==================== 3. 企业批量兑换（卡号段 / 行明细） ====================

    public Map<String, Object> batchPrecheck(Map<String, Object> req) {
        String direction = String.valueOf(req.getOrDefault("direction", DIR_OFFLINE_TO_ONLINE));
        Long ruleId = req.get("ruleId") != null ? Long.valueOf(req.get("ruleId").toString()) : null;
        List<Map<String, Object>> rows = resolveBatchRows(req);

        int passCount = 0;
        int failCount = 0;
        BigDecimal totalAmt = BigDecimal.ZERO;
        List<Map<String, Object>> details = new ArrayList<>();

        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> row = new LinkedHashMap<>(rows.get(i));
            row.putIfAbsent("direction", direction);
            if (ruleId != null) row.putIfAbsent("ruleId", ruleId);
            Map<String, Object> res = precheckSingle(row);
            Map<String, Object> report = new LinkedHashMap<>();
            report.put("rowNo", i + 1);
            report.put("couponCode", row.get("couponCode"));
            report.put("giftCardNo", row.get("giftCardNo"));
            report.put("memberMobile", row.get("memberMobile"));
            report.put("valid", res.get("valid"));
            report.put("message", res.get("message"));
            if (Boolean.TRUE.equals(res.get("valid"))) {
                passCount++;
                TzGiftCardDO card = (TzGiftCardDO) res.get("giftCard");
                if (card != null && card.getTotalAmount() != null) {
                    totalAmt = totalAmt.add(card.getTotalAmount());
                }
            } else {
                failCount++;
            }
            details.add(report);
        }

        TzCardCouponExchangeRule rule = ruleId != null ? ruleMapper.selectById(ruleId) : null;
        boolean needAudit = rule != null ? isNeedAudit(rule, totalAmt, passCount) : (passCount >= 10 || totalAmt.compareTo(new BigDecimal("5000")) >= 0);

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("direction", direction);
        summary.put("totalRows", rows.size());
        summary.put("passCount", passCount);
        summary.put("failCount", failCount);
        summary.put("totalAmount", totalAmt);
        summary.put("needAudit", needAudit);
        summary.put("details", details);
        return summary;
    }

    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> batchSubmit(Map<String, Object> req, AccountInfo operator, String clientIp) {
        String direction = String.valueOf(req.getOrDefault("direction", DIR_OFFLINE_TO_ONLINE));
        Long ruleId = req.get("ruleId") != null ? Long.valueOf(req.get("ruleId").toString()) : null;
        String remark = req.get("remark") != null ? req.get("remark").toString() : "企业批量兑换";
        List<Map<String, Object>> rows = resolveBatchRows(req);
        if (rows.isEmpty()) {
            throw new IllegalArgumentException("批量兑换清单不能为空");
        }

        List<TzCardCouponExchangeOrder> orders = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Map<String, Object> singleReq = new LinkedHashMap<>(row);
            singleReq.put("direction", direction);
            if (ruleId != null) singleReq.put("ruleId", ruleId);
            singleReq.put("remark", remark);
            singleReq.put("idempotentKey", "BATCH-" + IdUtil.fastSimpleUUID());
            TzCardCouponExchangeOrder ord = executeSingle(singleReq, operator, clientIp);
            ord.setExecMode("BATCH");
            orderMapper.updateById(ord);
            orders.add(ord);
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("submittedCount", orders.size());
        out.put("orders", orders);
        return out;
    }

    // ==================== 4. 二级审批通过 / 驳回 ====================

    public Page<TzCardCouponExchangeOrder> pageAuditOrders(Integer merchantId, String orderStatus, int page, int pageSize) {
        LambdaQueryWrapper<TzCardCouponExchangeOrder> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.eq(TzCardCouponExchangeOrder::getMerchantId, merchantId);
        }
        if (StrUtil.isNotBlank(orderStatus)) {
            qw.eq(TzCardCouponExchangeOrder::getOrderStatus, orderStatus);
        } else {
            qw.in(TzCardCouponExchangeOrder::getOrderStatus, Arrays.asList("PENDING_AUDIT", "APPROVED", "REJECTED"));
        }
        qw.orderByDesc(TzCardCouponExchangeOrder::getId);
        return orderMapper.selectPage(new Page<>(page, pageSize), qw);
    }

    @Transactional(rollbackFor = Exception.class)
    public TzCardCouponExchangeOrder approveAudit(String exchangeNo, String comment, AccountInfo auditor, String clientIp) {
        TzCardCouponExchangeOrder order = findOrderByNo(exchangeNo);
        if (order == null || !"PENDING_AUDIT".equals(order.getOrderStatus())) {
            throw new IllegalStateException("该单据非待审批状态: " + exchangeNo);
        }
        Date now = new Date();
        List<TzCardCouponExchangeItem> items = itemMapper.selectList(new LambdaQueryWrapper<TzCardCouponExchangeItem>()
            .eq(TzCardCouponExchangeItem::getOrderId, order.getId()));
        TzCardCouponExchangeRule rule = ruleMapper.selectById(order.getRuleId());

        if (DIR_ONLINE_TO_OFFLINE.equals(order.getDirection())) {
            for (TzCardCouponExchangeItem it : items) {
                MtUserCoupon uc = userCouponMapper.selectById(it.getUserCouponId());
                TzGiftCardDO card = giftCardMapper.selectById(it.getGiftCardId());
                applyOnlineToOfflineAtomic(uc, card, order, now);
                it.setItemStatus("SUCCESS");
                it.setAfterSnapshotJson(toJson(snapshotPair(uc, card)));
                itemMapper.updateById(it);
            }
        } else if (DIR_OFFLINE_TO_ONLINE.equals(order.getDirection())) {
            MtCoupon couponTpl = couponMapper.selectById(rule.getCouponId());
            MtUser member = userMapper.selectById(order.getMemberUserId());
            for (TzCardCouponExchangeItem it : items) {
                TzGiftCardDO card = giftCardMapper.selectById(it.getGiftCardId());
                List<MtUserCoupon> issued = applyOfflineToOnlineAtomic(card, couponTpl, member, order.getTargetCount(), order, now);
                if (!issued.isEmpty()) {
                    MtUserCoupon first = issued.get(0);
                    it.setUserCouponId(first.getId());
                    it.setUserCouponCode(first.getCode());
                    it.setCouponAmount(first.getAmount());
                    it.setAfterSnapshotJson(toJson(snapshotPair(first, card)));
                }
                it.setItemStatus("SUCCESS");
                itemMapper.updateById(it);
            }
        }

        order.setOrderStatus("SUCCESS");
        order.setAuditorId(auditor != null && auditor.getId() != null ? auditor.getId().longValue() : 0L);
        order.setAuditTime(now);
        order.setReverseDeadline(addHours(now, rule != null ? rule.getReverseHoursLimit() : 24));
        order.setUpdateTime(now);
        orderMapper.updateById(order);

        recordAudit(order, "APPROVE", auditor, StrUtil.isNotBlank(comment) ? comment : "二级审批通过并完成兑换执行", clientIp);
        return order;
    }

    @Transactional(rollbackFor = Exception.class)
    public TzCardCouponExchangeOrder rejectAudit(String exchangeNo, String comment, AccountInfo auditor, String clientIp) {
        TzCardCouponExchangeOrder order = findOrderByNo(exchangeNo);
        if (order == null || !"PENDING_AUDIT".equals(order.getOrderStatus())) {
            throw new IllegalStateException("该单据非待审批状态: " + exchangeNo);
        }
        Date now = new Date();
        order.setOrderStatus("REJECTED");
        order.setAuditorId(auditor != null && auditor.getId() != null ? auditor.getId().longValue() : 0L);
        order.setAuditTime(now);
        order.setUpdateTime(now);
        orderMapper.updateById(order);

        itemMapper.update(null, new LambdaUpdateWrapper<TzCardCouponExchangeItem>()
            .eq(TzCardCouponExchangeItem::getOrderId, order.getId())
            .set(TzCardCouponExchangeItem::getItemStatus, "FAILED"));

        recordAudit(order, "REJECT", auditor, StrUtil.isNotBlank(comment) ? comment : "审批驳回并释放冻结权益", clientIp);
        return order;
    }

    // ==================== 5. 24h 可控一键冲正 ====================

    @Transactional(rollbackFor = Exception.class)
    public TzCardCouponExchangeOrder reverseOrder(String exchangeNo, String reason, AccountInfo operator, String clientIp) {
        TzCardCouponExchangeOrder order = findOrderByNo(exchangeNo);
        if (order == null) {
            throw new IllegalArgumentException("兑换单不存在: " + exchangeNo);
        }
        if (!"SUCCESS".equals(order.getOrderStatus())) {
            throw new IllegalStateException("仅「已成功」的兑换单允许冲正，当前状态=" + order.getOrderStatus());
        }
        Date now = new Date();
        if (order.getReverseDeadline() != null && now.after(order.getReverseDeadline())) {
            throw new IllegalStateException("已超过冲正允许时间窗口（截止: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(order.getReverseDeadline()) + "）");
        }

        List<TzCardCouponExchangeItem> items = itemMapper.selectList(new LambdaQueryWrapper<TzCardCouponExchangeItem>()
            .eq(TzCardCouponExchangeItem::getOrderId, order.getId()));

        if (DIR_ONLINE_TO_OFFLINE.equals(order.getDirection())) {
            for (TzCardCouponExchangeItem it : items) {
                TzGiftCardDO card = giftCardMapper.selectById(it.getGiftCardId());
                if (card == null || !Integer.valueOf(0).equals(card.getUseStatus())
                    || (card.getUseAmount() != null && card.getUseAmount().compareTo(BigDecimal.ZERO) > 0)) {
                    throw new IllegalStateException("冲正拦截：新激活的线下礼品卡 " + it.getGiftCardNo() + " 已被使用，无法冲正！");
                }
                // 读取快照还原原 puton_status
                int origPuton = extractOrigPutonStatus(it.getBeforeSnapshotJson(), PUTON_IN_STOCK);
                giftCardMapper.update(null, new LambdaUpdateWrapper<TzGiftCardDO>()
                    .eq(TzGiftCardDO::getGiftCardId, card.getGiftCardId())
                    .set(TzGiftCardDO::getPutonStatus, origPuton)
                    .set(TzGiftCardDO::getUserId, null)
                    .set(TzGiftCardDO::getBindMobile, null)
                    .set(TzGiftCardDO::getEnableTime, null)
                    .set(TzGiftCardDO::getReceiveTime, null)
                    .set(TzGiftCardDO::getVersion, (card.getVersion() == null ? 0 : card.getVersion()) + 1));

                // 恢复原线上券 STATUS B -> A
                userCouponMapper.update(null, new LambdaUpdateWrapper<MtUserCoupon>()
                    .eq(MtUserCoupon::getId, it.getUserCouponId())
                    .set(MtUserCoupon::getStatus, "A")
                    .set(MtUserCoupon::getUsedTime, null)
                    .set(MtUserCoupon::getUpdateTime, now));

                // 标记原核销日志撤销
                confirmLogMapper.update(null, new LambdaUpdateWrapper<MtConfirmLog>()
                    .eq(MtConfirmLog::getUserCouponId, it.getUserCouponId())
                    .eq(MtConfirmLog::getStatus, "A")
                    .set(MtConfirmLog::getStatus, "D")
                    .set(MtConfirmLog::getCancelTime, now));

                it.setItemStatus("REVERSED");
                itemMapper.updateById(it);
            }
        } else if (DIR_OFFLINE_TO_ONLINE.equals(order.getDirection())) {
            // 校验该单签发的所有新线上券均未被使用
            List<MtUserCoupon> issuedCoupons = userCouponMapper.selectList(new LambdaQueryWrapper<MtUserCoupon>()
                .eq(MtUserCoupon::getUuid, order.getExchangeNo()));
            for (MtUserCoupon uc : issuedCoupons) {
                if (!"A".equals(uc.getStatus())
                    || (uc.getBalance() != null && uc.getAmount() != null && uc.getBalance().compareTo(uc.getAmount()) < 0)) {
                    throw new IllegalStateException("冲正拦截：新发放的线上券 " + uc.getCode() + " 已被使用或消费，无法冲正！");
                }
            }
            // 作废新发线上券
            for (MtUserCoupon uc : issuedCoupons) {
                userCouponMapper.update(null, new LambdaUpdateWrapper<MtUserCoupon>()
                    .eq(MtUserCoupon::getId, uc.getId())
                    .set(MtUserCoupon::getStatus, "D")
                    .set(MtUserCoupon::getUpdateTime, now));
            }
            // 恢复线下礼品卡至已投放未使用态
            Set<Long> restoredCards = new HashSet<>();
            for (TzCardCouponExchangeItem it : items) {
                if (it.getGiftCardId() != null && restoredCards.add(it.getGiftCardId())) {
                    TzGiftCardDO card = giftCardMapper.selectById(it.getGiftCardId());
                    giftCardMapper.update(null, new LambdaUpdateWrapper<TzGiftCardDO>()
                        .eq(TzGiftCardDO::getGiftCardId, it.getGiftCardId())
                        .set(TzGiftCardDO::getUseStatus, 0)
                        .set(TzGiftCardDO::getUseAmount, BigDecimal.ZERO)
                        .set(TzGiftCardDO::getPutonStatus, PUTON_ACTIVE)
                        .set(TzGiftCardDO::getVersion, (card != null && card.getVersion() != null ? card.getVersion() : 0) + 1));
                }
                it.setItemStatus("REVERSED");
                itemMapper.updateById(it);
            }
        }

        order.setOrderStatus("REVERSED");
        order.setReversedTime(now);
        order.setReversedBy(operator != null ? operator.getAccountName() : "giftcard_admin");
        order.setReverseReason(StrUtil.isNotBlank(reason) ? reason : "人工操作冲正回退");
        order.setUpdateTime(now);
        orderMapper.updateById(order);

        recordAudit(order, "REVERSE", operator, "24h可控冲正成功: " + order.getReverseReason(), clientIp);
        return order;
    }

    // ==================== 6. 兑换流水与财务对账台账 ====================

    public Map<String, Object> queryLedger(Integer merchantId, String direction, String orderStatus,
                                           String keyword, int page, int pageSize) {
        LambdaQueryWrapper<TzCardCouponExchangeOrder> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) {
            qw.eq(TzCardCouponExchangeOrder::getMerchantId, merchantId);
        }
        if (StrUtil.isNotBlank(direction)) {
            qw.eq(TzCardCouponExchangeOrder::getDirection, direction);
        }
        if (StrUtil.isNotBlank(orderStatus)) {
            qw.eq(TzCardCouponExchangeOrder::getOrderStatus, orderStatus);
        }
        if (StrUtil.isNotBlank(keyword)) {
            qw.and(w -> w.like(TzCardCouponExchangeOrder::getExchangeNo, keyword)
                .or().like(TzCardCouponExchangeOrder::getMemberMobile, keyword)
                .or().like(TzCardCouponExchangeOrder::getOperatorName, keyword));
        }
        qw.orderByDesc(TzCardCouponExchangeOrder::getId);
        Page<TzCardCouponExchangeOrder> pageData = orderMapper.selectPage(new Page<>(page, pageSize), qw);

        // 汇总统计
        List<TzCardCouponExchangeOrder> all = orderMapper.selectList(qw);
        BigDecimal onlineToOfflineAmt = BigDecimal.ZERO;
        BigDecimal offlineToOnlineAmt = BigDecimal.ZERO;
        BigDecimal reversedAmt = BigDecimal.ZERO;
        int successCount = 0;
        int reversedCount = 0;
        for (TzCardCouponExchangeOrder o : all) {
            if ("SUCCESS".equals(o.getOrderStatus())) {
                successCount++;
                if (DIR_ONLINE_TO_OFFLINE.equals(o.getDirection())) {
                    onlineToOfflineAmt = onlineToOfflineAmt.add(safeAmt(o.getSourceTotalAmt()));
                } else {
                    offlineToOnlineAmt = offlineToOnlineAmt.add(safeAmt(o.getSourceTotalAmt()));
                }
            } else if ("REVERSED".equals(o.getOrderStatus())) {
                reversedCount++;
                reversedAmt = reversedAmt.add(safeAmt(o.getSourceTotalAmt()));
            }
        }

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("successCount", successCount);
        summary.put("reversedCount", reversedCount);
        summary.put("onlineToOfflineAmt", onlineToOfflineAmt);
        summary.put("offlineToOnlineAmt", offlineToOnlineAmt);
        summary.put("reversedAmt", reversedAmt);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("summary", summary);
        result.put("page", pageData);
        return result;
    }

    public byte[] exportBatchTemplateExcel() throws IOException {
        try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            Sheet sheet = wb.createSheet("批量兑换模板");
            Row header = sheet.createRow(0);
            String[] cols = {"线上券核销码(线上转线下必填)", "线下礼品卡号(必填)", "卡密(选填)", "目标会员手机号(线下转线上必填)", "备注"};
            for (int i = 0; i < cols.length; i++) {
                header.createCell(i).setCellValue(cols[i]);
                sheet.setColumnWidth(i, 26 * 256);
            }
            Row sample = sheet.createRow(1);
            sample.createCell(0).setCellValue("CPN202612150001");
            sample.createCell(1).setCellValue("8800001001");
            sample.createCell(2).setCellValue("");
            sample.createCell(3).setCellValue("13800138000");
            sample.createCell(4).setCellValue("示例数据（导入前请删除或替换）");
            wb.write(bos);
            return bos.toByteArray();
        }
    }

    public byte[] exportLedgerExcel(Integer merchantId, String direction, String orderStatus) throws IOException {
        LambdaQueryWrapper<TzCardCouponExchangeOrder> qw = new LambdaQueryWrapper<>();
        if (merchantId != null && merchantId > 0) qw.eq(TzCardCouponExchangeOrder::getMerchantId, merchantId);
        if (StrUtil.isNotBlank(direction)) qw.eq(TzCardCouponExchangeOrder::getDirection, direction);
        if (StrUtil.isNotBlank(orderStatus)) qw.eq(TzCardCouponExchangeOrder::getOrderStatus, orderStatus);
        qw.orderByDesc(TzCardCouponExchangeOrder::getId);
        List<TzCardCouponExchangeOrder> list = orderMapper.selectList(qw);

        try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            Sheet sheet = wb.createSheet("卡券与礼品卡兑换财务对账台账");
            String[] cols = {"兑换单号", "兑换方向", "模式", "会员手机号", "源张数", "源面额(元)", "目标张数", "目标面额(元)", "状态", "操作员", "创建时间", "冲正时间", "冲正原因"};
            Row hdr = sheet.createRow(0);
            for (int i = 0; i < cols.length; i++) {
                hdr.createCell(i).setCellValue(cols[i]);
                sheet.setColumnWidth(i, 18 * 256);
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for (int i = 0; i < list.size(); i++) {
                TzCardCouponExchangeOrder o = list.get(i);
                Row r = sheet.createRow(i + 1);
                r.createCell(0).setCellValue(o.getExchangeNo());
                r.createCell(1).setCellValue(DIR_ONLINE_TO_OFFLINE.equals(o.getDirection()) ? "线上卡券→线下礼品卡" : "线下礼品卡→线上卡券");
                r.createCell(2).setCellValue("BATCH".equals(o.getExecMode()) ? "批量" : "单笔");
                r.createCell(3).setCellValue(StrUtil.nullToEmpty(o.getMemberMobile()));
                r.createCell(4).setCellValue(o.getSourceCount() != null ? o.getSourceCount() : 0);
                r.createCell(5).setCellValue(safeAmt(o.getSourceTotalAmt()).doubleValue());
                r.createCell(6).setCellValue(o.getTargetCount() != null ? o.getTargetCount() : 0);
                r.createCell(7).setCellValue(safeAmt(o.getTargetTotalAmt()).doubleValue());
                r.createCell(8).setCellValue(o.getOrderStatus());
                r.createCell(9).setCellValue(StrUtil.nullToEmpty(o.getOperatorName()));
                r.createCell(10).setCellValue(o.getCreateTime() != null ? sdf.format(o.getCreateTime()) : "");
                r.createCell(11).setCellValue(o.getReversedTime() != null ? sdf.format(o.getReversedTime()) : "");
                r.createCell(12).setCellValue(StrUtil.nullToEmpty(o.getReverseReason()));
            }
            wb.write(bos);
            return bos.toByteArray();
        }
    }

    // ==================== Helpers ====================

    private List<Map<String, Object>> resolveBatchRows(Map<String, Object> req) {
        if (req.get("items") instanceof List<?> rawList && !rawList.isEmpty()) {
            List<Map<String, Object>> rows = new ArrayList<>();
            for (Object o : rawList) {
                if (o instanceof Map<?, ?> m) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    m.forEach((k, v) -> row.put(String.valueOf(k), v));
                    rows.add(row);
                }
            }
            return rows;
        }
        // 支持起止卡号段展开
        if (req.get("startCardNo") != null && req.get("endCardNo") != null) {
            long start = Long.parseLong(req.get("startCardNo").toString().trim());
            long end = Long.parseLong(req.get("endCardNo").toString().trim());
            if (end < start || (end - start) > 500) {
                throw new IllegalArgumentException("卡号段范围不合法（单批最多 500 张）");
            }
            List<Map<String, Object>> rows = new ArrayList<>();
            for (long c = start; c <= end; c++) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("giftCardNo", c);
                row.put("memberMobile", req.get("memberMobile"));
                row.put("memberUserId", req.get("memberUserId"));
                rows.add(row);
            }
            return rows;
        }
        return Collections.emptyList();
    }

    private TzCardCouponExchangeRule resolveMatchingRule(Long ruleId, String direction, Integer couponId,
                                                         Long giftCardGroupId, BigDecimal couponAmt, BigDecimal cardAmt) {
        if (ruleId != null) {
            TzCardCouponExchangeRule r = ruleMapper.selectById(ruleId);
            if (r != null && isRuleApplicable(r, direction, couponId, giftCardGroupId, couponAmt, cardAmt)) {
                return r;
            }
            return null;
        }
        List<TzCardCouponExchangeRule> list = ruleMapper.selectList(new LambdaQueryWrapper<TzCardCouponExchangeRule>()
            .eq(TzCardCouponExchangeRule::getStatus, 1)
            .in(TzCardCouponExchangeRule::getDirection, Arrays.asList(direction, DIR_BIDIRECTIONAL))
            .orderByDesc(TzCardCouponExchangeRule::getId));
        for (TzCardCouponExchangeRule r : list) {
            if (isRuleApplicable(r, direction, couponId, giftCardGroupId, couponAmt, cardAmt)) {
                return r;
            }
        }
        return null;
    }

    private boolean isRuleApplicable(TzCardCouponExchangeRule r, String direction, Integer couponId,
                                     Long giftCardGroupId, BigDecimal couponAmt, BigDecimal cardAmt) {
        if (!Integer.valueOf(1).equals(r.getStatus())) return false;
        if (!DIR_BIDIRECTIONAL.equals(r.getDirection()) && !direction.equals(r.getDirection())) return false;
        Date now = new Date();
        if (r.getValidStartTime() != null && now.before(r.getValidStartTime())) return false;
        if (r.getValidEndTime() != null && now.after(r.getValidEndTime())) return false;
        if (couponId != null && r.getCouponId() != null && !r.getCouponId().equals(couponId)) return false;
        if (giftCardGroupId != null && r.getGiftCardGroupId() != null && r.getGiftCardGroupId() > 0 && !r.getGiftCardGroupId().equals(giftCardGroupId)) {
            return false;
        }
        if (cardAmt != null && r.getGiftCardFaceAmt() != null && r.getGiftCardFaceAmt().compareTo(BigDecimal.ZERO) > 0) {
            if ("STRICT_EQUAL".equals(r.getAmountCheckMode()) && cardAmt.compareTo(r.getGiftCardFaceAmt()) != 0) {
                return false;
            }
            if ("MIN_THRESHOLD".equals(r.getAmountCheckMode()) && cardAmt.compareTo(r.getGiftCardFaceAmt()) < 0) {
                return false;
            }
        }
        if (couponAmt != null && cardAmt != null && "STRICT_EQUAL".equals(r.getAmountCheckMode())) {
            BigDecimal expectedCouponTotal = couponAmt.multiply(BigDecimal.valueOf(r.getCouponQty() != null ? r.getCouponQty() : 1));
            BigDecimal expectedCardTotal = cardAmt.multiply(BigDecimal.valueOf(r.getGiftCardQty() != null ? r.getGiftCardQty() : 1));
            return expectedCouponTotal.compareTo(expectedCardTotal) == 0;
        }
        return true;
    }

    private boolean isCardAssignable(TzGiftCardDO card) {
        return card != null
            && (Integer.valueOf(PUTON_IN_STOCK).equals(card.getPutonStatus()) || Integer.valueOf(PUTON_OUT_STOCK).equals(card.getPutonStatus()))
            && Integer.valueOf(0).equals(card.getUseStatus())
            && !Integer.valueOf(0).equals(card.getOverdueStatus());
    }

    private boolean isCardRedeemableToOnline(TzGiftCardDO card) {
        return card != null
            && Integer.valueOf(PUTON_ACTIVE).equals(card.getPutonStatus())
            && Integer.valueOf(0).equals(card.getUseStatus())
            && !Integer.valueOf(0).equals(card.getOverdueStatus())
            && (card.getUseAmount() == null || card.getUseAmount().compareTo(BigDecimal.ZERO) == 0);
    }

    private boolean isNeedAudit(TzCardCouponExchangeRule rule, BigDecimal amt, int count) {
        if (rule == null) return false;
        boolean overAmt = rule.getAuditAmountLimit() != null && amt != null && amt.compareTo(rule.getAuditAmountLimit()) >= 0;
        boolean overCnt = rule.getAuditCountLimit() != null && count >= rule.getAuditCountLimit();
        return overAmt || overCnt;
    }

    private boolean verifyCardPass(TzGiftCardDO card, String inputPass) {
        if (StrUtil.isBlank(inputPass)) return false;
        if (inputPass.equals(card.getCardPass())) return true;
        String salted = DigestUtil.md5Hex(inputPass + StrUtil.nullToEmpty(card.getSalt()));
        return salted.equalsIgnoreCase(card.getCardPass());
    }

    private MtUserCoupon findUserCouponByCode(String code) {
        if (StrUtil.isBlank(code)) return null;
        return userCouponMapper.selectOne(new LambdaQueryWrapper<MtUserCoupon>()
            .eq(MtUserCoupon::getCode, code).last("LIMIT 1"));
    }

    private TzGiftCardDO findGiftCardByNo(Long cardNo) {
        if (cardNo == null) return null;
        return giftCardMapper.selectOne(new LambdaQueryWrapper<TzGiftCardDO>()
            .eq(TzGiftCardDO::getCardNo, cardNo).last("LIMIT 1"));
    }

    private MtUser findMemberByMobileOrId(String mobile, Object userIdObj) {
        if (userIdObj != null && StrUtil.isNotBlank(userIdObj.toString())) {
            MtUser u = userMapper.selectById(Integer.valueOf(userIdObj.toString()));
            if (u != null) return u;
        }
        if (StrUtil.isNotBlank(mobile)) {
            return userMapper.selectOne(new LambdaQueryWrapper<MtUser>()
                .eq(MtUser::getMobile, mobile).last("LIMIT 1"));
        }
        return null;
    }

    private TzCardCouponExchangeOrder findOrderByNo(String exchangeNo) {
        return orderMapper.selectOne(new LambdaQueryWrapper<TzCardCouponExchangeOrder>()
            .eq(TzCardCouponExchangeOrder::getExchangeNo, exchangeNo).last("LIMIT 1"));
    }

    private void recordAudit(TzCardCouponExchangeOrder order, String action, AccountInfo actor, String comment, String clientIp) {
        TzCardCouponExchangeAudit audit = new TzCardCouponExchangeAudit();
        audit.setOrderId(order.getId());
        audit.setExchangeNo(order.getExchangeNo());
        audit.setActionType(action);
        audit.setActorId(actor != null && actor.getId() != null ? actor.getId().longValue() : 0L);
        audit.setActorName(actor != null ? actor.getAccountName() : "system");
        audit.setComment(comment);
        audit.setClientIp(clientIp);
        audit.setCreateTime(new Date());
        auditMapper.insert(audit);
    }

    private Map<String, Object> snapshotPair(MtUserCoupon uc, TzGiftCardDO card) {
        Map<String, Object> snap = new LinkedHashMap<>();
        if (uc != null) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", uc.getId());
            m.put("code", uc.getCode());
            m.put("status", uc.getStatus());
            m.put("amount", uc.getAmount());
            m.put("balance", uc.getBalance());
            snap.put("userCoupon", m);
        }
        if (card != null) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("giftCardId", card.getGiftCardId());
            m.put("cardNo", card.getCardNo());
            m.put("putonStatus", card.getPutonStatus());
            m.put("useStatus", card.getUseStatus());
            m.put("useAmount", card.getUseAmount());
            m.put("version", card.getVersion());
            snap.put("giftCard", m);
        }
        return snap;
    }

    private int extractOrigPutonStatus(String beforeJson, int defaultVal) {
        try {
            Map<?, ?> root = objectMapper.readValue(beforeJson, Map.class);
            Object gc = root.get("giftCard");
            if (gc instanceof Map<?, ?> m && m.get("putonStatus") != null) {
                return Integer.parseInt(m.get("putonStatus").toString());
            }
        } catch (Exception ignore) {
        }
        return defaultVal;
    }

    private <T> T withLocks(List<String> keys, java.util.function.Supplier<T> action) {
        List<String> acquiredRedis = new ArrayList<>();
        List<ReentrantLock> acquiredLocal = new ArrayList<>();
        String lockToken = IdUtil.fastSimpleUUID();
        try {
            for (String k : keys) {
                ReentrantLock l = localLocks.computeIfAbsent(k, x -> new ReentrantLock());
                l.lock();
                acquiredLocal.add(l);
                try {
                    Boolean ok = stringRedisTemplate.opsForValue().setIfAbsent(k, lockToken, Duration.ofSeconds(15));
                    if (Boolean.FALSE.equals(ok)) {
                        throw new IllegalStateException("该卡券/礼品卡正在处理中，请勿重复提交");
                    }
                    acquiredRedis.add(k);
                } catch (IllegalStateException e) {
                    throw e;
                } catch (Exception e) {
                    log.debug("Redis distributed lock skipped (fallback to local lock): {}", e.getMessage());
                }
            }
            return action.get();
        } finally {
            for (String k : acquiredRedis) {
                try {
                    String cur = stringRedisTemplate.opsForValue().get(k);
                    if (lockToken.equals(cur)) {
                        stringRedisTemplate.delete(k);
                    }
                } catch (Exception ignore) {
                }
            }
            for (int i = acquiredLocal.size() - 1; i >= 0; i--) {
                acquiredLocal.get(i).unlock();
            }
        }
    }

    private String generateExchangeNo() {
        return "EX" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + (new Random().nextInt(9000) + 1000);
    }

    private Date addHours(Date base, Integer hours) {
        int h = (hours == null || hours <= 0) ? 24 : hours;
        return new Date(base.getTime() + h * 3600_000L);
    }

    private BigDecimal safeAmt(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private String toJson(Object o) {
        try {
            return objectMapper.writeValueAsString(o);
        } catch (Exception e) {
            return "{}";
        }
    }
}
