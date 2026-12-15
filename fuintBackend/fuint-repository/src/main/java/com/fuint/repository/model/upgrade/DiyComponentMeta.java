package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("diy_component_meta")
public class DiyComponentMeta implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String componentType;
    private String componentName;
    private String category;
    private String iconName;
    private String defaultPropsJson;
    private String propSchemaJson;
    private Integer maxCountPerPage;
    private String minClientVersion;
    private Integer status;
    private Integer sortOrder;
}
