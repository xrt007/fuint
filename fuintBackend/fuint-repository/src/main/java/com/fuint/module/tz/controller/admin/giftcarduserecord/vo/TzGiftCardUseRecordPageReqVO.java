package com.fuint.module.tz.controller.admin.giftcarduserecord.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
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
public class TzGiftCardUseRecordPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.giftCardUseRecordId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡使用记录id", required = false)
    private Long giftCardUseRecordId;

    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.giftCardUseRecordId, type = Query.Type.IN)
    @ApiModelProperty(value = "礼品卡使用记录id", required = true)
    private List<Long> giftCardUseRecordIds;

    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.giftCardId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.userId, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商家--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.cashierId, type = Query.Type.EQ)
    @ApiModelProperty(value = "收银员--从/mt/staff/list或者/page关联查询", required = false)
    private String cashierId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.orderNumber, type = Query.Type.LIKE)
    @ApiModelProperty(value = "订单流水号", required = false)
    private String orderNumber;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.amount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费金额", required = false)
    private BigDecimal amount;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.totalAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "订单总金额", required = false)
    private BigDecimal totalAmount;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.beforeAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费前金额", required = false)
    private BigDecimal beforeAmount;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.afterAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "消费后金额", required = false)
    private BigDecimal afterAmount;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "使用时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.useTime, type = Query.Type.BETWEEN)
    private Date[] useTime;

    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.type, type = Query.Type.EQ)
    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = false)
    private Integer type;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.settlementStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = false)
    private Integer settlementStatus;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "入账时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.caclDate, type = Query.Type.BETWEEN)
    private Date[] caclDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.settlementDate, type = Query.Type.BETWEEN)
    private Date[] settlementDate;

    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.delFlag, type = Query.Type.EQ)
    @ApiModelProperty(value = "是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.settlementPointDeduction, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点", required = false)
    private BigDecimal settlementPointDeduction;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.settlementDeductionMoney, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算扣点金额", required = false)
    private BigDecimal settlementDeductionMoney;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.settlementTotalAmountLeft, type = Query.Type.EQ)
    @ApiModelProperty(value = "结算后最终金额", required = false)
    private BigDecimal settlementTotalAmountLeft;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.userType, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false)
    private Integer userType;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.cardMerchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer cardMerchantId;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    @Query(propName = TzGiftCardUseRecordBaseVO.Fields.cardMerchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "礼品卡商户号", required = false)
    private String cardMerchantNo;


    /**
     * ---------------额外数据---------------
     */
    @ApiParam(value = "按天导出统计数据")
    private String dateType;

    @TableField(exist = false)
    private int todayTimeFlag;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结算时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date[] enableTime;

    @TableField(exist = false)
    private Long giftCardNo;

    @TableField(exist = false)
    private Long groupId;

    @TableField(exist = false)
    private int exportType;

    @TableField(exist = false)
    private List<String> cashierIdList;

    // 使用日期
    @TableField(exist = false)
    private String useTimeStart;
    @TableField(exist = false)
    private String useTimeEnd;

    // 结算日期
    @TableField(exist = false)
    private String settlementDateStart;
    @TableField(exist = false)
    private String settlementDateEnd;

    @TableField(exist = false)
    private String dateStartToday;

    @ApiModelProperty(value = "结算扣点金额")
    @TableField(exist = false)
    public String settlementDeductionMoneyStr;

    @ApiModelProperty(value = "结算后最终金额")
    @TableField(exist = false)
    public String settlementTotalAmountLeftStr;

}
