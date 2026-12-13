package com.fuint.common.filter.store;

import com.alibaba.ttl.TransmittableThreadLocal;

/**
 * 多租户上下文 Holder
 *
 * @author 阿凡骑
 */
public class StoreContextHolder {

    /**
     * 当前租户编号
     */
    private static final ThreadLocal<Long> TENANT_ID = new TransmittableThreadLocal<>();

    /**
     * 是否忽略租户
     */
    private static final ThreadLocal<Boolean> IGNORE = new TransmittableThreadLocal<>();

    /**
     * 获得租户编号。
     *
     * @return 租户编号
     */
    public static Long getStoreId() {
        Long tenantId = TENANT_ID.get();
        if (tenantId == null) {
            tenantId = 0L;
        }
        return tenantId;
    }

    /**
     * 获得租户编号。如果不存在，则抛出 NullPointerException 异常
     *
     * @return 租户编号
     */
    public static Long getRequiredStoreId() {
        Long tenantId = TENANT_ID.get();
        if (tenantId == null) {
//            throw new NullPointerException("StoreContextHolder 不存在租户编号"); // TODO 芋艿：增加文档链接
            tenantId = 0L;
        }
        return tenantId;
    }

    public static void setStoreId(Long tenantId) {
        TENANT_ID.set(tenantId);
    }

    public static void setIgnore(Boolean ignore) {
        IGNORE.set(ignore);
    }

    /**
     * 当前是否忽略租户
     *
     * @return 是否忽略
     */
    public static boolean isIgnore() {
        return Boolean.TRUE.equals(IGNORE.get()) || getStoreId() == null;
    }

    public static void clear() {
        TENANT_ID.remove();
        IGNORE.remove();
    }

}
