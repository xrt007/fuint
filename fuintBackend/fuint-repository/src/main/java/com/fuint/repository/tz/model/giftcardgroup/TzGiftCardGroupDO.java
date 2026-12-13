package com.fuint.repository.tz.model.giftcardgroup;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
/**
 * 礼品卡分组 DO
 *
 * @author yunchao
 */
@TableName(value = "tz_gift_card_group", autoResultMap = true)
@KeySequence("tz_gift_card_group_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@JsonIgnoreProperties(ignoreUnknown = true)
public class TzGiftCardGroupDO {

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
     * 公司名称
     */
    @ApiModelProperty(value = "公司名称", required = true, example = "张三")
    private String companyName;
    /**
     * 营业执照
     */
    @ApiModelProperty(value = "营业执照", required = false)
    private String businessLicensePic;
    /**
     * 联络人
     */
    @ApiModelProperty(value = "联络人", required = true, example = "张三")
    private String concatName;
    /**
     * 联络电话
     */
    @ApiModelProperty(value = "联络电话", required = true)
    private String concatMobile;
    /**
     * 状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status
     *
     * 枚举 {TODO tz_gift_card_group_status 对应的类}
     */
    @ApiModelProperty(value = "状态：0=正常， 1=删除， 2=停用--字典键tz_gift_card_group_status", required = true, example = "1")
    private Integer status;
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
     * ---------------额外数据---------------
     */


}
