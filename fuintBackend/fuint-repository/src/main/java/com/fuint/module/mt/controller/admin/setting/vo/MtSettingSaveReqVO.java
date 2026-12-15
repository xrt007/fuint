package com.fuint.module.mt.controller.admin.setting.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class MtSettingSaveReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "商户ID", required = false)
    private Integer merchantId;

    @ApiModelProperty(value = "店铺ID", required = false)
    private Integer storeId;

    @NotEmpty(message = "类型不能为空")
    @ApiModelProperty(value = "类型", required = true)
    private String type;

    @ApiModelProperty(value = "配置项", required = true)
    private String name;

    @NotEmpty(message = "配置值不能为空")
    @ApiModelProperty(value = "配置值", required = true)
    private String value;

    @ApiModelProperty(value = "配置说明", required = false)
    private String description;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "状态 A启用；D禁用", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */


}
