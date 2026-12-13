package com.fuint.module.mt.controller.admin.merchant.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class MtMerchantRespVO {

    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "类型，restaurant：餐饮；retail：零售；service：服务；other：其他", required = false, example = "1")
    private String type;

    @ApiModelProperty(value = "logo", required = false)
    private String logo;

    @ApiModelProperty(value = "商户号", required = true)
    private String no;

    @ApiModelProperty(value = "商户名称", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;

    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;

    @ApiModelProperty(value = "联系地址", required = false)
    private String address;

    @ApiModelProperty(value = "微信小程序appId", required = false, example = "9999")
    private String wxAppId;

    @ApiModelProperty(value = "微信小程序秘钥", required = false)
    private String wxAppSecret;

    @ApiModelProperty(value = "微信公众号appId", required = false, example = "9999")
    private String wxOfficialAppId;

    @ApiModelProperty(value = "微信公众号秘钥", required = false)
    private String wxOfficialAppSecret;

    @ApiModelProperty(value = "备注信息", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "状态，A：有效/启用；D：无效", required = false, example = "1")
    private String status;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    @ExcelFields({
            @ExcelField(title = "自增ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "类型，restaurant", attrName = "type", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "logo", attrName = "logo", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "商户号", attrName = "no", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "商户名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "联系人姓名", attrName = "contact", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "联系电话", attrName = "phone", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "联系地址", attrName = "address", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "微信小程序appId", attrName = "wxAppId", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "微信小程序秘钥", attrName = "wxAppSecret", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "微信公众号appId", attrName = "wxOfficialAppId", align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "微信公众号秘钥", attrName = "wxOfficialAppSecret", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "备注信息", attrName = "description", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "状态，A", attrName = "status", align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "最后操作人", attrName = "operator", align = ExcelField.Align.CENTER, sort = 480),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
