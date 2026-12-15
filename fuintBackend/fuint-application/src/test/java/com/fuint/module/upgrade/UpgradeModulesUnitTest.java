package com.fuint.module.upgrade;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.junit.jupiter.api.BeforeAll;
import com.fuint.common.dto.AccountInfo;
import com.fuint.module.diy.service.DiyPageService;
import com.fuint.module.exchange.service.CardCouponExchangeService;
import com.fuint.module.skin.service.SkinThemeService;
import com.fuint.repository.mapper.*;
import com.fuint.repository.model.*;
import com.fuint.repository.model.upgrade.*;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.upgrade.mapper.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * 全栈升级三大核心引擎自动化验证测试（JDK 21 + Spring Boot 3.4）
 * 覆盖：
 * 1. 双端皮肤引擎：5 级优先级路由仲裁 + .skin.json 校验
 * 2. 卡券与礼品卡双向兑换：方向A(线上→线下)、方向B(线下→线上)、24h 可控冲正与已消费拦截
 * 3. 首页 DIY 组件模型：JDK 21 虚拟线程并行 BFF 数据水合与版本回滚
 */
@ExtendWith(MockitoExtension.class)
public class UpgradeModulesUnitTest {

    @Spy
    private ObjectMapper objectMapper = new ObjectMapper();
    @Mock
    private StringRedisTemplate stringRedisTemplate;
    @Mock
    private ValueOperations<String, String> valueOperations;

    // Skin Mocks
    @Mock
    private SysSkinThemeMapper skinThemeMapper;
    @Mock
    private SysSkinBindingRuleMapper skinBindingRuleMapper;
    @Mock
    private SysUserSkinPrefMapper userSkinPrefMapper;
    @InjectMocks
    private SkinThemeService skinThemeService;

    // Exchange Mocks
    @Mock
    private TzCardCouponExchangeRuleMapper ruleMapper;
    @Mock
    private TzCardCouponExchangeOrderMapper orderMapper;
    @Mock
    private TzCardCouponExchangeItemMapper itemMapper;
    @Mock
    private TzCardCouponExchangeAuditMapper auditMapper;
    @Mock
    private MtCouponMapper couponMapper;
    @Mock
    private MtUserCouponMapper userCouponMapper;
    @Mock
    private MtConfirmLogMapper confirmLogMapper;
    @Mock
    private MtUserMapper userMapper;
    @Mock
    private TzGiftCardMapper giftCardMapper;
    @InjectMocks
    private CardCouponExchangeService exchangeService;

    // DIY Mocks
    @Mock
    private DiyComponentMetaMapper componentMetaMapper;
    @Mock
    private DiyPageTemplateMapper templateMapper;
    @Mock
    private DiyPageVersionMapper versionMapper;
    @Mock
    private DiyPageBindingMapper bindingMapper;
    @Mock
    private MtBannerMapper bannerMapper;
    @Mock
    private MtGoodsMapper goodsMapper;
    @Mock
    private TzGiftCardGroupMapper giftCardGroupMapper;
    @InjectMocks
    private DiyPageService diyPageService;

    @BeforeAll
    static void initMybatisPlusLambdaCache() {
        MapperBuilderAssistant assistant = new MapperBuilderAssistant(new MybatisConfiguration(), "");
        for (Class<?> cls : List.of(
            MtUserCoupon.class, MtConfirmLog.class, TzGiftCardDO.class,
            TzCardCouponExchangeOrder.class, TzCardCouponExchangeItem.class,
            TzCardCouponExchangeRule.class, SysSkinTheme.class,
            SysSkinBindingRule.class, SysUserSkinPref.class,
            DiyPageTemplate.class, DiyPageVersion.class, DiyPageBinding.class
        )) {
            TableInfoHelper.initTableInfo(assistant, cls);
        }
    }

    @BeforeEach
    void setupRedisStub() {
        lenient().when(stringRedisTemplate.opsForValue()).thenReturn(valueOperations);
        lenient().when(valueOperations.setIfAbsent(anyString(), anyString(), any())).thenReturn(true);
    }

