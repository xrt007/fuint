package com.fuint.module.tz.controller.app.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class UserCenterInfoMoneyDto {

    @ApiModelProperty(value = "余额", required = true)
    private Double accountMoneyTotal;

    @ApiModelProperty(value = "红包", required = true)
    private Double accountPacketMoneyTotal;

    @ApiModelProperty(value = "优惠券", required = true)
    private Double accountCoupunTotal;

    @ApiModelProperty(value = "礼品卡", required = true)
    private Double accountGiftCard;


}
