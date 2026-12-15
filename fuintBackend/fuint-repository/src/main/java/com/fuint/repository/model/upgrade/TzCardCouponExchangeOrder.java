package com.fuint.repository.model.upgrade;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("tz_card_coupon_exchange_order")
public class TzCardCouponExchangeOrder implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String exchangeNo;
    private String idempotentKey;
    private Integer merchantId;
    private Integer storeId;
    private Long ruleId;
    private String direction;
    private String execMode;
    private Integer memberUserId;
    private String memberMobile;
    private Integer sourceCount;
    private BigDecimal sourceTotalAmt;
    private Integer targetCount;
    private BigDecimal targetTotalAmt;
    private String orderStatus;
    private Long operatorId;
    private String operatorName;
    private Long auditorId;
    private Date auditTime;
    private Date reverseDeadline;
    private Date reversedTime;
    private String reversedBy;
    private String reverseReason;
    private String remark;
    private Date createTime;
    private Date updateTime;
}
