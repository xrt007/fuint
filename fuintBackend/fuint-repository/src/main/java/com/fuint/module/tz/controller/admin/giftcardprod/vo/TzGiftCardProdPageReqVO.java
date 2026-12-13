package com.fuint.module.tz.controller.admin.giftcardprod.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TzGiftCardProdPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardProdBaseVO.Fields.giftCardProdId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡商品ID", required = false)
    private Long giftCardProdId;

    @Query(propName = TzGiftCardProdBaseVO.Fields.giftCardProdId, type = Query.Type.IN)
    @ApiModelProperty(value = "礼品卡商品ID", required = true)
    private List<Long> giftCardProdIds;

    @Query(propName = TzGiftCardProdBaseVO.Fields.giftCardId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;


    @Query(propName = TzGiftCardProdBaseVO.Fields.prodId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商品--从/mt/goods/list或者/page关联查询", required = false)
    private Long prodId;


    /**
     * ---------------额外数据---------------
     */

}
