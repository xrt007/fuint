package com.fuint.repository.model;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.util.Date;

/**
 * 店铺员工 DO
 *
 * @author yunchao
 */
@TableName(value = "mt_staff", autoResultMap = true)
@KeySequence("mt_staff_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class MtStaff {

    /**
     * 自增ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;
    /**
     * 商户:外键mt_merchant.id.name.one2many.left
     */
    @TableField("MERCHANT_ID")
    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left", required = false, example = "9999")
    private Integer merchantId;
    /**
     * 店铺:外键mt_store.id.name.one2many.left
     */
    @TableField("STORE_ID")
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Integer storeId;
    /**
     * 用户:外键mt_user.id.mobile.one2many.left
     */
    @TableField("USER_ID")
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private Integer userId;
    /**
     * 员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category
     * <p>
     * 枚举 {TODO mt_staff_category 对应的类}
     */
    @ApiModelProperty(value = "员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category", required = false)
    private Integer category;
    /**
     * 手机号码
     */
    @ApiModelProperty(value = "手机号码", required = true)
    private String mobile;
    /**
     * 真实姓名
     */
    @ApiModelProperty(value = "真实姓名", required = false, example = "张三")
    private String realName;
    /**
     * 微信号
     */
    @ApiModelProperty(value = "微信号", required = false)
    private String wechat;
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
     * 审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status
     * <p>
     * 枚举 {TODO mt_staff_audited_status 对应的类}
     */
    @ApiModelProperty(value = "审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status", required = false, example = "1")
    private String auditedStatus;
    /**
     * 审核时间
     */
    @ApiModelProperty(value = "审核时间", required = false)
    private Date auditedTime;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = false, example = "你猜")
    private String description;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "storeId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeId", joinField = "id", select = {MtStoreBaseVO.Fields.id, MtStoreBaseVO.Fields.name})
    private MtStore store;

    @BindEntity(conditions = @JoinCondition(selfField = "userId", joinField = "id"), selectFields = {"id", "mobile"})
    @TableField(exist = false)
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left列表", required = false)
    // @EntityMapping(thisField = "userId", joinField = "id", select = {MtUserBaseVO.Fields.id, MtUserBaseVO.Fields.mobile})
    private MtUser user;

    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.name})
    private MtMerchant merchant;


}
