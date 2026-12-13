package com.fuint.module.mt.controller.admin.goods.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MtGoodsPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtGoodsBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "自增ID", required = false)
    private Integer id;

    @Query(propName = MtGoodsBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "自增ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtGoodsBaseVO.Fields.type, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商品类别", required = false)
    private String type;


    @Query(propName = MtGoodsBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;


    @Query(propName = MtGoodsBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;


    @Query(propName = MtGoodsBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商品名称", required = false)
    private String name;


    @Query(propName = MtGoodsBaseVO.Fields.cateId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分类ID", required = false)
    private Integer cateId;


    @Query(propName = MtGoodsBaseVO.Fields.goodsNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商品编码", required = false)
    private String goodsNo;


    @Query(propName = MtGoodsBaseVO.Fields.isSingleSpec, type = Query.Type.LIKE)
    @ApiModelProperty(value = "是否单规格--字典键infra_boolean_int", required = false)
    private String isSingleSpec;


    @Query(propName = MtGoodsBaseVO.Fields.logo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "主图地址", required = false)
    private String logo;


    @Query(propName = MtGoodsBaseVO.Fields.images, type = Query.Type.LIKE)
    @ApiModelProperty(value = "图片地址", required = false)
    private String images;


    @Query(propName = MtGoodsBaseVO.Fields.price, type = Query.Type.EQ)
    @ApiModelProperty(value = "价格", required = false)
    private BigDecimal price;


    @Query(propName = MtGoodsBaseVO.Fields.linePrice, type = Query.Type.EQ)
    @ApiModelProperty(value = "划线价格", required = false)
    private BigDecimal linePrice;


    @Query(propName = MtGoodsBaseVO.Fields.stock, type = Query.Type.EQ)
    @ApiModelProperty(value = "库存", required = false)
    private Integer stock;


    @Query(propName = MtGoodsBaseVO.Fields.weight, type = Query.Type.EQ)
    @ApiModelProperty(value = "重量", required = false)
    private BigDecimal weight;


    @Query(propName = MtGoodsBaseVO.Fields.couponIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "关联卡券ID", required = false)
    private String couponIds;


    @ApiModelProperty(value = "服务时长，单位：分钟", required = false)
    @Query(propName = MtGoodsBaseVO.Fields.serviceTime, type = Query.Type.BETWEEN)
    private Integer[] serviceTime;

    @Query(propName = MtGoodsBaseVO.Fields.initSale, type = Query.Type.EQ)
    @ApiModelProperty(value = "初始销量", required = false)
    private Integer initSale;


    @Query(propName = MtGoodsBaseVO.Fields.salePoint, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商品卖点", required = false)
    private String salePoint;


    @Query(propName = MtGoodsBaseVO.Fields.canUsePoint, type = Query.Type.LIKE)
    @ApiModelProperty(value = "可否使用积分抵扣", required = false)
    private String canUsePoint;


    @Query(propName = MtGoodsBaseVO.Fields.isMemberDiscount, type = Query.Type.LIKE)
    @ApiModelProperty(value = "会员是否有折扣--字典键infra_boolean_int", required = false)
    private String isMemberDiscount;


    @Query(propName = MtGoodsBaseVO.Fields.sort, type = Query.Type.EQ)
    @ApiModelProperty(value = "排序", required = false)
    private Integer sort;


    @Query(propName = MtGoodsBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商品描述", required = false)
    private String description;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtGoodsBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtGoodsBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtGoodsBaseVO.Fields.operator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    @Query(propName = MtGoodsBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "A：正常；D：删除", required = false)
    private String status;


    /**
     * ---------------额外数据---------------
     */

}
