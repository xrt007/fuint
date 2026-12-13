package com.fuint.module.mt.controller.admin.user.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class MtUserRespVO {

    @ApiModelProperty(value = "会员ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "手机号码", required = false)
    private String mobile;

    @ApiModelProperty(value = "分组ID", required = false, example = "9999")
    private Integer groupId;

    @ApiModelProperty(value = "会员号", required = false)
    private String userNo;

    @ApiModelProperty(value = "头像", required = false)
    private String avatar;

    @ApiModelProperty(value = "称呼", required = false, example = "张三")
    private String name;

    @ApiModelProperty(value = "微信open_id", required = false, example = "9999")
    private String openId;

    @ApiModelProperty(value = "证件号码", required = false)
    private String idcard;

    @ApiModelProperty(value = "等级ID", required = false, example = "9999")
    private String gradeId;

    @ApiModelProperty(value = "会员开始时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date startTime;

    @ApiModelProperty(value = "会员结束时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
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

    @ApiModelProperty(value = "所属商户ID", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false, example = "9999")
    private Integer storeId;

    @ApiModelProperty(value = "是否员工--字典键infra_boolean_int", required = false)
    @DictFormat("infra_boolean_int") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String isStaff;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "状态，A：激活；N：禁用；D：删除", required = false, example = "1")
    private String status;

    @ApiModelProperty(value = "备注信息", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    @ExcelFields({
            @ExcelField(title = "会员ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "手机号码", attrName = "mobile", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "分组ID", attrName = "groupId", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "会员号", attrName = "userNo", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "头像", attrName = "avatar", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "称呼", attrName = "name", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "微信open_id", attrName = "openId", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "证件号码", attrName = "idcard", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "等级ID", attrName = "gradeId", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "会员开始时间", attrName = "startTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "会员结束时间", attrName = "endTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "余额", attrName = "balance", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "积分", attrName = "point", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "性别 1男；0女", attrName = "sex", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "出生日期", attrName = "birthday", align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "车牌号", attrName = "carNo", align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "来源渠道", attrName = "source", align = ExcelField.Align.CENTER, sort = 480),
            @ExcelField(title = "密码", attrName = "password", align = ExcelField.Align.CENTER, sort = 510),
            @ExcelField(title = "salt", attrName = "salt", align = ExcelField.Align.CENTER, sort = 540),
            @ExcelField(title = "地址", attrName = "address", align = ExcelField.Align.CENTER, sort = 570),
            @ExcelField(title = "所属商户ID", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 600),
            @ExcelField(title = "所属店铺ID", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 630),
            @ExcelField(title = "是否员工", attrName = "isStaff", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 660),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 690),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 720),
            @ExcelField(title = "状态，A", attrName = "status", align = ExcelField.Align.CENTER, sort = 750),
            @ExcelField(title = "备注信息", attrName = "description", align = ExcelField.Align.CENTER, sort = 780),
            @ExcelField(title = "最后操作人", attrName = "operator", align = ExcelField.Align.CENTER, sort = 810),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
