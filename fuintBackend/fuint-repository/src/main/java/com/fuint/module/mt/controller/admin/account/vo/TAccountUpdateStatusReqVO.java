package com.fuint.module.mt.controller.admin.account.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TAccountUpdateStatusReqVO {

    @ApiModelProperty(value = "主键id", required = true)
    private Integer acctId;

    @ApiModelProperty(value = "可选，批量id更新，主键id", required = false)
    private List<Integer> acctIds;

    @ApiModelProperty(value = "可选更新参数，0 无效 1 有效", required = false)
    private Integer accountStatus;

    @ApiModelProperty(value = "可选更新参数，是否禁用--字典键infra_boolean_int", required = false)
    private Integer locked;

    /**
     * ---------------额外数据---------------
     */

}
