package com.fuint.module.tz.enums;


import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {


    // ========== 礼品卡 ==========
    ErrorCode GIFT_CARD_NOT_EXISTS = new ErrorCode(1_002_001_001, "礼品卡不存在");
    ErrorCode GIFT_CARD_IMPORT_FAIL = new ErrorCode(1_002_001_002, "礼品卡导入失败， {}");


    // ========== 制卡申请 ==========
    ErrorCode GIFT_CARD_CREATE_SUPPLY_NOT_EXISTS = new ErrorCode(1_002_002_001, "制卡申请不存在");
    ErrorCode GIFT_CARD_CREATE_SUPPLY_IMPORT_FAIL = new ErrorCode(1_002_002_002, "制卡申请导入失败， {}");


    // ========== 礼品卡分组 ==========
    ErrorCode GIFT_CARD_GROUP_NOT_EXISTS = new ErrorCode(1_002_003_001, "礼品卡分组不存在");
    ErrorCode GIFT_CARD_GROUP_IMPORT_FAIL = new ErrorCode(1_002_003_002, "礼品卡分组导入失败， {}");


    // ========== 礼品卡商品关联信息 ==========
    ErrorCode GIFT_CARD_PROD_NOT_EXISTS = new ErrorCode(1_002_004_001, "礼品卡商品关联信息不存在");
    ErrorCode GIFT_CARD_PROD_IMPORT_FAIL = new ErrorCode(1_002_004_002, "礼品卡商品关联信息导入失败， {}");


    // ========== 礼品卡充值记录 ==========
    ErrorCode GIFT_CARD_RECHARGE_NOT_EXISTS = new ErrorCode(1_002_005_001, "礼品卡充值记录不存在");
    ErrorCode GIFT_CARD_RECHARGE_IMPORT_FAIL = new ErrorCode(1_002_005_002, "礼品卡充值记录导入失败， {}");


    // ========== 礼品卡回收 ==========
    ErrorCode GIFT_CARD_RECYCLING_NOT_EXISTS = new ErrorCode(1_002_006_001, "礼品卡回收不存在");
    ErrorCode GIFT_CARD_RECYCLING_IMPORT_FAIL = new ErrorCode(1_002_006_002, "礼品卡回收导入失败， {}");


    // ========== 礼品卡使用记录 ==========
    ErrorCode GIFT_CARD_USE_RECORD_NOT_EXISTS = new ErrorCode(1_002_007_001, "礼品卡使用记录不存在");
    ErrorCode GIFT_CARD_USE_RECORD_IMPORT_FAIL = new ErrorCode(1_002_007_002, "礼品卡使用记录导入失败， {}");


    // ========== 礼品卡付款记录 ==========
    ErrorCode GIFT_CARD_USE_RECORD_PAY_NOT_EXISTS = new ErrorCode(1_002_008_001, "礼品卡付款记录不存在");
    ErrorCode GIFT_CARD_USE_RECORD_PAY_IMPORT_FAIL = new ErrorCode(1_002_008_002, "礼品卡付款记录导入失败， {}");


    // ========== 专用卡管理 ==========
    ErrorCode GIFT_CARD_WORK_FLOW_NOT_EXISTS = new ErrorCode(1_002_009_001, "专用卡管理不存在");
    ErrorCode GIFT_CARD_WORK_FLOW_IMPORT_FAIL = new ErrorCode(1_002_009_002, "专用卡管理导入失败， {}");


    // ========== 商家属性绑定 ==========
    ErrorCode SHOP_PROP_BIND_NOT_EXISTS = new ErrorCode(1_003_010_001, "商家属性绑定不存在");
    ErrorCode SHOP_PROP_BIND_IMPORT_FAIL = new ErrorCode(1_003_010_002, "商家属性绑定导入失败， {}");

    // ========== 店铺属性内容 ==========
    ErrorCode SHOP_PROP_DATA_NOT_EXISTS = new ErrorCode(1_003_011_001, "店铺属性内容不存在");
    ErrorCode SHOP_PROP_DATA_IMPORT_FAIL = new ErrorCode(1_003_011_002, "店铺属性内容导入失败， {}");

    // ========== 店铺属性 ==========
    ErrorCode SHOP_PROP_TYPE_NOT_EXISTS = new ErrorCode(1_003_012_001, "店铺属性不存在");
    ErrorCode SHOP_PROP_TYPE_IMPORT_FAIL = new ErrorCode(1_003_012_002, "店铺属性导入失败， {}");

}
