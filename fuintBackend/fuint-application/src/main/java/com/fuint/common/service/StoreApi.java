package com.fuint.common.service;

import com.fuint.repository.model.MtStore;

import java.util.List;

/**
 * 商户 Service 接口
 *
 * @author yunchao
 */
public interface StoreApi {

    /**
     * 获得所有租户
     *
     * @return 租户编号数组
     */
    List<Long> getStoreIdList();

    /**
     * 校验租户是否合法
     *
     * @param id 租户编号
     */
    void validateStore(Long id);

    /**
     * 获取微信小程序服务
     * @param id 租户编号
     * @return
     */

    MtStore getStore(Long id);

    boolean isSystemStore();
    boolean validateIsSystemStore();
    boolean isSystemStore(Long storeId);
}
