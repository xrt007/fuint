package com.fuint.repository.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.util.Date;
/**
 * t_account DO
 *
 * @author yunchao
 */
@TableName(value = "t_account", autoResultMap = true)
@KeySequence("t_account_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TAccount {

    /**
     * 主键id
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "主键id", required = true, example = "9999")
    private Integer acctId;
    /**
     * 账户编码
     */
    @ApiModelProperty(value = "账户编码", required = true)
    private String accountKey;
    /**
     * 账户名称
     */
    @ApiModelProperty(value = "账户名称", required = true, example = "张三")
    private String accountName;
    /**
     * 密码
     */
    @ApiModelProperty(value = "密码", required = true)
    private String password;
    /**
     * 0 无效 1 有效
     */
    @ApiModelProperty(value = "0 无效 1 有效", required = true, example = "1")
    private Integer accountStatus;
    /**
     * 0 未激活 1已激活
     */
    @ApiModelProperty(value = "0 未激活 1已激活", required = true)
    private Integer isActive;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    private Date createDate;
    /**
     * 修改时间
     */
    @ApiModelProperty(value = "修改时间", required = true)
    private Date modifyDate;
    /**
     * 随机码
     */
    @ApiModelProperty(value = "随机码", required = true)
    private String salt;
    /**
     * 角色ID
     */
    @ApiModelProperty(value = "角色ID", required = false)
    private String roleIds;
    /**
     * 是否禁用--字典键infra_boolean_int
     *
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "是否禁用--字典键infra_boolean_int", required = true)
    private Integer locked;
    /**
     * 所属平台
     */
    @ApiModelProperty(value = "所属平台", required = false, example = "9999")
    private Integer ownerId;
    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名", required = false, example = "张三")
    private String realName;
    /**
     * 所属商户ID
     */
    @ApiModelProperty(value = "所属商户ID", required = false, example = "9999")
    private Integer merchantId;
    /**
     * 所属店铺ID
     */
    @ApiModelProperty(value = "所属店铺ID", required = false, example = "9999")
    private Integer storeId;
    /**
     * 关联员工ID
     */
    @ApiModelProperty(value = "关联员工ID", required = false, example = "9999")
    private Integer staffId;

    /**
     * ---------------额外数据---------------
     */




}
