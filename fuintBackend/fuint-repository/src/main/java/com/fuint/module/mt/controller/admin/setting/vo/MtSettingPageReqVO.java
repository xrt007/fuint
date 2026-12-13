package com.fuint.module.mt.controller.admin.setting.vo;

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
public class MtSettingPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtSettingBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "自增ID", required = false)
    private Integer id;

    @Query(propName = MtSettingBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "自增ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtSettingBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商户ID", required = false)
    private Integer merchantId;


    @Query(propName = MtSettingBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "店铺ID", required = false)
    private Integer storeId;


    @Query(propName = MtSettingBaseVO.Fields.type, type = Query.Type.LIKE)
    @ApiModelProperty(value = "类型", required = false)
    private String type;


    @Query(propName = MtSettingBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "配置项", required = false)
    private String name;


    @Query(propName = MtSettingBaseVO.Fields.value, type = Query.Type.LIKE)
    @ApiModelProperty(value = "配置值", required = false)
    private String value;


    @Query(propName = MtSettingBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "配置说明", required = false)
    private String description;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtSettingBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtSettingBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtSettingBaseVO.Fields.operator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    @Query(propName = MtSettingBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态 A启用；D禁用", required = false)
    private String status;


    /**
     * ---------------额外数据---------------
     */

}
