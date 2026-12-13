package com.fuint.common.filter.merchant.service;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import com.fuint.common.service.MerchantApi;
import com.fuint.common.service.MerchantService;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Merchant 框架 Service 实现类
 *
 * @author 阿凡骑
 */
@RequiredArgsConstructor
public class MerchantFrameworkServiceImpl implements MerchantFrameworkService {

    private static final ServiceException SERVICE_EXCEPTION_NULL = new ServiceException();

    private final MerchantApi tenantApi;

    /**
     * 针对 {@link #getMerchantIds()} 的缓存
     */
    private final LoadingCache<Object, List<Long>> getMerchantIdsCache = CacheBuilder.newBuilder()
            // 只阻塞当前数据加载线程，其他线程返回旧值
            .refreshAfterWrite(Duration.ofMinutes(1L).toMinutes(), TimeUnit.MINUTES)
            // 通过 asyncReloading 实现全异步加载，包括 refreshAfterWrite 被阻塞的加载线程
            .build(CacheLoader.asyncReloading(new CacheLoader<Object, List<Long>>() {

                @Override
                public List<Long> load(Object key) {
                    return tenantApi.getMerchantIdList();
                }

            }, Executors.newCachedThreadPool()));

    /**
     * 针对 {@link #validMerchant(Long)} 的缓存
     */
    private final LoadingCache<Long, ServiceException> validMerchantCache = CacheBuilder.newBuilder()
            // 只阻塞当前数据加载线程，其他线程返回旧值
            .refreshAfterWrite(Duration.ofMinutes(1L).toMinutes(), TimeUnit.MINUTES)
            // 通过 asyncReloading 实现全异步加载，包括 refreshAfterWrite 被阻塞的加载线程
            .build(CacheLoader.asyncReloading(new CacheLoader<Long, ServiceException>() {

                @Override
                public ServiceException load(Long id) {
                    try {
                        tenantApi.validateMerchant(id);
                        return SERVICE_EXCEPTION_NULL;
                    } catch (ServiceException ex) {
                        return ex;
                    }
                }

            }, Executors.newCachedThreadPool()));

    @Override
    @SneakyThrows
    public List<Long> getMerchantIds() {
        return getMerchantIdsCache.get(Boolean.TRUE);
    }

    @Override
    public void validMerchant(Long id) {
        ServiceException serviceException = validMerchantCache.getUnchecked(id);
        if (serviceException != SERVICE_EXCEPTION_NULL) {
            throw serviceException;
        }
    }

}
