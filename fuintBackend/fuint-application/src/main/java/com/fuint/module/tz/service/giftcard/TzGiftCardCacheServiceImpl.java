package com.fuint.module.tz.service.giftcard;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.lock.annotation.Lock4j;
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.service.SettingService;
import com.fuint.common.util.RedisUtil;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;


@Service
@Slf4j
public class TzGiftCardCacheServiceImpl implements TzGiftCardCacheService {
    private static final Logger giftLog = LoggerFactory.getLogger("giftLog");

    private static final String CACHE_GIFT_CARD_USE_RECORD_PRE = "cache_gift_card_use_record_pre";
    private static final String CACHE_GIFT_CARD_USE_RECORD_PRE_CACHIER = "cache_gift_card_use_record_pre_cachier";

    @Resource
    private SettingService settingService;

    @Override
    public ConfigCardSetting getGiftCardSetting(Long merchantId, Long storeId) {
        ConfigCardSetting configCardSetting = null;
        try {
            configCardSetting = settingService.getConfigJsonObj(storeId, SettingTypeEnum.GIFT_CARD.getKey(), SettingTypeEnum.GIFT_CARD.getKey(), ConfigCardSetting.class);
            log.trace("getGiftCardSetting GIFG_CARD_SETTING_: {} {}", storeId, null != configCardSetting ? JSON.toJSONString(configCardSetting) : "");
            if (null != configCardSetting) {
                Double oneLimit = null;
                Double totalUsedShop = null;
                Double oneDayLimit = null;
                boolean limitFlag = false;
                if (null != configCardSetting && null != configCardSetting.getOneLimit()) {
                    oneLimit = configCardSetting.getOneLimit();
                }
                if (null != configCardSetting && null != configCardSetting.getOneDayLimit()) {
                    oneDayLimit = configCardSetting.getOneDayLimit();
                    if (oneLimit > oneDayLimit) {
                        oneLimit = oneDayLimit;
                    }
                    if (null != oneDayLimit && oneDayLimit > 0) {
                        totalUsedShop = cacheGetShopGiftCardTotalToday(storeId);
                        if (null != totalUsedShop) {
                            if (totalUsedShop >= oneDayLimit) {
                                limitFlag = true;
                            } else if (null != oneLimit && oneDayLimit - totalUsedShop < oneLimit) {
                                oneLimit = oneDayLimit - totalUsedShop;
                            }
                        }
                    }
                }

                configCardSetting.setOneLimit(oneLimit);
                configCardSetting.setLimitFlag(limitFlag);
                configCardSetting.setTotalUsedShop(totalUsedShop);
            } else {
                configCardSetting = new ConfigCardSetting();
                configCardSetting.setOneLimit(1000000.0);
                configCardSetting.setOneDayLimit(10000000.0);
                configCardSetting.setLimitFlag(false);
                configCardSetting.setTotalUsedShop(1000000.0);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return configCardSetting;
    }

    @Override
    @Lock4j(name = "cacheGetShopGiftCardTotalToday", keys = "#p0", expire = 5000)
    public Double cacheGetShopGiftCardTotalToday(Long storeId) {
        String key = CACHE_GIFT_CARD_USE_RECORD_PRE + storeId;
        Double res = RedisUtil.getDoubleValue(key);
        giftLog.trace("cacheGetShopGiftCardTotalToday: {}={}", key, res);
        return res;
    }

    @Override
    @Lock4j(name = "cacheGetShopGiftCardTotalToday", keys = "#p0", expire = 5000)
    public double cacheUpdateShopGiftCardTotalToday(Long storeId, double incr) {
        String key = CACHE_GIFT_CARD_USE_RECORD_PRE + storeId;
        Double res = null;
        if (incr < 0) {
            res = RedisUtil.decr(key, Math.abs(incr));
        } else {
            res = RedisUtil.incr(key, incr);
        }
        Long expire = RedisUtil.getExpire(key);
        giftLog.trace("cacheUpdateShopGiftCardTotalToday: {}={} {} , expire={}", key, res, incr, expire);
        if (expire == null || expire <= 0) {
            DateTime now = DateTime.now();
            long seconds = DateUtil.between(now, DateUtil.parseDateTime(now.toDateStr() + " 23:59:59"), DateUnit.SECOND);
            RedisUtil.expire(key, seconds);
        }
        return res;
    }

    @Override
    @Lock4j(name = "cacheGetCachisherGiftCardToday", keys = "#p0", expire = 5000)
    public String cacheGetCachisherGiftCardToday(String keySuf) {
        String key = CACHE_GIFT_CARD_USE_RECORD_PRE_CACHIER + keySuf;
        String res = RedisUtil.get(key);
        giftLog.trace("cacheGetCachisherGiftCardToday: {}={}", key, res);
        return res;
    }

    @Override
    @Lock4j(name = "cacheGetCachisherGiftCardToday", keys = "#p0", expire = 5000)
    public void cacheSetIncCachisherGiftCardToday(String keySuf) {
        String key = CACHE_GIFT_CARD_USE_RECORD_PRE_CACHIER + keySuf;
        Long res = null;
        DateTime now = DateTime.now();
        long seconds = DateUtil.between(now, DateUtil.parseDateTime(now.toDateStr() + " 23:59:59"), DateUnit.SECOND);
        giftLog.trace("cacheSetIncCachisherGiftCardToday: {}={}", key, res);
        RedisUtil.set(key, "1", seconds);
    }


}
