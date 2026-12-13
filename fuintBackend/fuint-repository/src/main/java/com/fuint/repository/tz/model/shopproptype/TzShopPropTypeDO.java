package com.fuint.repository.tz.model.shopproptype;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;

/**
 * 店铺属性 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_shop_prop_type", autoResultMap = true)
@KeySequence("tz_shop_prop_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzShopPropTypeDO {

    /**
     * 编号
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "编号", required = true, example = "9999")
    private Long id;
    /**
     * 字典名称
     */
    @ApiModelProperty(value = "字典名称", required = true, example = "张三")
    private String propName;
    /**
     * 字典类型
     */
    @ApiModelProperty(value = "字典类型", required = true, example = "1")
    private String propType;
    /**
     * 是否系统字典--字典键infra_boolean_int
     * <p>
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "是否系统字典--字典键infra_boolean_int", required = true)
    private String isSys;
    /**
     * 状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status
     * <p>
     * 枚举 {TODO tz_shop_prop_type_status 对应的类}
     */
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status", required = true, example = "1")
    private String status;
    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = true)
    private Integer treeSort;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = true)
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    @TableField(fill = FieldFill.INSERT)
    private Date createDate;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private String updateBy;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private Date updateDate;
    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
