package com.fuint.module.system.controller.admin.dictdata.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class SystemDictDataRespVO {

    @ApiModelProperty(value = "字典编码", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "父级编号", required = false)
    private Long parentCode;

    @ApiModelProperty(value = "所有父级编号", required = false)
    private String parentCodes;

    @ApiModelProperty(value = "排序号（升序）", required = false)
    private Integer treeSort;

    @ApiModelProperty(value = "所有排序号", required = false)
    private String treeSorts;

    @ApiModelProperty(value = "是否最末级--字典键infra_boolean_int", required = false)
    @DictFormat("infra_boolean_int") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String treeLeaf;

    @ApiModelProperty(value = "层次级别", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal treeLevel;

    @ApiModelProperty(value = "全节点名", required = false)
    private String treeNames;

    @ApiModelProperty(value = "字典标签", required = true)
    private String label;

    @ApiModelProperty(value = "字典键值", required = true)
    private String value;

    @ApiModelProperty(value = "字典类型:外键system_dict_type.type.name.one2many.left", required = true, example = "1")
    private String dictType;

    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_data_status", required = true, example = "1")
    @DictFormat("system_dict_data_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @ApiModelProperty(value = "颜色类型", required = false, example = "1")
    private String colorType;

    @ApiModelProperty(value = "css 样式", required = false)
    private String cssClass;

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
            @ExcelField(title = "字典编码", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "父级编号", attrName = "parentCode", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "所有父级编号", attrName = "parentCodes", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "排序号（升序）", attrName = "treeSort", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "所有排序号", attrName = "treeSorts", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "是否最末级", attrName = "treeLeaf", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 150),
            @ExcelField(title = "层次级别", attrName = "treeLevel", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "全节点名", attrName = "treeNames", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "字典标签", attrName = "label", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "字典键值", attrName = "value", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "字典类型", attrName = "dictType", align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "system_dict_data_status", sort = 330),
            @ExcelField(title = "颜色类型", attrName = "colorType", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "css 样式", attrName = "cssClass", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "备注", attrName = "remark", align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "创建者", attrName = "creator", align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 480),
            @ExcelField(title = "更新者", attrName = "updater", align = ExcelField.Align.CENTER, sort = 510),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 540),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "字典类型:外键system_dict_type.type.name.one2many.left", required = false)
    private SystemDictTypeRespVO dict;


}
