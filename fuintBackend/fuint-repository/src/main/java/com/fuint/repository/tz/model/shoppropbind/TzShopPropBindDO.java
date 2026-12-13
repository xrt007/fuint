package com.fuint.repository.tz.model.shoppropbind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtStore;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;

/**
 * 商家属性绑定 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_shop_prop_bind", autoResultMap = true)
@KeySequence("tz_shop_prop_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzShopPropBindDO {

    /**
     * 主键
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "主键", required = true, example = "9999")
    private Long id;
    /**
     * 属性类型:外键tz_shop_prop_type.prop_type.one2many.left
     */
    @TableField("prop_type")
    @ApiModelProperty(value = "属性类型:外键tz_shop_prop_type.prop_type.one2many.left", required = false, example = "1")
    private String propType;
    /**
     * 属性名称:外键tz_shop_prop_data.prop_value.one2many.left
     */
    @TableField("prop_name")
    @ApiModelProperty(value = "属性名称:外键tz_shop_prop_data.prop_value.one2many.left", required = false, example = "张三")
    private String propName;
    /**
     * 店铺:外键mt_store.id.name.one2many.left
     */
    @TableField("store_id")
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;
    /**
     * 绑定时间
     */
    @ApiModelProperty(value = "绑定时间", required = false)
    private Date createTime;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "storeId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeId", joinField = "id", select = {MtStoreBaseVO.Fields.id, MtStoreBaseVO.Fields.id})
    private MtStore shop;

}
