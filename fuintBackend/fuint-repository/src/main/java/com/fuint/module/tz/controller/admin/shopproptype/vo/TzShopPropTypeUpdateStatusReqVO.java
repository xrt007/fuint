package com.fuint.module.tz.controller.admin.shopproptype.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzShopPropTypeUpdateStatusReqVO {

    @ApiModelProperty(value = "编号", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，编号", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，是否系统字典--字典键infra_boolean_int", required = false)
    private String isSys;

    @ApiModelProperty(value = "可选更新参数，状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */

}
