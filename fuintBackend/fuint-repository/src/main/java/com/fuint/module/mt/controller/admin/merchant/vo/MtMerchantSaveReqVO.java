package com.fuint.module.mt.controller.admin.merchant.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class MtMerchantSaveReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "类型，restaurant：餐饮；retail：零售；service：服务；other：其他", required = false)
    private String type;

    @ApiModelProperty(value = "logo", required = false)
    private String logo;

    @NotEmpty(message = "商户号不能为空")
    @ApiModelProperty(value = "商户号", required = true)
    private String no;

    @NotEmpty(message = "商户名称不能为空")
    @ApiModelProperty(value = "商户名称", required = true)
    private String name;

    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;

    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;

    @ApiModelProperty(value = "联系地址", required = false)
    private String address;

    @ApiModelProperty(value = "微信小程序appId", required = false)
    private String wxAppId;

    @ApiModelProperty(value = "微信小程序秘钥", required = false)
    private String wxAppSecret;

    @ApiModelProperty(value = "微信公众号appId", required = false)
    private String wxOfficialAppId;

    @ApiModelProperty(value = "微信公众号秘钥", required = false)
    private String wxOfficialAppSecret;

    @ApiModelProperty(value = "备注信息", required = false)
    private String description;

    @ApiModelProperty(value = "状态，A：有效/启用；D：无效", required = false)
    private String status;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    /**
     * ---------------额外数据---------------
     */


}
