package com.fuint.module.tz.controller.admin.giftcardprod.vo;

import lombok.Data;

/**
 * 礼品卡商品关联信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardProdBaseVO {
    public interface Fields {
        String giftCardProdId = "gift_card_prod_id";
        String giftCardId = "gift_card_id";
        String prodId = "prod_id";
    }

    /**
     * ---------------额外数据---------------
     */

}
