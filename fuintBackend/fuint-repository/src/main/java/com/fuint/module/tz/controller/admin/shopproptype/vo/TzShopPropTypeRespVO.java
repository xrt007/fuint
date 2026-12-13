package com.fuint.module.tz.controller.admin.shopproptype.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzShopPropTypeRespVO {

    @ApiModelProperty(value = "编号", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "字典名称", required = true, example = "张三")
    private String propName;

    @ApiModelProperty(value = "字典类型", required = true, example = "1")
    private String propType;

    @ApiModelProperty(value = "是否系统字典--字典键infra_boolean_int", required = true)
    private String isSys;

    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status", required = true, example = "1")
    private String status;

    @ApiModelProperty(value = "排序", required = true)
    private Integer treeSort;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    @ExcelFields({
            @ExcelField(title = "编号", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "字典名称", attrName = "propName", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "字典类型", attrName = "propType", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "是否系统字典", attrName = "isSys", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 90),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_shop_prop_type_status", sort = 120),
            @ExcelField(title = "排序", attrName = "treeSort", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "备注信息", attrName = "remarks", align = ExcelField.Align.CENTER, sort = 300),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
