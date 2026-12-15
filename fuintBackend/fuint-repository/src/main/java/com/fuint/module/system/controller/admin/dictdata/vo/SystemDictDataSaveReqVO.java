package com.fuint.module.system.controller.admin.dictdata.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import java.math.BigDecimal;

@Data
public class SystemDictDataSaveReqVO {

    @ApiModelProperty(value = "字典编码", required = true)
    private Long id;

    @ApiModelProperty(value = "父级编号", required = false)
    private Long parentCode;

    @ApiModelProperty(value = "所有父级编号", required = false)
    private String parentCodes;

    @ApiModelProperty(value = "排序号（升序）", required = false)
    private Integer treeSort;

    @ApiModelProperty(value = "所有排序号", required = false)
    private String treeSorts;

    @ApiModelProperty(value = "是否最末级--字典键infra_boolean_int", required = false)
    private String treeLeaf;

    @ApiModelProperty(value = "层次级别", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal treeLevel;

    @ApiModelProperty(value = "全节点名", required = false)
    private String treeNames;

    @NotEmpty(message = "字典标签不能为空")
    @ApiModelProperty(value = "字典标签", required = true)
    private String label;

    @NotEmpty(message = "字典键值不能为空")
    @ApiModelProperty(value = "字典键值", required = true)
    private String value;

    @NotEmpty(message = "字典类型不能为空")
    @ApiModelProperty(value = "字典类型--从/system/dictType/list或者/page关联查询", required = true)
    private String dictType;

    // @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_data_status", required = true)
    private Integer status;

    @ApiModelProperty(value = "颜色类型", required = false)
    private String colorType;

    @ApiModelProperty(value = "css 样式", required = false)
    private String cssClass;

    @ApiModelProperty(value = "备注", required = false)
    private String remark;

    /**
     * ---------------额外数据---------------
     */


}
