package com.fuint.module.tz.controller.admin.giftcardrecycling.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardRecyclingUpdateStatusReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，ID", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，类型：0=回收卡（退卡）， 1=换卡--字典键tz_gift_card_recycling_type", required = false)
    private Integer type;

    @ApiModelProperty(value = "可选更新参数，状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_recycling_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
