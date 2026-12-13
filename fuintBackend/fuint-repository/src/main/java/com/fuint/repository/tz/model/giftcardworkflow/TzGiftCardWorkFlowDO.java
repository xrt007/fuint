package com.fuint.repository.tz.model.giftcardworkflow;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.tangzc.mpe.bind.metadata.annotation.BindEntity;
import com.tangzc.mpe.bind.metadata.annotation.JoinCondition;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 专用卡管理 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_work_flow", autoResultMap = true)
@KeySequence("tz_gift_card_work_flow_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardWorkFlowDO {

    /**
     * ID
     */
    @TableId(type= IdType.AUTO)
    @ApiModelProperty(value = "ID", required = true, example = "9999")
    private Long id;
    /**
     * 名称
     */
    @ApiModelProperty(value = "名称", required = true, example = "张三")
    private String name;
    /**
     * 店铺列表
     */
    @ApiModelProperty(value = "店铺列表", required = false)
    private String shopIds;
    /**
     * 礼品卡列表
     */
    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;
    /**
     * 公司名称
     */
    @ApiModelProperty(value = "公司名称", required = false, example = "张三")
    private String companyName;
    /**
     * 营业执照
     */
    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;
    /**
     * 联络人
     */
    @ApiModelProperty(value = "联络人", required = false, example = "张三")
    private String concatName;
    /**
     * 联络电话
     */
    @ApiModelProperty(value = "联络电话", required = false)
    private String concatMobile;
    /**
     * 类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type
     *
     * 枚举 {TODO tz_gift_card_work_flow_type 对应的类}
     */
    @ApiModelProperty(value = "类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type", required = false, example = "1")
    private Integer type;
    /**
     * 状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status
     *
     * 枚举 {TODO tz_gift_card_work_flow_status 对应的类}
     */
    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status", required = true, example = "1")
    private Integer status;
    /**
     * 审核意见
     */
    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;
    /**
     * 创建者
     */
    @ApiModelProperty(value = "创建者", required = true)
    @TableField(fill = FieldFill.INSERT)
    private String createBy;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = true)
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
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;
    /**
     * 分组ID
     */
    @ApiModelProperty(value = "分组ID", required = false, example = "9999")
    private Long groupId;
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
    @BindEntity(conditions = @JoinCondition(selfField = "merchantId", joinField = "id"), selectFields = {"id", "id"})
    @TableField(exist = false)
    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left列表", required = false)
    // @EntityMapping(thisField = "merchantId", joinField = "id", select = {MtMerchantBaseVO.Fields.id, MtMerchantBaseVO.Fields.id})
    private MtMerchant merchant;
    @TableField(exist = false)
    public List<MtStore> shopList;
    @TableField(exist = false)
    public List<TzGiftCardDO> giftCardList;

    @TableField(exist = false)
    public List<Long> shopIdList;
    @TableField(exist = false)
    public List<Long> giftCardIdList;

    @TableField(exist = false)
    private TzGiftCardGroupDO giftCardGroup;

}
