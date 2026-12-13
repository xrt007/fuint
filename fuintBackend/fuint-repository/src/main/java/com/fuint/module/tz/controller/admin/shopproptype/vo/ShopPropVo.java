package com.fuint.module.tz.controller.admin.shopproptype.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ShopPropVo {

    @ApiModelProperty(value = "属性ID", required = true)
    private Long propId;

    @ApiModelProperty(value = "属性名", required = true)
    private String label;

    @ApiModelProperty(value = "属性值", required = true)
    private String value;

    @ApiModelProperty(value = "叶子节点", required = true)
    private boolean leaf;

    @ApiModelProperty(value = "子节点", required = true)
    private List<ShopPropVo> children;

    public ShopPropVo(String label, String value) {
        this.label = label;
        this.value = value;
    }

    public ShopPropVo(String label, String value, boolean leaf) {
        this.label = label;
        this.value = value;
        this.leaf = leaf;
    }

    public ShopPropVo(String label, String value, boolean leaf, List<ShopPropVo> children) {
        this.label = label;
        this.value = value;
        this.leaf = leaf;
        this.children = children;
    }

    public ShopPropVo(Long propId, String label, String value, boolean leaf) {
        this.label = label;
        this.value = value;
        this.leaf = leaf;
        this.propId = propId;
    }

    public ShopPropVo(Long propId, String label, String value, boolean leaf, List<ShopPropVo> children) {
        this.label = label;
        this.value = value;
        this.leaf = leaf;
        this.children = children;
        this.propId = propId;
    }

}
