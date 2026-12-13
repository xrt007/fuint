package com.fuint.module.mt.controller.admin.merchant.vo;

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
public class MtMerchantPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtMerchantBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "自增ID", required = false)
    private Integer id;

    @Query(propName = MtMerchantBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "自增ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtMerchantBaseVO.Fields.type, type = Query.Type.LIKE)
    @ApiModelProperty(value = "类型，restaurant：餐饮；retail：零售；service：服务；other：其他", required = false)
    private String type;


    @Query(propName = MtMerchantBaseVO.Fields.logo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "logo", required = false)
    private String logo;


    @Query(propName = MtMerchantBaseVO.Fields.no, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String no;


    @Query(propName = MtMerchantBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户名称", required = false)
    private String name;


    @Query(propName = MtMerchantBaseVO.Fields.contact, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;


    @Query(propName = MtMerchantBaseVO.Fields.phone, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;


    @Query(propName = MtMerchantBaseVO.Fields.address, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联系地址", required = false)
    private String address;


    @Query(propName = MtMerchantBaseVO.Fields.wxAppId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信小程序appId", required = false)
    private String wxAppId;


    @Query(propName = MtMerchantBaseVO.Fields.wxAppSecret, type = Query.Type.LIKE)
    @ApiModelProperty(value = "微信小程序秘钥", required = false)
    private String wxAppSecret;


    @Query(propName = MtMerchantBaseVO.Fields.wxOfficialAppId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信公众号appId", required = false)
    private String wxOfficialAppId;


    @Query(propName = MtMerchantBaseVO.Fields.wxOfficialAppSecret, type = Query.Type.LIKE)
    @ApiModelProperty(value = "微信公众号秘钥", required = false)
    private String wxOfficialAppSecret;


    @Query(propName = MtMerchantBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String description;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtMerchantBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtMerchantBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtMerchantBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态，A：有效/启用；D：无效", required = false)
    private String status;


    @Query(propName = MtMerchantBaseVO.Fields.operator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    /**
     * ---------------额外数据---------------
     */

}
