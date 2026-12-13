package com.fuint.module.system.controller.admin.dictdata.vo;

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
public class SystemDictDataPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = SystemDictDataBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "字典编码", required = false)
    private Long id;

    @Query(propName = SystemDictDataBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "字典编码", required = true)
    private List<Long> ids;

    @Query(propName = SystemDictDataBaseVO.Fields.parentCode, type = Query.Type.EQ)
    @ApiModelProperty(value = "父级编号", required = false)
    private Long parentCode;


    @Query(propName = SystemDictDataBaseVO.Fields.parentCodes, type = Query.Type.LIKE)
    @ApiModelProperty(value = "所有父级编号", required = false)
    private String parentCodes;


    @Query(propName = SystemDictDataBaseVO.Fields.treeSort, type = Query.Type.EQ)
    @ApiModelProperty(value = "排序号（升序）", required = false)
    private Integer treeSort;


    @Query(propName = SystemDictDataBaseVO.Fields.treeSorts, type = Query.Type.LIKE)
    @ApiModelProperty(value = "所有排序号", required = false)
    private String treeSorts;


    @Query(propName = SystemDictDataBaseVO.Fields.treeLeaf, type = Query.Type.LIKE)
    @ApiModelProperty(value = "是否最末级--字典键infra_boolean_int", required = false)
    private String treeLeaf;


    @Query(propName = SystemDictDataBaseVO.Fields.treeLevel, type = Query.Type.EQ)
    @ApiModelProperty(value = "层次级别", required = false)
    private BigDecimal treeLevel;


    @Query(propName = SystemDictDataBaseVO.Fields.treeNames, type = Query.Type.LIKE)
    @ApiModelProperty(value = "全节点名", required = false)
    private String treeNames;


    @Query(propName = SystemDictDataBaseVO.Fields.label, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典标签", required = false)
    private String label;


    @Query(propName = SystemDictDataBaseVO.Fields.value, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典键值", required = false)
    private String value;


    @Query(propName = SystemDictDataBaseVO.Fields.dictType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典类型--从/system/dictType/list或者/page关联查询", required = false)
    private String dictType;


    @Query(propName = SystemDictDataBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_data_status", required = false)
    private Integer status;


    @Query(propName = SystemDictDataBaseVO.Fields.colorType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "颜色类型", required = false)
    private String colorType;


    @Query(propName = SystemDictDataBaseVO.Fields.cssClass, type = Query.Type.LIKE)
    @ApiModelProperty(value = "css 样式", required = false)
    private String cssClass;


    @Query(propName = SystemDictDataBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = SystemDictDataBaseVO.Fields.creator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String creator;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = SystemDictDataBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @Query(propName = SystemDictDataBaseVO.Fields.updater, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updater;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = SystemDictDataBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    /**
     * ---------------额外数据---------------
     */

}
