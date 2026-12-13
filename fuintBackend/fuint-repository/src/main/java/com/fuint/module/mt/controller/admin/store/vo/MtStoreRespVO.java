package com.fuint.module.mt.controller.admin.store.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffRespVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class MtStoreRespVO {

    @ApiModelProperty(value = "自增ID", required = true, example = "9999")
    private Integer id;

    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left", required = false, example = "9999")
    private Integer merchantId;

    @ApiModelProperty(value = "店铺名称", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "店铺二维码", required = false)
    private String qrCode;

    @ApiModelProperty(value = "店铺LOGO", required = false)
    private String logo;

    @ApiModelProperty(value = "是否默认--字典键infra_boolean_yn", required = true)
    private String isDefault;

    @ApiModelProperty(value = "联系人姓名", required = false)
    private String contact;

    @ApiModelProperty(value = "微信支付商户号", required = false, example = "9999")
    private String wxMchId;

    @ApiModelProperty(value = "微信支付特约商户号", required = false, example = "9999")
    private String wxSpMchId;

    @ApiModelProperty(value = "微信支付服务商appId", required = false, example = "9999")
    private String wxSpAppId;

    @ApiModelProperty(value = "微信支付APIv2密钥", required = false)
    private String wxApiV2;

    @ApiModelProperty(value = "微信支付证书", required = false)
    private String wxCertPath;

    @ApiModelProperty(value = "支付宝appId", required = false, example = "9999")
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

    @ApiModelProperty(value = "银行名称", required = false, example = "张三")
    private String bankName;

    @ApiModelProperty(value = "银行卡账户名", required = false, example = "张三")
    private String bankCardName;

    @ApiModelProperty(value = "银行卡卡号", required = false)
    private String bankCardNo;

    @ApiModelProperty(value = "开户行联行号", required = false)
    private String bankNo;

    @ApiModelProperty(value = "备注信息", required = false, example = "你猜")
    private String description;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateTime;

    @ApiModelProperty(value = "状态：A=有效/启用，D=无效--字典键mt_store_status", required = false, example = "1")
    private String status;

    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long giftCardGroupId;

    @ApiModelProperty(value = "礼品卡启用状态：0=未启用，1=已启用--字典键mt_store_gift_card_open_flag", required = true)
    private Integer giftCardOpenFlag;

    @ApiModelProperty(value = "店铺属性", required = true)
    private String shopProps;



    @ExcelFields({
        @ExcelField(title = "商户编号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 30),
        @ExcelField(title = "店铺名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 30),
//        @ExcelField(title = "店长用户", attrName = "userId", align = ExcelField.Align.CENTER, sort = 60),
//        @ExcelField(title = "店铺简介", attrName = "intro", align = ExcelField.Align.CENTER, sort = 90),
//            @ExcelField(title = "店长", attrName = "shopOwner", align = ExcelField.Align.CENTER, sort = 120),
        @ExcelField(title = "开户人", attrName = "bankCardName", align = ExcelField.Align.CENTER, sort = 125),
        @ExcelField(title = "银行卡", attrName = "bankCardNo", align = ExcelField.Align.CENTER, sort = 130),
        @ExcelField(title = "开户银行", attrName = "bankName", align = ExcelField.Align.CENTER, sort = 135),
        @ExcelField(title = "开户行联行号", attrName = "bankNo", align = ExcelField.Align.CENTER, sort = 140),
        @ExcelField(title = "账号", attrName = "mobile", align = ExcelField.Align.CENTER, sort = 150),
//        @ExcelField(title = "登录密码", attrName = "password", align = ExcelField.Align.CENTER, sort = 180),
        @ExcelField(title = "店铺联系电话", attrName = "phone", align = ExcelField.Align.CENTER, sort = 210),
//        @ExcelField(title = "店铺所在纬度", attrName = "shopLat", align = ExcelField.Align.CENTER, sort = 240),
//        @ExcelField(title = "店铺所在经度", attrName = "shopLng", align = ExcelField.Align.CENTER, sort = 270),
        @ExcelField(title = "店铺详细地址", attrName = "address", align = ExcelField.Align.CENTER, sort = 300),
//            @ExcelField(title = "省份", attrName = "province", align = ExcelField.Align.CENTER, sort = 330),
//        @ExcelField(title = "店铺所在省份Id", attrName = "provinceId", align = ExcelField.Align.CENTER, sort = 360),
//            @ExcelField(title = "城市", attrName = "city", align = ExcelField.Align.CENTER, sort = 390),
//        @ExcelField(title = "店铺所在城市id", attrName = "cityId", align = ExcelField.Align.CENTER, sort = 420),
//            @ExcelField(title = "区域", attrName = "area", align = ExcelField.Align.CENTER, sort = 450),
//        @ExcelField(title = "店铺所在区域Id", attrName = "areaId", align = ExcelField.Align.CENTER, sort = 480),
//        @ExcelField(title = "店铺logo", attrName = "shopLogo", align = ExcelField.Align.CENTER, sort = 510),
        @ExcelField(title = "店铺状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "mt_store_status", sort = 540),
//        @ExcelField(title = "创建时间", attrName = "createTime", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 570),
        @ExcelField(title = "更新时间", attrName = "updateTime", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 600, type = ExcelField.Type.EXPORT),
//        @ExcelField(title = "分销开关", attrName = "isDistribution", align = ExcelField.Align.CENTER, dictType = "tz_shop_detail_is_distribution", sort = 630),
//        @ExcelField(title = "营业执照", attrName = "businessLicense", align = ExcelField.Align.CENTER, sort = 660),
//        @ExcelField(title = "身份证正面", attrName = "identityCardFront", align = ExcelField.Align.CENTER, sort = 690),
//        @ExcelField(title = "身份证反面", attrName = "identityCardLater", align = ExcelField.Align.CENTER, sort = 720),
        @ExcelField(title = "礼品卡启用状态", attrName = "giftCardOpenFlag", align = ExcelField.Align.CENTER, dictType = "tz_shop_detail_gift_card_open_flag", sort = 840),
//            @ExcelField(title="单笔最大限制", attrName="oneLimit", align = ExcelField.Align.CENTER, sort=850),
//            @ExcelField(title="日累计最大限制", attrName="oneDayLimit", align = ExcelField.Align.CENTER, sort=860),
//            @ExcelField(title="扣点设置：扣除多少，比如0.01则扣除1/100", attrName="pointDeduction", align = ExcelField.Align.CENTER, sort=890),
//        @ExcelField(title = "店铺属性", attrName = "shopProps", align = ExcelField.Align.CENTER, sort = 870),
        @ExcelField(title = "店铺收银员1", attrName = "shopUserBindList[0].mobile", align = ExcelField.Align.CENTER, sort = 1870),
        @ExcelField(title = "店铺收银员2", attrName = "shopUserBindList[1].mobile", align = ExcelField.Align.CENTER, sort = 1880),
        @ExcelField(title = "店铺收银员3", attrName = "shopUserBindList[2].mobile", align = ExcelField.Align.CENTER, sort = 1890),
        @ExcelField(title = "店铺收银员4", attrName = "shopUserBindList[3].mobile", align = ExcelField.Align.CENTER, sort = 1900),
        @ExcelField(title = "店铺收银员5", attrName = "shopUserBindList[4].mobile", align = ExcelField.Align.CENTER, sort = 1910),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "商户:外键mt_merchant.id.name.one2many.left", required = false)
    private MtMerchantRespVO merchant;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false)
    private TzGiftCardGroupRespVO giftCardGroup;

    @TableField(exist = false)
    // @ApiModelProperty(hidden = true, accessMode = ApiModelProperty.AccessMode.READ_ONLY)
    public List<MtStaffRespVO> shopUserBindList;


    @ExcelFields(value = {
        @ExcelField(title = "店铺名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 10),
        @ExcelField(title = "礼品卡启用状态：未启用，已启用", attrName = "giftCardOpenFlag", dictType = "tz_shop_detail_gift_card_open_flag", align = ExcelField.Align.CENTER, sort = 20),
        @ExcelField(title = "单笔最大限制", attrName = "oneLimit", align = ExcelField.Align.CENTER, sort = 30),
        @ExcelField(title = "日累计最大限制", attrName = "oneDayLimit", align = ExcelField.Align.CENTER, sort = 60),
        @ExcelField(title = "扣点设置：扣除多少，比如0.01则扣除1/100", attrName = "pointDeduction", align = ExcelField.Align.CENTER, sort = 90),
    }, dataType = 1)
    private void exportConfig() {

    }

    @ExcelFields(value = {
        @ExcelField(title = "商户编号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 30),
        @ExcelField(title = "店铺名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 40),
//        @ExcelField(title = "店长用户", attrName = "userId", align = ExcelField.Align.CENTER, sort = 60),
//        @ExcelField(title = "店铺简介", attrName = "intro", align = ExcelField.Align.CENTER, sort = 90),
//            @ExcelField(title = "店长", attrName = "shopOwner", align = ExcelField.Align.CENTER, sort = 120),
        @ExcelField(title = "店铺账号（密码默认：wy123456）", attrName = "mobile", width = 40 * 256, align = ExcelField.Align.CENTER, sort = 50),
        @ExcelField(title = "开户人", attrName = "bankCardName", align = ExcelField.Align.CENTER, sort = 125),
        @ExcelField(title = "银行卡号", attrName = "bankCardNo", align = ExcelField.Align.CENTER, sort = 130),
        @ExcelField(title = "收款方开户行", attrName = "bankName", align = ExcelField.Align.CENTER, sort = 140),
        @ExcelField(title = "开户行联行号", attrName = "bankNo", align = ExcelField.Align.CENTER, sort = 170),
//        @ExcelField(title = "登录密码", attrName = "password", align = ExcelField.Align.CENTER, sort = 180),
        @ExcelField(title = "店铺联系电话", attrName = "phone", align = ExcelField.Align.CENTER, sort = 210),
//        @ExcelField(title = "店铺所在纬度", attrName = "shopLat", align = ExcelField.Align.CENTER, sort = 240),
//        @ExcelField(title = "店铺所在经度", attrName = "shopLng", align = ExcelField.Align.CENTER, sort = 270),
        @ExcelField(title = "店铺详细地址", attrName = "address", align = ExcelField.Align.CENTER, sort = 300),
//            @ExcelField(title = "省份", attrName = "province", align = ExcelField.Align.CENTER, sort = 330),
//        @ExcelField(title = "店铺所在省份Id", attrName = "provinceId", align = ExcelField.Align.CENTER, sort = 360),
//            @ExcelField(title = "城市", attrName = "city", align = ExcelField.Align.CENTER, sort = 390),
//        @ExcelField(title = "店铺所在城市id", attrName = "cityId", align = ExcelField.Align.CENTER, sort = 420),
//            @ExcelField(title = "区域", attrName = "area", align = ExcelField.Align.CENTER, sort = 450),
//        @ExcelField(title = "店铺所在区域Id", attrName = "areaId", align = ExcelField.Align.CENTER, sort = 480),
//        @ExcelField(title = "店铺logo", attrName = "shopLogo", align = ExcelField.Align.CENTER, sort = 510),
//            @ExcelField(title = "店铺状态", attrName = "shopStatus", align = ExcelField.Align.CENTER, sort = 540),
//        @ExcelField(title = "创建时间", attrName = "createTime", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 570),
//            @ExcelField(title = "更新时间", attrName = "updateTime", align = ExcelField.Align.CENTER, dataFormat = "yyyy/MM/dd HH:mm:ss", sort = 600, type = ExcelField.Type.EXPORT),
//        @ExcelField(title = "分销开关", attrName = "isDistribution", align = ExcelField.Align.CENTER, dictType = "tz_shop_detail_is_distribution", sort = 630),
//        @ExcelField(title = "营业执照", attrName = "businessLicense", align = ExcelField.Align.CENTER, sort = 660),
//        @ExcelField(title = "身份证正面", attrName = "identityCardFront", align = ExcelField.Align.CENTER, sort = 690),
//        @ExcelField(title = "身份证反面", attrName = "identityCardLater", align = ExcelField.Align.CENTER, sort = 720),
        @ExcelField(title = "礼品卡启用状态:(已启用/未启用)", attrName = "giftCardOpenFlag", width = 40 * 256, align = ExcelField.Align.CENTER, dictType = "tz_shop_detail_gift_card_open_flag", sort = 840),
//            @ExcelField(title="单笔最大限制", attrName="oneLimit", align = ExcelField.Align.CENTER, sort=850),
//            @ExcelField(title="日累计最大限制", attrName="oneDayLimit", align = ExcelField.Align.CENTER, sort=860),
//            @ExcelField(title="扣点设置：扣除多少，比如0.01则扣除1/100", attrName="pointDeduction", align = ExcelField.Align.CENTER, sort=890),
//        @ExcelField(title = "店铺属性", attrName = "shopProps", align = ExcelField.Align.CENTER, sort = 870),
//            @ExcelField(title = "店铺收银员1", attrName = "shopUserBindList[0].mobile", align = ExcelField.Align.CENTER, sort = 1870),
//            @ExcelField(title = "店铺收银员2", attrName = "shopUserBindList[1].mobile", align = ExcelField.Align.CENTER, sort = 1880),
//            @ExcelField(title = "店铺收银员3", attrName = "shopUserBindList[2].mobile", align = ExcelField.Align.CENTER, sort = 1890),
//            @ExcelField(title = "店铺收银员4", attrName = "shopUserBindList[3].mobile", align = ExcelField.Align.CENTER, sort = 1900),
//            @ExcelField(title = "店铺收银员5", attrName = "shopUserBindList[4].mobile", align = ExcelField.Align.CENTER, sort = 1910),
        @ExcelField(title = "备注", attrName = "description", align = ExcelField.Align.CENTER, sort = 850),
    }, dataType = 10)
    private void exportDetail() {

    }

    private String merchantNo;

    private String mobile;

    @TableField(exist = false)
    private Double oneLimit = 0.00;
    @TableField(exist = false)
    private Double oneDayLimit = 0.00;
    @TableField(exist = false)
    private Double pointDeduction = 0.00;


}
