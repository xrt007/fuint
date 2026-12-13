package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardCreateSupplyUpdateStatusReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，ID", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount", required = false)
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "可选更新参数，状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
