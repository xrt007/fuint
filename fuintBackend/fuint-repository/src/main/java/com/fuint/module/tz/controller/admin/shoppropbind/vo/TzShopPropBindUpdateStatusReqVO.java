package com.fuint.module.tz.controller.admin.shoppropbind.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzShopPropBindUpdateStatusReqVO {

    @ApiModelProperty(value = "主键", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，主键", required = false)
    private List<Long> ids;

    /**
     * ---------------额外数据---------------
     */

}
