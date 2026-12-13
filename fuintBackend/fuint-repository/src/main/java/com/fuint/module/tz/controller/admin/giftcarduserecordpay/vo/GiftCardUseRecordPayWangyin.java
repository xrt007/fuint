package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.io.Serializable;

/**
 * 礼品卡付款记录Entity
 *
 * @author yunchao
 * @version 2024-03
 */
@Data
@TableName("tz_gift_card_use_record_pay")
@ApiModel("礼品卡付款记录")
public class GiftCardUseRecordPayWangyin extends TzGiftCardUseRecordPayDO implements Serializable {

    @ExcelFields(value = {
        @ExcelField(title = "序号", attrName = "index", align = ExcelField.Align.CENTER, sort = 10),
        @ExcelField(title = "收款账号", attrName = "accountCode", align = ExcelField.Align.CENTER, sort = 15),
        @ExcelField(title = "收款账号户名", attrName = "accountName", align = ExcelField.Align.CENTER, sort = 20),
        @ExcelField(title = "收款银行类别", attrName = "accountType", align = ExcelField.Align.CENTER, sort = 30),
        @ExcelField(title = "付款金额", attrName = "settlementTotalAmountLeft", align = ExcelField.Align.CENTER, sort = 40),
        @ExcelField(title = "付款用途", attrName = "use", align = ExcelField.Align.CENTER, sort = 50),
        @ExcelField(title = "付款人备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 60),
        @ExcelField(title = "收款行开户行", attrName = "bankName", align = ExcelField.Align.CENTER, sort = 70),
        @ExcelField(title = "联行号", attrName = "bankNo", align = ExcelField.Align.CENTER, sort = 80),
        @ExcelField(title = "时间", attrName = "settlementDate", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd", sort = 390),
    }, dataType = 2)
    public void exportExcel2() {
    }

    @ExcelFields(value = {
            @ExcelField(title = "联行号", attrName = "bankNo", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "收款行开户行", attrName = "bankName", align = ExcelField.Align.CENTER, sort = 20),
    }, dataType = 10)
    public void exportExcel10() {
    }

    @TableField(exist = false)
    private Integer index;

    @TableField(exist = false)
    private Integer accountType;

    @TableField(exist = false)
    private String use;

    @TableField(exist = false)
    private String remark;

    @TableField(exist = false)
    private String bankNo;

}
