package com.fuint.module.tz.controller.admin.giftcard.vo;

public enum GiftCardTotalAmountEnum {
    MONEY_100(100),
    MONEY_500(500),
    MONEY_1000(1000),
    MONEY_5000(5000),
    MONEY_10000(10000),

   ;

    private Integer value;

    private GiftCardTotalAmountEnum(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }
}
