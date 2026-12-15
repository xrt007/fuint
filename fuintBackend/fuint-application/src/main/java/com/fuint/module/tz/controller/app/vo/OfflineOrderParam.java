package com.fuint.module.tz.controller.app.vo;

import com.fuint.repository.model.MtStaff;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(value = "到店付订单参数")
public class OfflineOrderParam {

    @ApiModelProperty(value = "总金额，店员输入", required = true)
    @NotNull(message = "请输入消费总额")
    private BigDecimal totalMoney;

    @ApiModelProperty(value = "礼品卡ID，扫描礼品卡获得", required = true)
    @NotNull(message = "礼品卡无效")
    private Long giftCardId;

    @ApiModelProperty(value = "备注", required = false)
    private String remarks;

    @ApiModelProperty(value = "购买用户ID", required = false)
    private String userId;

    @ApiModelProperty(value = "卡密码", required = false)
    private String cardPass;

    @ApiModelProperty(value = "手机验证码", required = false)
    private String validateCode;

    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码")
    public Integer type;

    @ApiModelProperty(value = "订单类型: 0=普通订单， 1=团购订单, 2=秒杀订单，3=礼品卡订单，4=礼品卡收银台订单，5=plus会员订单，6=后台收银台订单，7=后台收银台订单")
    public Integer orderType;

}
