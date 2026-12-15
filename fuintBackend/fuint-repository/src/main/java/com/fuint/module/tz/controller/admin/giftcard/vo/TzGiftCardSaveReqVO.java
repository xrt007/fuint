package com.fuint.module.tz.controller.admin.giftcard.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
public class TzGiftCardSaveReqVO {

    @ApiModelProperty(value = "礼品卡ID", required = true)
    private Long giftCardId;

    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;

    @ApiModelProperty(value = "礼品卡名称", required = false)
    private String giftCardName;

    @ApiModelProperty(value = "副标题", required = false)
    private String subTitle;

    @NotEmpty(message = "编号不能为空")
    @ApiModelProperty(value = "编号", required = true)
    private String cardSn;

    @NotNull(message = "卡号不能为空")
    @ApiModelProperty(value = "卡号", required = true)
    private Long cardNo;

    @NotEmpty(message = "密码不能为空")
    @ApiModelProperty(value = "密码", required = true)
    private String cardPass;

    @ApiModelProperty(value = "盐值", required = false)
    private String salt;

    @NotEmpty(message = "发售类型不能为空")
    @ApiModelProperty(value = "发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type", required = true)
    private String giftCardCreateType;

    @NotNull(message = "发售渠道不能为空")
    @ApiModelProperty(value = "发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel", required = true)
    private Integer sellChannel;

    @NotNull(message = "类型不能为空")
    @ApiModelProperty(value = "类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type", required = true)
    private Integer giftCardType;

    @ApiModelProperty(value = "使用条件", required = false)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal cashCondition;

    @NotNull(message = "卡面金额不能为空")
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal totalAmount;

    @NotNull(message = "已使用金额不能为空")
    @ApiModelProperty(value = "已使用金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal useAmount;

    @NotNull(message = "购买金额不能为空")
    @ApiModelProperty(value = "购买金额", required = true)
    @NumberFormat(pattern = "###0.00")
    private BigDecimal buyAmount;

    @NotNull(message = "生效类型不能为空")
    @ApiModelProperty(value = "生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type", required = true)
    private Integer validTimeType;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "开始时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date startTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结束时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date endTime;

    @ApiModelProperty(value = "领券后X天起生效", required = false)
    private Integer afterReceiveDays;

    @ApiModelProperty(value = "有效天数", required = false)
    private Integer validDays;

    @ApiModelProperty(value = "库存", required = false)
    private Integer stocks;

    @NotNull(message = "适用商品类型不能为空")
    @ApiModelProperty(value = "适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type", required = true)
    private Integer suitableProdType;

    @ApiModelProperty(value = "每个用户领券上限，如不填则默认为1", required = false)
    private Integer limitNum;

    @ApiModelProperty(value = "版本号", required = false)
    private Integer version;

    @ApiModelProperty(value = "礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status", required = false)
    private Integer overdueStatus;

    @ApiModelProperty(value = "礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status", required = false)
    private Integer putonStatus;

    @NotNull(message = "库管不能为空")
    @ApiModelProperty(value = "库管--从/mt/tAccount/list或者/page关联查询", required = true)
    private Long storeManagerId;

    @NotNull(message = "销售不能为空")
    @ApiModelProperty(value = "销售--从/mt/tAccount/list或者/page关联查询", required = true)
    private Long sellManagerId;

    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;

    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long groupId;

    @NotEmpty(message = "真实姓名不能为空")
    @ApiModelProperty(value = "真实姓名", required = true)
    private String realName;

    @NotEmpty(message = "身份证号码不能为空")
    @ApiModelProperty(value = "身份证号码", required = true)
    private String idCard;

    @NotEmpty(message = "绑定手机号不能为空")
    @ApiModelProperty(value = "绑定手机号", required = true)
    private String bindMobile;

    @NotNull(message = "使用状态不能为空")
    @ApiModelProperty(value = "使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status", required = true)
    private Integer useStatus;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "库管接管时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date storeManagerGetTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "销售接管时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date sellManagerGetTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "制卡时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date genTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "启用时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date enableTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "绑定时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date receiveTime;

    @ApiModelProperty(value = "是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag", required = false)
    private Integer zhuanyongFlag;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "回收时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date huishouDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "换卡时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    private Date huankaDate;

    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */


}
