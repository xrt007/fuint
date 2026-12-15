package com.fuint.module.mt.controller.admin.store.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
public class MtStoreSaveReqVO {

    @ApiModelProperty(value = "自增ID", required = true)
    private Integer id;

    @ApiModelProperty(value = "商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Integer merchantId;

    @NotEmpty(message = "店铺名称不能为空")
    @ApiModelProperty(value = "店铺名称", required = true)
    private String name;

    @ApiModelProperty(value = "店铺二维码", required = false)
    private String qrCode;

    @ApiModelProperty(value = "店铺LOGO", required = false)
    private String logo;

    @ApiModelProperty(value = "是否默认--字典键infra_boolean_yn", required = true)
    private String isDefault;

    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;

    @ApiModelProperty(value = "微信支付商户号", required = false)
    private String wxMchId;

    @ApiModelProperty(value = "微信支付特约商户号", required = false)
    private String wxSpMchId;

    @ApiModelProperty(value = "微信支付服务商appId", required = false)
    private String wxSpAppId;

    @ApiModelProperty(value = "微信支付APIv2密钥", required = false)
    private String wxApiV2;

    @ApiModelProperty(value = "微信支付证书", required = false)
    private String wxCertPath;

    @ApiModelProperty(value = "支付宝appId", required = false)
    private String alipayAppId;

    @ApiModelProperty(value = "支付宝应用私钥", required = false)
    private String alipayPrivateKey;

    @ApiModelProperty(value = "支付宝应用公钥", required = false)
    private String alipayPublicKey;

    @ApiModelProperty(value = "联系电话", required = false)
    private String phone;

    @ApiModelProperty(value = "地址", required = false)
    private String address;

    @ApiModelProperty(value = "经度", required = false)
    private String latitude;

    @ApiModelProperty(value = "维度", required = false)
    private String longitude;

    @ApiModelProperty(value = "距离", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal distance;

    @ApiModelProperty(value = "营业时间", required = false)
    private String hours;

    @ApiModelProperty(value = "营业执照", required = false)
    private String license;

    @ApiModelProperty(value = "统一社会信用码", required = false)
    private String creditCode;

    @ApiModelProperty(value = "银行名称", required = false)
    private String bankName;

    @ApiModelProperty(value = "银行卡账户名", required = false)
    private String bankCardName;

    @ApiModelProperty(value = "银行卡卡号", required = false)
    private String bankCardNo;

    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;

    @ApiModelProperty(value = "备注信息", required = false)
    private String description;

    @ApiModelProperty(value = "状态：A=有效/启用，D=无效--字典键mt_store_status", required = false)
    private String status;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long giftCardGroupId;

    @ApiModelProperty(value = "礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag", required = true)
    private Integer giftCardOpenFlag;

    @ApiModelProperty(value = "店铺属性", required = true)
    private String shopProps;

    /**
     * ---------------额外数据---------------
     */

    @TableField(exist = false)
    // @ApiModelProperty(hidden = true, accessMode = ApiModelProperty.AccessMode.READ_ONLY)
    public List<TzShopPropBindSaveReqVO> shopPropListNew;


}
