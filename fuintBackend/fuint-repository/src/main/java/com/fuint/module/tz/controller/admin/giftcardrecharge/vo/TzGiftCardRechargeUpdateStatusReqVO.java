package com.fuint.module.tz.controller.admin.giftcardrecharge.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardRechargeUpdateStatusReqVO {

    @ApiModelProperty(value = "礼品卡充值记录id", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，礼品卡充值记录id", required = false)
    private List<Long> ids;

    /**
     * ---------------额外数据---------------
     */

}
