package com.fuint.module.tz.controller.admin.giftcardprod.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TzGiftCardProdSaveReqVO {

    @ApiModelProperty(value = "礼品卡商品ID", required = true)
    private Long giftCardProdId;

    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;

    @ApiModelProperty(value = "商品--从/mt/goods/list或者/page关联查询", required = false)
    private Long prodId;

    /**
     * ---------------额外数据---------------
     */


}
