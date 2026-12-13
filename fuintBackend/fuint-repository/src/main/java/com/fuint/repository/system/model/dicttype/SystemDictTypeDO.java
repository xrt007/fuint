package com.fuint.repository.system.model.dicttype;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;

/**
 * 字典类型 DO
 *
 * @author yunchao
 */
@TableName(value = "system_dict_type", autoResultMap = true)
@KeySequence("system_dict_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class SystemDictTypeDO {

    /**
     * 字典主键
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "字典主键", required = true, example = "9999")
    private Long id;
    /**
     * 字典名称
     */
    @ApiModelProperty(value = "字典名称", required = true, example = "张三")
    private String name;
    /**
     * 字典类型
     */
    @ApiModelProperty(value = "字典类型", required = true, example = "1")
    private String type;
    /**
     * 状态:0=正常, 1=停用--字典键system_dict_type_status
     * <p>
     * 枚举 {TODO system_dict_type_status 对应的类}
     */
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_type_status", required = true, example = "1")
    private Integer status;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = false, example = "你猜")
    private String remark;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = false)
    private String creator;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    private Date createTime;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = false)
    private String updater;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    private Date updateTime;
    /**
     * 是否删除--字典键infra_boolean_string
     * <p>
     * 枚举 {TODO infra_boolean_string 对应的类}
     */
    @TableLogic(value = "0", delval = "1")
    @ApiModelProperty(value = "是否删除--字典键infra_boolean_string", required = true)
    private Boolean deleted;

    /**
     * ---------------额外数据---------------
     */


}
