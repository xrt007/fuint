package com.fuint.module.tz.controller.admin.shoppropbind.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzShopPropBindRespVO {

    @ApiModelProperty(value = "主键", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "属性类型:外键tz_shop_prop_type.prop_type.one2many.left", required = false, example = "1")
    private String propType;

    @ApiModelProperty(value = "属性名称:外键tz_shop_prop_data.prop_value.one2many.left", required = false, example = "张三")
    private String propName;

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;

    @ApiModelProperty(value = "绑定时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;


    @ExcelFields({
            @ExcelField(title = "主键", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "属性类型", attrName = "propType", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "属性名称", attrName = "propName", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "店铺", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "绑定时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 120),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false)
    private MtStoreRespVO shop;

}
