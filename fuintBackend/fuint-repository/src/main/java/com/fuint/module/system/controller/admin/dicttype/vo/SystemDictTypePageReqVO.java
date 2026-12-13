package com.fuint.module.system.controller.admin.dicttype.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SystemDictTypePageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = SystemDictTypeBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "字典主键", required = false)
    private Long id;

    @Query(propName = SystemDictTypeBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "字典主键", required = true)
    private List<Long> ids;

    @Query(propName = SystemDictTypeBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典名称", required = false)
    private String name;


    @Query(propName = SystemDictTypeBaseVO.Fields.type, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典类型", required = false)
    private String type;


    @Query(propName = SystemDictTypeBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态:0=正常, 1=停用--字典键system_dict_type_status", required = false)
    private Integer status;


    @Query(propName = SystemDictTypeBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = SystemDictTypeBaseVO.Fields.creator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String creator;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = SystemDictTypeBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @Query(propName = SystemDictTypeBaseVO.Fields.updater, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updater;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = SystemDictTypeBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    /**
     * ---------------额外数据---------------
     */

}
