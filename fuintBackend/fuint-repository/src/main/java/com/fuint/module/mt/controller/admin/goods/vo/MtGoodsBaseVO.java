package com.fuint.module.mt.controller.admin.goods.vo;

import lombok.Data;

/**
 * 商品 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtGoodsBaseVO {
    public interface Fields {
        String id = "ID";
        String type = "TYPE";
        String merchantId = "MERCHANT_ID";
        String storeId = "STORE_ID";
        String name = "NAME";
        String cateId = "CATE_ID";
        String goodsNo = "GOODS_NO";
        String isSingleSpec = "IS_SINGLE_SPEC";
        String logo = "LOGO";
        String images = "IMAGES";
        String price = "PRICE";
        String linePrice = "LINE_PRICE";
        String stock = "STOCK";
        String weight = "WEIGHT";
        String couponIds = "COUPON_IDS";
        String serviceTime = "SERVICE_TIME";
        String initSale = "INIT_SALE";
        String salePoint = "SALE_POINT";
        String canUsePoint = "CAN_USE_POINT";
        String isMemberDiscount = "IS_MEMBER_DISCOUNT";
        String sort = "SORT";
        String description = "DESCRIPTION";
        String createTime = "CREATE_TIME";
        String updateTime = "UPDATE_TIME";
        String operator = "OPERATOR";
        String status = "STATUS";
    }

    /**
     * ---------------额外数据---------------
     */

}
