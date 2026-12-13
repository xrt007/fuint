package com.fuint.repository.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;
import java.util.Date;
/**
 * 商品 DO
 *
 * @author yunchao
 */
@TableName(value = "mt_goods", autoResultMap = true)
@KeySequence("mt_goods_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class MtGoods {

    /**
     * 自增ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;
    /**
     * 商品类别
     */
    @ApiModelProperty(value = "商品类别", required = false, example = "1")
    private String type;
    /**
     * 所属商户ID
     */
    @ApiModelProperty(value = "所属商户ID", required = false, example = "9999")
    private Integer merchantId;
    /**
     * 所属店铺ID
     */
    @ApiModelProperty(value = "所属店铺ID", required = false, example = "9999")
    private Integer storeId;
    /**
     * 商品名称
     */
    @ApiModelProperty(value = "商品名称", required = false, example = "张三")
    private String name;
    /**
     * 分类ID
     */
    @ApiModelProperty(value = "分类ID", required = false, example = "9999")
    private Integer cateId;
    /**
     * 商品编码
     */
    @ApiModelProperty(value = "商品编码", required = false)
    private String goodsNo;
    /**
     * 是否单规格--字典键infra_boolean_int
     *
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "是否单规格--字典键infra_boolean_int", required = true)
    private String isSingleSpec;
    /**
     * 主图地址
     */
    @ApiModelProperty(value = "主图地址", required = false)
    private String logo;
    /**
     * 图片地址
     */
    @ApiModelProperty(value = "图片地址", required = false)
    private String images;
    /**
     * 价格
     */
    @ApiModelProperty(value = "价格", required = false, example = "9999")
    private BigDecimal price;
    /**
     * 划线价格
     */
    @ApiModelProperty(value = "划线价格", required = false, example = "9999")
    private BigDecimal linePrice;
    /**
     * 库存
     */
    @ApiModelProperty(value = "库存", required = false)
    private Integer stock;
    /**
     * 重量
     */
    @ApiModelProperty(value = "重量", required = false)
    private BigDecimal weight;
    /**
     * 关联卡券ID
     */
    @ApiModelProperty(value = "关联卡券ID", required = false)
    private String couponIds;
    /**
     * 服务时长，单位：分钟
     */
    @ApiModelProperty(value = "服务时长，单位：分钟", required = false)
    private Integer serviceTime;
    /**
     * 初始销量
     */
    @ApiModelProperty(value = "初始销量", required = false)
    private Integer initSale;
    /**
     * 商品卖点
     */
    @ApiModelProperty(value = "商品卖点", required = false)
    private String salePoint;
    /**
     * 可否使用积分抵扣
     */
    @ApiModelProperty(value = "可否使用积分抵扣", required = false)
    private String canUsePoint;
    /**
     * 会员是否有折扣--字典键infra_boolean_int
     *
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "会员是否有折扣--字典键infra_boolean_int", required = false, example = "9999")
    private String isMemberDiscount;
    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = false)
    private Integer sort;
    /**
     * 商品描述
     */
    @ApiModelProperty(value = "商品描述", required = false, example = "你猜")
    private String description;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private Date createTime;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = false)
    private Date updateTime;
    /**
     * 最后操作人
     */
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;
    /**
     * A：正常；D：删除
     */
    @ApiModelProperty(value = "A：正常；D：删除", required = false, example = "1")
    private String status;

    /**
     * ---------------额外数据---------------
     */




}
