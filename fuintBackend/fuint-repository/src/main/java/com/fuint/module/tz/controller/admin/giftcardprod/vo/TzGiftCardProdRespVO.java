package com.fuint.module.tz.controller.admin.giftcardprod.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fuint.module.mt.controller.admin.goods.vo.MtGoodsRespVO;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ExcelIgnoreUnannotated
public class TzGiftCardProdRespVO {

    @ApiModelProperty(value = "礼品卡商品ID", required = true, example = "9999")
    private Long giftCardProdId;

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false, example = "9999")
    private Long giftCardId;

    @ApiModelProperty(value = "商品:外键mt_goods.id.name.one2many.left", required = false, example = "9999")
    private Long prodId;


    @ExcelFields({
            @ExcelField(title = "礼品卡商品ID", attrName = "giftCardProdId", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "礼品卡", attrName = "giftCardId", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "商品", attrName = "prodId", align = ExcelField.Align.CENTER, sort = 60),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "商品:外键mt_goods.id.name.one2many.left", required = false)
    private MtGoodsRespVO prod;

    @ApiModelProperty(value = "礼品卡:外键tz_gift_card.gift_card_id.one2many.left", required = false)
    private TzGiftCardRespVO giftCard;


}
