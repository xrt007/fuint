package com.fuint.module.tz.controller.app.giftcarduserecord.vo;

import lombok.Data;

/**
 * 礼品卡使用记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AppTzGiftCardUseRecordBaseVO {
    public interface Fields {
        String giftCardUseRecordId = "gift_card_use_record_id";
        String giftCardId = "gift_card_id";
        String userId = "user_id";
        String storeId = "store_id";
        String cashierId = "cashier_id";
        String orderNumber = "order_number";
        String amount = "amount";
        String totalAmount = "total_amount";
        String beforeAmount = "before_amount";
        String afterAmount = "after_amount";
        String useTime = "use_time";
        String type = "type";
        String status = "status";
        String settlementStatus = "settlement_status";
        String caclDate = "cacl_date";
        String settlementDate = "settlement_date";
        String remark = "remark";
        String delFlag = "del_flag";
        String settlementPointDeduction = "settlement_point_deduction";
        String settlementDeductionMoney = "settlement_deduction_money";
        String settlementTotalAmountLeft = "settlement_total_amount_left";
        String userType = "user_type";
        String merchantId = "merchant_id";
        String cardMerchantId = "card_merchant_id";
        String merchantNo = "merchant_no";
        String cardMerchantNo = "card_merchant_no";
    }

    /**
     * ---------------额外数据---------------
     */

}
