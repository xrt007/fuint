package com.fuint.module.tz.controller.admin.giftcardworkflow.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelFields;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@ExcelIgnoreUnannotated
public class TzGiftCardWorkFlowRespVO {

    @ApiModelProperty(value = "ID", required = true, example = "9999")
    private Long id;

    @ApiModelProperty(value = "名称", required = true, example = "张三")
    private String name;

    @ApiModelProperty(value = "店铺列表", required = false)
    private String shopIds;

    @ApiModelProperty(value = "礼品卡列表", required = false)
    private String giftCardIds;

    @ApiModelProperty(value = "公司名称", required = false, example = "张三")
    private String companyName;

    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;

    @ApiModelProperty(value = "联络人", required = false, example = "张三")
    private String concatName;

    @ApiModelProperty(value = "联络电话", required = false)
    private String concatMobile;

    @ApiModelProperty(value = "类型：0=设置专用，1=设置非专用--字典键tz_gift_card_work_flow_type", required = false, example = "1")
    @DictFormat("tz_gift_card_work_flow_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer type;

    @ApiModelProperty(value = "状态：0=待审核， 1=审核通过， 2=审核拒绝--字典键tz_gift_card_work_flow_status", required = true, example = "1")
    @DictFormat("tz_gift_card_work_flow_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @ApiModelProperty(value = "审核意见", required = false)
    private String shenheRemarks;

    @ApiModelProperty(value = "创建时间", required = true)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createDate;

    @ApiModelProperty(value = "更新时间", required = false)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date updateDate;

    @ApiModelProperty(value = "备注信息", required = false)
    private String remarks;

    @ApiModelProperty(value = "分组ID", required = false, example = "9999")
    private Long groupId;

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false, example = "9999")
    private Long merchantId;

    @ApiModelProperty(value = "商户号", required = false)
    private String merchantNo;


    @ExcelFields({
            @ExcelField(title = "ID", attrName = "id", align = ExcelField.Align.CENTER, sort = 0),
            @ExcelField(title = "名称", attrName = "name", align = ExcelField.Align.CENTER, sort = 30),
            @ExcelField(title = "店铺列表", attrName = "shopIds", align = ExcelField.Align.CENTER, sort = 60),
            @ExcelField(title = "礼品卡列表", attrName = "giftCardIds", align = ExcelField.Align.CENTER, sort = 90),
            @ExcelField(title = "公司名称", attrName = "companyName", align = ExcelField.Align.CENTER, sort = 120),
            @ExcelField(title = "营业执照", attrName = "businessLicensePic", align = ExcelField.Align.CENTER, sort = 150),
            @ExcelField(title = "联络人", attrName = "concatName", align = ExcelField.Align.CENTER, sort = 180),
            @ExcelField(title = "联络电话", attrName = "concatMobile", align = ExcelField.Align.CENTER, sort = 210),
            @ExcelField(title = "类型", attrName = "type", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_work_flow_type", sort = 240),
            @ExcelField(title = "状态", attrName = "status", align = ExcelField.Align.CENTER, dictType = "tz_gift_card_work_flow_status", sort = 270),
            @ExcelField(title = "审核意见", attrName = "shenheRemarks", align = ExcelField.Align.CENTER, sort = 300),
            @ExcelField(title = "创建者", attrName = "createBy", align = ExcelField.Align.CENTER, sort = 330),
            @ExcelField(title = "创建时间", attrName = "createDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 360),
            @ExcelField(title = "更新者", attrName = "updateBy", align = ExcelField.Align.CENTER, sort = 390),
            @ExcelField(title = "更新时间", attrName = "updateDate", type = ExcelField.Type.EXPORT, dataFormat = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, align = ExcelField.Align.CENTER, sort = 420),
            @ExcelField(title = "备注信息", attrName = "remarks", align = ExcelField.Align.CENTER, sort = 450),
            @ExcelField(title = "分组ID", attrName = "groupId", align = ExcelField.Align.CENTER, sort = 480),
            @ExcelField(title = "所属商户", attrName = "merchantId", align = ExcelField.Align.CENTER, sort = 510),
            @ExcelField(title = "商户号", attrName = "merchantNo", align = ExcelField.Align.CENTER, sort = 540),
    })
    private void importExcel() {

    }

    /**
     * ---------------额外数据---------------
     */

    @ApiModelProperty(value = "所属商户:外键mt_merchant.id.no.one2many.left", required = false)
    private MtMerchantRespVO merchant;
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
