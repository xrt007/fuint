package com.fuint.module.tz.service.giftcard;

import com.fuint.repository.tz.vo.ConfigCardSetting;

public interface TzGiftCardCacheService {

    ConfigCardSetting getGiftCardSetting(Long merchantId, Long storeId);

    Double cacheGetShopGiftCardTotalToday(Long storeId);

    double cacheUpdateShopGiftCardTotalToday(Long storeId, double incr);

    String cacheGetCachisherGiftCardToday(String keySuf);

    void cacheSetIncCachisherGiftCardToday(String keySuf);
}
