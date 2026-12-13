package com.fuint.module.mt.controller.admin.goods.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MtGoodsUpdateStatusReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "可选，批量id更新，自增ID", required = false)
    private List<Integer> ids;

    @ApiModelProperty(value = "可选更新参数，是否单规格--字典键infra_boolean_int", required = false)
    private String isSingleSpec;

    @ApiModelProperty(value = "可选更新参数，会员是否有折扣--字典键infra_boolean_int", required = false)
    private String isMemberDiscount;

    @ApiModelProperty(value = "可选更新参数，A：正常；D：删除", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */

}
