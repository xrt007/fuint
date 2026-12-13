package com.fuint.module.tz.controller.admin.shoppropbind.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TzShopPropBindSaveReqVO {

    @ApiModelProperty(value = "主键", required = true)
    private Long id;

    @ApiModelProperty(value = "属性类型--从/tz/shopPropType/list或者/page关联查询", required = false)
    private String propType;

    @ApiModelProperty(value = "属性名称--从/tz/shopPropData/list或者/page关联查询", required = false)
    private String propName;

    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;

    /**
     * ---------------额外数据---------------
     */


}
