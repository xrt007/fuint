package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("tz_card_coupon_exchange_rule")
public class TzCardCouponExchangeRule implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer merchantId;
    private Integer storeId;
    private String ruleCode;
    private String ruleName;
    private String direction;
    private Integer couponId;
    private String couponType;
    private Integer couponQty;
    private Long giftCardGroupId;
    private BigDecimal giftCardFaceAmt;
    private Integer giftCardQty;
    private String amountCheckMode;
    private Integer requireCardPass;
    private BigDecimal auditAmountLimit;
    private Integer auditCountLimit;
    private Integer reverseHoursLimit;
    private Date validStartTime;
    private Date validEndTime;
    private Integer status;
    private String createBy;
    private Date createTime;
    private Date updateTime;
    @TableLogic
    private Integer deleted;
}
