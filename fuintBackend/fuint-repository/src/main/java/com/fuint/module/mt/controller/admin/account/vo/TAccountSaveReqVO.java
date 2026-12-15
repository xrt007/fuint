package com.fuint.module.mt.controller.admin.account.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TAccountSaveReqVO {

    @ApiModelProperty(value = "主键id", required = true)
    private Integer acctId;

    @NotEmpty(message = "账户编码不能为空")
    @ApiModelProperty(value = "账户编码", required = true)
    private String accountKey;

    @NotEmpty(message = "账户名称不能为空")
    @ApiModelProperty(value = "账户名称", required = true)
    private String accountName;

    @NotEmpty(message = "密码不能为空")
    @ApiModelProperty(value = "密码", required = true)
    private String password;

    @NotNull(message = "0 无效 1 有效不能为空")
    @ApiModelProperty(value = "0 无效 1 有效", required = true)
    private Integer accountStatus;

    @NotNull(message = "0 未激活 1已激活不能为空")
    @ApiModelProperty(value = "0 未激活 1已激活", required = true)
    private Integer isActive;

    @NotNull(message = "修改时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "修改时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = true)
    private Date modifyDate;

    @NotEmpty(message = "随机码不能为空")
    @ApiModelProperty(value = "随机码", required = true)
    private String salt;

    @ApiModelProperty(value = "角色ID", required = false)
    private String roleIds;

    @NotNull(message = "是否禁用不能为空")
    @ApiModelProperty(value = "是否禁用--字典键infra_boolean_int", required = true)
    private Integer locked;

    @ApiModelProperty(value = "所属平台", required = false)
    private Integer ownerId;

    @ApiModelProperty(value = "姓名", required = false)
    private String realName;

    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;

    @ApiModelProperty(value = "关联员工ID", required = false)
    private Integer staffId;

    /**
     * ---------------额外数据---------------
     */


}
