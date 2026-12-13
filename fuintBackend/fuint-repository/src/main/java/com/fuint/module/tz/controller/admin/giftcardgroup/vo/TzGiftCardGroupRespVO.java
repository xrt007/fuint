package com.fuint.module.tz.controller.admin.giftcardgroup.vo;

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
public class TzGiftCardGroupRespVO {

    @ApiModelProperty(value = "ID", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "名称", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "公司名称", required = true, example = "张三")
    private String companyName;

    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;

    @ApiModelProperty(value = "联络人", required = true, example = "张三")
    private String concatName;

    @ApiModelProperty(value = "联络电话", required = true)
    private String concatMobile;

    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status", required = true, example = "1")
    @DictFormat("tz_gift_card_group_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    @ExcelFields({
            @ExcelField(title = "ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "公司名称", attrName = "companyName", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "营业执照", attrName = "businessLicensePic", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "联络人", attrName = "concatName", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "联络电话", attrName = "concatMobile", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_group_status", sort = 180),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "备注信息", attrName = "remarks", align = ExcelField.Align.CENTER, sort = 330),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
