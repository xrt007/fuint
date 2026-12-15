package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("tz_card_coupon_exchange_item")
public class TzCardCouponExchangeItem implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String exchangeNo;
    private Integer userCouponId;
    private String userCouponCode;
    private BigDecimal couponAmount;
    private Long giftCardId;
    private Long giftCardNo;
    private BigDecimal giftCardAmount;
    private String beforeSnapshotJson;
    private String afterSnapshotJson;
    private String itemStatus;
    private Date createTime;
}
