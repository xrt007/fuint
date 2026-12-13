package com.fuint.module.tz.controller.app.vo;

import lombok.Data;

@Data
public class ShopGiftCardDataVo {

    private double allCountToday;
    private double unCountedToday;
    private double countedToday;
    private double settledToday;

    private double allCountMoneyToday;
    private double unCountedMoneyToday;
    private double countedMoneyToday;
    private double settledMoneyToday;
    private String cashierId;

}
