package com.fuint.module.tz.controller.app.giftcarduserecord.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class AppTzGiftCardUseRecordUpdateStatusReqVO {

    @ApiModelProperty(value = "礼品卡使用记录id", required = true)
    private Long giftCardUseRecordId;

    @ApiModelProperty(value = "可选，批量id更新，礼品卡使用记录id", required = false)
    private List<Long> giftCardUseRecordIds;

    @ApiModelProperty(value = "可选更新参数，类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码--字典键tz_gift_card_use_record_type", required = false)
    private Integer type;

    @ApiModelProperty(value = "可选更新参数，使用状态: 0=未使用, 1=冻结, 2=已使用--字典键tz_gift_card_use_record_status", required = false)
    private Integer status;

    @ApiModelProperty(value = "可选更新参数，结算状态：0=未入账, 1=已入帐，2=已结算--字典键tz_gift_card_use_record_settlement_status", required = false)
    private Integer settlementStatus;

    @ApiModelProperty(value = "可选更新参数，是否删除：0=未删除，1=已删除--字典键tz_gift_card_use_record_del_flag", required = false)
    private Integer delFlag;

    @ApiModelProperty(value = "可选更新参数，用户类型：0=心悦，1=心悦汇--字典键tz_gift_card_use_record_user_type", required = false)
    private Integer userType;

    /**
     * ---------------额外数据---------------
     */

}
