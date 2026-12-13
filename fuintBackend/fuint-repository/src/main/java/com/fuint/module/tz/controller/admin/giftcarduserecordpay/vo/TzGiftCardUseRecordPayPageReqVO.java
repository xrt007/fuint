package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TzGiftCardUseRecordPayPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算ID", required = false)
    private Long id;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "结算ID", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商家--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.shopName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺名称", required = false)
    private String shopName;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.mobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺手机", required = false)
    private String mobile;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.accountName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "开户人", required = false)
    private String accountName;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.accountCode, type = Query.Type.LIKE)
    @ApiModelProperty(value = "银行卡", required = false)
    private String accountCode;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.bankName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "收款方开户行", required = false)
    private String bankName;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.bankNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.amount, type = Query.Type.EQ)
    @ApiModelProperty(value = "金额", required = false)
    private BigDecimal amount;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementPointDeduction, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点", required = false)
    private BigDecimal settlementPointDeduction;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementDeductionMoney, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点金额", required = false)
    private BigDecimal settlementDeductionMoney;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementTotalAmountLeft, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算后最终金额", required = false)
    private BigDecimal settlementTotalAmountLeft;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.caclDateStart, type = Query.Type.EQ)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账最小时间", required = false)
    private Date caclDateStart;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.caclDateEnd, type = Query.Type.EQ)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账最大时间", required = false)
    private Date caclDateEnd;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementDate, type = Query.Type.BETWEEN)
    private Date[] settlementDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "支付时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.payDate, type = Query.Type.BETWEEN)
    private Date[] payDate;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.giftCardGroupId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long giftCardGroupId;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.giftCardGroupName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "分组名称", required = false)
    private String giftCardGroupName;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementNotPay, type = Query.Type.EQ)
    @ApiModelProperty(value = "未支付金额", required = false)
    private BigDecimal settlementNotPay;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.settlementNotPayHistory, type = Query.Type.LIKE)
    @ApiModelProperty(value = "未支付金额历史", required = false)
    private String settlementNotPayHistory;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardUseRecordPayBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    /**
     * ---------------额外数据---------------
     */

    @TableField(exist = false)
    private String[] settlementDateRange;

    @TableField(exist = false)
    public Double settlementPay;

    @TableField(exist = false)
    public String shopProp;

}
