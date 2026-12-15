package com.fuint.module.tz.controller.admin.shopproptype.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Data
public class TzShopPropTypeSaveReqVO {

    @ApiModelProperty(value = "编号", required = true)
    private Long id;

    @NotEmpty(message = "字典名称不能为空")
    @ApiModelProperty(value = "字典名称", required = true)
    private String propName;

    @NotEmpty(message = "字典类型不能为空")
    @ApiModelProperty(value = "字典类型", required = true)
    private String propType;

    @NotEmpty(message = "是否系统字典不能为空")
    @ApiModelProperty(value = "是否系统字典--字典键infra_boolean_int", required = true)
    private String isSys;

    // @NotEmpty(message = "状态不能为空")
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status", required = true)
    private String status;

    @NotNull(message = "排序不能为空")
    @ApiModelProperty(value = "排序", required = true)
    private Integer treeSort;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
