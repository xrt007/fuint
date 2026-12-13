package com.fuint.repository.tz.vo;

import com.fuint.module.tz.controller.admin.giftcard.vo.StaticCommonItemVo;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class GiftCardStaticVo {

    /**
     * 总金额
     */
    private List<StaticCommonItemVo> totalAmounts;

    /**
     * 组列表
     */
    private Map<String, List<StaticCommonItemVo>> giftCardGroups;

    /**
     * 消费列表
     */
    private List<StaticCommonItemVo> totalAmountMoneyTypeGroups;

    /**
     * 0 = 总计， 1=当日， 2=当月，
     */
    private int type;
}
