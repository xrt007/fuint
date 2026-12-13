package com.fuint.module.tz.controller.admin.shoppropbind.vo;

import lombok.Data;

/**
 * 商家属性绑定 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzShopPropBindBaseVO {
    public interface Fields {
        String id = "id";
        String propType = "prop_type";
        String propName = "prop_name";
        String storeId = "store_id";
        String createTime = "create_time";
    }

    /**
     * ---------------额外数据---------------
     */

}
