package com.fuint.module.mt.controller.admin.store.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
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
public class MtStorePageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtStoreBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "自增ID", required = false)
    private Integer id;

    @Query(propName = MtStoreBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "自增ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtStoreBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer merchantId;


    @Query(propName = MtStoreBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺名称", required = false)
    private String name;


    @Query(propName = MtStoreBaseVO.Fields.qrCode, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺二维码", required = false)
    private String qrCode;


    @Query(propName = MtStoreBaseVO.Fields.logo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺LOGO", required = false)
    private String logo;


    @Query(propName = MtStoreBaseVO.Fields.isDefault, type = Query.Type.LIKE)
    @ApiModelProperty(value = "是否默认--字典键infra_boolean_yn", required = false)
    private String isDefault;


    @Query(propName = MtStoreBaseVO.Fields.contact, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;


    @Query(propName = MtStoreBaseVO.Fields.wxMchId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信支付商户号", required = false)
    private String wxMchId;


    @Query(propName = MtStoreBaseVO.Fields.wxSpMchId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信支付特约商户号", required = false)
    private String wxSpMchId;


    @Query(propName = MtStoreBaseVO.Fields.wxSpAppId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信支付服务商appId", required = false)
    private String wxSpAppId;


    @Query(propName = MtStoreBaseVO.Fields.wxApiV2, type = Query.Type.LIKE)
    @ApiModelProperty(value = "微信支付APIv2密钥", required = false)
    private String wxApiV2;


    @Query(propName = MtStoreBaseVO.Fields.wxCertPath, type = Query.Type.LIKE)
    @ApiModelProperty(value = "微信支付证书", required = false)
    private String wxCertPath;


    @Query(propName = MtStoreBaseVO.Fields.alipayAppId, type = Query.Type.EQ)
    @ApiModelProperty(value = "支付宝appId", required = false)
    private String alipayAppId;


    @Query(propName = MtStoreBaseVO.Fields.alipayPrivateKey, type = Query.Type.LIKE)
    @ApiModelProperty(value = "支付宝应用私钥", required = false)
    private String alipayPrivateKey;


    @Query(propName = MtStoreBaseVO.Fields.alipayPublicKey, type = Query.Type.LIKE)
    @ApiModelProperty(value = "支付宝应用公钥", required = false)
    private String alipayPublicKey;


    @Query(propName = MtStoreBaseVO.Fields.phone, type = Query.Type.LIKE)
    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;


    @Query(propName = MtStoreBaseVO.Fields.address, type = Query.Type.LIKE)
    @ApiModelProperty(value = "地址", required = false)
    private String address;


    @Query(propName = MtStoreBaseVO.Fields.latitude, type = Query.Type.LIKE)
    @ApiModelProperty(value = "经度", required = false)
    private String latitude;


    @Query(propName = MtStoreBaseVO.Fields.longitude, type = Query.Type.LIKE)
    @ApiModelProperty(value = "维度", required = false)
    private String longitude;


    @Query(propName = MtStoreBaseVO.Fields.distance, type = Query.Type.EQ)
    @ApiModelProperty(value = "距离", required = false)
    private BigDecimal distance;


    @Query(propName = MtStoreBaseVO.Fields.hours, type = Query.Type.LIKE)
    @ApiModelProperty(value = "营业时间", required = false)
    private String hours;


    @Query(propName = MtStoreBaseVO.Fields.license, type = Query.Type.LIKE)
    @ApiModelProperty(value = "营业执照", required = false)
    private String license;


    @Query(propName = MtStoreBaseVO.Fields.creditCode, type = Query.Type.LIKE)
    @ApiModelProperty(value = "统一社会信用码", required = false)
    private String creditCode;


    @Query(propName = MtStoreBaseVO.Fields.bankName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "银行名称", required = false)
    private String bankName;


    @Query(propName = MtStoreBaseVO.Fields.bankCardName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "银行卡账户名", required = false)
    private String bankCardName;


    @Query(propName = MtStoreBaseVO.Fields.bankCardNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "银行卡卡号", required = false)
    private String bankCardNo;


    @Query(propName = MtStoreBaseVO.Fields.bankNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;


    @Query(propName = MtStoreBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String description;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtStoreBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtStoreBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtStoreBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态：A=有效/启用，D=无效--字典键mt_store_status", required = false)
    private String status;


    @Query(propName = MtStoreBaseVO.Fields.operator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    @Query(propName = MtStoreBaseVO.Fields.giftCardGroupId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long giftCardGroupId;


    @Query(propName = MtStoreBaseVO.Fields.giftCardOpenFlag, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag", required = false)
    private Integer giftCardOpenFlag;


    @Query(propName = MtStoreBaseVO.Fields.shopProps, type = Query.Type.LIKE)
    @ApiModelProperty(value = "店铺属性", required = false)
    private String shopProps;


    /**
     * ---------------额外数据---------------
     */
    @TableField(exist = false)
    private Long giftCardGroupIdNew;

    @TableField(exist = false)
    // @ApiModelProperty(hidden = true, accessMode = ApiModelProperty.AccessMode.READ_ONLY)
    public List<TzShopPropBindSaveReqVO> shopPropListNew;

}
