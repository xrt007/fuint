package com.fuint.module.tz.controller.admin.shoppropdata.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class TzShopPropDataUpdateStatusReqVO {

    @ApiModelProperty(value = "字典编码", required = true)
    private Long propId;

    @ApiModelProperty(value = "可选，批量id更新，字典编码", required = false)
    private List<Long> propIds;

    @ApiModelProperty(value = "可选更新参数，系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys", required = false)
    private String isSys;

    @ApiModelProperty(value = "可选更新参数，是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag", required = false)
    private Integer adFlag;

    @ApiModelProperty(value = "可选更新参数，首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show", required = false)
    private Integer indexShow;

    @ApiModelProperty(value = "可选更新参数，状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */

}
