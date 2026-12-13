package com.fuint.module.mt.controller.admin.staff.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.mt.controller.admin.user.vo.MtUserRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class MtStaffRespVO {

    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Integer storeId;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private Integer userId;

    @ApiModelProperty(value = "员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category", required = false)
    private Integer category;

    @ApiModelProperty(value = "手机号码", required = true)
    private String mobile;

    @ApiModelProperty(value = "真实姓名", required = false, example = "张三")
    private String realName;

    @ApiModelProperty(value = "微信号", required = false)
    private String wechat;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status", required = false, example = "1")
    private String auditedStatus;

    @ApiModelProperty(value = "审核时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date auditedTime;

    @ApiModelProperty(value = "备注", required = false, example = "你猜")
    private String description;


    @ExcelFields({
        @ExcelField(title = "用户姓名", attrName = "user.name", align = ExcelField.Align.CENTER, sort = 30),
        @ExcelField(title = "用户手机", attrName = "user.mobile", align = ExcelField.Align.CENTER, sort = 60),
        @ExcelField(title = "公司编号", attrName = "shop.no", align = ExcelField.Align.CENTER, sort = 90),
        @ExcelField(title = "商家名称", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 120),
        @ExcelField(title = "详细地址", attrName = "shop.address", align = ExcelField.Align.CENTER, sort = 150),
        @ExcelField(title = "商家联系手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 180),
        @ExcelField(title = "员工类别", attrName = "category", align = ExcelField.Align.CENTER, dictType = "mt_staff_category", sort = 210),
        @ExcelField(title = "绑定时间", attrName = "createTime", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 240),
        @ExcelField(title = "审核状态", attrName = "auditedStatus", align = ExcelField.Align.CENTER, dictType = "mt_staff_audited_status", sort = 300),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false)
    private MtStoreRespVO store;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false)
    private MtUserRespVO user;

    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left", required = false)
    private MtMerchantRespVO merchant;


}
