package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzGiftCardUseRecordPayRespVO {

    @ApiModelProperty(value = "结算ID", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;

    @ApiModelProperty(value = "店铺名称", required = false, example = "张三")
    private String shopName;

    @ApiModelProperty(value = "店铺手机", required = false)
    private String mobile;

    @ApiModelProperty(value = "开户人", required = true, example = "张三")
    private String accountName;

    @ApiModelProperty(value = "银行卡", required = true)
    private String accountCode;

    @ApiModelProperty(value = "收款方开户行", required = true, example = "张三")
    private String bankName;

    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;

    @ApiModelProperty(value = "金额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal amount;

    @ApiModelProperty(value = "结算扣点", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementPointDeduction;

    @ApiModelProperty(value = "结算扣点金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementDeductionMoney;

    @ApiModelProperty(value = "结算后最终金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementTotalAmountLeft;

    @ApiModelProperty(value = "入账最小时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date caclDateStart;

    @ApiModelProperty(value = "入账最大时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date caclDateEnd;

    @ApiModelProperty(value = "结算时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date settlementDate;

    @ApiModelProperty(value = "支付时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date payDate;

    @ApiModelProperty(value = "状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status", required = true, example = "1")
    private Integer status;

    @ApiModelProperty(value = "备注", required = true, example = "你猜")
    private String remark;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long giftCardGroupId;

    @ApiModelProperty(value = "分组名称", required = false, example = "张三")
    private String giftCardGroupName;

    @ApiModelProperty(value = "未支付金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal settlementNotPay;

    @ApiModelProperty(value = "未支付金额历史", required = true)
    private String settlementNotPayHistory;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false, example = "9999")
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    @ExcelFields({
            @ExcelField(title = "数据ID（请勿修改此列）", attrName = "id", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商家ID（请勿修改此列）", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "店铺名称", attrName = "shopName", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "店铺属性", attrName = "shopProp", align = ExcelField.Align.CENTER, sort = 70),
            @ExcelField(title = "店铺手机", attrName = "mobile", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "开户人", attrName = "accountName", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "银行卡", attrName = "accountCode", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "收款方开户行", attrName = "bankName", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "开户行联行号", attrName = "bankNo", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "结算扣点", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "结算扣点金额", attrName = "settlementDeductionMoney", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "结算后最终金额", attrName = "settlementTotalAmountLeft", align = ExcelField.Align.CENTER, sort = 300),
//            @ExcelField(title = "入账最小时间", attrName = "caclDateStart", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 330),
//            @ExcelField(title = "入账最大时间", attrName = "caclDateEnd", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 360),
            @ExcelField(title = "分组名称", attrName = "giftCardGroupName", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "结算时间", attrName = "settlementDate", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 390),
            @ExcelField(title = "支付时间", attrName = "payDate", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 420),
            @ExcelField(title = "修改此列：状态(未支付/已支付)", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_record_pay_status", sort = 450),
            @ExcelField(title = "修改此列：备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 480),
//            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 510),
//            @ExcelField(title = "创建时间", attrName = "createDate", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 540),
//            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 570),
//            @ExcelField(title = "更新时间", attrName = "updateDate", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 600),
//            @ExcelField(title = "分组", attrName = "giftCardGroupId", align = ExcelField.Align.CENTER, sort = 630),
            @ExcelField(title = "修改此列：未支付金额", attrName = "settlementNotPay", align = ExcelField.Align.CENTER, sort = 690),
//            @ExcelField(title = "未支付金额历史", attrName = "settlementNotPayHistory", align = ExcelField.Align.CENTER, sort = 720),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false)
    private MtStoreRespVO shop;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false)
    private TzGiftCardGroupRespVO giftCardGroup;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false)
    private MtMerchantRespVO merchant;

    @TableField(exist = false)
    private String[] settlementDateRange;

    @TableField(exist = false)
    public Double settlementPay;

    @TableField(exist = false)
    public String shopProp;


}
