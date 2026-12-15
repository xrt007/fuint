package com.fuint.module.tz.controller.app;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import com.alibaba.fastjson.JSON;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.service.*;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardPageReqVO;
import com.fuint.module.tz.controller.app.vo.*;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtStaff;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.fuint.repository.tz.vo.GiftCardVo;
import com.fuint.utils.StringUtil;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.tangzc.mpe.bind.Binder;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/merchantApi/tz/giftCard")
@Api(tags = "礼品卡接口")
@AllArgsConstructor
@Slf4j
public class GiftCardShopController {

    private PasswordEncoder passwordEncoder;

    @Resource
    private SettingService settingService;

    @Resource
    private MtStoreMapper mtStoreMapper;

    @Resource
    private StoreService storeService;

    @Resource
    private TzGiftCardService tzGiftCardService;

    @Resource
    private TzGiftCardMapper tzGiftCardMapper;

    @Resource
    private AccountService accountService;

    @Resource
    private StaffService staffService;

    @Resource
    private MemberService memberService;

    @Resource
    private TzGiftCardCacheService tzGiftCardCacheService;

    @GetMapping("/info")
    @ApiOperation(value = "查看一礼品卡信息", notes = "查看一礼品卡信息")
    public CommonResult<GiftCardVo> info(TzGiftCardPageReqVO giftCard) throws BusinessCheckException {
        Long userId = TokenUtil.getClientUserId();
        if (null == userId || null == giftCard || StringUtils.isBlank(giftCard.getCardSn())) {
            return CommonResult.error("用户登录失效或参数错误");
        }

        TzGiftCardDO giftCardRes = tzGiftCardMapper.selectByCardSn(giftCard.getCardSn());

        if (null != giftCardRes) {
            Binder.bindOn(giftCardRes, TzGiftCardDO::getGroup);

            MtUser mtUser = memberService.queryMemberById(userId.intValue());
            if (mtUser == null) {
                return CommonResult.error("用户状态异常");
            }

            MtStaff staffInfo = null;
            boolean isMerchant = false;
            if (mtUser != null) {
                if (mtUser.getMobile() != null && StringUtil.isNotEmpty(mtUser.getMobile())) {
                    staffInfo = staffService.queryStaffByMobile(mtUser.getMobile());
                    if (staffInfo != null && staffInfo.getAuditedStatus().equals(StatusEnum.ENABLED.getKey())) {
                        isMerchant = true;
                    }
                }
            }

            if (!isMerchant) {
                return CommonResult.error("用户没有权限查看");
            }
            if (giftCardRes.getPutonStatus() == 2) {
                return CommonResult.error("当前礼品卡已经禁用，请联络万悦客服");
            }
            MtStore shopDetail = storeService.queryStoreById(staffInfo.getStoreId());
            if (shopDetail == null || !shopDetail.getStatus().equals(StatusEnum.ENABLED.getKey())) {
                return CommonResult.error("店铺已下架或者店铺不存在");
            }
            if (shopDetail.getGiftCardOpenFlag() != 1) {
                return CommonResult.error("店铺礼品卡未启用");
            }
            if (giftCardRes.getPutonStatus() != 1) {
                tzGiftCardService.sendAlertSmsToAdminUnputon(staffInfo.getId() + "",
                    shopDetail.getName(),
                    giftCardRes,
                    shopDetail,
                    staffInfo,
                    staffInfo.getMobile());
                return CommonResult.error("非法卡，请联络万悦客服");
            }
            boolean flag = tzGiftCardService.checkUseFlag(shopDetail.getId(), "2");
            if (!flag) {
                return CommonResult.error("店铺不支持或者临时禁止使用");
            }
            if (giftCardRes.getOverdueStatus() == 0 || giftCardRes.getEndTime().before(new Date())) {
                return CommonResult.error("礼品卡已过期");
            }
            if (giftCardRes != null && giftCardRes.getZhuanyongFlag() != null && giftCardRes.getZhuanyongFlag() == 1) {
                TzGiftCardGroupDO groupIdObj = giftCardRes.getGroup();
                String groupName = "未知";
                if (null != groupIdObj) {
                    groupName = groupIdObj.getName().trim();
                }
                log.info("zhuanyong card {} {} {} {} {}", groupName, shopDetail.getName(), giftCardRes.getCardNo(), giftCardRes.getGroupId(), shopDetail.getGiftCardGroupId());
                // 查询店铺
                if (!(null != giftCardRes.getGroupId()
                    && shopDetail.getGiftCardGroupId() != null && shopDetail.getGiftCardGroupId().equals(giftCardRes.getGroupId())
                )) {
                    log.warn("zhuanyong card shop name {} {}", groupName, shopDetail.getName());
                    return CommonResult.error("【" + groupName + "】专用卡");
                }
            }

            // 单笔限制
            Double oneLimit = null;
            Double totalUsedShop = null;
            Double oneDayLimit = null;
            boolean limitFlag = false;
            ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting((long) shopDetail.getMerchantId(), (long) shopDetail.getId());
            if (null != configCardSetting) {
                oneLimit = configCardSetting.getOneLimit();
                totalUsedShop = configCardSetting.getTotalUsedShop();
                oneDayLimit = configCardSetting.getOneDayLimit();
                limitFlag = configCardSetting.isLimitFlag();
            }

            if (limitFlag) {
                return CommonResult.error("当日礼品卡使用超限，请明天在来使用吧");
            }
            if (null == oneLimit || oneLimit <= 0.0) {
                return CommonResult.error("商家未配置礼品卡限制，暂无法使用礼品卡");
            }
            BigDecimal leftAmount = NumberUtil.sub(giftCardRes.getTotalAmount(), giftCardRes.getUseAmount());

            if (oneLimit < leftAmount.doubleValue()) {
                leftAmount = BigDecimal.valueOf(oneLimit < 0.0 ? 0.0 : oneLimit);
            }
            if (giftCardRes.getGiftCardType() == 1) {
                giftCardRes.setLeftAmount("(" + giftCardRes.getCardNo() + ")" + leftAmount.setScale(2).toString());
            } else {
                giftCardRes.setLeftAmount(leftAmount.setScale(2).toString());
            }
            giftCardRes.setLimit(leftAmount);

        }
        GiftCardVo giftCardResVo = BeanUtil.toBean(giftCardRes, GiftCardVo.class);

        return CommonResult.success(giftCardResVo);
    }


