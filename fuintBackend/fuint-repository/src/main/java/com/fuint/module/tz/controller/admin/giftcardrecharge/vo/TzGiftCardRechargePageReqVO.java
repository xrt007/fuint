package com.fuint.module.tz.controller.admin.giftcardrecharge.vo;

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
public class TzGiftCardRechargePageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardRechargeBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡充值记录id", required = false)
    private Long id;

    @Query(propName = TzGiftCardRechargeBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "礼品卡充值记录id", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardRechargeBaseVO.Fields.giftCardId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡--从/tz/giftCard/list或者/page关联查询", required = false)
    private Long giftCardId;


    @Query(propName = TzGiftCardRechargeBaseVO.Fields.amount, type = Query.Type.EQ)
    @ApiModelProperty(value = "充值金额", required = false)
    private BigDecimal amount;


    @Query(propName = TzGiftCardRechargeBaseVO.Fields.beforeAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "充值前金额", required = false)
    private BigDecimal beforeAmount;


    @Query(propName = TzGiftCardRechargeBaseVO.Fields.afterAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "充值后金额", required = false)
    private BigDecimal afterAmount;


    @Query(propName = TzGiftCardRechargeBaseVO.Fields.remark, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注", required = false)
    private String remark;


    @Query(propName = TzGiftCardRechargeBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardRechargeBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardRechargeBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardRechargeBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    /**
     * ---------------额外数据---------------
     */

}
