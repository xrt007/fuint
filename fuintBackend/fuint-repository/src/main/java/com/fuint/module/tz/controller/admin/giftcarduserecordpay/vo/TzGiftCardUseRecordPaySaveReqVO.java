package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzGiftCardUseRecordPaySaveReqVO {

    @ApiModelProperty(value = "结算ID", required = true)
    private Long id;

    @ApiModelProperty(value = "商家--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;

    @ApiModelProperty(value = "店铺名称", required = false)
    private String shopName;

    @ApiModelProperty(value = "店铺手机", required = false)
    private String mobile;

    @NotEmpty(message = "开户人不能为空")
    @ApiModelProperty(value = "开户人", required = true)
    private String accountName;

    @NotEmpty(message = "银行卡不能为空")
    @ApiModelProperty(value = "银行卡", required = true)
    private String accountCode;

    @NotEmpty(message = "收款方开户行不能为空")
    @ApiModelProperty(value = "收款方开户行", required = true)
    private String bankName;

    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;

    @ApiModelProperty(value = "金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal amount;

    @NotNull(message = "结算扣点不能为空")
    @ApiModelProperty(value = "结算扣点", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementPointDeduction;

    @NotNull(message = "结算扣点金额不能为空")
    @ApiModelProperty(value = "结算扣点金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementDeductionMoney;

    @NotNull(message = "结算后最终金额不能为空")
    @ApiModelProperty(value = "结算后最终金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementTotalAmountLeft;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账最小时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date caclDateStart;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账最大时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date caclDateEnd;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date settlementDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "支付时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date payDate;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status", required = true)
    private Integer status;

    @NotEmpty(message = "备注不能为空")
    @ApiModelProperty(value = "备注", required = true)
    private String remark;

    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long giftCardGroupId;

    @ApiModelProperty(value = "分组名称", required = false)
    private String giftCardGroupName;

    @NotNull(message = "未支付金额不能为空")
    @ApiModelProperty(value = "未支付金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementNotPay;

    @NotEmpty(message = "未支付金额历史不能为空")
    @ApiModelProperty(value = "未支付金额历史", required = true)
    private String settlementNotPayHistory;

    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */


}