    @GetMapping("/simpleCenterInfo")
    @ApiOperation(value = "简单个人中心信息", notes = "获取简单用户个人中心信息")
    public CommonResult<UserCenterInfoDto> simpleCenterInfo(@RequestParam("cardSn") String cardSn) throws BusinessCheckException {
        Long userId = TokenUtil.getClientUserId();
        if (null == userId || StringUtils.isBlank(cardSn)) {
            return CommonResult.error("用户登录失效或参数错误");
        }

        MtUser mtUser = memberService.queryMemberById(userId.intValue());
        if (mtUser == null) {
            return CommonResult.error("用户状态异常");
        }

        UserCenterInfoDto userCenterInfoDto = new UserCenterInfoDto();
        MtStaff staffInfo = null;
        boolean isMerchant = false;
        if (mtUser != null) {
            if (mtUser.getMobile() != null && StringUtil.isNotEmpty(mtUser.getMobile())) {
                staffInfo = staffService.queryStaffByMobile(mtUser.getMobile());
                if (staffInfo != null && staffInfo.getAuditedStatus().equals(StatusEnum.ENABLED.getKey())) {
                    isMerchant = true;
                }
            }
        }

        if (!isMerchant) {
            return CommonResult.error("用户没有权限查看");
        }
        userCenterInfoDto.setCashierId(null == staffInfo ? null : staffInfo.getId() + "");

        MtStore shopDetail = storeService.queryStoreById(staffInfo.getStoreId());
        if (shopDetail == null || !shopDetail.getStatus().equals(StatusEnum.ENABLED.getKey())) {
            return CommonResult.error("店铺已下架或者店铺不存在");
        }
        if (shopDetail.getGiftCardOpenFlag() != 1) {
            return CommonResult.error("店铺礼品卡未启用["+shopDetail.getName()+"]");
        }
        // 扫码预警
        if (StringUtil.isNotBlank(cardSn)) {
            TzGiftCardDO giftCardRes = tzGiftCardMapper.selectByCardSn(cardSn);
            if (null != giftCardRes && giftCardRes.getPutonStatus() != 1 && giftCardRes.getPutonStatus() != 2) {
                log.error("非法卡，请联络万悦客服: {} = {}", userId, giftCardRes);
                tzGiftCardService.sendAlertSmsToAdminUnputon(userId + "", "", giftCardRes, shopDetail, staffInfo, staffInfo.getMobile());
            }
            // 查看是否是专用卡
            /*if (giftCardRes != null && giftCardRes.getZhuanyongFlag() != null && giftCardRes.getZhuanyongFlag() == 1) {
                log.info("zhuanyong card {}", giftCardRes.getCardNo());
                GiftCardGroup groupIdObj = giftCardRes.getGroupIdObj();
                String groupName = "未知";
                if (null == groupIdObj) {
                    groupName = groupIdObj.getName().trim();
                }
                // 查询店铺
                ShopDetail shopDetail = shopDetailService.getShopDetailByShopId(shopUserBind.getStoreId());
                if (null == shopDetail) {
                    log.info("zhuanyong card shop not exists {}", shopUserBind.getStoreId());
                    return ResponseEntity.badRequest().body("【" + groupName + "】专用卡");
                }
                if (!shopDetail.getShopName().equals(groupName)) {
                    log.info("zhuanyong card shop name {} {}", groupName, shopDetail.getShopName());
                    return ResponseEntity.badRequest().body("【" + groupName + "】专用卡");
                }
            }*/
        }
        return CommonResult.success(userCenterInfoDto);
    }

