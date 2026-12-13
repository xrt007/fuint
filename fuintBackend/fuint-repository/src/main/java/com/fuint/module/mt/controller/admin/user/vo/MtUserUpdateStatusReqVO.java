package com.fuint.module.mt.controller.admin.user.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MtUserUpdateStatusReqVO {

    @ApiModelProperty(value = "会员ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "可选，批量id更新，会员ID", required = false)
    private List<Integer> ids;

    @ApiModelProperty(value = "可选更新参数，是否员工--字典键infra_boolean_int", required = false)
    private String isStaff;

    @ApiModelProperty(value = "可选更新参数，状态，A：激活；N：禁用；D：删除", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */

}
