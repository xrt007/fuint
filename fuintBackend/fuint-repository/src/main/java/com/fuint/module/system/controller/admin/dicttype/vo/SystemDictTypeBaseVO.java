package com.fuint.module.system.controller.admin.dicttype.vo;

import lombok.Data;

/**
 * 字典类型 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SystemDictTypeBaseVO {
    public interface Fields {
        String id = "id";
        String name = "name";
        String type = "type";
        String status = "status";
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
