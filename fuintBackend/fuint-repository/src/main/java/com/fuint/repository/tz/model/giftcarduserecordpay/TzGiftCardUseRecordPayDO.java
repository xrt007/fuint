package com.fuint.repository.tz.model.giftcarduserecordpay;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 礼品卡付款记录 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_use_record_pay", autoResultMap = true)
@KeySequence("tz_gift_card_use_record_pay_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardUseRecordPayDO {

    /**
     * 结算ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "结算ID", required = true, example = "9999")
    private Long id;
    /**
     * 商家:外键mt_store.id.name.one2many.left
     */
    @TableField("store_id")
    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;
    /**
     * 店铺名称
     */
    @ApiModelProperty(value = "店铺名称", required = false, example = "张三")
    private String shopName;
    /**
     * 店铺手机
     */
    @ApiModelProperty(value = "店铺手机", required = false)
    private String mobile;
    /**
     * 开户人
     */
    @ApiModelProperty(value = "开户人", required = true, example = "张三")
    private String accountName;
    /**
     * 银行卡
     */
    @ApiModelProperty(value = "银行卡", required = true)
    private String accountCode;
    /**
     * 收款方开户行
     */
    @ApiModelProperty(value = "收款方开户行", required = true, example = "张三")
    private String bankName;
    /**
     * 开户行联行号
     */
    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;
    /**
     * 金额
     */
    @ApiModelProperty(value = "金额", required = false)
    private BigDecimal amount;
    /**
     * 结算扣点
     */
    @ApiModelProperty(value = "结算扣点", required = true)
    private BigDecimal settlementPointDeduction;
    /**
     * 结算扣点金额
     */
    @ApiModelProperty(value = "结算扣点金额", required = true)
    private BigDecimal settlementDeductionMoney;
    /**
     * 结算后最终金额
     */
    @ApiModelProperty(value = "结算后最终金额", required = true)
    private BigDecimal settlementTotalAmountLeft;
    /**
     * 入账最小时间
     */
    @ApiModelProperty(value = "入账最小时间", required = false)
    private Date caclDateStart;
    /**
     * 入账最大时间
     */
    @ApiModelProperty(value = "入账最大时间", required = false)
    private Date caclDateEnd;
    /**
     * 结算时间
     */
    @ApiModelProperty(value = "结算时间", required = false)
    private Date settlementDate;
    /**
     * 支付时间
     */
    @ApiModelProperty(value = "支付时间", required = false)
    private Date payDate;
    /**
     * 状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_pay_status 对应的类}
     */
    @ApiModelProperty(value = "状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status", required = true, example = "1")
    private Integer status;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true, example = "你猜")
    private String remark;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = true)
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    @TableField(fill = FieldFill.INSERT)
    private Date createDate;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = false)
    @TableField(fill = FieldFill.UPDATE)
    private String updateBy;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = false)
    @TableField(fill = FieldFill.UPDATE)
    private Date updateDate;
    /**
     * 分组:外键tz_gift_card_group.id.one2many.left
     */
    @TableField("gift_card_group_id")
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long giftCardGroupId;
    /**
     * 分组名称
     */
    @ApiModelProperty(value = "分组名称", required = false, example = "张三")
    private String giftCardGroupName;
    /**
     * 未支付金额
     */
    @ApiModelProperty(value = "未支付金额", required = true)
    private BigDecimal settlementNotPay;
    /**
     * 未支付金额历史
     */
    @ApiModelProperty(value = "未支付金额历史", required = true)
    private String settlementNotPayHistory;
    /**
     * 所属商户:外键mt_merchant.id.no.one2many.left
     */
    @TableField("merchant_id")
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false, example = "9999")
    private Long merchantId;
    /**
     * 商户号
     */
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "storeId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeId", joinField = "id", select = {MtStoreBaseVO.Fields.id, MtStoreBaseVO.Fields.name})
    private MtStore shop;

    @BindEntity(conditions = @JoinCondition(selfField = "giftCardGroupId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "giftCardGroupId", joinField = "id", select = {TzGiftCardGroupBaseVO.Fields.id, TzGiftCardGroupBaseVO.Fields.name})
    private TzGiftCardGroupDO giftCardGroup;

    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "no"})
    @TableField(exist = false)
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.no})
    private MtMerchant merchant;

    @TableField(exist = false)
    public List<TzShopPropBindDO> shopPropBindList;

    @TableField(exist = false)
    public String shopProp;

}
