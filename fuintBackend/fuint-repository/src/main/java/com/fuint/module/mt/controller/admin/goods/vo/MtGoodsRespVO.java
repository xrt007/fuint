package com.fuint.module.mt.controller.admin.goods.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class MtGoodsRespVO {

    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "商品类别", required = false, example = "1")
    private String type;

    @ApiModelProperty(value = "所属商户ID", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "所属店铺ID", required = false, example = "9999")
    private Integer storeId;

    @ApiModelProperty(value = "商品名称", required = false, example = "张三")
    private String name;

    @ApiModelProperty(value = "分类ID", required = false, example = "9999")
    private Integer cateId;

    @ApiModelProperty(value = "商品编码", required = false)
    private String goodsNo;

    @ApiModelProperty(value = "是否单规格--字典键infra_boolean_int", required = true)
    @DictFormat("infra_boolean_int") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String isSingleSpec;

    @ApiModelProperty(value = "主图地址", required = false)
    private String logo;

    @ApiModelProperty(value = "图片地址", required = false)
    private String images;

    @ApiModelProperty(value = "价格", required = false, example = "9999")
    @NumberFormat(pattern = "###0.00")
    private BigDecimal price;

    @ApiModelProperty(value = "划线价格", required = false, example = "9999")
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

    @ApiModelProperty(value = "会员是否有折扣--字典键infra_boolean_int", required = false, example = "9999")
    @DictFormat("infra_boolean_int") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String isMemberDiscount;

    @ApiModelProperty(value = "排序", required = false)
    private Integer sort;

    @ApiModelProperty(value = "商品描述", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "A：正常；D：删除", required = false, example = "1")
    private String status;


    @ExcelFields({
            @ExcelField(title = "自增ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "商品类别", attrName = "type", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "所属商户ID", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "所属店铺ID", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "商品名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "分类ID", attrName = "cateId", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "商品编码", attrName = "goodsNo", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "是否单规格", attrName = "isSingleSpec", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 210),
            @ExcelField(title = "主图地址", attrName = "logo", align = ExcelField.Align.CENTER, sort = 240),
            @ExcelField(title = "图片地址", attrName = "images", align = ExcelField.Align.CENTER, sort = 270),
            @ExcelField(title = "价格", attrName = "price", align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "划线价格", attrName = "linePrice", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "库存", attrName = "stock", align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "重量", attrName = "weight", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "关联卡券ID", attrName = "couponIds", align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "服务时长，单位", attrName = "serviceTime", align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "初始销量", attrName = "initSale", align = ExcelField.Align.CENTER, sort = 480),
            @ExcelField(title = "商品卖点", attrName = "salePoint", align = ExcelField.Align.CENTER, sort = 510),
            @ExcelField(title = "可否使用积分抵扣", attrName = "canUsePoint", align = ExcelField.Align.CENTER, sort = 540),
            @ExcelField(title = "会员是否有折扣", attrName = "isMemberDiscount", align = ExcelField.Align.CENTER, dictType = "infra_boolean_int", sort = 570),
            @ExcelField(title = "排序", attrName = "sort", align = ExcelField.Align.CENTER, sort = 600),
            @ExcelField(title = "商品描述", attrName = "description", align = ExcelField.Align.CENTER, sort = 630),
            @ExcelField(title = "创建时间", attrName = "createTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 660),
            @ExcelField(title = "更新时间", attrName = "updateTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 690),
            @ExcelField(title = "最后操作人", attrName = "operator", align = ExcelField.Align.CENTER, sort = 720),
            @ExcelField(title = "A", attrName = "status", align = ExcelField.Align.CENTER, sort = 750),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */


}
