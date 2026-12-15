package com.fuint.common.service.impl;

import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.service.StoreApi;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtStore;
import com.fuint.utils.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class StoreApiImpl implements StoreApi {


    @Resource
    private MtStoreMapper mtStoreMapper;

    @Override
    public List<Long> getStoreIdList() {
        return mtStoreMapper.selectList().stream().map(it -> (long) it.getId()).collect(Collectors.toList());
    }

    @Override
    public void validateStore(Long id) {
        if (null == id || id == 0L) {
            return;
        }
        MtStore tenant = getStore(id);
        if (tenant == null) {
            throw ServiceExceptionUtil.exception("店铺不存在");
        }
        if (!tenant.getStatus().equals("A")) {
            throw ServiceExceptionUtil.exception("店铺已禁用");
        }
    }

    @Override
    public MtStore getStore(Long id) {
        return mtStoreMapper.selectOne(MtStore::getId, id);
    }

    @Override
    public boolean isSystemStore() {
        return isSystemStore(StoreContextHolder.getStoreId());
    }

    @Override
    public boolean validateIsSystemStore() {
        boolean systemStore = isSystemStore();
        if (!systemStore) {
            throw ServiceExceptionUtil.exception("不是系统店铺"); // 不是系统租户，抛出异常。也可以返回 false，但是不建议这样�
        }
        return systemStore;
    }

    @Override
    public boolean isSystemStore(Long storeId) {
        if (null == storeId || storeId == 0L) {
            return true;
        }
        return false;
    }


}
