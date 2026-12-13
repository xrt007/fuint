package com.fuint.module.system.controller.admin.dicttype.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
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
public class SystemDictTypeRespVO {

    @ApiModelProperty(value = "字典主键", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "字典名称", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "字典类型", required = true, example = "1")
    private String type;

    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_type_status", required = true, example = "1")
    @DictFormat("system_dict_type_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @ApiModelProperty(value = "备注", required = false, example = "你猜")
    private String remark;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;


    @ExcelFields({
            @ExcelField(title = "字典主键", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "字典名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "字典类型", attrName = "type", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "system_dict_type_status", sort = 90),
            @ExcelField(title = "备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "创建者", attrName = "creator", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "更新者", attrName = "updater", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 240),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
