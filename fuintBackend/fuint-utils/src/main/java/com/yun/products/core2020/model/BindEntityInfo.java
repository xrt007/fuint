package com.yun.products.core2020.model;


import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.github.yulichang.annotation.EntityMapping;
import com.github.yulichang.extension.mapping.mapper.MPJMappingWrapper;
import com.yun.products.core2020.annotations.Query;
import lombok.Builder;
import lombok.Data;

import java.lang.reflect.Field;
import java.util.List;

@Data
@Builder
public class BindEntityInfo {

    private Query query;

    private EntityMapping bindEntity;

    private TableInfo tableInfoJoin;

    private Field field;

    private String group;

    /**
     * 关联字段真实class
     */
    private Class<?> joinClass;

    /**
     * 关联实体class，对应数据库表
     */
    private Class<?> joinEntityClass;

    /**
     * 当前字段信息
     */
    private String thisColumn;
    /**
     * 映射属性数据库列名
     */
    private String joinColumn;

    private boolean hasCondition;

    private List<MPJMappingWrapper.Condition> conditionList;

}
