package com.fuint.module.mt.controller.admin.staff.vo;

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
public class MtStaffPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtStaffBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "自增ID", required = false)
    private Integer id;

    @Query(propName = MtStaffBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "自增ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtStaffBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer merchantId;


    @Query(propName = MtStaffBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Integer storeId;


    @Query(propName = MtStaffBaseVO.Fields.userId, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private Integer userId;


    @Query(propName = MtStaffBaseVO.Fields.category, type = Query.Type.EQ)
    @ApiModelProperty(value = "员工类别：1=店长，2=收银员，3=销售人员，4=服务人员--字典键mt_staff_category", required = false)
    private Integer category;


    @Query(propName = MtStaffBaseVO.Fields.mobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "手机号码", required = false)
    private String mobile;


    @Query(propName = MtStaffBaseVO.Fields.realName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "真实姓名", required = false)
    private String realName;


    @Query(propName = MtStaffBaseVO.Fields.wechat, type = Query.Type.LIKE)
    @ApiModelProperty(value = "微信号", required = false)
    private String wechat;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtStaffBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtStaffBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtStaffBaseVO.Fields.auditedStatus, type = Query.Type.LIKE)
    @ApiModelProperty(value = "审核状态：A=审核通过，U=未审核，D=无效--字典键mt_staff_audited_status", required = false)
    private String auditedStatus;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "审核时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtStaffBaseVO.Fields.auditedTime, type = Query.Type.BETWEEN)
    private Date[] auditedTime;

    @Query(propName = MtStaffBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String description;


    /**
     * ---------------额外数据---------------
     */

}
