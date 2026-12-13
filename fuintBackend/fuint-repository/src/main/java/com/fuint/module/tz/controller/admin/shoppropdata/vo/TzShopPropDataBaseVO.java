package com.fuint.module.tz.controller.admin.shoppropdata.vo;

import lombok.Data;

/**
 * 店铺属性内容 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzShopPropDataBaseVO {
    public interface Fields {
        String propId = "prop_id";
        String treeSort = "tree_sort";
        String propLabel = "prop_label";
        String propValue = "prop_value";
        String propType = "prop_type";
        String isSys = "is_sys";
        String description = "description";
        String iconUrl = "icon_url";
        String adFlag = "ad_flag";
        String indexShow = "index_show";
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
