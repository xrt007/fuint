package com.fuint.common.filter.store.service;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import com.fuint.common.service.StoreApi;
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
 * Store 框架 Service 实现类
 *
 * @author 阿凡骑
 */
@RequiredArgsConstructor
public class StoreFrameworkServiceImpl implements StoreFrameworkService {

    private static final ServiceException SERVICE_EXCEPTION_NULL = new ServiceException();

    private final StoreApi tenantApi;

    /**
     * 针对 {@link #getStoreIds()} 的缓存
     */
    private final LoadingCache<Object, List<Long>> getStoreIdsCache = CacheBuilder.newBuilder()
            // 只阻塞当前数据加载线程，其他线程返回旧值
            .refreshAfterWrite(Duration.ofMinutes(1L).toMinutes(), TimeUnit.MINUTES)
            // 通过 asyncReloading 实现全异步加载，包括 refreshAfterWrite 被阻塞的加载线程
            .build(CacheLoader.asyncReloading(new CacheLoader<Object, List<Long>>() {

                @Override
                public List<Long> load(Object key) {
                    return tenantApi.getStoreIdList();
                }

            }, Executors.newCachedThreadPool()));

    /**
     * 针对 {@link #validStore(Long)} 的缓存
     */
    private final LoadingCache<Long, ServiceException> validStoreCache = CacheBuilder.newBuilder()
            // 只阻塞当前数据加载线程，其他线程返回旧值
            .refreshAfterWrite(Duration.ofMinutes(1L).toMinutes(), TimeUnit.MINUTES)
            // 通过 asyncReloading 实现全异步加载，包括 refreshAfterWrite 被阻塞的加载线程
            .build(CacheLoader.asyncReloading(new CacheLoader<Long, ServiceException>() {

                @Override
                public ServiceException load(Long id) {
                    try {
                        tenantApi.validateStore(id);
                        return SERVICE_EXCEPTION_NULL;
                    } catch (ServiceException ex) {
                        return ex;
                    }
                }

            }, Executors.newCachedThreadPool()));

    @Override
    @SneakyThrows
    public List<Long> getStoreIds() {
        return getStoreIdsCache.get(Boolean.TRUE);
    }

    @Override
    public void validStore(Long id) {
        ServiceException serviceException = validStoreCache.getUnchecked(id);
        if (serviceException != SERVICE_EXCEPTION_NULL) {
            throw serviceException;
        }
    }

}
