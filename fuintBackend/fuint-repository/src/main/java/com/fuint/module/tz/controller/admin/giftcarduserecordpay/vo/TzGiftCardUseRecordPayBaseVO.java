package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import lombok.Data;

/**
 * 礼品卡付款记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardUseRecordPayBaseVO {
    public interface Fields {
        String id = "id";
        String storeId = "store_id";
        String shopName = "shop_name";
        String mobile = "mobile";
        String accountName = "account_name";
        String accountCode = "account_code";
        String bankName = "bank_name";
        String bankNo = "bank_no";
        String amount = "amount";
        String settlementPointDeduction = "settlement_point_deduction";
        String settlementDeductionMoney = "settlement_deduction_money";
        String settlementTotalAmountLeft = "settlement_total_amount_left";
        String caclDateStart = "cacl_date_start";
        String caclDateEnd = "cacl_date_end";
        String settlementDate = "settlement_date";
        String payDate = "pay_date";
        String status = "status";
        String remark = "remark";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
        String giftCardGroupId = "gift_card_group_id";
        String giftCardGroupName = "gift_card_group_name";
        String settlementNotPay = "settlement_not_pay";
        String settlementNotPayHistory = "settlement_not_pay_history";
        String merchantId = "merchant_id";
        String merchantNo = "merchant_no";
    }

    /**
     * ---------------额外数据---------------
     */

}
