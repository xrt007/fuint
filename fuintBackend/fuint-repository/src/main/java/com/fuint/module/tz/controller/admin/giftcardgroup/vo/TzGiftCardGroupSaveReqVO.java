package com.fuint.module.tz.controller.admin.giftcardgroup.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class TzGiftCardGroupSaveReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @NotEmpty(message = "名称不能为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @NotEmpty(message = "公司名称不能为空")
    @ApiModelProperty(value = "公司名称", required = true)
    private String companyName;

    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;

    @NotEmpty(message = "联络人不能为空")
    @ApiModelProperty(value = "联络人", required = true)
    private String concatName;

    @NotEmpty(message = "联络电话不能为空")
    @ApiModelProperty(value = "联络电话", required = true)
    private String concatMobile;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status", required = true)
    private Integer status;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
