package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class TzGiftCardCreateSupplyRespVO {

    @ApiModelProperty(value = "ID", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = true, example = "9999")
    private Long merchantId;

    @ApiModelProperty(value = "卡起始编号", required = true)
    private Long startNo;

    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount", required = true)
    @DictFormat("tz_gift_card_create_supply_total_amount") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    @NumberFormat(pattern = "###0.00")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "卡数量", required = true)
    private Integer num;

    @ApiModelProperty(value = "有效年数", required = true)
    private Integer validYear;

    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false, example = "1")
    @DictFormat("tz_gift_card_create_supply_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;

    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    @ExcelFields({
            @ExcelField(title = "ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "所属商户", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "卡起始编号", attrName = "startNo", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_create_supply_total_amount", sort = 90),
            @ExcelField(title = "卡数量", attrName = "num", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "有效年数", attrName = "validYear", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_create_supply_status", sort = 180),
            @ExcelField(title = "审核意见", attrName = "shenheRemarks", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "礼品卡列表", attrName = "giftCardIds", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "备注信息", attrName = "remarks", align = ExcelField.Align.CENTER, sort = 390),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false)
    private MtMerchantRespVO merchant;


}
