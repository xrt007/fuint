package com.fuint.module.system.controller.admin.dicttype.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class SystemDictTypeSaveReqVO {

    @ApiModelProperty(value = "字典主键", required = true)
    private Long id;

    @NotEmpty(message = "字典名称不能为空")
    @ApiModelProperty(value = "字典名称", required = true)
    private String name;

    @NotEmpty(message = "字典类型不能为空")
    @ApiModelProperty(value = "字典类型", required = true)
    private String type;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_type_status", required = true)
    private Integer status;

    @ApiModelProperty(value = "备注", required = false)
    private String remark;

    /**
     * ---------------额外数据---------------
     */


}