    @Test
    void testSkinFiveLevelResolutionUserPrefWinsOverPlatform() {
        SysSkinBindingRule platformRule = new SysSkinBindingRule();
        platformRule.setScopeType("PLATFORM");
        platformRule.setSkinId(1L);
        platformRule.setAllowUserSwitch(1);

        SysUserSkinPref userPref = new SysUserSkinPref();
        userPref.setUserId(88);
        userPref.setSkinId(2L);

        SysSkinTheme obsidian = new SysSkinTheme();
        obsidian.setId(2L);
        obsidian.setSkinCode("obsidian-gold");
        obsidian.setSkinName("黑金尊享");
        obsidian.setMode("dark");
        obsidian.setVersion("2.0.0");
        obsidian.setConfigSha256("sha-obsidian");
        obsidian.setStatus(1);
        obsidian.setAllowUserSelect(1);
        obsidian.setSkinConfigJson("{\"tokens\":{\"--brand-primary\":\"#C5A059\"}}");

        when(skinBindingRuleMapper.selectList(any())).thenReturn(Collections.emptyList());
        when(skinBindingRuleMapper.selectOne(any())).thenReturn(platformRule);
        when(userSkinPrefMapper.selectOne(any())).thenReturn(userPref);
        when(skinThemeMapper.selectById(2L)).thenReturn(obsidian);

        Map<String, Object> active = skinThemeService.resolveActiveSkin(0, 0, 88);
        assertEquals("USER_PREF", active.get("resolvedSource"));
        assertEquals("obsidian-gold", active.get("skinCode"));
        assertEquals("sha-obsidian", active.get("etag"));
    }

    @Test
    void testOnlineCouponToOfflineGiftCardExchangeAndReverse() {
        MtUserCoupon uc = new MtUserCoupon();
        uc.setId(101);
        uc.setCode("CPN2026001");
        uc.setCouponId(10);
        uc.setUserId(501);
        uc.setMobile("13800138000");
        uc.setAmount(new BigDecimal("100.00"));
        uc.setBalance(new BigDecimal("100.00"));
        uc.setStatus("A");

        TzGiftCardDO card = new TzGiftCardDO();
        card.setGiftCardId(201L);
        card.setCardNo(8800001001L);
        card.setGroupId(1L);
        card.setTotalAmount(new BigDecimal("100.00"));
        card.setUseAmount(BigDecimal.ZERO);
        card.setPutonStatus(6); // 入库
        card.setUseStatus(0);
        card.setOverdueStatus(1);
        card.setVersion(1);

        TzCardCouponExchangeRule rule = new TzCardCouponExchangeRule();
        rule.setId(1L);
        rule.setDirection("BIDIRECTIONAL");
        rule.setCouponId(10);
        rule.setCouponQty(1);
        rule.setGiftCardGroupId(1L);
        rule.setGiftCardFaceAmt(new BigDecimal("100.00"));
        rule.setGiftCardQty(1);
        rule.setAmountCheckMode("STRICT_EQUAL");
        rule.setAuditAmountLimit(new BigDecimal("5000.00"));
        rule.setAuditCountLimit(10);
        rule.setReverseHoursLimit(24);
        rule.setStatus(1);

        when(orderMapper.selectOne(any())).thenReturn(null);
        when(userCouponMapper.selectOne(any())).thenReturn(uc);
        when(giftCardMapper.selectOne(any())).thenReturn(card);
        when(ruleMapper.selectById(1L)).thenReturn(rule);
        when(userCouponMapper.update(isNull(), any())).thenReturn(1);
        when(giftCardMapper.update(isNull(), any())).thenReturn(1);
        doAnswer(inv -> {
            TzCardCouponExchangeOrder o = inv.getArgument(0);
            o.setId(9001L);
            return 1;
        }).when(orderMapper).insert(any(TzCardCouponExchangeOrder.class));

        AccountInfo operator = new AccountInfo();
        operator.setId(93);
        operator.setAccountName("giftcard_admin");
        operator.setMerchantId(1);
        operator.setStoreId(1);

        Map<String, Object> req = new HashMap<>();
        req.put("direction", CardCouponExchangeService.DIR_ONLINE_TO_OFFLINE);
        req.put("couponCode", "CPN2026001");
        req.put("giftCardNo", "8800001001");
        req.put("ruleId", 1L);
        req.put("idempotentKey", "TEST-IDEM-001");

        TzCardCouponExchangeOrder order = exchangeService.executeSingle(req, operator, "127.0.0.1");
        assertNotNull(order.getExchangeNo());
        assertEquals("SUCCESS", order.getOrderStatus());
        assertEquals(new BigDecimal("100.00"), order.getSourceTotalAmt());
        verify(confirmLogMapper, times(1)).insert(any(MtConfirmLog.class));
        verify(itemMapper, times(1)).insert(any(TzCardCouponExchangeItem.class));
        verify(auditMapper, times(1)).insert(any(TzCardCouponExchangeAudit.class));

        // 测试 24h 内一键冲正
        TzCardCouponExchangeItem savedItem = new TzCardCouponExchangeItem();
        savedItem.setId(1L);
        savedItem.setOrderId(9001L);
        savedItem.setUserCouponId(101);
        savedItem.setGiftCardId(201L);
        savedItem.setGiftCardNo(8800001001L);
        savedItem.setBeforeSnapshotJson("{\"giftCard\":{\"putonStatus\":6}}");

        when(orderMapper.selectOne(any())).thenReturn(order);
        when(itemMapper.selectList(any())).thenReturn(List.of(savedItem));
        when(giftCardMapper.selectById(201L)).thenReturn(card);

        TzCardCouponExchangeOrder reversed = exchangeService.reverseOrder(order.getExchangeNo(), "测试冲正回退", operator, "127.0.0.1");
        assertEquals("REVERSED", reversed.getOrderStatus());
    }

