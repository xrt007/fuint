package com.fuint.module.tz.controller.admin.giftcardworkflow.vo;

import lombok.Data;

/**
 * 专用卡管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardWorkFlowBaseVO {
    public interface Fields {
        String id = "id";
        String name = "name";
        String shopIds = "shop_ids";
        String giftCardIds = "gift_card_ids";
        String companyName = "company_name";
        String businessLicensePic = "business_license_pic";
        String concatName = "concat_name";
        String concatMobile = "concat_mobile";
        String type = "type";
        String status = "status";
        String shenheRemarks = "shenhe_remarks";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
        String remarks = "remarks";
        String groupId = "group_id";
        String merchantId = "merchant_id";
        String merchantNo = "merchant_no";
    }

    /**
     * ---------------额外数据---------------
     */

}
