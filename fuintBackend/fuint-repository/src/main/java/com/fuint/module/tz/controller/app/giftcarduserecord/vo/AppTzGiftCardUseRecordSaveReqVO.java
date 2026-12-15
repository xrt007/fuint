package com.fuint.module.tz.controller.app.giftcarduserecord.vo;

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
public class AppTzGiftCardUseRecordSaveReqVO {

    @ApiModelProperty(value = "礼品卡使用记录id", required = true)
    private Long giftCardUseRecordId;

    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;

    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;

    @ApiModelProperty(value = "商家--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;

    @ApiModelProperty(value = "收银员--从/mt/staff/list或者/page关联查询", required = false)
    private String cashierId;

    @ApiModelProperty(value = "订单流水号", required = false)
    private String orderNumber;

    @ApiModelProperty(value = "消费金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal amount;

    @ApiModelProperty(value = "订单总金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "消费前金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal beforeAmount;

    @ApiModelProperty(value = "消费后金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal afterAmount;

    @NotNull(message = "使用时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "使用时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = true)
    private Date useTime;

    @NotNull(message = "类型不能为空")
    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = true)
    private Integer type;

    // @NotNull(message = "使用状态不能为空")
    @ApiModelProperty(value = "使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = true)
    private Integer status;

    @NotNull(message = "结算状态不能为空")
    @ApiModelProperty(value = "结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = true)
    private Integer settlementStatus;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date caclDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date settlementDate;

    @NotEmpty(message = "备注不能为空")
    @ApiModelProperty(value = "备注", required = true)
    private String remark;

    @ApiModelProperty(value = "是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;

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

    @ApiModelProperty(value = "用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false)
    private Integer userType;

    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;

    @NotNull(message = "卡所属商户不能为空")
    @ApiModelProperty(value = "卡所属商户--从/mt/merchant/list或者/page关联查询", required = true)
    private Integer cardMerchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    @ApiModelProperty(value = "礼品卡商户号", required = false)
    private String cardMerchantNo;

    /**
     * ---------------额外数据---------------
     */


}