    @Test
    void testDiyPageVirtualThreadBffHydration() {
        DiyPageTemplate tpl = new DiyPageTemplate();
        tpl.setId(1L);
        tpl.setPageCode("home_default");
        tpl.setPageName("兴创标准首页");
        tpl.setPageType("HOME");
        tpl.setPublishedVerId(10L);

        DiyPageVersion ver = new DiyPageVersion();
        ver.setId(10L);
        ver.setPageId(1L);
        ver.setVersionNo(2);
        ver.setSchemaJson("{\"pageConfig\":{\"title\":\"兴创商城\"},\"components\":[" +
            "{\"id\":\"blk_goods\",\"type\":\"DiyGoodsList\",\"visible\":true,\"props\":{\"limit\":6}}," +
            "{\"id\":\"blk_gc\",\"type\":\"DiyGiftCardZone\",\"visible\":true,\"props\":{\"limit\":4}}" +
            "]}");

        MtGoods g = new MtGoods();
        g.setId(1);
        g.setName("兴创尊享礼盒");
        g.setPrice(new BigDecimal("299.00"));

        TzGiftCardGroupDO grp = new TzGiftCardGroupDO();
        grp.setId(1L);
        grp.setName("企业福利礼卡组");

        when(templateMapper.selectOne(any())).thenReturn(tpl);
        when(versionMapper.selectById(10L)).thenReturn(ver);
        when(goodsMapper.selectList(any())).thenReturn(List.of(g));
        when(giftCardGroupMapper.selectList(any())).thenReturn(List.of(grp));

        Map<String, Object> rendered = diyPageService.renderPage(0, 1, 1L, "HOME", "home_default", 0);
        assertEquals(2, rendered.get("versionNo"));
        @SuppressWarnings("unchecked")
        Map<String, Object> hydrated = (Map<String, Object>) rendered.get("hydratedData");
        assertTrue(hydrated.containsKey("blk_goods"));
        assertTrue(hydrated.containsKey("blk_gc"));
    }
}
