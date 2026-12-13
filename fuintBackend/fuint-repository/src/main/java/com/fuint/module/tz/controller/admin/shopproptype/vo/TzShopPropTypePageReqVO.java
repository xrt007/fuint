package com.fuint.module.tz.controller.admin.shopproptype.vo;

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
public class TzShopPropTypePageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzShopPropTypeBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "编号", required = false)
    private Long id;

    @Query(propName = TzShopPropTypeBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "编号", required = true)
    private List<Long> ids;

    @Query(propName = TzShopPropTypeBaseVO.Fields.propName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典名称", required = false)
    private String propName;


    @Query(propName = TzShopPropTypeBaseVO.Fields.propType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典类型", required = false)
    private String propType;


    @Query(propName = TzShopPropTypeBaseVO.Fields.isSys, type = Query.Type.LIKE)
    @ApiModelProperty(value = "是否系统字典--字典键infra_boolean_int", required = false)
    private String isSys;


    @Query(propName = TzShopPropTypeBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_type_status", required = false)
    private String status;


    @Query(propName = TzShopPropTypeBaseVO.Fields.treeSort, type = Query.Type.EQ)
    @ApiModelProperty(value = "排序", required = false)
    private Integer treeSort;


    @Query(propName = TzShopPropTypeBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzShopPropTypeBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzShopPropTypeBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzShopPropTypeBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzShopPropTypeBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    /**
     * ---------------额外数据---------------
     */

}
