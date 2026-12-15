package com.fuint.repository.tz.model.giftcard;

import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.*;
/**
 * 礼品卡 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card", autoResultMap = true)
@KeySequence("tz_gift_card_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardDO {

    /**
     * 礼品卡ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "礼品卡ID", required = true, example = "9999")
    private Long giftCardId;
    /**
     * 店铺:外键mt_store.id.name.one2many.left
     */
    @TableField("store_id")
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left", required = false, example = "9999")
    private Long storeId;
    /**
     * 礼品卡名称
     */
    @ApiModelProperty(value = "礼品卡名称", required = false, example = "张三")
    private String giftCardName;
    /**
     * 副标题
     */
    @ApiModelProperty(value = "副标题", required = false)
    private String subTitle;
    /**
     * 编号
     */
    @ApiModelProperty(value = "编号", required = true)
    private String cardSn;
    /**
     * 卡号
     */
    @ApiModelProperty(value = "卡号", required = true)
    private Long cardNo;
    /**
     * 密码
     */
    @ApiModelProperty(value = "密码", required = true)
    private String cardPass;
    /**
     * 盐值
     */
    @ApiModelProperty(value = "盐值", required = false)
    private String salt;
    /**
     * 发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type
     * <p>
     * 枚举 {TODO tz_gift_card_gift_card_create_type 对应的类}
     */
    @ApiModelProperty(value = "发售类型：1=晟达·心悦--字典键tz_gift_card_gift_card_create_type", required = true, example = "1")
    private String giftCardCreateType;
    /**
     * 发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel
     * <p>
     * 枚举 {TODO tz_gift_card_sell_channel 对应的类}
     */
    @ApiModelProperty(value = "发售渠道：1=渠道1,2=渠道2,3=渠道3,4=渠道4,5=渠道5,6=渠道6,7=渠道7,8=渠道8,9=渠道9,0=渠道0--字典键tz_gift_card_sell_channel", required = true)
    private Integer sellChannel;
    /**
     * 类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type
     * <p>
     * 枚举 {TODO tz_gift_card_gift_card_type 对应的类}
     */
    @ApiModelProperty(value = "类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名--字典键tz_gift_card_gift_card_type", required = true, example = "1")
    private Integer giftCardType;
    /**
     * 使用条件
     */
    @ApiModelProperty(value = "使用条件", required = false)
    private BigDecimal cashCondition;
    /**
     * 卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount
     * <p>
     * 枚举 {TODO tz_gift_card_total_amount 对应的类}
     */
    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = true)
    private BigDecimal totalAmount;
    /**
     * 已使用金额
     */
    @ApiModelProperty(value = "已使用金额", required = true)
    private BigDecimal useAmount;
    /**
     * 购买金额
     */
    @ApiModelProperty(value = "购买金额", required = true)
    private BigDecimal buyAmount;
    /**
     * 生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type
     * <p>
     * 枚举 {TODO tz_gift_card_valid_time_type 对应的类}
     */
    @ApiModelProperty(value = "生效类型: 1=固定时间--字典键tz_gift_card_valid_time_type", required = true, example = "1")
    private Integer validTimeType;
    /**
     * 开始时间
     */
    @ApiModelProperty(value = "开始时间", required = false)
    private Date startTime;
    /**
     * 结束时间
     */
    @ApiModelProperty(value = "结束时间", required = false)
    private Date endTime;
    /**
     * 领券后X天起生效
     */
    @ApiModelProperty(value = "领券后X天起生效", required = false)
    private Integer afterReceiveDays;
    /**
     * 有效天数
     */
    @ApiModelProperty(value = "有效天数", required = false)
    private Integer validDays;
    /**
     * 库存
     */
    @ApiModelProperty(value = "库存", required = false)
    private Integer stocks;
    /**
     * 适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type
     * <p>
     * 枚举 {TODO tz_gift_card_suitable_prod_type 对应的类}
     */
    @ApiModelProperty(value = "适用商品类型: 0=全部商品参与, 1=指定商品参与, 2=指定商品不参与--字典键tz_gift_card_suitable_prod_type", required = true, example = "1")
    private Integer suitableProdType;
    /**
     * 每个用户领券上限，如不填则默认为1
     */
    @ApiModelProperty(value = "每个用户领券上限，如不填则默认为1", required = false)
    private Integer limitNum;
    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号", required = false)
    private Integer version;
    /**
     * 礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status
     * <p>
     * 枚举 {TODO tz_gift_card_overdue_status 对应的类}
     */
    @ApiModelProperty(value = "礼品卡过期状态: 0=过期, 1=未过期--字典键tz_gift_card_overdue_status", required = false, example = "1")
    private Integer overdueStatus;
    /**
     * 礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status
     * <p>
     * 枚举 {TODO tz_gift_card_puton_status 对应的类}
     */
    @ApiModelProperty(value = "礼品卡投放状态: -1=未制卡, 0=已制卡, 1=已投放, 2=已下架, 3=等待审核，6=入库，9=出库，12=换卡--字典键tz_gift_card_puton_status", required = false, example = "1")
    private Integer putonStatus;
    /**
     * 库管:外键t_account.acct_id.account_name.one2many.left
     */
    @TableField("store_manager_id")
    @ApiModelProperty(value = "库管:外键t_account.acct_id.account_name.one2many.left", required = true, example = "9999")
    private Long storeManagerId;
    /**
     * 销售:外键t_account.acct_id.account_name.one2many.left
     */
    @TableField("sell_manager_id")
    @ApiModelProperty(value = "销售:外键t_account.acct_id.account_name.one2many.left", required = true, example = "9999")
    private Long sellManagerId;
    /**
     * 用户:外键mt_user.id.mobile.one2many.left
     */
    @TableField("user_id")
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left", required = false, example = "9999")
    private String userId;
    /**
     * 分组:外键tz_gift_card_group.id.one2many.left
     */
    @TableField("group_id")
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left", required = false, example = "9999")
    private Long groupId;
    /**
     * 真实姓名
     */
    @ApiModelProperty(value = "真实姓名", required = true, example = "张三")
    private String realName;
    /**
     * 身份证号码
     */
    @ApiModelProperty(value = "身份证号码", required = true)
    private String idCard;
    /**
     * 绑定手机号
     */
    @ApiModelProperty(value = "绑定手机号", required = true)
    private String bindMobile;
    /**
     * 使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status
     * <p>
     * 枚举 {TODO tz_gift_card_use_status 对应的类}
     */
    @ApiModelProperty(value = "使用状态：0=未使用，1=使用中--字典键tz_gift_card_use_status", required = true, example = "1")
    private Integer useStatus;
    /**
     * 库管接管时间
     */
    @ApiModelProperty(value = "库管接管时间", required = false)
    private Date storeManagerGetTime;
    /**
     * 销售接管时间
     */
    @ApiModelProperty(value = "销售接管时间", required = false)
    private Date sellManagerGetTime;
    /**
     * 制卡时间
     */
    @ApiModelProperty(value = "制卡时间", required = false)
    private Date genTime;
    /**
     * 启用时间
     */
    @ApiModelProperty(value = "启用时间", required = false)
    private Date enableTime;
    /**
     * 绑定时间
     */
    @ApiModelProperty(value = "绑定时间", required = false)
    private Date receiveTime;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = false)
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = false)
    @TableField(fill = FieldFill.INSERT)
    private Date createDate;
    /**
     * 更新者
     */
    @ApiModelProperty(value = "更新者", required = false)
    @TableField(fill = FieldFill.UPDATE)
    private String updateBy;
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", required = false)
    @TableField(fill = FieldFill.UPDATE)
    private Date updateDate;
    /**
     * 是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag
     * <p>
     * 枚举 {TODO tz_gift_card_zhuanyong_flag 对应的类}
     */
    @ApiModelProperty(value = "是否专用：0=否，1=是--字典键tz_gift_card_zhuanyong_flag", required = false)
    private Integer zhuanyongFlag;
    /**
     * 回收时间
     */
    @ApiModelProperty(value = "回收时间", required = false)
    private Date huishouDate;
    /**
     * 换卡时间
     */
    @ApiModelProperty(value = "换卡时间", required = false)
    private Date huankaDate;
    /**
     * 所属商户:外键mt_merchant.id.no.one2many.left
     */
    @TableField("merchant_id")
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false, example = "9999")
    private Long merchantId;
    /**
     * 商户号
     */
    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;

    /**
     * ---------------额外数据---------------
     */
    @BindEntity(conditions = @JoinCondition(selfField = "storeId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "店铺:外键mt_store.id.name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeId", joinField = "id", select = {MtStoreBaseVO.Fields.id, MtStoreBaseVO.Fields.name})
    private MtStore shop;

    @BindEntity(conditions = @JoinCondition(selfField = "storeManagerId", joinField = "acctId"), selectFields = {"acctId", "accountName"})
    @TableField(exist = false)
    @ApiModelProperty(value = "库管:外键t_account.acct_id.account_name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "storeManagerId", joinField = "acctId", select = {TAccountBaseVO.Fields.acctId, TAccountBaseVO.Fields.accountName})
    private TAccount storeManager;

    @BindEntity(conditions = @JoinCondition(selfField = "sellManagerId", joinField = "acctId"), selectFields = {"acctId", "accountName"})
    @TableField(exist = false)
    @ApiModelProperty(value = "销售:外键t_account.acct_id.account_name.one2many.left列表", required = false)
    // @EntityMapping(thisField = "sellManagerId", joinField = "acctId", select = {TAccountBaseVO.Fields.acctId, TAccountBaseVO.Fields.accountName})
    private TAccount sellManager;

    @BindEntity(conditions = @JoinCondition(selfField = "userId", joinField = "id"), selectFields = {"id", "mobile"})
    @TableField(exist = false)
    @ApiModelProperty(value = "用户:外键mt_user.id.mobile.one2many.left列表", required = false)
    // @EntityMapping(thisField = "userId", joinField = "id", select = {MtUserBaseVO.Fields.id, MtUserBaseVO.Fields.mobile})
    private MtUser user;

    @BindEntity(conditions = @JoinCondition(selfField = "groupId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "分组:外键tz_gift_card_group.id.one2many.left列表", required = false)
    // @EntityMapping(thisField = "groupId", joinField = "id", select = {TzGiftCardGroupBaseVO.Fields.id, TzGiftCardGroupBaseVO.Fields.name})
    private TzGiftCardGroupDO group;

    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "name"})
    @TableField(exist = false)
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.name})
    private MtMerchant merchant;


    @TableField(exist = false)
    private Long totalCount;

    @TableField(exist = false)
    private boolean groupByTotalAmount;

    @ApiModelProperty(value = "卡面金额: 100=100, 500=500, 1000=1000, 5000=5000, 10000=10000--字典键tz_gift_card_total_amount", required = true)
    @TableField(exist = false)
    private String totalAmountStr;

    @TableField(exist = false)
    public BigDecimal totalAmountSum;

    @TableField(exist = false)
    private Long cardNoStart;

    @TableField(exist = false)
    private Long cardNoEnd;

    @TableField(exist = false)
    public String leftAmount;

    @TableField(exist = false)
    public BigDecimal limit;

    @TableField(exist = false)
    public String cardUrl;

    @ExcelFields(value = {
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 20),
            @ExcelField(title = "二维码链接", attrName = "cardUrl", align = ExcelField.Align.CENTER, width = 80 * 256, sort = 30),
    }, dataType = 1)
    public void exportQrCode1() {
    }

    @ExcelFields(value = {
            @ExcelField(title = "卡号", attrName = "cardNo", align = ExcelField.Align.CENTER, sort = 10),
            @ExcelField(title = "密码", attrName = "cardPass", align = ExcelField.Align.CENTER, sort = 20),
            @ExcelField(title = "卡面金额", attrName = "totalAmount", align = ExcelField.Align.CENTER, sort = 25),
            @ExcelField(title = "二维码链接", attrName = "cardUrl", align = ExcelField.Align.CENTER, width = 80 * 256, sort = 30),
    }, dataType = 2)
    public void exportQrCode2() {
    }

}
