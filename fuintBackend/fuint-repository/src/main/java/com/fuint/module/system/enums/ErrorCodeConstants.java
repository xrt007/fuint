package com.fuint.module.system.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {

    // ========== 字典数据 ==========
    ErrorCode DICT_DATA_NOT_EXISTS = new ErrorCode(1_002_001_001, "字典数据不存在");
    ErrorCode DICT_DATA_IMPORT_FAIL = new ErrorCode(1_002_001_002, "字典数据导入失败， {}");
    ErrorCode DICT_TYPE_NOT_ENABLE = new ErrorCode(1_002_006_002, "字典类型不处于开启状态，不允许选择");
    ErrorCode DICT_TYPE_NAME_DUPLICATE = new ErrorCode(1_002_006_003, "已经存在该名字的字典类型");
    ErrorCode DICT_TYPE_TYPE_DUPLICATE = new ErrorCode(1_002_006_004, "已经存在该类型的字典类型");
    ErrorCode DICT_TYPE_HAS_CHILDREN = new ErrorCode(1_002_006_005, "无法删除，该字典类型还有字典数据");


    // ========== 字典类型 ==========
    ErrorCode DICT_TYPE_NOT_EXISTS = new ErrorCode(1_002_002_001, "字典类型不存在");
    ErrorCode DICT_TYPE_IMPORT_FAIL = new ErrorCode(1_002_002_002, "字典类型导入失败， {}");
    ErrorCode DICT_DATA_NOT_ENABLE = new ErrorCode(1_002_007_002, "字典数据({})不处于开启状态，不允许选择");
    ErrorCode DICT_DATA_VALUE_DUPLICATE = new ErrorCode(1_002_007_003, "已经存在该值的字典数据");

}
