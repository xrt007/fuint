package com.fuint.module.tz.controller.admin.giftcard.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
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
public class TzGiftCardPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TzGiftCardBaseVO.Fields.giftCardId, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡ID", required = false)
    private Long giftCardId;

    @Query(propName = TzGiftCardBaseVO.Fields.giftCardId, type = Query.Type.IN)
    @ApiModelProperty(value = "礼品卡ID", required = true)
    private List<Long> giftCardIds;

    @Query(propName = TzGiftCardBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "店铺--从/mt/store/list或者/page关联查询", required = false)
    private Long storeId;


    @Query(propName = TzGiftCardBaseVO.Fields.giftCardName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "礼品卡名称", required = false)
    private String giftCardName;


    @Query(propName = TzGiftCardBaseVO.Fields.subTitle, type = Query.Type.LIKE)
    @ApiModelProperty(value = "副标题", required = false)
    private String subTitle;


    @Query(propName = TzGiftCardBaseVO.Fields.cardSn, type = Query.Type.LIKE)
    @ApiModelProperty(value = "编号", required = false)
    private String cardSn;


    @Query(propName = TzGiftCardBaseVO.Fields.cardNo, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡号", required = false)
    private Long cardNo;


    @Query(propName = TzGiftCardBaseVO.Fields.cardPass, type = Query.Type.LIKE)
    @ApiModelProperty(value = "密码", required = false)
    private String cardPass;


    @Query(propName = TzGiftCardBaseVO.Fields.salt, type = Query.Type.LIKE)
    @ApiModelProperty(value = "盐值", required = false)
    private String salt;


    @Query(propName = TzGiftCardBaseVO.Fields.giftCardCreateType, type = Query.Type.LIKE)
    @ApiModelProperty(value = "发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type", required = false)
    private String giftCardCreateType;


    @Query(propName = TzGiftCardBaseVO.Fields.sellChannel, type = Query.Type.EQ)
    @ApiModelProperty(value = "发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel", required = false)
    private Integer sellChannel;


    @Query(propName = TzGiftCardBaseVO.Fields.giftCardType, type = Query.Type.EQ)
    @ApiModelProperty(value = "类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type", required = false)
    private Integer giftCardType;


    @Query(propName = TzGiftCardBaseVO.Fields.cashCondition, type = Query.Type.EQ)
    @ApiModelProperty(value = "使用条件", required = false)
    private BigDecimal cashCondition;


    @Query(propName = TzGiftCardBaseVO.Fields.totalAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = false)
    private BigDecimal totalAmount;


    @Query(propName = TzGiftCardBaseVO.Fields.useAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "已使用金额", required = false)
    private BigDecimal useAmount;


    @Query(propName = TzGiftCardBaseVO.Fields.buyAmount, type = Query.Type.EQ)
    @ApiModelProperty(value = "购买金额", required = false)
    private BigDecimal buyAmount;


    @Query(propName = TzGiftCardBaseVO.Fields.validTimeType, type = Query.Type.EQ)
    @ApiModelProperty(value = "生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type", required = false)
    private Integer validTimeType;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "开始时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.startTime, type = Query.Type.BETWEEN)
    private Date[] startTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "结束时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.endTime, type = Query.Type.BETWEEN)
    private Date[] endTime;

    @Query(propName = TzGiftCardBaseVO.Fields.afterReceiveDays, type = Query.Type.EQ)
    @ApiModelProperty(value = "领券后X天起生效", required = false)
    private Integer afterReceiveDays;


    @Query(propName = TzGiftCardBaseVO.Fields.validDays, type = Query.Type.EQ)
    @ApiModelProperty(value = "有效天数", required = false)
    private Integer validDays;


    @Query(propName = TzGiftCardBaseVO.Fields.stocks, type = Query.Type.EQ)
    @ApiModelProperty(value = "库存", required = false)
    private Integer stocks;


    @Query(propName = TzGiftCardBaseVO.Fields.suitableProdType, type = Query.Type.EQ)
    @ApiModelProperty(value = "适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type", required = false)
    private Integer suitableProdType;


    @Query(propName = TzGiftCardBaseVO.Fields.limitNum, type = Query.Type.EQ)
    @ApiModelProperty(value = "每个用户领券上限，如不填则默认为1", required = false)
    private Integer limitNum;


    @Query(propName = TzGiftCardBaseVO.Fields.version, type = Query.Type.EQ)
    @ApiModelProperty(value = "版本号", required = false)
    private Integer version;


    @Query(propName = TzGiftCardBaseVO.Fields.overdueStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status", required = false)
    private Integer overdueStatus;


    @Query(propName = TzGiftCardBaseVO.Fields.putonStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status", required = false)
    private Integer putonStatus;


    @Query(propName = TzGiftCardBaseVO.Fields.storeManagerId, type = Query.Type.EQ)
    @ApiModelProperty(value = "库管--从/mt/tAccount/list或者/page关联查询", required = false)
    private Long storeManagerId;


    @Query(propName = TzGiftCardBaseVO.Fields.sellManagerId, type = Query.Type.EQ)
    @ApiModelProperty(value = "销售--从/mt/tAccount/list或者/page关联查询", required = false)
    private Long sellManagerId;


    @Query(propName = TzGiftCardBaseVO.Fields.userId, type = Query.Type.EQ)
    @ApiModelProperty(value = "用户--从/mt/user/list或者/page关联查询", required = false)
    private String userId;


    @Query(propName = TzGiftCardBaseVO.Fields.groupId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分组--从/tz/giftCardGroup/list或者/page关联查询", required = false)
    private Long groupId;


    @Query(propName = TzGiftCardBaseVO.Fields.realName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "真实姓名", required = false)
    private String realName;


    @Query(propName = TzGiftCardBaseVO.Fields.idCard, type = Query.Type.EQ)
    @ApiModelProperty(value = "身份证号码", required = false)
    private String idCard;


    @Query(propName = TzGiftCardBaseVO.Fields.bindMobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "绑定手机号", required = false)
    private String bindMobile;


    @Query(propName = TzGiftCardBaseVO.Fields.useStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status", required = false)
    private Integer useStatus;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "库管接管时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.storeManagerGetTime, type = Query.Type.BETWEEN)
    private Date[] storeManagerGetTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "销售接管时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.sellManagerGetTime, type = Query.Type.BETWEEN)
    private Date[] sellManagerGetTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "制卡时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.genTime, type = Query.Type.BETWEEN)
    private Date[] genTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "启用时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.enableTime, type = Query.Type.BETWEEN)
    private Date[] enableTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "绑定时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.receiveTime, type = Query.Type.BETWEEN)
    private Date[] receiveTime;

    @Query(propName = TzGiftCardBaseVO.Fields.createBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "创建者", required = false)
    private String createBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @Query(propName = TzGiftCardBaseVO.Fields.updateBy, type = Query.Type.LIKE)
    @ApiModelProperty(value = "更新者", required = false)
    private String updateBy;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.updateDate, type = Query.Type.BETWEEN)
    private Date[] updateDate;

    @Query(propName = TzGiftCardBaseVO.Fields.zhuanyongFlag, type = Query.Type.EQ)
    @ApiModelProperty(value = "是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag", required = false)
    private Integer zhuanyongFlag;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "回收时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.huishouDate, type = Query.Type.BETWEEN)
    private Date[] huishouDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "换卡时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.huankaDate, type = Query.Type.BETWEEN)
    private Date[] huankaDate;

    @Query(propName = TzGiftCardBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户--从/mt/merchant/list或者/page关联查询", required = false)
    private Long merchantId;


    @Query(propName = TzGiftCardBaseVO.Fields.merchantNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    /**
     * ---------------额外数据---------------
     */

    @ApiParam(value = "按天导出统计数据")
    private String dateType;

    @ApiModelProperty(value = "查询的数据类型", required = false)
    private String dataType;

    @ApiModelProperty(value = "是否是商管", required = false)
    public boolean roleGiftCardManager;

    @ApiModelProperty(value = "是否是库管", required = false)
    public boolean roleStoreManager;

    @ApiModelProperty(value = "是否是销售", required = false)
    public boolean roleSellManager;

    @ApiModelProperty(value = "当前登录用户", required = false)
    public Long currentUserId;

    @ApiModelProperty(value = "是否是销售", required = false)
    private boolean sellerFlag;

    @ApiModelProperty(value = "是否结算", required = false)
    private boolean settlementFlag;

    private String yearMonthDay;
    private String yearMonth;
    private String dateStaticType;
    @ApiModelProperty(value = "投放状态", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.putonStatus, type = Query.Type.GE)
    public Integer putonStatusStart;
    @ApiModelProperty(value = "投放状态", required = false)
    @Query(propName = TzGiftCardBaseVO.Fields.putonStatus, type = Query.Type.GT)
    public Integer putonStatusStartNo;

    @TableField(exist = false)
    @ApiModelProperty(value = "库管id", required = false)
    public Long storeManagerStartNo;

    @TableField(exist = false)
    @ApiModelProperty(value = "销售人员id", required = false)
    public Long sellManagerStartNo;

    @ApiModelProperty(value = "收银员Id", required = false)
    public String cashierId;

    @ApiModelProperty(value = "投放状态", required = false)
    public List<Integer> putonStatusList;

    @TableField(exist = false)
    private boolean countFlag;

    @TableField(exist = false)
    private boolean groupByTotalAmount;

    @TableField(exist = false)
    private boolean groupByGroup;

    @TableField(exist = false)
    public Integer putonStatusUpdate;

    @TableField(exist = false)
    @Query(propName = TzGiftCardBaseVO.Fields.cardNo, type = Query.Type.GE)
    private Long cardNoStart;

    @TableField(exist = false)
    @Query(propName = TzGiftCardBaseVO.Fields.cardNo, type = Query.Type.LE)
    private Long cardNoEnd;

    @TableField(exist = false)
    public Long groupIdNew;
    @TableField(exist = false)
    private String realNameNew;
    @TableField(exist = false)
    private String idCardNew;
    @TableField(exist = false)
    private String bindMobileNew;

    @TableField(exist = false)
    public String startDateStr;

    @TableField(exist = false)
    public String urlPrefix;

    @TableField(exist = false)
    private String realNameLike;
    @TableField(exist = false)
    private String idCardLike;
    @TableField(exist = false)
    private String bindMobileLike;

    @TableField(exist = false)
    public Boolean endTimeNotNull;

    @TableField(exist = false)
    private List<Long> ids;

    @ApiModelProperty(value = "已使用金额起始")
    public Double useAmountStartNo;

}
