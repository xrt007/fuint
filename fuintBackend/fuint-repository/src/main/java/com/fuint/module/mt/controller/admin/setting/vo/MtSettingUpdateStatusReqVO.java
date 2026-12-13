package com.fuint.module.mt.controller.admin.setting.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MtSettingUpdateStatusReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "可选，批量id更新，自增ID", required = false)
    private List<Integer> ids;

    @ApiModelProperty(value = "可选更新参数，状态 A启用；D禁用", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */

}
