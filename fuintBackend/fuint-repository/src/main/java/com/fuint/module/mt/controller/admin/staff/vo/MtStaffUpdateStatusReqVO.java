package com.fuint.module.mt.controller.admin.staff.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MtStaffUpdateStatusReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "可选，批量id更新，自增ID", required = false)
    private List<Integer> ids;

    @ApiModelProperty(value = "可选更新参数，员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category", required = false)
    private Integer category;

    @ApiModelProperty(value = "可选更新参数，审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status", required = false)
    private String auditedStatus;

    /**
     * ---------------额外数据---------------
     */

}
