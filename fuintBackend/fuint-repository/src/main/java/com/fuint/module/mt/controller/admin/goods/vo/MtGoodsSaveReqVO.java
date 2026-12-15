package com.fuint.module.mt.controller.admin.goods.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import java.math.BigDecimal;

@Data
public class MtGoodsSaveReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "商品类别", required = false)
    private String type;

    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;

    @ApiModelProperty(value = "商品名称", required = false)
    private String name;

    @ApiModelProperty(value = "分类ID", required = false)
    private Integer cateId;

    @ApiModelProperty(value = "商品编码", required = false)
    private String goodsNo;

    @NotEmpty(message = "是否单规格不能为空")
    @ApiModelProperty(value = "是否单规格--字典键infra_boolean_int", required = true)
    private String isSingleSpec;

    @ApiModelProperty(value = "主图地址", required = false)
    private String logo;

    @ApiModelProperty(value = "图片地址", required = false)
    private String images;

    @ApiModelProperty(value = "价格", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal price;

    @ApiModelProperty(value = "划线价格", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal linePrice;

    @ApiModelProperty(value = "库存", required = false)
    private Integer stock;

    @ApiModelProperty(value = "重量", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal weight;

    @ApiModelProperty(value = "关联卡券ID", required = false)
    private String couponIds;

    @ApiModelProperty(value = "服务时长，单位：分钟", required = false)
    private Integer serviceTime;

    @ApiModelProperty(value = "初始销量", required = false)
    private Integer initSale;

    @ApiModelProperty(value = "商品卖点", required = false)
    private String salePoint;

    @ApiModelProperty(value = "可否使用积分抵扣", required = false)
    private String canUsePoint;

    @ApiModelProperty(value = "会员是否有折扣--字典键infra_boolean_int", required = false)
    private String isMemberDiscount;

    @ApiModelProperty(value = "排序", required = false)
    private Integer sort;

    @ApiModelProperty(value = "商品描述", required = false)
    private String description;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "A：正常；D：删除", required = false)
    private String status;

    /**
     * ---------------额外数据---------------
     */


}
