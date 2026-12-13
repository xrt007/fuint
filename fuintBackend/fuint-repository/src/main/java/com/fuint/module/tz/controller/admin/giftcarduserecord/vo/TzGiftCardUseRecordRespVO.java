package com.fuint.module.tz.controller.admin.giftcarduserecord.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.mt.controller.admin.user.vo.MtUserRespVO;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzGiftCardUseRecordRespVO {

    @ApiModelProperty(value = "礼品卡使用记录id", required = true, example = "9999")
    private Long giftCardUseRecordId;

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
    private Long giftCardId;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private String userId;

    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;

    @ApiModelProperty(value = "收银员:外键mt_staff.id.mobile.one2many.left", required = false, example = "9999")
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

    @ApiModelProperty(value = "使用时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date useTime;

    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = true, example = "1")
    private Integer type;

    @ApiModelProperty(value = "使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = true, example = "1")
    private Integer status;

    @ApiModelProperty(value = "结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = true, example = "1")
    private Integer settlementStatus;

    @ApiModelProperty(value = "入账时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date caclDate;

    @ApiModelProperty(value = "结算时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date settlementDate;

    @ApiModelProperty(value = "备注", required = true, example = "你猜")
    private String remark;

    @ApiModelProperty(value = "是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;

    @ApiModelProperty(value = "结算扣点", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementPointDeduction;

    @ApiModelProperty(value = "结算扣点金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementDeductionMoney;

    @ApiModelProperty(value = "结算后最终金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementTotalAmountLeft;

    @ApiModelProperty(value = "用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false, example = "1")
    private Integer userType;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.name.one2many.left", required = false, example = "9999")
    private Long merchantId;

    @ApiModelProperty(value = "卡所属商户:外键mt_merchant.id.name.one2many.left", required = true, example = "9999")
    private Integer cardMerchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    @ApiModelProperty(value = "礼品卡商户号", required = false)
    private String cardMerchantNo;


    @ExcelFields({
            @ExcelField(title = "礼品卡使用记录id", attrName = "giftCardUseRecordId", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "礼品卡", attrName = "giftCardId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "用户", attrName = "userId", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "商家", attrName = "shopId", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "收银员", attrName = "cashierId", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "订单流水号", attrName = "orderNumber", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "消费金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "订单总金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "消费前金额", attrName = "beforeAmount", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "消费后金额", attrName = "afterAmount", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "使用时间", attrName = "useTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "类型", attrName = "type", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_type", sort = 330),
            @ExcelField(title = "使用状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_status", sort = 360),
            @ExcelField(title = "结算状态", attrName = "settlementStatus", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_settlement_status", sort = 390),
            @ExcelField(title = "入账时间", attrName = "caclDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "结算时间", attrName = "settlementDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 480),
            @ExcelField(title = "是否删除", attrName = "delFlag", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_del_flag", sort = 510),
            @ExcelField(title = "结算扣点", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 540),
            @ExcelField(title = "结算扣点金额", attrName = "settlementDeductionMoney", align = ExcelField.Align.CENTER, sort = 570),
            @ExcelField(title = "结算后最终金额", attrName = "settlementTotalAmountLeft", align = ExcelField.Align.CENTER, sort = 600),
            @ExcelField(title = "用户类型", attrName = "userType", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_user_type", sort = 630),
            @ExcelField(title = "所属商户", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 660),
            @ExcelField(title = "卡所属商户", attrName = "cardMerchantId", align = ExcelField.Align.CENTER, sort = 690),
            @ExcelField(title = "商户号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 720),
            @ExcelField(title = "礼品卡商户号", attrName = "cardMerchantNo", align = ExcelField.Align.CENTER, sort = 750),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "收银员:外键mt_staff.id.mobile.one2many.left", required = false)
    private MtStaffRespVO cashier;

    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false)
    private MtStoreRespVO shop;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false)
    private MtUserRespVO user;

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false)
    private TzGiftCardRespVO giftCard;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.name.one2many.left", required = false)
    private MtMerchantRespVO merchant;

    @ApiModelProperty(value = "卡所属商户:外键mt_merchant.id.name.one2many.left", required = false)
    private MtMerchantRespVO cardMerchant;

    @ExcelFields(value = {
            @ExcelField(title = "使用日期", attrName = "useTimeStr", align = ExcelField.Align.CENTER, sort = 25),
            @ExcelField(title = "结算数量", attrName = "totalNum", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 90),
    }, dataType = 2)
    private void export2() {
    }


}
