package com.fuint.repository.tz.model.giftcardcreatesupply;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtMerchant;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal;
import java.util.Date;
/**
 * 制卡申请 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_create_supply", autoResultMap = true)
@KeySequence("tz_gift_card_create_supply_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardCreateSupplyDO {

    /**
     * ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "ID", required = true, example = "9999")
    private Long id;
    /**
     * 所属商户:外键mt_merchant.id.no.one2many.left
     */
    @TableField("merchant_id")
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = true, example = "9999")
    private Long merchantId;
    /**
     * 卡起始编号
     */
    @ApiModelProperty(value = "卡起始编号", required = true)
    private Long startNo;
    /**
     * 卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount
     *
     * 枚举 {TODO tz_gift_card_create_supply_total_amount 对应的类}
     */
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount", required = true)
    private BigDecimal totalAmount;
    /**
     * 卡数量
     */
    @ApiModelProperty(value = "卡数量", required = true)
    private Integer num;
    /**
     * 有效年数
     */
    @ApiModelProperty(value = "有效年数", required = true)
    private Integer validYear;
    /**
     * 状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status
     *
     * 枚举 {TODO tz_gift_card_create_supply_status 对应的类}
     */
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false, example = "1")
    private Integer status;
    /**
     * 审核意见
     */
    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;
    /**
     * 礼品卡列表
     */
    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;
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
    @ApiModelProperty(value = "更新者", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private String updateBy;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private Date updateDate;
    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "id"})
    @TableField(exist = false)
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.id})
    private MtMerchant merchant;


}
