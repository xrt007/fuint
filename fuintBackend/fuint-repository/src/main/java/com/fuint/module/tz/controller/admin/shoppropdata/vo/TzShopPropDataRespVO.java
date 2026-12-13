package com.fuint.module.tz.controller.admin.shoppropdata.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.tz.controller.admin.shopproptype.vo.TzShopPropTypeRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzShopPropDataRespVO {

    @ApiModelProperty(value = "字典编码", required = true, example = "9999")
    private Long propId;

    @ApiModelProperty(value = "本级排序号（升序）", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal treeSort;

    @ApiModelProperty(value = "字典标签", required = true)
    private String propLabel;

    @ApiModelProperty(value = "字典键值", required = true)
    private String propValue;

    @ApiModelProperty(value = "字典类型:外键tz_shop_prop_type.prop_type.one2many.left", required = true, example = "1")
    private String propType;

    @ApiModelProperty(value = "系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys", required = true)
    private String isSys;

    @ApiModelProperty(value = "字典描述", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "图标", required = false, example = "https://www.anfunqi.com")
    private String iconUrl;

    @ApiModelProperty(value = "是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag", required = true)
    private Integer adFlag;

    @ApiModelProperty(value = "首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show", required = true)
    private Integer indexShow;

    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status", required = true, example = "1")
    private String status;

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
            @ExcelField(title = "字典编码", attrName = "propId", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "本级排序号（升序）", attrName = "treeSort", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "字典标签", attrName = "propLabel", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "字典键值", attrName = "propValue", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "字典类型", attrName = "propType", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "系统内置", attrName = "isSys", align = ExcelField.Align.CENTER, dictType = "tz_shop_prop_data_is_sys", sort = 150),
            @ExcelField(title = "字典描述", attrName = "description", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "图标", attrName = "iconUrl", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "是否开启广告", attrName = "adFlag", align = ExcelField.Align.CENTER, dictType = "tz_shop_prop_data_ad_flag", sort = 240),
            @ExcelField(title = "首页显示", attrName = "indexShow", align = ExcelField.Align.CENTER, dictType = "tz_shop_prop_data_index_show", sort = 270),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_shop_prop_data_status", sort = 300),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "备注信息", attrName = "remarks", align = ExcelField.Align.CENTER, sort = 450),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

}
