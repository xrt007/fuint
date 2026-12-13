package com.fuint.module.tz.controller.admin.giftcard.vo;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.account.vo.TAccountRespVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.mt.controller.admin.user.vo.MtUserRespVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupRespVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzGiftCardRespVO {

    @ApiModelProperty(value = "礼品卡ID", required = true, example = "9999")
    private Long giftCardId;

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;

    @ApiModelProperty(value = "礼品卡名称", required = false, example = "张三")
    private String giftCardName;

    @ApiModelProperty(value = "副标题", required = false)
    private String subTitle;

    @ApiModelProperty(value = "编号", required = true)
    private String cardSn;

    @ApiModelProperty(value = "卡号", required = true)
    private Long cardNo;

    @ApiModelProperty(value = "密码", required = true)
    private String cardPass;

    @ApiModelProperty(value = "盐值", required = false)
    private String salt;

    @ApiModelProperty(value = "发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type", required = true, example = "1")
    private String giftCardCreateType;

    @ApiModelProperty(value = "发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel", required = true)
    private Integer sellChannel;

    @ApiModelProperty(value = "类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type", required = true, example = "1")
    private Integer giftCardType;

    @ApiModelProperty(value = "使用条件", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal cashCondition;

    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "已使用金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal useAmount;

    @ApiModelProperty(value = "购买金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal buyAmount;

    @ApiModelProperty(value = "生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type", required = true, example = "1")
    private Integer validTimeType;

    @ApiModelProperty(value = "开始时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date startTime;

    @ApiModelProperty(value = "结束时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date endTime;

    @ApiModelProperty(value = "领券后X天起生效", required = false)
    private Integer afterReceiveDays;

    @ApiModelProperty(value = "有效天数", required = false)
    private Integer validDays;

    @ApiModelProperty(value = "库存", required = false)
    private Integer stocks;

    @ApiModelProperty(value = "适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type", required = true, example = "1")
    private Integer suitableProdType;

    @ApiModelProperty(value = "每个用户领券上限，如不填则默认为1", required = false)
    private Integer limitNum;

    @ApiModelProperty(value = "版本号", required = false)
    private Integer version;

    @ApiModelProperty(value = "礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status", required = false, example = "1")
    private Integer overdueStatus;

    @ApiModelProperty(value = "礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status", required = false, example = "1")
    private Integer putonStatus;

    @ApiModelProperty(value = "库管:外键t_account.acct_id.account_name.one2many.left", required = true, example = "9999")
    private Long storeManagerId;

    @ApiModelProperty(value = "销售:外键t_account.acct_id.account_name.one2many.left", required = true, example = "9999")
    private Long sellManagerId;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private String userId;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long groupId;

    @ApiModelProperty(value = "真实姓名", required = true, example = "张三")
    private String realName;

    @ApiModelProperty(value = "身份证号码", required = true)
    private String idCard;

    @ApiModelProperty(value = "绑定手机号", required = true)
    private String bindMobile;

    @ApiModelProperty(value = "使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status", required = true, example = "1")
    private Integer useStatus;

    @ApiModelProperty(value = "库管接管时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date storeManagerGetTime;

    @ApiModelProperty(value = "销售接管时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date sellManagerGetTime;

    @ApiModelProperty(value = "制卡时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date genTime;

    @ApiModelProperty(value = "启用时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date enableTime;

    @ApiModelProperty(value = "绑定时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date receiveTime;

    @ApiModelProperty(value = "创建时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag", required = false)
    private Integer zhuanyongFlag;

    @ApiModelProperty(value = "回收时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date huishouDate;

    @ApiModelProperty(value = "换卡时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date huankaDate;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false, example = "9999")
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


//    @ExcelFields({
//            @ExcelField(title = "礼品卡ID", attrName = "giftCardId", align = ExcelField.Align.CENTER, sort = 0),
//            @ExcelField(title = "店铺", attrName = "storeId", align = ExcelField.Align.CENTER, sort = 30),
//            @ExcelField(title = "礼品卡名称", attrName = "giftCardName", align = ExcelField.Align.CENTER, sort = 60),
//            @ExcelField(title = "副标题", attrName = "subTitle", align = ExcelField.Align.CENTER, sort = 90),
//            @ExcelField(title = "编号", attrName = "cardSn", align = ExcelField.Align.CENTER, sort = 120),
//            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, sort = 150),
//            @ExcelField(title = "密码", attrName = "cardPass", align = ExcelField.Align.CENTER, sort = 180),
//            @ExcelField(title = "盐值", attrName = "salt", align = ExcelField.Align.CENTER, sort = 210),
//            @ExcelField(title = "发售类型", attrName = "giftCardCreateType", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_gift_card_create_type", sort = 240),
//            @ExcelField(title = "发售渠道", attrName = "sellChannel", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_sell_channel", sort = 270),
//            @ExcelField(title = "类型", attrName = "giftCardType", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_gift_card_type", sort = 300),
//            @ExcelField(title = "使用条件", attrName = "cashCondition", align = ExcelField.Align.CENTER, sort = 330),
//            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_total_amount", sort = 360),
//            @ExcelField(title = "已使用金额", attrName = "useAmount", align = ExcelField.Align.CENTER, sort = 390),
//            @ExcelField(title = "购买金额", attrName = "buyAmount", align = ExcelField.Align.CENTER, sort = 420),
//            @ExcelField(title = "生效类型", attrName = "validTimeType", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_valid_time_type", sort = 450),
//            @ExcelField(title = "开始时间", attrName = "startTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 480),
//            @ExcelField(title = "结束时间", attrName = "endTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 510),
//            @ExcelField(title = "领券后X天起生效", attrName = "afterReceiveDays", align = ExcelField.Align.CENTER, sort = 540),
//            @ExcelField(title = "有效天数", attrName = "validDays", align = ExcelField.Align.CENTER, sort = 570),
//            @ExcelField(title = "库存", attrName = "stocks", align = ExcelField.Align.CENTER, sort = 600),
//            @ExcelField(title = "适用商品类型", attrName = "suitableProdType", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_suitable_prod_type", sort = 630),
//            @ExcelField(title = "每个用户领券上限，如不填则默认为1", attrName = "limitNum", align = ExcelField.Align.CENTER, sort = 660),
//            @ExcelField(title = "版本号", attrName = "version", align = ExcelField.Align.CENTER, sort = 690),
//            @ExcelField(title = "礼品卡过期状态", attrName = "overdueStatus", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_overdue_status", sort = 720),
//            @ExcelField(title = "礼品卡投放状态", attrName = "putonStatus", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_puton_status", sort = 750),
//            @ExcelField(title = "库管", attrName = "storeManagerId", align = ExcelField.Align.CENTER, sort = 780),
//            @ExcelField(title = "销售", attrName = "sellManagerId", align = ExcelField.Align.CENTER, sort = 810),
//            @ExcelField(title = "用户", attrName = "userId", align = ExcelField.Align.CENTER, sort = 840),
//            @ExcelField(title = "分组", attrName = "groupId", align = ExcelField.Align.CENTER, sort = 870),
//            @ExcelField(title = "真实姓名", attrName = "realName", align = ExcelField.Align.CENTER, sort = 900),
//            @ExcelField(title = "身份证号码", attrName = "idCard", align = ExcelField.Align.CENTER, sort = 930),
//            @ExcelField(title = "绑定手机号", attrName = "bindMobile", align = ExcelField.Align.CENTER, sort = 960),
//            @ExcelField(title = "使用状态", attrName = "useStatus", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_use_status", sort = 990),
//            @ExcelField(title = "库管接管时间", attrName = "storeManagerGetTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1020),
//            @ExcelField(title = "销售接管时间", attrName = "sellManagerGetTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1050),
//            @ExcelField(title = "制卡时间", attrName = "genTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1080),
//            @ExcelField(title = "启用时间", attrName = "enableTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1110),
//            @ExcelField(title = "绑定时间", attrName = "receiveTime", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1140),
//            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 1170),
//            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1200),
//            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 1230),
//            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1260),
//            @ExcelField(title = "是否专用", attrName = "zhuanyongFlag", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_zhuanyong_flag", sort = 1290),
//            @ExcelField(title = "回收时间", attrName = "huishouDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1320),
//            @ExcelField(title = "换卡时间", attrName = "huankaDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 1350),
//            @ExcelField(title = "所属商户", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 1380),
//            @ExcelField(title = "商户号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 1410),
//    })
//    private void importExcel() {
//
//    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false)
    private MtStoreRespVO shop;

    @ApiModelProperty(value = "库管:外键t_account.acct_id.account_name.one2many.left", required = false)
    private TAccountRespVO storeManager;

    @ApiModelProperty(value = "销售:外键t_account.acct_id.account_name.one2many.left", required = false)
    private TAccountRespVO sellManager;

    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false)
    private MtUserRespVO user;

    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false)
    private TzGiftCardGroupRespVO group;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false)
    private MtMerchantRespVO merchant;



    @ExcelFields(value = {
            @ExcelField(title = "使用日期", attrName = "useTimeStr", align = ExcelField.Align.CENTER, sort = 25),
            @ExcelField(title = "卡金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "结算数量", attrName = "totalCount", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "结算金额", attrName = "totalAmountSum", align = ExcelField.Align.CENTER, sort = 90),
    }, dataType = 3)
    public void export3() {

    }

    @ExcelFields({
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, fieldType = String.class, type = ExcelField.Type.EXPORT, sort = 10),
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, type = ExcelField.Type.IMPORT, sort = 10),
//            @ExcelField(title="密码", attrName="cardPass", align= ExcelField.Align.CENTER, sort=20),
            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "发售渠道", attrName = "sellChannel", align = ExcelField.Align.CENTER, sort = 35, dictType = "tz_gift_card_sell_channel", type = ExcelField.Type.EXPORT),
            @ExcelField(title = "已使用金额", attrName = "useAmount", align = ExcelField.Align.CENTER, sort = 40, type = ExcelField.Type.EXPORT),
            @ExcelField(title = "开始有效期: 格式yyyy/MM/dd", attrName = "startTime", align = ExcelField.Align.CENTER, sort = 70, width = 30*256, dataFormat = "yyyy/MM/dd"),
            @ExcelField(title = "结束有效期: 格式yyyy/MM/dd", attrName = "endTime", align = ExcelField.Align.CENTER, sort = 80, width = 30*256, dataFormat = "yyyy/MM/dd"),
            @ExcelField(title = "当前状态", attrName = "putonStatus", align = ExcelField.Align.CENTER, sort = 90, dictType = "tz_gift_card_puton_status", type = ExcelField.Type.EXPORT),
            @ExcelField(title = "库管账号", attrName = "storeManager.accountName", align = ExcelField.Align.CENTER, sort = 100, type = ExcelField.Type.EXPORT),
            @ExcelField(title = "入库时间", attrName = "storeManagerGetTime", align = ExcelField.Align.CENTER, sort = 120, dataFormat = "yyyy.MM.dd", type = ExcelField.Type.EXPORT),
            @ExcelField(title = "销售账号", attrName = "sellManager.accountName", align = ExcelField.Align.CENTER, sort = 150, type = ExcelField.Type.EXPORT),
            @ExcelField(title = "出库时间", attrName = "sellManagerGetTime", align = ExcelField.Align.CENTER, sort = 170, dataFormat = "yyyy.MM.dd", type = ExcelField.Type.EXPORT),
            @ExcelField(title = "开卡时间", attrName = "enableTime", align = ExcelField.Align.CENTER, sort = 170, dataFormat = "yyyy.MM.dd", type = ExcelField.Type.EXPORT),
            @ExcelField(title = "商户号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 410, type = ExcelField.Type.EXPORT),
//            @ExcelField(title="用户姓名", attrName="user.nickName", align= ExcelField.Align.CENTER, sort=100),
//            @ExcelField(title="用户手机", attrName="user.mobile", align= ExcelField.Align.CENTER, sort=110),
    })
    public void exportExcel() {
    }

}
