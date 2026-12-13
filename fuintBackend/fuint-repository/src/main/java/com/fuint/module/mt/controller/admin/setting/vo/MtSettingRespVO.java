package com.fuint.module.mt.controller.admin.setting.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class MtSettingRespVO {

    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "商户ID", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "店铺ID", required = false, example = "9999")
    private Integer storeId;

    @ApiModelProperty(value = "类型", required = true, example = "1")
    private String type;

    @ApiModelProperty(value = "配置项", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "配置值", required = true)
    private String value;

    @ApiModelProperty(value = "配置说明", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "状态 A启用；D禁用", required = false, example = "1")
    private String status;


    @ExcelFields({
            @ExcelField(title = "自增ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "商户ID", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "店铺ID", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "类型", attrName = "type", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "配置项", attrName = "name", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "配置值", attrName = "value", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "配置说明", attrName = "description", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "最后操作人", attrName = "operator", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "状态 A启用；D禁用", attrName = "status", align = ExcelField.Align.CENTER, sort = 300),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
