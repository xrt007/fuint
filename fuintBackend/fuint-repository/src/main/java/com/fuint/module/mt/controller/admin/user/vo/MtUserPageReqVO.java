package com.fuint.module.mt.controller.admin.user.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yun.products.core2020.annotations.Query;
import io.swagger.annotations.ApiModelProperty;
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
public class MtUserPageReqVO extends PageParam {

    @ApiModelProperty(value = "模糊查询", required = false)
    // @Query(propName = {"name", "id"}, type = Query.Type.LIKE)
    private String query;

    @Query(propName = MtUserBaseVO.Fields.id, type = Query.Type.EQ)
    @ApiModelProperty(value = "会员ID", required = false)
    private Integer id;

    @Query(propName = MtUserBaseVO.Fields.id, type = Query.Type.IN)
    @ApiModelProperty(value = "会员ID", required = true)
    private List<Integer> ids;

    @Query(propName = MtUserBaseVO.Fields.mobile, type = Query.Type.LIKE)
    @ApiModelProperty(value = "手机号码", required = false)
    private String mobile;


    @Query(propName = MtUserBaseVO.Fields.groupId, type = Query.Type.EQ)
    @ApiModelProperty(value = "分组ID", required = false)
    private Integer groupId;


    @Query(propName = MtUserBaseVO.Fields.userNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "会员号", required = false)
    private String userNo;


    @Query(propName = MtUserBaseVO.Fields.avatar, type = Query.Type.LIKE)
    @ApiModelProperty(value = "头像", required = false)
    private String avatar;


    @Query(propName = MtUserBaseVO.Fields.name, type = Query.Type.LIKE)
    @ApiModelProperty(value = "称呼", required = false)
    private String name;


    @Query(propName = MtUserBaseVO.Fields.openId, type = Query.Type.EQ)
    @ApiModelProperty(value = "微信open_id", required = false)
    private String openId;


    @Query(propName = MtUserBaseVO.Fields.idcard, type = Query.Type.EQ)
    @ApiModelProperty(value = "证件号码", required = false)
    private String idcard;


    @Query(propName = MtUserBaseVO.Fields.gradeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "等级ID", required = false)
    private String gradeId;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "会员开始时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtUserBaseVO.Fields.startTime, type = Query.Type.BETWEEN)
    private Date[] startTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "会员结束时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtUserBaseVO.Fields.endTime, type = Query.Type.BETWEEN)
    private Date[] endTime;

    @Query(propName = MtUserBaseVO.Fields.balance, type = Query.Type.EQ)
    @ApiModelProperty(value = "余额", required = false)
    private BigDecimal balance;


    @Query(propName = MtUserBaseVO.Fields.point, type = Query.Type.EQ)
    @ApiModelProperty(value = "积分", required = false)
    private Integer point;


    @Query(propName = MtUserBaseVO.Fields.sex, type = Query.Type.EQ)
    @ApiModelProperty(value = "性别 1男；0女", required = false)
    private Integer sex;


    @Query(propName = MtUserBaseVO.Fields.birthday, type = Query.Type.LIKE)
    @ApiModelProperty(value = "出生日期", required = false)
    private String birthday;


    @Query(propName = MtUserBaseVO.Fields.carNo, type = Query.Type.LIKE)
    @ApiModelProperty(value = "车牌号", required = false)
    private String carNo;


    @Query(propName = MtUserBaseVO.Fields.source, type = Query.Type.LIKE)
    @ApiModelProperty(value = "来源渠道", required = false)
    private String source;


    @Query(propName = MtUserBaseVO.Fields.password, type = Query.Type.LIKE)
    @ApiModelProperty(value = "密码", required = false)
    private String password;


    @Query(propName = MtUserBaseVO.Fields.salt, type = Query.Type.LIKE)
    @ApiModelProperty(value = "salt", required = false)
    private String salt;


    @Query(propName = MtUserBaseVO.Fields.address, type = Query.Type.LIKE)
    @ApiModelProperty(value = "地址", required = false)
    private String address;


    @Query(propName = MtUserBaseVO.Fields.merchantId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属商户ID", required = false)
    private Integer merchantId;


    @Query(propName = MtUserBaseVO.Fields.storeId, type = Query.Type.EQ)
    @ApiModelProperty(value = "所属店铺ID", required = false)
    private Integer storeId;


    @Query(propName = MtUserBaseVO.Fields.isStaff, type = Query.Type.LIKE)
    @ApiModelProperty(value = "是否员工--字典键infra_boolean_int", required = false)
    private String isStaff;


    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "创建时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtUserBaseVO.Fields.createTime, type = Query.Type.BETWEEN)
    private Date[] createTime;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ApiModelProperty(value = "更新时间,GET时候格式化YYYY-MM-DD HH:mm:ss，POST时候格式化x", required = false)
    @Query(propName = MtUserBaseVO.Fields.updateTime, type = Query.Type.BETWEEN)
    private Date[] updateTime;

    @Query(propName = MtUserBaseVO.Fields.status, type = Query.Type.LIKE)
    @ApiModelProperty(value = "状态，A：激活；N：禁用；D：删除", required = false)
    private String status;


    @Query(propName = MtUserBaseVO.Fields.description, type = Query.Type.LIKE)
    @ApiModelProperty(value = "备注信息", required = false)
    private String description;


    @Query(propName = MtUserBaseVO.Fields.operator, type = Query.Type.LIKE)
    @ApiModelProperty(value = "最后操作人", required = false)
    private String operator;


    /**
     * ---------------额外数据---------------
     */

}
