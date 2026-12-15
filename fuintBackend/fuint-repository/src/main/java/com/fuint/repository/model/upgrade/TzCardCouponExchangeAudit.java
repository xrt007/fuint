package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("tz_card_coupon_exchange_audit")
public class TzCardCouponExchangeAudit implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String exchangeNo;
    private String actionType;
    private Long actorId;
    private String actorName;
    private String comment;
    private String clientIp;
    private Date createTime;
}
