package com.fuint.module.mt.controller.admin.setting.vo;

import lombok.Data;

/**
 * 全局设置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtSettingBaseVO {
    public interface Fields {
        String id = "ID";
        String merchantId = "MERCHANT_ID";
        String storeId = "STORE_ID";
        String type = "TYPE";
        String name = "NAME";
        String value = "VALUE";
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
