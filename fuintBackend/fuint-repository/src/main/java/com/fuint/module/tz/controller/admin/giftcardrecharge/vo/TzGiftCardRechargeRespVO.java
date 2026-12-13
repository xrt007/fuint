package com.fuint.module.tz.controller.admin.giftcardrecharge.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class TzGiftCardRechargeRespVO {

    @ApiModelProperty(value = "礼品卡充值记录id", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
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


    @ExcelFields({
            @ExcelField(title = "礼品卡充值记录id", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "礼品卡", attrName = "giftCardId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "充值金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "充值前金额", attrName = "beforeAmount", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "充值后金额", attrName = "afterAmount", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 270),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false)
    private TzGiftCardRespVO giftCard;


}
