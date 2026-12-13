package com.fuint.module.tz.controller.admin.giftcardgroup.vo;

import lombok.Data;

/**
 * 礼品卡分组 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardGroupBaseVO {
    public interface Fields {
        String id = "id";
        String name = "name";
        String companyName = "company_name";
        String businessLicensePic = "business_license_pic";
        String concatName = "concat_name";
        String concatMobile = "concat_mobile";
        String status = "status";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
        String remarks = "remarks";
    }

    /**
     * ---------------额外数据---------------
     */

}
