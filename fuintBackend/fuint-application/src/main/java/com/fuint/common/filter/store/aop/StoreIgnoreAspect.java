package com.fuint.common.filter.store.aop;

import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.filter.store.util.StoreUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

/**
 * 忽略多租户的 Aspect，基于 {@link StoreIgnore} 注解实现，用于一些全局的逻辑。
 * 例如说，一个定时任务，读取所有数据，进行处理。
 * 又例如说，读取所有数据，进行缓存。
 *
 * 整体逻辑的实现，和 {@link StoreUtils#executeIgnore(Runnable)} 需要保持一致
 *
 * @author 芋道源码
 */
@Aspect
@Slf4j
public class StoreIgnoreAspect {

    @Around("@annotation(storeIgnore)")
    public Object around(ProceedingJoinPoint joinPoint, StoreIgnore storeIgnore) throws Throwable {
        Boolean oldIgnore = StoreContextHolder.isIgnore();
        try {
            StoreContextHolder.setIgnore(true);
            // 执行逻辑
            return joinPoint.proceed();
        } finally {
            StoreContextHolder.setIgnore(oldIgnore);
        }
    }

}
