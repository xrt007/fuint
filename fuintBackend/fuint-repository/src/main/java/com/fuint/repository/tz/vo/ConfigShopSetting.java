package com.fuint.repository.tz.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ConfigShopSetting {

    private Long storeId;
    private String shopName;

    private Integer giftCardOpenFlag;
    private Double oneLimit;
    private Double oneDayLimit;
    private Double pointDeduction;
}
