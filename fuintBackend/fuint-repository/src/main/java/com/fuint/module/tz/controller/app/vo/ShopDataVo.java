package com.fuint.module.tz.controller.app.vo;

import lombok.Data;

@Data
public class ShopDataVo {

    private double allCountToday;
    private double payedToday;
    private double payedMoneyToday;
    private double refunedMoneyToday;

    private double finishedTotal;
    private double unFinishedTotal;
    private double sendTotal;
    private double accountCoupunTotal;
    private double refunedMoney;
}
