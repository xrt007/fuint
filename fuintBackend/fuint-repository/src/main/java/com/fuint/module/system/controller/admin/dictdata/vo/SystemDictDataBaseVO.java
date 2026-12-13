package com.fuint.module.system.controller.admin.dictdata.vo;

import lombok.Data;

/**
 * 字典数据 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SystemDictDataBaseVO {
    public interface Fields {
        String id = "id";
        String parentCode = "parent_code";
        String parentCodes = "parent_codes";
        String treeSort = "tree_sort";
        String treeSorts = "tree_sorts";
        String treeLeaf = "tree_leaf";
        String treeLevel = "tree_level";
        String treeNames = "tree_names";
        String label = "label";
        String value = "value";
        String dictType = "dict_type";
        String status = "status";
        String colorType = "color_type";
        String cssClass = "css_class";
        String remark = "remark";
        String creator = "creator";
        String createTime = "create_time";
        String updater = "updater";
        String updateTime = "update_time";
        String deleted = "deleted";
    }

    /**
     * ---------------额外数据---------------
     */

}
