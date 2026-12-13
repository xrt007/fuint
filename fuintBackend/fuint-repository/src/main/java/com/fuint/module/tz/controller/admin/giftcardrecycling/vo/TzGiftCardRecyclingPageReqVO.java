package com.fuint.module.tz.controller.admin.giftcardrecycling.vo;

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
public class TzGiftCardRecyclingPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "ID", required = false)
    private Long id;

    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "ID", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.giftCardIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.type, type = Query.Type.EQ)
    @ApiModelProperty(value = "类型：0=回收卡（退卡）， 1=换卡--字典键tz_gift_card_recycling_type", required = false)
    private Integer type;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_recycling_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.shenheRemarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardRecyclingBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    /**
     * ---------------额外数据---------------
     */

}
