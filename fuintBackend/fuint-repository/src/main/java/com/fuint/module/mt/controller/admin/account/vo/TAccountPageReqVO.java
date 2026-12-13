package com.fuint.module.mt.controller.admin.account.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.lang.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TAccountPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = TAccountBaseVO.Fields.acctId, type = Query.Type.EQ)
    @ApiModelProperty(value = "主键id", required = false)
    private Integer acctId;

    @Query(propName = TAccountBaseVO.Fields.acctId, type = Query.Type.IN)
    @ApiModelProperty(value = "主键id", required = true)
    private List<Integer> acctIds;

    @Query(propName = TAccountBaseVO.Fields.accountKey, type = Query.Type.LIKE)
    @ApiModelProperty(value = "账户编码", required = false)
    private String accountKey;


    @Query(propName = TAccountBaseVO.Fields.accountName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "账户名称", required = false)
    private String accountName;


    @Query(propName = TAccountBaseVO.Fields.password, type = Query.Type.LIKE)
    @ApiModelProperty(value = "密码", required = false)
    private String password;


    @Query(propName = TAccountBaseVO.Fields.accountStatus, type = Query.Type.EQ)
    @ApiModelProperty(value = "0 无效 1 有效", required = false)
    private Integer accountStatus;


    @Query(propName = TAccountBaseVO.Fields.isActive, type = Query.Type.EQ)
    @ApiModelProperty(value = "0 未激活 1已激活", required = false)
    private Integer isActive;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TAccountBaseVO.Fields.createDate, type = Query.Type.BETWEEN)
    private Date[] createDate;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "修改时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = TAccountBaseVO.Fields.modifyDate, type = Query.Type.BETWEEN)
    private Date[] modifyDate;

    @Query(propName = TAccountBaseVO.Fields.salt, type = Query.Type.LIKE)
    @ApiModelProperty(value = "随机码", required = false)
    private String salt;


    @Query(propName = TAccountBaseVO.Fields.roleIds, type = Query.Type.EQ)
    @ApiModelProperty(value = "角色ID", required = false)
    private String roleIds;


    @Query(propName = TAccountBaseVO.Fields.locked, type = Query.Type.EQ)
    @ApiModelProperty(value = "是否禁用--字典键infra_boolean_int", required = false)
    private Integer locked;


    @Query(propName = TAccountBaseVO.Fields.ownerId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属平台", required = false)
    private Integer ownerId;


    @Query(propName = TAccountBaseVO.Fields.realName, type = Query.Type.LIKE)
    @ApiModelProperty(value = "姓名", required = false)
    private String realName;


    @Query(propName = TAccountBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;


    @Query(propName = TAccountBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;


    @Query(propName = TAccountBaseVO.Fields.staffId, type = Query.Type.EQ)
    @ApiModelProperty(value = "关联员工ID", required = false)
    private Integer staffId;


    /**
     * ---------------额外数据---------------
     */

    @TableField(exist = false)
    @ApiModelProperty(value = "用户角色类型：3=库管管理员，5=销售角色，6=库管角色")
    private Long roleTypeId;

    @TableField(exist = false)
    public boolean roleGiftCardManager;

    @TableField(exist = false)
    public boolean roleStoreManager;

    @TableField(exist = false)
    public boolean roleSellManager;

    /**
     * 角色ID列表
     */
    @TableField(exist = false)
    private List<Long> roleIdList;

}
