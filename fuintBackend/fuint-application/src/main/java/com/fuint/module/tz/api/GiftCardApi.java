package com.fuint.module.tz.api;

import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardPageReqVO;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;

public interface GiftCardApi {

    void setDataScopeCondition(TzGiftCardPageReqVO giftCard, Long userId);


}
