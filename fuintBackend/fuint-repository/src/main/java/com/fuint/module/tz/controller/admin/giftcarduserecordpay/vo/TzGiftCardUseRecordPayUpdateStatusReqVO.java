package com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardUseRecordPayUpdateStatusReqVO {

    @ApiModelProperty(value = "结算ID", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，结算ID", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，状态: 0=未支付, 1=已支付--字典键tz_gift_card_use_record_pay_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
