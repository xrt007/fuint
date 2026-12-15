package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class TzGiftCardCreateSupplySaveReqVO {

    @ApiModelProperty(value = "ID", required = true)
    private Long id;

    @NotNull(message = "所属商户不能为空")
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = true)
    private Long merchantId;

    @NotNull(message = "卡起始编号不能为空")
    @ApiModelProperty(value = "卡起始编号", required = true)
    private Long startNo;

    @NotNull(message = "卡面金额不能为空")
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal totalAmount;

    @NotNull(message = "卡数量不能为空")
    @ApiModelProperty(value = "卡数量", required = true)
    private Integer num;

    @NotNull(message = "有效年数不能为空")
    @ApiModelProperty(value = "有效年数", required = true)
    private Integer validYear;

    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false)
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;

    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
