package com.fuint.module.tz.controller.admin.giftcardgroup.vo;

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
public class TzGiftCardGroupPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardGroupBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "ID", required = false)
    private Long id;

    @Query(propName = TzGiftCardGroupBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "ID", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardGroupBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "名称", required = false)
    private String name;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.companyName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "公司名称", required = false)
    private String companyName;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.businessLicensePic, type = Query.Type.LIKE)
    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.concatName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联络人", required = false)
    private String concatName;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.concatMobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联络电话", required = false)
    private String concatMobile;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardGroupBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardGroupBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardGroupBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardGroupBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardGroupBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    /**
     * ---------------额外数据---------------
     */

}
