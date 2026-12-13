package com.fuint.repository.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.io.Serializable;
import java.util.Date;
/**
 * 商户 DO
 *
 * @author yunchao
 */
@TableName(value = "mt_merchant", autoResultMap = true)
@KeySequence("mt_merchant_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class MtMerchant implements Serializable {

    /**
     * 自增ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;
    /**
     * 类型，restaurant：餐饮；retail：零售；service：服务；other：其他
     */
    @ApiModelProperty(value = "类型，restaurant：餐饮；retail：零售；service：服务；other：其他", required = false, example = "1")
    private String type;
    /**
     * logo
     */
    @ApiModelProperty(value = "logo", required = false)
    private String logo;
    /**
     * 商户号
     */
    @ApiModelProperty(value = "商户号", required = true)
    private String no;
    /**
     * 商户名称
     */
    @ApiModelProperty(value = "商户名称", required = true, example = "张三")
    private String name;
    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;
    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;
    /**
     * 联系地址
     */
    @ApiModelProperty(value = "联系地址", required = false)
    private String address;
    /**
     * 微信小程序appId
     */
    @ApiModelProperty(value = "微信小程序appId", required = false, example = "9999")
    private String wxAppId;
    /**
     * 微信小程序秘钥
     */
    @ApiModelProperty(value = "微信小程序秘钥", required = false)
    private String wxAppSecret;
    /**
     * 微信公众号appId
     */
    @ApiModelProperty(value = "微信公众号appId", required = false, example = "9999")
    private String wxOfficialAppId;
    /**
     * 微信公众号秘钥
     */
    @ApiModelProperty(value = "微信公众号秘钥", required = false)
    private String wxOfficialAppSecret;
    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false, example = "你猜")
    private String description;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private Date createTime;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = false)
    private Date updateTime;
    /**
     * 状态，A：有效/启用；D：无效
     */
    @ApiModelProperty(value = "状态，A：有效/启用；D：无效", required = false, example = "1")
    private String status;
    /**
     * 最后操作人
     */
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    /**
     * ---------------额外数据---------------
     */


}
