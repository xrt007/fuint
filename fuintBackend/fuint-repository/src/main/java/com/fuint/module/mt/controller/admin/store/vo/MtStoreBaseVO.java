package com.fuint.module.mt.controller.admin.store.vo;

import lombok.Data;

/**
 * 店铺 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtStoreBaseVO {
    public interface Fields {
        String id = "ID";
        String merchantId = "MERCHANT_ID";
        String name = "NAME";
        String qrCode = "QR_CODE";
        String logo = "LOGO";
        String isDefault = "IS_DEFAULT";
        String contact = "CONTACT";
        String wxMchId = "WX_MCH_ID";
        String wxSpMchId = "wx_sp_mch_id";
        String wxSpAppId = "wx_sp_app_id";
        String wxApiV2 = "WX_API_V2";
        String wxCertPath = "WX_CERT_PATH";
        String alipayAppId = "ALIPAY_APP_ID";
        String alipayPrivateKey = "ALIPAY_PRIVATE_KEY";
        String alipayPublicKey = "ALIPAY_PUBLIC_KEY";
        String phone = "PHONE";
        String address = "ADDRESS";
        String latitude = "LATITUDE";
        String longitude = "LONGITUDE";
        String distance = "DISTANCE";
        String hours = "HOURS";
        String license = "LICENSE";
        String creditCode = "CREDIT_CODE";
        String bankName = "BANK_NAME";
        String bankCardName = "BANK_CARD_NAME";
        String bankCardNo = "BANK_CARD_NO";
        String bankNo = "bank_no";
        String description = "DESCRIPTION";
        String createTime = "CREATE_TIME";
        String updateTime = "UPDATE_TIME";
        String status = "STATUS";
        String operator = "OPERATOR";
        String giftCardGroupId = "gift_card_group_id";
        String giftCardOpenFlag = "gift_card_open_flag";
        String shopProps = "shop_props";
    }

    /**
     * ---------------额外数据---------------
     */

}
