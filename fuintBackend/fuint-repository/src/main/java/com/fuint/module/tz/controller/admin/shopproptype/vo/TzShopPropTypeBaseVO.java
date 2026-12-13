package com.fuint.module.tz.controller.admin.shopproptype.vo;

import lombok.Data;

/**
 * 店铺属性 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzShopPropTypeBaseVO {
    public interface Fields {
        String id = "id";
        String propName = "prop_name";
        String propType = "prop_type";
        String isSys = "is_sys";
        String status = "status";
        String treeSort = "tree_sort";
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
