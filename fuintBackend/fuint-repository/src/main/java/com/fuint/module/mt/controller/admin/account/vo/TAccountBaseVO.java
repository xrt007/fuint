package com.fuint.module.mt.controller.admin.account.vo;

import lombok.Data;

/**
 * t_account Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TAccountBaseVO {
    public interface Fields {
        String acctId = "acct_id";
        String accountKey = "account_key";
        String accountName = "account_name";
        String password = "password";
        String accountStatus = "account_status";
        String isActive = "is_active";
        String createDate = "create_date";
        String modifyDate = "modify_date";
        String salt = "salt";
        String roleIds = "role_ids";
        String locked = "locked";
        String ownerId = "owner_id";
        String realName = "real_name";
        String merchantId = "merchant_id";
        String storeId = "store_id";
        String staffId = "staff_id";
    }

    /**
     * ---------------额外数据---------------
     */

}
