package com.fuint.module.tz.controller.admin.giftcardgroup.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardGroupUpdateStatusReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，ID", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
