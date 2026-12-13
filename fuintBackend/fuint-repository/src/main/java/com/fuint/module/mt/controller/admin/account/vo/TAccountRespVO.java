package com.fuint.module.mt.controller.admin.account.vo;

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
public class TAccountRespVO {

    @ApiModelProperty(value = "主键id", required = true, example = "9999")
    private Integer acctId;

    @ApiModelProperty(value = "账户编码", required = true)
    private String accountKey;

    @ApiModelProperty(value = "账户名称", required = true, example = "张三")
    private String accountName;

    @ApiModelProperty(value = "密码", required = true)
    private String password;

    @ApiModelProperty(value = "0 无效 1 有效", required = true, example = "1")
    private Integer accountStatus;

    @ApiModelProperty(value = "0 未激活 1已激活", required = true)
    private Integer isActive;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "修改时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date modifyDate;

    @ApiModelProperty(value = "随机码", required = true)
    private String salt;

    @ApiModelProperty(value = "角色ID", required = false)
    private String roleIds;

    @ApiModelProperty(value = "是否禁用--字典键infra_boolean_int", required = true)
    @DictFormat("infra_boolean_int") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer locked;

    @ApiModelProperty(value = "所属平台", required = false, example = "9999")
    private Integer ownerId;

    @ApiModelProperty(value = "姓名", required = false, example = "张三")
    private String realName;

    @ApiModelProperty(value = "所属商户ID", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false, example = "9999")
    private Integer storeId;

    @ApiModelProperty(value = "关联员工ID", required = false, example = "9999")
    private Integer staffId;


    @ExcelFields({
            @ExcelField(title = "主键id", attrName = "acctId", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "账户编码", attrName = "accountKey", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "账户名称", attrName = "accountName", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "密码", attrName = "password", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "0 无效 1 有效", attrName = "accountStatus", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "0 未激活 1已激活", attrName = "isActive", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "修改时间", attrName = "modifyDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "随机码", attrName = "salt", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "角色ID", attrName = "roleIds", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "是否禁用", attrName = "locked", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 300),
            @ExcelField(title = "所属平台", attrName = "ownerId", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "姓名", attrName = "realName", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "所属商户ID", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "所属店铺ID", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "关联员工ID", attrName = "staffId", align = ExcelField.Align.CENTER, sort = 450),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
