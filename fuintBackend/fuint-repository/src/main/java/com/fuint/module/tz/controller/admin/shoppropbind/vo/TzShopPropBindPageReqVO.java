package com.fuint.module.tz.controller.admin.shoppropbind.vo;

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
public class TzShopPropBindPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzShopPropBindBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "主键", required = false)
    private Long id;

    @Query(propName = TzShopPropBindBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "主键", required = true)
    private List<Long> ids;

    @Query(propName = TzShopPropBindBaseVO.Fields.propType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "属性类型--从/tz/shopPropType/list或者/page关联查询", required = false)
    private String propType;


    @Query(propName = TzShopPropBindBaseVO.Fields.propName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "属性名称--从/tz/shopPropData/list或者/page关联查询", required = false)
    private String propName;


    @Query(propName = TzShopPropBindBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "绑定时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzShopPropBindBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    /**
     * ---------------额外数据---------------
     */

}
