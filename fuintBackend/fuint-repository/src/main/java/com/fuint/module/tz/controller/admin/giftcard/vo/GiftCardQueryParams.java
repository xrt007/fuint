package com.fuint.module.tz.controller.admin.giftcard.vo;

import lombok.Data;

@Data
public class GiftCardQueryParams {

    private Long storeManagerId;

    private Long sellManagerId;

    private Integer zhuanyongFlag;

    private TzGiftCardPageReqVO params;

}
