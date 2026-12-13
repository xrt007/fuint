package com.fuint.repository.tz.model.giftcarduserecord;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStaff;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 礼品卡使用记录 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_use_record", autoResultMap = true)
@KeySequence("tz_gift_card_use_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardUseRecordDO {

    /**
     * 礼品卡使用记录id
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "礼品卡使用记录id", required = true, example = "9999")
    private Long giftCardUseRecordId;
    /**
     * 礼品卡:外键tz_gift_card.gift_card_id.one2many.left
     */
    @TableField("gift_card_id")
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
    private Long giftCardId;
    /**
     * 用户:外键mt_user.id.mobile.one2many.left
     */
    @TableField("user_id")
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private String userId;
    /**
     * 商家:外键mt_store.id.name.one2many.left
     */
    @TableField("store_id")
    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;
    /**
     * 收银员:外键mt_staff.id.mobile.one2many.left
     */
    @TableField("cashier_id")
    @ApiModelProperty(value = "收银员:外键mt_staff.id.mobile.one2many.left", required = false, example = "9999")
    private String cashierId;
    /**
     * 订单流水号
     */
    @ApiModelProperty(value = "订单流水号", required = false)
    private String orderNumber;
    /**
     * 消费金额
     */
    @ApiModelProperty(value = "消费金额", required = false)
    private BigDecimal amount;
    /**
     * 订单总金额
     */
    @ApiModelProperty(value = "订单总金额", required = false)
    private BigDecimal totalAmount;
    /**
     * 消费前金额
     */
    @ApiModelProperty(value = "消费前金额", required = false)
    private BigDecimal beforeAmount;
    /**
     * 消费后金额
     */
    @ApiModelProperty(value = "消费后金额", required = false)
    private BigDecimal afterAmount;
    /**
     * 使用时间
     */
    @ApiModelProperty(value = "使用时间", required = true)
    private Date useTime;
    /**
     * 类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_type 对应的类}
     */
    @ApiModelProperty(value = "类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = true, example = "1")
    private Integer type;
    /**
     * 使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_status 对应的类}
     */
    @ApiModelProperty(value = "使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = true, example = "1")
    private Integer status;
    /**
     * 结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_settlement_status 对应的类}
     */
    @ApiModelProperty(value = "结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = true, example = "1")
    private Integer settlementStatus;
    /**
     * 入账时间
     */
    @ApiModelProperty(value = "入账时间", required = false)
    private Date caclDate;
    /**
     * 结算时间
     */
    @ApiModelProperty(value = "结算时间", required = false)
    private Date settlementDate;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true, example = "你猜")
    private String remark;
    /**
     * 是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_del_flag 对应的类}
     */
    @ApiModelProperty(value = "是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;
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
     * 用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type
     * <p>
     * 枚举 {TODO tz_gift_card_use_record_user_type 对应的类}
     */
    @ApiModelProperty(value = "用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false, example = "1")
    private Integer userType;
    /**
     * 所属商户:外键mt_merchant.id.name.one2many.left
     */
    @TableField("merchant_id")
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.name.one2many.left", required = false, example = "9999")
    private Long merchantId;
    /**
     * 卡所属商户:外键mt_merchant.id.name.one2many.left
     */
    @TableField("card_merchant_id")
    @ApiModelProperty(value = "卡所属商户:外键mt_merchant.id.name.one2many.left", required = true, example = "9999")
    private Integer cardMerchantId;
    /**
     * 商户号
     */
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;
    /**
     * 礼品卡商户号
     */
    @ApiModelProperty(value = "礼品卡商户号", required = false)
    private String cardMerchantNo;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "cashierId", joinField = "id"), selectFields = {"id", "mobile", "realName"})
    @TableField(exist = false)
    @ApiModelProperty(value = "收银员:外键mt_staff.id.mobile.one2many.left列表", required = false)
    // @EntityMapping(thisField = "cashierId", joinField = "id", select = {MtStaffBaseVO.Fields.id, MtStaffBaseVO.Fields.mobile})
    private MtStaff cashier;

    @BindEntity(conditions = @JoinCondition(selfField = "storeId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "商家:外键mt_store.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeId", joinField = "id", select = {MtStoreBaseVO.Fields.id, MtStoreBaseVO.Fields.name})
    private MtStore shop;

    @BindEntity(conditions = @JoinCondition(selfField = "userId", joinField = "id"), selectFields = {"id", "mobile", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left列表", required = false)
    // @EntityMapping(thisField = "userId", joinField = "id", select = {MtUserBaseVO.Fields.id, MtUserBaseVO.Fields.mobile})
    private MtUser user;

    @BindEntity(conditions = @JoinCondition(selfField = "giftCardId", joinField = "giftCardId"),
            selectFields = {"giftCardId", "cardNo", "groupId", "enableTime", "realName", "bindMobile", "idCard", "zhuanyongFlag"})
    @TableField(exist = false)
    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "giftCardId", joinField = "giftCardId", select = {TzGiftCardBaseVO.Fields.giftCardId, TzGiftCardBaseVO.Fields.giftCardId})
    private TzGiftCardDO giftCard;

    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "no", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.name})
    private MtMerchant merchant;

    @BindEntity(conditions = @JoinCondition(selfField = "cardMerchantId", joinField = "id"), selectFields = {"id", "no", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "卡所属商户:外键mt_merchant.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "cardMerchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.name})
    private MtMerchant cardMerchant;

    @TableField(exist = false)
    private Integer totalNum;

    @TableField(exist = false)
    private String useTimeStr;

    @ApiModelProperty(value = "类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名")
    @TableField(exist = false)
    public Integer giftCardIdObjGiftCardType;

    @TableField(exist = false)
    private String yearMonthDay;
    @TableField(exist = false)
    private String yearMonth;
    @TableField(exist = false)
    private String giftCardTotalAmount;
    @TableField(exist = false)
    private Double amountEnd;
    @TableField(exist = false)
    private Double amountEndNo;
    @TableField(exist = false)
    private boolean groupByTotalAmount;
    @TableField(exist = false)
    private boolean countFlag;
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    @TableField(exist = false)
    private Long groupId;
    @TableField(exist = false)
    private Long giftCardNo;


    // 使用日期
    @TableField(exist = false)
    private String useTimeStart;
    @TableField(exist = false)
    private String useTimeEnd;

    // 结算日期
    @TableField(exist = false)
    private String settlementDateStart;
    @TableField(exist = false)
    private String settlementDateEnd;

    @ApiModelProperty(value = "结算扣点金额")
    @TableField(exist = false)
    public String settlementDeductionMoneyStr;

    @ApiModelProperty(value = "结算后最终金额")
    @TableField(exist = false)
    public String settlementTotalAmountLeftStr;


    @ExcelFields({
            @ExcelField(title = "结算日期", attrName = "caclDate", align = ExcelField.Align.CENTER, sort = 30, dataFormat = "yyyy-MM-dd"),
            @ExcelField(title = "商家店铺", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商家手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 32),
            @ExcelField(title = "银行卡账户名", attrName = "shop.bankCardName", align = ExcelField.Align.CENTER, sort = 35),
            @ExcelField(title = "银行卡卡号", attrName = "shop.accountCode", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "商家开户行", attrName = "shop.bankName", align = ExcelField.Align.CENTER, sort = 45),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "扣点比率", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "扣点金额", attrName = "settlementDeductionMoneyStr", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "剩余结算金额", attrName = "settlementTotalAmountLeftStr", align = ExcelField.Align.CENTER, sort = 150),
    })
    public void exportJiesuan() {

    }
    @ExcelFields(value = {
            @ExcelField(title = "开始时间", attrName = "settlementDateStart", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "结束时间", attrName = "settlementDateEnd", align = ExcelField.Align.CENTER, sort = 20),
            @ExcelField(title = "结算日期", attrName = "settlementDate", align = ExcelField.Align.CENTER, sort = 25, dataFormat = "yyyy-MM-dd"),
            @ExcelField(title = "商家店铺", attrName = "shop.name", align = ExcelField.Align.CENTER, sort = 31),
            @ExcelField(title = "商家手机", attrName = "shop.phone", align = ExcelField.Align.CENTER, sort = 32),
            @ExcelField(title = "银行卡账户名", attrName = "shop.bankCardName", align = ExcelField.Align.CENTER, sort = 35),
            @ExcelField(title = "银行卡卡号", attrName = "shop.accountCode", align = ExcelField.Align.CENTER, sort = 40),
            @ExcelField(title = "商家开户行", attrName = "shop.bankName", align = ExcelField.Align.CENTER, sort = 45),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "扣点比率", attrName = "settlementPointDeduction", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "扣点金额", attrName = "settlementDeductionMoneyStr", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "剩余结算金额", attrName = "settlementTotalAmountLeftStr", align = ExcelField.Align.CENTER, sort = 150),
    }, dataType = 1)
    public void export1() {

    }

    @ExcelFields(value = {
            @ExcelField(title = "使用日期", attrName = "useTimeStr", align = ExcelField.Align.CENTER, sort = 25),
            @ExcelField(title = "结算数量", attrName = "totalNum", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "结算金额", attrName = "amount", align = ExcelField.Align.CENTER, sort = 90),
    }, dataType = 2)
    public void export2() {

    }

    @TableField(exist = false)
    private boolean groupByMerchantId;

    @TableField(exist = false)
    private String dateStaticType;

}
