package com.fuint.module.system.controller.admin.dictdata.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class SystemDictDataUpdateStatusReqVO {

    @ApiModelProperty(value = "字典编码", required = true)
    private Long id;

    @ApiModelProperty(value = "可选，批量id更新，字典编码", required = false)
    private List<Long> ids;

    @ApiModelProperty(value = "可选更新参数，是否最末级--字典键infra_boolean_int", required = false)
    private String treeLeaf;

    @ApiModelProperty(value = "可选更新参数，状态:0=正常, 1=停用--字典键system_dict_data_status", required = false)
    private Integer status;

    /**
     * ---------------额外数据---------------
     */

}
