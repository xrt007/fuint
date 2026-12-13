package com.fuint.module.mt.controller.admin.user.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class MtUserSaveReqVO {

    @ApiModelProperty(value = "会员ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "手机号码", required = false)
    private String mobile;

    @ApiModelProperty(value = "分组ID", required = false)
    private Integer groupId;

    @ApiModelProperty(value = "会员号", required = false)
    private String userNo;

    @ApiModelProperty(value = "头像", required = false)
    private String avatar;

    @ApiModelProperty(value = "称呼", required = false)
    private String name;

    @ApiModelProperty(value = "微信open_id", required = false)
    private String openId;

    @ApiModelProperty(value = "证件号码", required = false)
    private String idcard;

    @ApiModelProperty(value = "等级ID", required = false)
    private String gradeId;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "会员开始时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date startTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "会员结束时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date endTime;

    @ApiModelProperty(value = "余额", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal balance;

    @ApiModelProperty(value = "积分", required = false)
    private Integer point;

    @ApiModelProperty(value = "性别 1男；0女", required = false)
    private Integer sex;

    @ApiModelProperty(value = "出生日期", required = false)
    private String birthday;

    @ApiModelProperty(value = "车牌号", required = false)
    private String carNo;

    @ApiModelProperty(value = "来源渠道", required = false)
    private String source;

    @ApiModelProperty(value = "密码", required = false)
    private String password;

    @ApiModelProperty(value = "salt", required = false)
    private String salt;

    @ApiModelProperty(value = "地址", required = false)
    private String address;

    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;

    @ApiModelProperty(value = "是否员工--字典键infra_boolean_int", required = false)
    private String isStaff;

    @ApiModelProperty(value = "状态，A：激活；N：禁用；D：删除", required = false)
    private String status;

    @ApiModelProperty(value = "备注信息", required = false)
    private String description;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    /**
     * ---------------额外数据---------------
     */


}
