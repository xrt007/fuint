package com.fuint.module.tz.controller.admin.giftcard.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString(callSuper = true)
public class TzGiftCardUpdateStatusReqVO {

    @ApiModelProperty(value = "礼品卡ID", required = true)
    private Long giftCardId;

    @ApiModelProperty(value = "可选，批量id更新，礼品卡ID", required = false)
    private List<Long> giftCardIds;

    @ApiModelProperty(value = "可选更新参数，发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type", required = false)
    private String giftCardCreateType;

    @ApiModelProperty(value = "可选更新参数，发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel", required = false)
    private Integer sellChannel;

    @ApiModelProperty(value = "可选更新参数，类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type", required = false)
    private Integer giftCardType;

    @ApiModelProperty(value = "可选更新参数，卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = false)
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "可选更新参数，生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type", required = false)
    private Integer validTimeType;

    @ApiModelProperty(value = "可选更新参数，适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type", required = false)
    private Integer suitableProdType;

    @ApiModelProperty(value = "可选更新参数，礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status", required = false)
    private Integer overdueStatus;

    @ApiModelProperty(value = "可选更新参数，礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status", required = false)
    private Integer putonStatus;

    @ApiModelProperty(value = "可选更新参数，使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status", required = false)
    private Integer useStatus;

    @ApiModelProperty(value = "可选更新参数，是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag", required = false)
    private Integer zhuanyongFlag;

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;

}
