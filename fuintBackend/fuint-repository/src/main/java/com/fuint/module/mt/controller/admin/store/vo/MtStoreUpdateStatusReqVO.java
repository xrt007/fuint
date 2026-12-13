package com.fuint.module.mt.controller.admin.store.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MtStoreUpdateStatusReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "可选，批量id更新，自增ID", required = false)
    private List<Integer> ids;

    @ApiModelProperty(value = "可选更新参数，是否默认--字典键infra_boolean_yn", required = false)
    private String isDefault;

    @ApiModelProperty(value = "可选更新参数，状态：A=有效/启用，D=无效--字典键mt_store_status", required = false)
    private String status;

    @ApiModelProperty(value = "可选更新参数，礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag", required = false)
    private Integer giftCardOpenFlag;

    /**
     * ---------------额外数据---------------
     */

}
