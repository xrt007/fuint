package com.fuint.repository.system.model.dictdata;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 字典数据 DO
 *
 * @author yunchao
 */
@TableName(value = "system_dict_data", autoResultMap = true)
@KeySequence("system_dict_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class SystemDictDataDO {

    /**
     * 字典编码
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "字典编码", required = true, example = "9999")
    private Long id;
    /**
     * 父级编号
     */
    @ApiModelProperty(value = "父级编号", required = false)
    private Long parentCode;
    /**
     * 所有父级编号
     */
    @ApiModelProperty(value = "所有父级编号", required = false)
    private String parentCodes;
    /**
     * 排序号（升序）
     */
    @ApiModelProperty(value = "排序号（升序）", required = false)
    private Integer treeSort;
    /**
     * 所有排序号
     */
    @ApiModelProperty(value = "所有排序号", required = false)
    private String treeSorts;
    /**
     * 是否最末级--字典键infra_boolean_int
     * <p>
     * 枚举 {TODO infra_boolean_int 对应的类}
     */
    @ApiModelProperty(value = "是否最末级--字典键infra_boolean_int", required = false)
    private String treeLeaf;
    /**
     * 层次级别
     */
    @ApiModelProperty(value = "层次级别", required = false)
    private BigDecimal treeLevel;
    /**
     * 全节点名
     */
    @ApiModelProperty(value = "全节点名", required = false)
    private String treeNames;
    /**
     * 字典标签
     */
    @ApiModelProperty(value = "字典标签", required = true)
    private String label;
    /**
     * 字典键值
     */
    @ApiModelProperty(value = "字典键值", required = true)
    private String value;
    /**
     * 字典类型:外键system_dict_type.type.name.one2many.left
     */
    @TableField("dict_type")
    @ApiModelProperty(value = "字典类型:外键system_dict_type.type.name.one2many.left", required = true, example = "1")
    private String dictType;
    /**
     * 状态:0=正常, 1=停用--字典键system_dict_data_status
     * <p>
     * 枚举 {TODO system_dict_data_status 对应的类}
     */
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_data_status", required = true, example = "1")
    private Integer status;
    /**
     * 颜色类型
     */
    @ApiModelProperty(value = "颜色类型", required = false, example = "1")
    private String colorType;
    /**
     * css 样式
     */
    @ApiModelProperty(value = "css 样式", required = false)
    private String cssClass;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = false, example = "你猜")
    private String remark;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = false)
    private String creator;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
    private Date createTime;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = false)
    private String updater;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = true)
    private Date updateTime;
    /**
     * 是否删除--字典键infra_boolean_string
     * <p>
     * 枚举 {TODO infra_boolean_string 对应的类}
     */
    @TableLogic(value = "0", delval = "1")
    @ApiModelProperty(value = "是否删除--字典键infra_boolean_string", required = true)
    private Boolean deleted;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "dictType", joinField = "type"), selectFields = {"type", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "字典类型:外键system_dict_type.type.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "dictType", joinField = "type", select = {SystemDictTypeBaseVO.Fields.type, SystemDictTypeBaseVO.Fields.name})
    private SystemDictTypeDO dict;


}
