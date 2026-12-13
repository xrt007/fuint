package com.fuint.module.mt.controller.admin.user.vo;

import lombok.Data;

/**
 * 会员个人信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MtUserBaseVO {
    public interface Fields {
        String id = "ID";
        String mobile = "MOBILE";
        String groupId = "GROUP_ID";
        String userNo = "USER_NO";
        String avatar = "AVATAR";
        String name = "NAME";
        String openId = "OPEN_ID";
        String idcard = "IDCARD";
        String gradeId = "GRADE_ID";
        String startTime = "START_TIME";
        String endTime = "END_TIME";
        String balance = "BALANCE";
        String point = "POINT";
        String sex = "SEX";
        String birthday = "BIRTHDAY";
        String carNo = "CAR_NO";
        String source = "SOURCE";
        String password = "PASSWORD";
        String salt = "SALT";
        String address = "ADDRESS";
        String merchantId = "MERCHANT_ID";
        String storeId = "STORE_ID";
        String isStaff = "IS_STAFF";
        String createTime = "CREATE_TIME";
        String updateTime = "UPDATE_TIME";
        String status = "STATUS";
        String description = "DESCRIPTION";
        String operator = "OPERATOR";
    }

    /**
     * ---------------额外数据---------------
     */

}
