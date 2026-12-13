package com.fuint.module.tz.controller.admin.giftcardprod.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardProdUpdateStatusReqVO {

    @ApiModelProperty(value = "礼品卡商品ID", required = true)
    private Long giftCardProdId;

    @ApiModelProperty(value = "可选，批量id更新，礼品卡商品ID", required = false)
    private List<Long> giftCardProdIds;

    /**
     * ---------------额外数据---------------
     */

}
