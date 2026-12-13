package com.fuint.common.filter.merchant.util;



import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.store.StoreContextHolder;
import org.apache.catalina.Store;

import java.util.Map;
import java.util.concurrent.Callable;


/**
 * 多租户 Util
 *
 * @author 阿凡骑
 */
public class MerchantUtils {

    public static final String HEADER_TENANT_ID = "tenant-id";

    /**
     * 使用指定租户，执行对应的逻辑
     *
     * 注意，如果当前是忽略租户的情况下，会被强制设置成不忽略租户
     * 当然，执行完成后，还是会恢复回去
     *
     * @param tenantId 租户编号
     * @param runnable 逻辑
     */
    public static void execute(Long tenantId, Runnable runnable) {
        Long oldMerchantId = MerchantContextHolder.getMerchantId();
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        try {
            MerchantContextHolder.setMerchantId(tenantId);
            MerchantContextHolder.setIgnore(false);
            // 执行逻辑
            runnable.run();
        } finally {
            MerchantContextHolder.setMerchantId(oldMerchantId);
            MerchantContextHolder.setIgnore(oldIgnore);
        }
    }

    /**
     * 使用指定租户，执行对应的逻辑
     *
     * 注意，如果当前是忽略租户的情况下，会被强制设置成不忽略租户
     * 当然，执行完成后，还是会恢复回去
     *
     * @param tenantId 租户编号
     * @param callable 逻辑
     */
    public static <V> V execute(Long tenantId, Callable<V> callable) {
        Long oldMerchantId = MerchantContextHolder.getMerchantId();
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        try {
            MerchantContextHolder.setMerchantId(tenantId);
            MerchantContextHolder.setIgnore(false);
            // 执行逻辑
            return callable.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            MerchantContextHolder.setMerchantId(oldMerchantId);
            MerchantContextHolder.setIgnore(oldIgnore);
        }
    }

    /**
     * 忽略租户，执行对应的逻辑
     *
     * @param runnable 逻辑
     */
    public static void executeIgnore(Runnable runnable) {
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        try {
            MerchantContextHolder.setIgnore(true);
            // 执行逻辑
            runnable.run();
        } finally {
            MerchantContextHolder.setIgnore(oldIgnore);
        }
    }

    /**
     * 忽略租户，执行对应的逻辑
     *
     * @param callable 逻辑
     */
    public static <V> V executeIgnore(Callable<V> callable) {
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        try {
            MerchantContextHolder.setIgnore(true);
            // 执行逻辑
            return callable.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            MerchantContextHolder.setIgnore(oldIgnore);
        }
    }

    /**
     * 忽略租户，执行对应的逻辑
     *
     * @param runnable 逻辑
     */
    public static void executeIgnoreAll(Runnable runnable) {
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        Boolean oldIgnoreStore = StoreContextHolder.isIgnore();
        try {
            MerchantContextHolder.setIgnore(true);
            StoreContextHolder.setIgnore(true);
            // 执行逻辑
            runnable.run();
        } finally {
            MerchantContextHolder.setIgnore(oldIgnore);
            StoreContextHolder.setIgnore(oldIgnoreStore);
        }
    }

    /**
     * 忽略租户，执行对应的逻辑
     *
     * @param callable 逻辑
     */
    public static <V> V executeIgnoreAll(Callable<V> callable) {
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        Boolean oldIgnoreStore = StoreContextHolder.isIgnore();
        try {
            MerchantContextHolder.setIgnore(true);
            StoreContextHolder.setIgnore(true);
            // 执行逻辑
            return callable.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            MerchantContextHolder.setIgnore(oldIgnore);
            StoreContextHolder.setIgnore(oldIgnoreStore);
        }
    }

    /**
     * 将多租户编号，添加到 header 中
     *
     * @param headers HTTP 请求 headers
     */
    public static void addMerchantHeader(Map<String, String> headers) {
        Long tenantId = MerchantContextHolder.getMerchantId();
        if (tenantId != null) {
            headers.put(HEADER_TENANT_ID, tenantId.toString());
        }
    }

}
