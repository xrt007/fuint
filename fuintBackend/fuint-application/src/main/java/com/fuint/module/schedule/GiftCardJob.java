package com.fuint.module.schedule;


import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.service.SettingService;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component("giftCardTask")
public class GiftCardJob {

    @Autowired
    private TzGiftCardService giftCardService;
    @Autowired
    private SettingService settingService;
    @Autowired
    private TzGiftCardCacheService tzGiftCardCacheService;

    /**
     * 设置礼品卡入账
     */
    public void commissionSettlementHandle() {
        log.info("开始执行礼品卡入账任务》》》》》》》》》》》》》》》》》》》》》");
        ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting(0L, 0L);
        int dayDelay = 0;
        int settlementForce = 0;
        if (null != configCardSetting) {
            log.info("sysConf GIFG_CARD_SETTING={}", configCardSetting);
            if (StringUtils.isNotBlank(configCardSetting.getSettlementPeriod())) {
                dayDelay = NumberUtils.toInt(configCardSetting.getSettlementPeriod(), dayDelay);
            }
            if (null != configCardSetting.getSettlementForce() && 1 == configCardSetting.getSettlementForce()) {
                settlementForce = 1;
            }
        }
        DateTime start = DateUtil.parseDate(DateTime.now().toDateStr());
        if (dayDelay > 0) {
            start = start.offset(DateField.DAY_OF_MONTH,-dayDelay + 1);
        }

        if (settlementForce == 1) {
            giftCardService.commissionSettlementHandle(start, 1);
        } else {
            giftCardService.commissionSettlementHandle(start, 0);
        }

        log.info("结束执行礼品卡入账任务》》》》》》》》》》》》》》》》》》》》》");

    }

    /**
     * 设置礼品卡失效
     */
    public void changeCouponStatus() {
        log.info("开始执行礼品卡失效任务》》》》》》》》》》》》》》》》》》》》》");

        MerchantContextHolder.setIgnore(true);
        StoreContextHolder.setIgnore(true);
        giftCardService.changeCouponStatus();

        log.info("结束执行礼品卡失效任务》》》》》》》》》》》》》》》》》》》》》");

    }

    /**
     * 定时统计礼品卡数据
     */
//    public void staticGiftCardDays() {
//        log.info("开始执行礼品卡统计任务》》》》》》》》》》》》》》》》》》》》》");
//        DateTime now1 = DateTime.now();
//        DateTime now = DateUtil.parseDate(now1.toDateStr()).setField(DateField.HOUR_OF_DAY, now1.getField(DateField.HOUR_OF_DAY));
//        DateTime start = now.offsetNew(DateField.HOUR_OF_DAY, -1);
//        DateTime end = now;
//
//        TenantContextHolder.setIgnore(true);
//        giftCardService.staticGiftCardDays(start, end);
//
//        log.info("结束执行礼品卡统计任务》》》》》》》》》》》》》》》》》》》》》");
//
//    }

}
