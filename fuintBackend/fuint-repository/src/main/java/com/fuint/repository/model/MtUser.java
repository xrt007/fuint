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
import java.math.BigDecimal;
import java.util.Date;
/**
 * 会员个人信息 DO
 *
 * @author yunchao
 */
@TableName(value = "mt_user", autoResultMap = true)
@KeySequence("mt_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class MtUser implements Serializable {

    /**
     * 会员ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "会员ID", required = true, example = "9999")
    private Integer id;
    /**
     * 手机号码
     */
    @ApiModelProperty(value = "手机号码", required = false)
    private String mobile;
    /**
     * 分组ID
     */
    @ApiModelProperty(value = "分组ID", required = false, example = "9999")
    private Integer groupId;
    /**
     * 会员号
     */
    @ApiModelProperty(value = "会员号", required = false)
    private String userNo;
    /**
     * 头像
     */
    @ApiModelProperty(value = "头像", required = false)
    private String avatar;
    /**
     * 称呼
     */
    @ApiModelProperty(value = "称呼", required = false, example = "张三")
    private String name;
    /**
     * 微信open_id
     */
    @ApiModelProperty(value = "微信open_id", required = false, example = "9999")
    private String openId;
    /**
     * 证件号码
     */
    @ApiModelProperty(value = "证件号码", required = false)
    private String idcard;
    /**
     * 等级ID
     */
    @ApiModelProperty(value = "等级ID", required = false, example = "9999")
    private String gradeId;
    /**
     * 会员开始时间
     */
    @ApiModelProperty(value = "会员开始时间", required = false)
    private Date startTime;
    /**
     * 会员结束时间
     */
    @ApiModelProperty(value = "会员结束时间", required = false)
    private Date endTime;
    /**
     * 余额
     */
    @ApiModelProperty(value = "余额", required = false)
    private BigDecimal balance;
    /**
     * 积分
     */
    @ApiModelProperty(value = "积分", required = false)
    private Integer point;
    /**
     * 性别 1男；0女
     */
    @ApiModelProperty(value = "性别 1男；0女", required = false)
    private Integer sex;
    /**
     * 出生日期
     */
    @ApiModelProperty(value = "出生日期", required = false)
    private String birthday;
    /**
     * 车牌号
     */
    @ApiModelProperty(value = "车牌号", required = false)
    private String carNo;
    /**
     * 来源渠道
     */
    @ApiModelProperty(value = "来源渠道", required = false)
    private String source;
    /**
     * 密码
     */
    @ApiModelProperty(value = "密码", required = false)
    private String password;
    /**
     * salt
     */
    @ApiModelProperty(value = "salt", required = false)
    private String salt;
    /**
     * 地址
     */
    @ApiModelProperty(value = "地址", required = false)
    private String address;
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
     * 是否员工--字典键infra_boolean_int
     *
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "是否员工--字典键infra_boolean_int", required = false)
    private String isStaff;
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
     * 状态，A：激活；N：禁用；D：删除
     */
    @ApiModelProperty(value = "状态，A：激活；N：禁用；D：删除", required = false, example = "1")
    private String status;
    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false, example = "你猜")
    private String description;
    /**
     * 最后操作人
     */
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    /**
     * ---------------额外数据---------------
     */




}
