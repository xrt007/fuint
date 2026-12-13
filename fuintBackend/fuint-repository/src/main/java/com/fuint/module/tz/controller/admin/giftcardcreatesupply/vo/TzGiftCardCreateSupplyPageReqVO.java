package com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo;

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
public class TzGiftCardCreateSupplyPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "ID", required = false)
    private Long id;

    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "ID", required = true)
    private List<Long> ids;

    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.startNo, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡起始编号", required = false)
    private Long startNo;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.totalAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_create_supply_total_amount", required = false)
    private BigDecimal totalAmount;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.num, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡数量", required = false)
    private Integer num;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.validYear, type = Query.Type.EQ)
    @ApiModelProperty(value = "有效年数", required = false)
    private Integer validYear;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.status, type = Query.Type.EQ)
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_create_supply_status", required = false)
    private Integer status;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.shenheRemarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.giftCardIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;


    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardCreateSupplyBaseVO.Fields.remarks, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;


    /**
     * ---------------额外数据---------------
     */

}
