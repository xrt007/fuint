package com.fuint.module.tz.controller.admin.shoppropdata.vo;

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
public class TzShopPropDataPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzShopPropDataBaseVO.Fields.propId, type = Query.Type.EQ)
    @ApiModelProperty(value = "字典编码", required = false)
    private Long propId;

    @Query(propName = TzShopPropDataBaseVO.Fields.propId, type = Query.Type.IN)
    @ApiModelProperty(value = "字典编码", required = true)
    private List<Long> propIds;

    @Query(propName = TzShopPropDataBaseVO.Fields.treeSort, type = Query.Type.EQ)
    @ApiModelProperty(value = "本级排序号（升序）", required = false)
    private BigDecimal treeSort;


    @Query(propName = TzShopPropDataBaseVO.Fields.propLabel, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典标签", required = false)
    private String propLabel;


    @Query(propName = TzShopPropDataBaseVO.Fields.propValue, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典键值", required = false)
    private String propValue;


    @Query(propName = TzShopPropDataBaseVO.Fields.propType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典类型--从/tz/shopPropType/list或者/page关联查询", required = false)
    private String propType;


    @Query(propName = TzShopPropDataBaseVO.Fields.isSys, type = Query.Type.LIKE)
    @ApiModelProperty(value = "系统内置：1=是， 0=否--字典键tz_shop_prop_data_is_sys", required = false)
    private String isSys;


    @Query(propName = TzShopPropDataBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "字典描述", required = false)
    private String description;


    @Query(propName = TzShopPropDataBaseVO.Fields.iconUrl, type = Query.Type.LIKE)
    @ApiModelProperty(value = "图标", required = false)
    private String iconUrl;


    @Query(propName = TzShopPropDataBaseVO.Fields.adFlag, type = Query.Type.EQ)
    @ApiModelProperty(value = "是否开启广告：0=不启用，1=启用--字典键tz_shop_prop_data_ad_flag", required = false)
    private Integer adFlag;


    @Query(propName = TzShopPropDataBaseVO.Fields.indexShow, type = Query.Type.EQ)
    @ApiModelProperty(value = "首页显示：0=不显示，1=显示--字典键tz_shop_prop_data_index_show", required = false)
    private Integer indexShow;


    @Query(propName = TzShopPropDataBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_shop_prop_data_status", required = false)
    private String status;


    @Query(propName = TzShopPropDataBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzShopPropDataBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzShopPropDataBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzShopPropDataBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzShopPropDataBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    /**
     * ---------------额外数据---------------
     */

}
