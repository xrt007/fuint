package com.fuint.module.mt.controller.admin.merchant.vo;

import lombok.Data;

/**
 * 商户 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtMerchantBaseVO {
    public interface Fields {
        String id = "ID";
        String type = "TYPE";
        String logo = "LOGO";
        String no = "NO";
        String name = "NAME";
        String contact = "CONTACT";
        String phone = "PHONE";
        String address = "ADDRESS";
        String wxAppId = "WX_APP_ID";
        String wxAppSecret = "WX_APP_SECRET";
        String wxOfficialAppId = "WX_OFFICIAL_APP_ID";
        String wxOfficialAppSecret = "WX_OFFICIAL_APP_SECRET";
        String description = "DESCRIPTION";
        String createTime = "CREATE_TIME";
        String updateTime = "UPDATE_TIME";
        String status = "STATUS";
        String operator = "OPERATOR";
    }

    /**
     * ---------------额外数据---------------
     */

}
