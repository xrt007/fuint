package com.fuint.module.tz.controller.admin.giftcardrecharge.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import java.math.BigDecimal;

@Data
public class TzGiftCardRechargeSaveReqVO {

    @ApiModelProperty(value = "礼品卡充值记录id", required = true)
    private Long id;

    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;

    @ApiModelProperty(value = "充值金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal amount;

    @ApiModelProperty(value = "充值前金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal beforeAmount;

    @ApiModelProperty(value = "充值后金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal afterAmount;

    @NotEmpty(message = "备注不能为空")
    @ApiModelProperty(value = "备注", required = true)
    private String remark;

    /**
     * ---------------额外数据---------------
     */


}
