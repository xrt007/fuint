package com.fuint.module.tz.controller.admin.giftcardworkflow.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardWorkFlowUpdateStatusReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，ID", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type", required = false)
    private Integer type;

    @ApiModelProperty(value = "可选更新参数，状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
