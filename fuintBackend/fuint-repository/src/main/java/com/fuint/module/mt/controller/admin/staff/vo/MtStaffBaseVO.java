package com.fuint.module.mt.controller.admin.staff.vo;

import lombok.Data;

/**
 * 店铺员工 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtStaffBaseVO {
    public interface Fields {
        String id = "ID";
        String merchantId = "MERCHANT_ID";
        String storeId = "STORE_ID";
        String userId = "USER_ID";
        String category = "CATEGORY";
        String mobile = "MOBILE";
        String realName = "REAL_NAME";
        String wechat = "WECHAT";
        String createTime = "CREATE_TIME";
        String updateTime = "UPDATE_TIME";
        String auditedStatus = "AUDITED_STATUS";
        String auditedTime = "AUDITED_TIME";
        String description = "DESCRIPTION";
    }

    /**
     * ---------------额外数据---------------
     */

}
