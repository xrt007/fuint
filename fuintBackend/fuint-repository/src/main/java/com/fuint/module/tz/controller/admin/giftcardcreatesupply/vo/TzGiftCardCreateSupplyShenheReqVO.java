package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Data
public class TzGiftCardCreateSupplyShenheReqVO {

    @ApiModelProperty(value = "ID", required = true)
    @NotNull(message = "ID不能为空")
    private Long id;

    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false)
    @NotNull(message = "状态不能为空")
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    @NotNull(message = "审核意见不能为空")
    private String shenheRemarks;

    /**
     * ---------------额外数据---------------
     */


}
