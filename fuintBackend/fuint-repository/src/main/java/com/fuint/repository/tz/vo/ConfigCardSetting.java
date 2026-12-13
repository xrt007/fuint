package com.fuint.repository.tz.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@NoArgsConstructor
@Data
public class ConfigCardSetting {

    /**
     * useTimeRange : ["2019-11-09T14:32:12.000Z","2019-11-09T15:32:12.000Z"]
     * useLimit : ["1","2"]
     * oneLimit : 10000
     * oneDayLimit : 1000000
     * settlementPeriod : 1
     * $useLimit : 线上使用 | 线下使用
     * $settlementPeriod : 一天
     */

    private Double oneLimit;
    private Double oneDayLimit;
    private Double pointDeduction;
    private String settlementPeriod;
    private Integer settlementForce;
    private Double safeAlterLine;
    private String adminMobiles;
    private String $useLimit;
    private String $settlementPeriod;
    private List<Date> useTimeRange;
    private List<String> useLimit;


    private Double totalUsedShop;
    boolean limitFlag = false;

}
