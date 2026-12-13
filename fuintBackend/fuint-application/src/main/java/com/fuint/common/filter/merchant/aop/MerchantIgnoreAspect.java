package com.fuint.common.filter.merchant.aop;

import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.merchant.util.MerchantUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

/**
 * 忽略多租户的 Aspect，基于 {@link MerchantIgnore} 注解实现，用于一些全局的逻辑。
 * 例如说，一个定时任务，读取所有数据，进行处理。
 * 又例如说，读取所有数据，进行缓存。
 *
 * 整体逻辑的实现，和 {@link MerchantUtils#executeIgnore(Runnable)} 需要保持一致
 *
 * @author 芋道源码
 */
@Aspect
@Slf4j
public class MerchantIgnoreAspect {

    @Around("@annotation(merchantIgnore)")
    public Object around(ProceedingJoinPoint joinPoint, MerchantIgnore merchantIgnore) throws Throwable {
        Boolean oldIgnore = MerchantContextHolder.isIgnore();
        try {
            MerchantContextHolder.setIgnore(true);
            // 执行逻辑
            return joinPoint.proceed();
        } finally {
            MerchantContextHolder.setIgnore(oldIgnore);
        }
    }

}
