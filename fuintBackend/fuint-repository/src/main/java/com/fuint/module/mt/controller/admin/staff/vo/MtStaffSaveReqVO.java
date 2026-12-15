package com.fuint.module.mt.controller.admin.staff.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotEmpty;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class MtStaffSaveReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer merchantId;

    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Integer storeId;

    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private Integer userId;

    @ApiModelProperty(value = "员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category", required = false)
    private Integer category;

    @NotEmpty(message = "手机号码不能为空")
    @ApiModelProperty(value = "手机号码", required = true)
    private String mobile;

    @ApiModelProperty(value = "真实姓名", required = false)
    private String realName;

    @ApiModelProperty(value = "微信号", required = false)
    private String wechat;

    @ApiModelProperty(value = "审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status", required = false)
    private String auditedStatus;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "审核时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date auditedTime;

    @ApiModelProperty(value = "备注", required = false)
    private String description;

    /**
     * ---------------额外数据---------------
     */


}