    private static Cache<String, Integer> checkCache = CacheBuilder.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
    private static final Logger giftLog = LoggerFactory.getLogger("giftLog");

    /**
     * 到店付提交订单
     */
    @PostMapping("/offline/submitOrder")
    @ApiOperation(value = "到店付生成提交订单", notes = "到店付生成提交订单")
    public CommonResult<String> offlineSubmitOrder(@Valid @RequestBody OfflineOrderParam orderParam) {
        Long userId = TokenUtil.getClientUserId();
        if (null == userId || null == orderParam.getGiftCardId()) {
            return CommonResult.error("用户登录失效或参数错误");
        }
        giftLog.info("submitOrder userId={} params={}", userId, JSON.toJSONString(orderParam));
        String key = "offline" + orderParam.getGiftCardId() + orderParam.getTotalMoney().setScale(2).toString();
        if (checkCache.getIfPresent(key) != null) {
            return CommonResult.error("提交太快了，请稍后再试");
        } else {
            checkCache.put(key, 1);
        }

        MtUser mtUser = memberService.queryMemberById(userId.intValue());
        if (mtUser == null) {
            return CommonResult.error("用户状态异常");
        }

        boolean flag = tzGiftCardService.checkUseFlag(mtUser.getStoreId(), "2");
        if (!flag) {
            return CommonResult.error("店铺不支持或者临时禁止使用");
        }
        List<MtStaff> staffInfoList = null;
        if (mtUser.getMobile() != null && StringUtil.isNotEmpty(mtUser.getMobile())) {
            staffInfoList = staffService.queryStaffListByMobile(mtUser.getMobile());
        }
        if (null == staffInfoList) {
            return CommonResult.error("当前用户没有权限操作");
        }
        if (staffInfoList.size() > 1) {
            return CommonResult.error("当前用户状态错，绑定了两个商铺");
        }

        MtStaff staff = staffInfoList.get(0);

        MtStore shopDetail = storeService.queryStoreById(staff.getStoreId());
        if (shopDetail == null || !shopDetail.getStatus().equals(StatusEnum.ENABLED.getKey())) {
            return CommonResult.error("店铺已下架或者店铺不存在");
        }
        if (shopDetail.getGiftCardOpenFlag() != 1) {
            return CommonResult.error("店铺礼品卡未启用");
        }
        String res = tzGiftCardService.submitOrder(orderParam, staff, mtUser, shopDetail);
        return CommonResult.success(res);
    }

    @GetMapping("/shop/centerInfo")
    @ApiOperation(value = "获取店铺的审核信息")
    public CommonResult<ShopDetailCenterInfo> centerInfo(Integer allTimeFlag) {
        Long userId = TokenUtil.getClientUserId();

        MtUser mtUser = memberService.queryMemberById(userId.intValue());
        if (mtUser == null) {
            return CommonResult.error("用户状态异常");
        }

        boolean flag = tzGiftCardService.checkUseFlag(mtUser.getStoreId(), "2");
        if (!flag) {
            return CommonResult.error("店铺不支持或者临时禁止使用");
        }
        List<MtStaff> staffInfoList = null;
        if (mtUser.getMobile() != null && StringUtil.isNotEmpty(mtUser.getMobile())) {
            staffInfoList = staffService.queryStaffListByMobile(mtUser.getMobile());
        }
        if (null == staffInfoList) {
            return CommonResult.error("当前用户没有权限操作");
        }
        if (staffInfoList.size() > 1) {
            return CommonResult.error("当前用户状态错，绑定了两个商铺");
        }

        MtStaff staff = staffInfoList.get(0);

        MtStore shopDetail = storeService.queryStoreById(staff.getStoreId());
        if (shopDetail == null || !shopDetail.getStatus().equals(StatusEnum.ENABLED.getKey())) {
            return CommonResult.error("店铺已下架或者店铺不存在");
        }
        if (shopDetail.getGiftCardOpenFlag() != 1) {
            return CommonResult.error("店铺礼品卡未启用");
        }
        ShopDetailCenterInfo res = new ShopDetailCenterInfo();

        DateTime now = DateTime.now();
        Long cashierId = null;
        if (staff.getCategory() != 1) {
            cashierId = userId;
        }
        Integer storeId = shopDetail.getId();
        String dateStartToday = DateUtil.parseDate(now.toDateStr()).toString("yyyy-MM-dd HH:mm:ss");
        ShopDataVo shopDataVo = storeService.staticDataShop(cashierId, storeId, allTimeFlag, dateStartToday);
        res.setShopData(shopDataVo);
        dateStartToday = null;
        ShopGiftCardDataVo shopGiftCardDataVo = tzGiftCardService.staticDataShop(cashierId, storeId, allTimeFlag, dateStartToday);
        res.setGiftCardData(shopGiftCardDataVo);
        res.setShopName(shopDetail.getName());
        res.setShopLogoUrl(shopDetail.getLogo());

        return CommonResult.success(res);
    }

}
