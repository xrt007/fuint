package com.fuint.module.tz.controller.admin.giftcardrecycling.vo;

import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardSaveReqVO;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.List;

@Data
public class TzGiftCardRecyclingSaveReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;

    @NotNull(message = "类型不能为空")
    @ApiModelProperty(value = "类型：0=回收卡（退卡）， 1=换卡--字典键tz_gift_card_recycling_type", required = true)
    private Integer type;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_recycling_status", required = true)
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */
    public TzGiftCardDO params;

    public List<TzGiftCardDO> giftCardList;

    public List<Long> giftCardIdList;


}
