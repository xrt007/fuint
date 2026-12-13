package com.fuint.repository.tz.model.giftcardrecharge;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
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
 * 礼品卡充值记录 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_recharge", autoResultMap = true)
@KeySequence("tz_gift_card_recharge_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardRechargeDO {

    /**
     * 礼品卡充值记录id
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "礼品卡充值记录id", required = true, example = "9999")
    private Long id;
    /**
     * 礼品卡:外键tz_gift_card.gift_card_id.one2many.left
     */
    @TableField("gift_card_id")
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
    private Long giftCardId;
    /**
     * 充值金额
     */
    @ApiModelProperty(value = "充值金额", required = false)
    private BigDecimal amount;
    /**
     * 充值前金额
     */
    @ApiModelProperty(value = "充值前金额", required = false)
    private BigDecimal beforeAmount;
    /**
     * 充值后金额
     */
    @ApiModelProperty(value = "充值后金额", required = false)
    private BigDecimal afterAmount;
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
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "giftCardId", joinField = "giftCardId"), selectFields = {"giftCardId", "giftCardId"})
    @TableField(exist = false)
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "giftCardId", joinField = "giftCardId", select = {TzGiftCardBaseVO.Fields.giftCardId, TzGiftCardBaseVO.Fields.giftCardId})
    private TzGiftCardDO giftCard;


}
