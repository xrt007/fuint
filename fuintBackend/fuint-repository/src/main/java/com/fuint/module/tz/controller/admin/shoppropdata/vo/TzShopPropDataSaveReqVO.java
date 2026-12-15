package com.fuint.module.tz.controller.admin.shoppropdata.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class TzShopPropDataSaveReqVO {

    @ApiModelProperty(value = "字典编码", required = true)
    private Long propId;

    @NotNull(message = "本级排序号（升序）不能为空")
    @ApiModelProperty(value = "本级排序号（升序）", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal treeSort;

    @NotEmpty(message = "字典标签不能为空")
    @ApiModelProperty(value = "字典标签", required = true)
    private String propLabel;

    @NotEmpty(message = "字典键值不能为空")
    @ApiModelProperty(value = "字典键值", required = true)
    private String propValue;

    @NotEmpty(message = "字典类型不能为空")
    @ApiModelProperty(value = "字典类型--从/tz/shopPropType/list或者/page关联查询", required = true)
    private String propType;

    @NotEmpty(message = "系统内置不能为空")
    @ApiModelProperty(value = "系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys", required = true)
    private String isSys;

    @ApiModelProperty(value = "字典描述", required = false)
    private String description;

    @ApiModelProperty(value = "图标", required = false)
    private String iconUrl;

    @NotNull(message = "是否开启广告不能为空")
    @ApiModelProperty(value = "是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag", required = true)
    private Integer adFlag;

    @NotNull(message = "首页显示不能为空")
    @ApiModelProperty(value = "首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show", required = true)
    private Integer indexShow;

    // @NotEmpty(message = "状态不能为空")
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status", required = true)
    private String status;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
