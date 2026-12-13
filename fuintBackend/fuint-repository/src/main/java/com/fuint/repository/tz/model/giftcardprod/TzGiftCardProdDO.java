package com.fuint.repository.tz.model.giftcardprod;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtGoods;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;
/**
 * 礼品卡商品关联信息 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_prod", autoResultMap = true)
@KeySequence("tz_gift_card_prod_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardProdDO {

    /**
     * 礼品卡商品ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "礼品卡商品ID", required = true, example = "9999")
    private Long giftCardProdId;
    /**
     * 礼品卡:外键tz_gift_card.gift_card_id.one2many.left
     */
    @TableField("gift_card_id")
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
    private Long giftCardId;
    /**
     * 商品:外键mt_goods.id.name.one2many.left
     */
    @TableField("prod_id")
    @ApiModelProperty(value = "商品:外键mt_goods.id.name.one2many.left", required = false, example = "9999")
    private Long prodId;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "prodId", joinField = "id"), selectFields = {"id", "id"})
    @TableField(exist = false)
    @ApiModelProperty(value = "商品:外键mt_goods.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "prodId", joinField = "id", select = {MtGoodsBaseVO.Fields.id, MtGoodsBaseVO.Fields.id})
    private MtGoods prod;

    @BindEntity(conditions = @JoinCondition(selfField = "giftCardId", joinField = "giftCardId"), selectFields = {"giftCardId", "giftCardId"})
    @TableField(exist = false)
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "giftCardId", joinField = "giftCardId", select = {TzGiftCardBaseVO.Fields.giftCardId, TzGiftCardBaseVO.Fields.giftCardId})
    private TzGiftCardDO giftCard;


}
