package com.fuint.module.tz.controller.admin.giftcardworkflow.vo;

import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class TzGiftCardWorkFlowSaveReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @NotEmpty(message = "名称不能为空")
    @ApiModelProperty(value = "名称", required = true)
    private String name;

    @ApiModelProperty(value = "店铺列表", required = false)
    private String shopIds;

    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;

    @ApiModelProperty(value = "公司名称", required = false)
    private String companyName;

    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;

    @ApiModelProperty(value = "联络人", required = false)
    private String concatName;

    @ApiModelProperty(value = "联络电话", required = false)
    private String concatMobile;

    @ApiModelProperty(value = "类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type", required = false)
    private Integer type;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status", required = true)
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    @ApiModelProperty(value = "分组ID", required = false)
    private Long groupId;

    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */
    public TzGiftCardDO params;
    public List<MtStore> shopList;
    public List<TzGiftCardDO> giftCardList;

    public List<Long> shopIdList;
    public List<Long> giftCardIdList;



}
