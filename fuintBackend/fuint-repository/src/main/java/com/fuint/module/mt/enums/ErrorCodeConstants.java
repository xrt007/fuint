
package com.fuint.module.mt.enums;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
public interface ErrorCodeConstants {

    // ========== 商品 ==========
    ErrorCode GOODS_NOT_EXISTS = new ErrorCode(1_003_022_001, "商品不存在");
    ErrorCode GOODS_IMPORT_FAIL = new ErrorCode(1_003_022_002, "商品导入失败， {}");


    // ========== 商户 ==========
    ErrorCode MERCHANT_NOT_EXISTS = new ErrorCode(1_003_026_001, "商户不存在");
    ErrorCode MERCHANT_IMPORT_FAIL = new ErrorCode(1_003_026_002, "商户导入失败， {}");


    // ========== 店铺员工 ==========
    ErrorCode STAFF_NOT_EXISTS = new ErrorCode(1_003_043_001, "店铺员工不存在");
    ErrorCode STAFF_IMPORT_FAIL = new ErrorCode(1_003_043_002, "店铺员工导入失败， {}");


    // ========== 店铺 ==========
    ErrorCode STORE_NOT_EXISTS = new ErrorCode(1_003_046_001, "店铺不存在");
    ErrorCode STORE_IMPORT_FAIL = new ErrorCode(1_003_046_002, "店铺导入失败， {}");


    // ========== 会员个人信息 ==========
    ErrorCode USER_NOT_EXISTS = new ErrorCode(1_003_047_001, "会员个人信息不存在");
    ErrorCode USER_IMPORT_FAIL = new ErrorCode(1_003_047_002, "会员个人信息导入失败， {}");


    // ========== t_account ==========
    ErrorCode T_ACCOUNT_NOT_EXISTS = new ErrorCode(1_003_053_001, "t_account不存在");
    ErrorCode T_ACCOUNT_IMPORT_FAIL = new ErrorCode(1_003_053_002, "t_account导入失败， {}");

    // ========== 全局设置 ==========
    ErrorCode SETTING_NOT_EXISTS = new ErrorCode(1_004_038_001, "全局设置不存在");
    ErrorCode SETTING_IMPORT_FAIL = new ErrorCode(1_004_038_002, "全局设置导入失败， {}");

}
