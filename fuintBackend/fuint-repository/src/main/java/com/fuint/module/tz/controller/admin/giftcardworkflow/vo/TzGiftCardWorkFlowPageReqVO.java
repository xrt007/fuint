package com.fuint.module.tz.controller.admin.giftcardworkflow.vo;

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
public class TzGiftCardWorkFlowPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "ID", required = false)
    private Long id;

    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "ID", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "名称", required = false)
    private String name;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.shopIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "店铺列表", required = false)
    private String shopIds;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.giftCardIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.companyName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "公司名称", required = false)
    private String companyName;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.businessLicensePic, type = Query.Type.LIKE)
    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.concatName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联络人", required = false)
    private String concatName;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.concatMobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联络电话", required = false)
    private String concatMobile;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.type, type = Query.Type.EQ)
    @ApiModelProperty(value = "类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type", required = false)
    private Integer type;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.shenheRemarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.groupId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分组ID", required = false)
    private Long groupId;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardWorkFlowBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    /**
     * ---------------额外数据---------------
     */

}
