package com.fuint.module.tz.controller.admin.giftcardrecharge.vo;

import lombok.Data;

/**
 * 礼品卡充值记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardRechargeBaseVO {
    public interface Fields {
        String id = "id";
        String giftCardId = "gift_card_id";
        String amount = "amount";
        String beforeAmount = "before_amount";
        String afterAmount = "after_amount";
        String remark = "remark";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
    }

    /**
     * ---------------额外数据---------------
     */

}
