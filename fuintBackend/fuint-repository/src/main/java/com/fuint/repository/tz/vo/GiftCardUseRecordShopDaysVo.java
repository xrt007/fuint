package com.fuint.repository.tz.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fuint.repository.model.MtStore;
import lombok.Data;

@Data
public class GiftCardUseRecordShopDaysVo {

    private String useTimeStr;

    private String useTimeStart;
    private String useTimeEnd;

    private MtStore shop;

    // 总计
    private double amount;
    private int totalNum;

    // 待入帐
    private double amountNotCount;
    private int totalNumNotCount;

    // 已入帐
    private double amountCount;
    private int totalNumCount;

    // 已结算
    private double amountSettled;
    private int totalNumSettled;

    // 结算日期查询
    private String settlementDateStart;
    private String settlementDateEnd;


    @ExcelFields({
            @ExcelField(title = "开始时间", attrName = "settlementDateStart", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "结束时间", attrName = "settlementDateEnd", align = ExcelField.Align.CENTER, sort = 20),
            @ExcelField(title = "商家店铺", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商家手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 33),
            @ExcelField(title = "银行卡账户名", attrName = "shop.bankCardName", align = ExcelField.Align.CENTER, sort = 35),
            @ExcelField(title = "银行卡卡号", attrName = "shop.accountCode", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "商家开户行", attrName = "shop.bankName", align = ExcelField.Align.CENTER, sort = 45),
//            @ExcelField(title="总金额", attrName="amount", align = ExcelField.Align.CENTER, sort=60),
//            @ExcelField(title="总数量", attrName="totalNum", align = ExcelField.Align.CENTER, sort=80),
//            @ExcelField(title="待入帐金额", attrName="amountNotCount", align = ExcelField.Align.CENTER, sort=100),
//            @ExcelField(title="待入帐总数量", attrName="totalNumNotCount", align = ExcelField.Align.CENTER, sort=120),
//            @ExcelField(title="已入帐总金额", attrName="amountCount", align = ExcelField.Align.CENTER, sort=140),
//            @ExcelField(title="已入帐总数量", attrName="totalNumCount", align = ExcelField.Align.CENTER, sort=160),
            @ExcelField(title = "已结算总金额", attrName = "amountSettled", align = ExcelField.Align.CENTER, sort = 180),
//            @ExcelField(title="已结算总数量", attrName="totalNumSettled", align = ExcelField.Align.CENTER, sort=200),
    })
    private String getId() {
        return null;
    }

}
