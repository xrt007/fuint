/*
 * Copyright (c) 2018-2999 广州亚米信息科技有限公司 All rights reserved.
 *
 * https://www.gz-yami.com/
 *
 * 未经允许，不可做商业用途！
 *
 * 版权所有，侵权必究！
 */

package com.fuint.module.tz.controller.app.vo;

import com.fuint.repository.model.MtUser;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户个人中心信息
 *
 * @author LGH
 */
@Data
public class UserCenterInfoDto {


    @ApiModelProperty(value = "订单数量数据", required = true)
    private OrderCountData orderCountData;

    @ApiModelProperty(value = "审核状态：0 未审核 1已通过 -1未通过 null 未开店", required = true)
    private Integer shopAuditStatus;

    @ApiModelProperty(value = "是否已经设置过支付密码", required = true)
    private Boolean isSetPassword;

    @ApiModelProperty(value = "店铺id", required = true)
    private Long storeId;

    @ApiModelProperty(value = "收银员ID", required = true)
    private String cashierId;

    @ApiModelProperty(value = "用户等级", required = true)
    private Long userLevel;

    private String userLevelValue;

    private int userLevelLeftDays;

    @ApiModelProperty(value = "资金相关", required = true)
    private UserCenterInfoMoneyDto moneyData;

    @ApiModelProperty(value = "是否展示店铺入口")
    private int shopAccess;

    @ApiModelProperty(value = "用户信息")
    private MtUser user;
}
