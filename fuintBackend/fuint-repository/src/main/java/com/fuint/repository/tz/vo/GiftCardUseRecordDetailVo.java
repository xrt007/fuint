package com.fuint.repository.tz.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import lombok.Data;

import java.io.Serializable;

/**
 * 礼品卡使用记录Entity
 *
 * @author yunchao
 * @version 2019-11
 */
@Data
@TableName("tz_gift_card_use_record")
public class GiftCardUseRecordDetailVo extends TzGiftCardUseRecordDO implements Serializable {


    @TableField(exist = false)
    private String yearMonthDay;
    @TableField(exist = false)
    private String yearMonth;
    @TableField(exist = false)
    private String useTimeStr;
    @TableField(exist = false)
    private Integer totalNum;
    @TableField(exist = false)
    private boolean countFlag;
    @TableField(exist = false)
    private boolean groupByTotalAmount;
    @TableField(exist = false)
    private String giftCardTotalAmount;
    @TableField(exist = false)
    private String giftCardIdObjName;
    @TableField(exist = false)
    private Double amountEnd;
    @TableField(exist = false)
    private Double amountEndNo;
    @TableField(exist = false)
    private int todayTimeFlag;
    @TableField(exist = false)
    private String caclDateStart;
    @TableField(exist = false)
    private String caclDateEnd;
    @TableField(exist = false)
    private String useTimeStart;
    @TableField(exist = false)
    private String useTimeEnd;
    @TableField(exist = false)
    private String settlementDateStart;
    @TableField(exist = false)
    private String settlementDateEnd;

    /**
     * 查询类型 -1=消费用户的列表，0=收银员的列表，1=店铺消费列表
     */
    @TableField(exist = false)
    private int queryType;
    @TableField(exist = false)
    private int settlementStatusUpdate;

    @TableField(exist = false)
    private String cardGroupName;

    @ExcelFields({
        @ExcelField(title = "卡号", attrName = "giftCard.cardNo", fieldType = String.class, align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "卡分组", attrName = "cardGroupName", align = ExcelField.Align.CENTER, sort = 12),
            @ExcelField(title = "真实姓名", attrName = "giftCard.realName", align = ExcelField.Align.CENTER, sort = 14),
            @ExcelField(title = "联系方式", attrName = "giftCard.bindMobile", align = ExcelField.Align.CENTER, sort = 16),
            @ExcelField(title = "商家店铺", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商家手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 33),
            @ExcelField(title = "银行卡账户名", attrName = "shop.bankCardName", align = ExcelField.Align.CENTER, sort = 35),
            @ExcelField(title = "银行卡卡号", attrName = "shop.accountCode", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "商家开户行", attrName = "shop.bankName", align = ExcelField.Align.CENTER, sort = 45),
            @ExcelField(title = "收银员昵称", attrName = "cashier.realName", align = ExcelField.Align.CENTER, sort = 50),
            @ExcelField(title = "收银员姓名", attrName = "cashier.realName", align = ExcelField.Align.CENTER, sort = 55),
            @ExcelField(title = "收银员手机", attrName = "cashier.mobile", align = ExcelField.Align.CENTER, sort = 56),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "使用时间", attrName = "useTime", align = ExcelField.Align.CENTER, sort = 70, dataFormat = "yyyy/MM/dd HH:mm:ss"),
            @ExcelField(title = "开卡时间", attrName = "giftCard.enableTime", align = ExcelField.Align.CENTER, sort = 80, dataFormat = "yyyy/MM/dd HH:mm:ss"),
            @ExcelField(title = "状态", attrName = "settlementStatus", align = ExcelField.Align.CENTER, sort = 90, dictType = "tz_gift_card_use_record_settlement_status"),
            @ExcelField(title = "用户姓名", attrName = "user.name", align = ExcelField.Align.CENTER, sort = 100),
            @ExcelField(title = "用户手机", attrName = "user.mobile", align = ExcelField.Align.CENTER, sort = 110),
            @ExcelField(title = "扣点", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "扣点金额", attrName = "settlementDeductionMoney", align = ExcelField.Align.CENTER, sort = 130),
            @ExcelField(title = "剩余结算金额", attrName = "settlementTotalAmountLeft", align = ExcelField.Align.CENTER, sort = 150),
    })
    public void export() {

    }

    @ExcelFields(value = {
        @ExcelField(title = "卡号", attrName = "giftCard.cardNo", fieldType = String.class, align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "商家店铺", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商家手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 33),
            @ExcelField(title = "银行卡账户名", attrName = "shop.bankCardName", align = ExcelField.Align.CENTER, sort = 35),
            @ExcelField(title = "银行卡卡号", attrName = "shop.accountCode", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "商家开户行", attrName = "shop.bankName", align = ExcelField.Align.CENTER, sort = 45),
            @ExcelField(title = "收银员昵称", attrName = "cashier.realName", align = ExcelField.Align.CENTER, sort = 50),
            @ExcelField(title = "收银员姓名", attrName = "cashier.realName", align = ExcelField.Align.CENTER, sort = 55),
        @ExcelField(title = "收银员手机", attrName = "cashier.mobile", align = ExcelField.Align.CENTER, sort = 56),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "使用时间", attrName = "useTime", align = ExcelField.Align.CENTER, sort = 70, dataFormat = "yyyy/MM/dd HH:mm:ss"),
            @ExcelField(title = "状态", attrName = "settlementStatus", align = ExcelField.Align.CENTER, sort = 90, dictType = "tz_gift_card_use_record_settlement_status"),
            @ExcelField(title = "扣点", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "扣点金额", attrName = "settlementDeductionMoney", align = ExcelField.Align.CENTER, sort = 130),
            @ExcelField(title = "剩余结算金额", attrName = "settlementTotalAmountLeft", align = ExcelField.Align.CENTER, sort = 150),
    }, dataType = 10)
    public void exportSeller() {
    }

}
