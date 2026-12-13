package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

import lombok.Data;

/**
 * 制卡申请 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardCreateSupplyBaseVO {
    public interface Fields {
        String id = "id";
        String merchantId = "merchant_id";
        String startNo = "start_no";
        String totalAmount = "total_amount";
        String num = "num";
        String validYear = "valid_year";
        String status = "status";
        String shenheRemarks = "shenhe_remarks";
        String giftCardIds = "gift_card_ids";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
        String remarks = "remarks";
    }

    /**
     * ---------------额外数据---------------
     */

}
