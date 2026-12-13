package com.fuint.common.filter.merchant.service;

import java.util.List;

/**
 * Merchant 框架 Service 接口，定义获取租户信息
 *
 * @author 阿凡骑
 */
public interface MerchantFrameworkService {

    /**
     * 获得所有租户
     *
     * @return 租户编号数组
     */
    List<Long> getMerchantIds();

    /**
     * 校验租户是否合法
     *
     * @param id 租户编号
     */
    void validMerchant(Long id);

}
