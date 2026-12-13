package com.fuint.repository.model;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 店铺 DO
 *
 * @author yunchao
 */
@TableName(value = "mt_store", autoResultMap = true)
@KeySequence("mt_store_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class MtStore {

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
     * 店铺名称
     */
    @ApiModelProperty(value = "店铺名称", required = true, example = "张三")
    private String name;
    /**
     * 店铺二维码
     */
    @ApiModelProperty(value = "店铺二维码", required = false)
    private String qrCode;
    /**
     * 店铺LOGO
     */
    @ApiModelProperty(value = "店铺LOGO", required = false)
    private String logo;
    /**
     * 是否默认--字典键infra_boolean_yn
     * <p>
     * 枚举 {TODO infra_boolean_yn 对应的类}
     */
    @ApiModelProperty(value = "是否默认--字典键infra_boolean_yn", required = true)
    private String isDefault;
    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;
    /**
     * 微信支付商户号
     */
    @ApiModelProperty(value = "微信支付商户号", required = false, example = "9999")
    private String wxMchId;
    /**
     * 微信支付特约商户号
     */
    @ApiModelProperty(value = "微信支付特约商户号", required = false, example = "9999")
    private String wxSpMchId;
    /**
     * 微信支付服务商appId
     */
    @ApiModelProperty(value = "微信支付服务商appId", required = false, example = "9999")
    private String wxSpAppId;
    /**
     * 微信支付APIv2密钥
     */
    @ApiModelProperty(value = "微信支付APIv2密钥", required = false)
    private String wxApiV2;
    /**
     * 微信支付证书
     */
    @ApiModelProperty(value = "微信支付证书", required = false)
    private String wxCertPath;
    /**
     * 支付宝appId
     */
    @ApiModelProperty(value = "支付宝appId", required = false, example = "9999")
    private String alipayAppId;
    /**
     * 支付宝应用私钥
     */
    @ApiModelProperty(value = "支付宝应用私钥", required = false)
    private String alipayPrivateKey;
    /**
     * 支付宝应用公钥
     */
    @ApiModelProperty(value = "支付宝应用公钥", required = false)
    private String alipayPublicKey;
    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;
    /**
     * 地址
     */
    @ApiModelProperty(value = "地址", required = false)
    private String address;
    /**
     * 经度
     */
    @ApiModelProperty(value = "经度", required = false)
    private String latitude;
    /**
     * 维度
     */
    @ApiModelProperty(value = "维度", required = false)
    private String longitude;
    /**
     * 距离
     */
    @ApiModelProperty(value = "距离", required = false)
    private BigDecimal distance;
    /**
     * 营业时间
     */
    @ApiModelProperty(value = "营业时间", required = false)
    private String hours;
    /**
     * 营业执照
     */
    @ApiModelProperty(value = "营业执照", required = false)
    private String license;
    /**
     * 统一社会信用码
     */
    @ApiModelProperty(value = "统一社会信用码", required = false)
    private String creditCode;
    /**
     * 银行名称
     */
    @ApiModelProperty(value = "银行名称", required = false, example = "张三")
    private String bankName;
    /**
     * 银行卡账户名
     */
    @ApiModelProperty(value = "银行卡账户名", required = false, example = "张三")
    private String bankCardName;
    /**
     * 银行卡卡号
     */
    @ApiModelProperty(value = "银行卡卡号", required = false)
    private String bankCardNo;
    /**
     * 开户行联行号
     */
    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;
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
     * 状态：A=有效/启用，D=无效--字典键mt_store_status
     * <p>
     * 枚举 {TODO mt_store_status 对应的类}
     */
    @ApiModelProperty(value = "状态：A=有效/启用，D=无效--字典键mt_store_status", required = false, example = "1")
    private String status;
    /**
     * 最后操作人
     */
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;
    /**
     * 分组:外键tz_gift_card_group.id.one2many.left
     */
    @TableField("gift_card_group_id")
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long giftCardGroupId;
    /**
     * 礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag
     * <p>
     * 枚举 {TODO mt_store_gift_card_open_flag 对应的类}
     */
    @ApiModelProperty(value = "礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag", required = true)
    private Integer giftCardOpenFlag;
    /**
     * 店铺属性
     */
    @ApiModelProperty(value = "店铺属性", required = true)
    private String shopProps;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.name})
    private MtMerchant merchant;

    @BindEntity(conditions = @JoinCondition(selfField = "giftCardGroupId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "giftCardGroupId", joinField = "id", select = {TzGiftCardGroupBaseVO.Fields.id, TzGiftCardGroupBaseVO.Fields.name})
    private TzGiftCardGroupDO giftCardGroup;

    @TableField(exist = false)
    private Double oneLimit = 0.00;
    @TableField(exist = false)
    private Double oneDayLimit = 0.00;
    @TableField(exist = false)
    private Double pointDeduction = 0.00;


}
