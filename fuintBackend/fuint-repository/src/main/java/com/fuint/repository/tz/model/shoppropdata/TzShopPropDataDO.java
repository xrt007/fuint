package com.fuint.repository.tz.model.shoppropdata;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.tz.model.shopproptype.TzShopPropTypeDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 店铺属性内容 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_shop_prop_data", autoResultMap = true)
@KeySequence("tz_shop_prop_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzShopPropDataDO {

    /**
     * 字典编码
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "字典编码", required = true, example = "9999")
    private Long propId;
    /**
     * 本级排序号（升序）
     */
    @ApiModelProperty(value = "本级排序号（升序）", required = true)
    private BigDecimal treeSort;
    /**
     * 字典标签
     */
    @ApiModelProperty(value = "字典标签", required = true)
    private String propLabel;
    /**
     * 字典键值
     */
    @ApiModelProperty(value = "字典键值", required = true)
    private String propValue;
    /**
     * 字典类型:外键tz_shop_prop_type.prop_type.one2many.left
     */
    @TableField("prop_type")
    @ApiModelProperty(value = "字典类型:外键tz_shop_prop_type.prop_type.one2many.left", required = true, example = "1")
    private String propType;
    /**
     * 系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys
     * <p>
     * 枚举 {TODO tz_shop_prop_data_is_sys 对应的类}
     */
    @ApiModelProperty(value = "系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys", required = true)
    private String isSys;
    /**
     * 字典描述
     */
    @ApiModelProperty(value = "字典描述", required = false, example = "你猜")
    private String description;
    /**
     * 图标
     */
    @ApiModelProperty(value = "图标", required = false, example = "https://www.anfunqi.com")
    private String iconUrl;
    /**
     * 是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag
     * <p>
     * 枚举 {TODO tz_shop_prop_data_ad_flag 对应的类}
     */
    @ApiModelProperty(value = "是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag", required = true)
    private Integer adFlag;
    /**
     * 首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show
     * <p>
     * 枚举 {TODO tz_shop_prop_data_index_show 对应的类}
     */
    @ApiModelProperty(value = "首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show", required = true)
    private Integer indexShow;
    /**
     * 状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status
     * <p>
     * 枚举 {TODO tz_shop_prop_data_status 对应的类}
     */
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status", required = true, example = "1")
    private String status;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = true)
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    @TableField(fill = FieldFill.INSERT)
    private Date createDate;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private String updateBy;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    @TableField(fill = FieldFill.UPDATE)
    private Date updateDate;
    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    /**
     * ---------------额外数据---------------
     */


}
