package com.fuint.module.tz.controller.app.giftcarduserecord.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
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
public class AppTzGiftCardUseRecordPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.giftCardUseRecordId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡使用记录id", required = false)
    private Long giftCardUseRecordId;

    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.giftCardUseRecordId, type = Query.Type.IN)
    @ApiModelProperty(value = "礼品卡使用记录id", required = true)
    private List<Long> giftCardUseRecordIds;

    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.giftCardId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.userId, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商家--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.cashierId, type = Query.Type.EQ)
    @ApiModelProperty(value = "收银员--从/mt/staff/list或者/page关联查询", required = false)
    private String cashierId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.orderNumber, type = Query.Type.LIKE)
    @ApiModelProperty(value = "订单流水号", required = false)
    private String orderNumber;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.amount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费金额", required = false)
    private BigDecimal amount;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.totalAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "订单总金额", required = false)
    private BigDecimal totalAmount;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.beforeAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费前金额", required = false)
    private BigDecimal beforeAmount;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.afterAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费后金额", required = false)
    private BigDecimal afterAmount;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "使用时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.useTime, type = Query.Type.BETWEEN)
    private Date[] useTime;

    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.type, type = Query.Type.EQ)
    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = false)
    private Integer type;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = false)
    private Integer status;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.settlementStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = false)
    private Integer settlementStatus;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.caclDate, type = Query.Type.BETWEEN)
    private Date[] caclDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.settlementDate, type = Query.Type.BETWEEN)
    private Date[] settlementDate;

    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.delFlag, type = Query.Type.EQ)
    @ApiModelProperty(value = "是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.settlementPointDeduction, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点", required = false)
    private BigDecimal settlementPointDeduction;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.settlementDeductionMoney, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点金额", required = false)
    private BigDecimal settlementDeductionMoney;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.settlementTotalAmountLeft, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算后最终金额", required = false)
    private BigDecimal settlementTotalAmountLeft;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.userType, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false)
    private Integer userType;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.cardMerchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer cardMerchantId;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    @Query(propName = AppTzGiftCardUseRecordBaseVO.Fields.cardMerchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "礼品卡商户号", required = false)
    private String cardMerchantNo;


    /**
     * ---------------额外数据---------------
     */

}
