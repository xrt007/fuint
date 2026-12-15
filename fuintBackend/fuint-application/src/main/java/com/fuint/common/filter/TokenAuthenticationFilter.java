package com.fuint.common.filter;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.dto.UserInfo;
import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.merchant.MerchantProperties;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.filter.store.StoreProperties;
import com.fuint.common.service.MerchantApi;
import com.fuint.common.service.StoreApi;
import com.fuint.common.util.AuthUserUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.exception.GlobalExceptionHandler;
import com.fuint.framework.web.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Token 过滤器，验证 token 的有效性
 * 验证通过后，获得 {@link AccountInfo} 信息，并加入到 Spring Security 上下文
 *
 * @author 阿凡骑
 */
@RequiredArgsConstructor
@Slf4j
public class TokenAuthenticationFilter extends OncePerRequestFilter {

    private final GlobalExceptionHandler globalExceptionHandler;

    private final MerchantApi merchantApi;

    private final MerchantProperties merchantProperties;

    private final StoreApi storeApi;

    private final StoreProperties storeProperties;

    private final AntPathMatcher pathMatcher;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String token = request.getHeader("Access-Token");
        if (StrUtil.isEmpty(token)) {
            token = request.getParameter("token");
        }
        String storeIdHeader = request.getHeader("storeId");
        Long storeId = StrUtil.isNumeric(storeIdHeader) ? Long.parseLong(storeIdHeader) : 0L;
        String merchantNo = request.getHeader("merchantNo");

        String requestURI = request.getRequestURI();
        try {
            if (StrUtil.isNotEmpty(token)) {
                try {
                    boolean merchantIgnoreFlag = false;
                    boolean storeIgnoreFlag = false;
                    Long merchantId = 0L;
                    // 1.1 基于 token 构建登录用户
                    if (requestURI.startsWith("/clientApi") || requestURI.startsWith("/merchantApi")) {
                        UserInfo userInfo = TokenUtil.getClientUserInfoByToken(token);
                        if (ObjectUtil.isNotNull(userInfo)) {
                            TokenUtil.setLoginUser(userInfo, request);
                        }
                        merchantId = merchantApi.getMerchantId(merchantNo);
                        MerchantContextHolder.setMerchantId(merchantId);
                        merchantIgnoreFlag = merchantApi.isSystemMerchant(merchantId);
                        MerchantContextHolder.setIgnore(merchantIgnoreFlag);
                        // store
                        StoreContextHolder.setStoreId(storeId);
                        storeIgnoreFlag = storeApi.isSystemStore(storeId);
                        StoreContextHolder.setIgnore(storeIgnoreFlag);
                    } else {
                        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
                        // 2. 设置当前用户
                        if (accountInfo != null) {
                            TokenUtil.setLoginUser(accountInfo, request);
                            AuthUserUtil.set(accountInfo);
                            merchantId = (long) accountInfo.getMerchantId();
                            storeId = (long) accountInfo.getStoreId();
                        } else {
                            merchantId = merchantApi.getMerchantId(merchantNo);
                        }
                        MerchantContextHolder.setMerchantId(merchantId);
                        merchantIgnoreFlag = merchantApi.isSystemMerchant(merchantId);
                        MerchantContextHolder.setIgnore(merchantIgnoreFlag);
                        // store
                        StoreContextHolder.setStoreId(storeId);
                        storeIgnoreFlag = storeApi.isSystemStore(storeId);
                        StoreContextHolder.setIgnore(storeIgnoreFlag);
                    }

                    if (!merchantIgnoreFlag && !isIgnoreUrlMerchant(request)) {
                        try {
                            merchantApi.validateMerchant(merchantId);
                        } catch (Throwable ex) {
                            log.error(ex.getMessage());
                            ServletUtils.writeJSON(response, CommonResult.error(ex.getMessage()));
                            return;
                        }
                    }

                    if (!storeIgnoreFlag && !isIgnoreUrlStore(request)) {
                        try {
                            storeApi.validateStore(storeId);
                        } catch (Throwable ex) {
                            log.error(ex.getMessage());
                            ServletUtils.writeJSON(response, CommonResult.error(ex.getMessage()));
                            return;
                        }
                    }
                } catch (Exception ex) {
                    ResponseObject result = globalExceptionHandler.handleException(ex, request);
                    ServletUtils.writeJSON(response, result);
                    return;
                }
            } else if ((requestURI.startsWith("/clientApi") || requestURI.startsWith("/merchantApi")) && StrUtil.isNotEmpty(merchantNo)) {
                // 游客态访问客户端公开接口时，按请求头注入商户与门店多租户上下文
                Long merchantId = merchantApi.getMerchantId(merchantNo);
                MerchantContextHolder.setMerchantId(merchantId);
                MerchantContextHolder.setIgnore(merchantApi.isSystemMerchant(merchantId));
                StoreContextHolder.setStoreId(storeId);
                StoreContextHolder.setIgnore(storeApi.isSystemStore(storeId));
            }

            // 继续过滤链
            chain.doFilter(request, response);
        } finally {
            AuthUserUtil.clean();
            MerchantContextHolder.clear();
            StoreContextHolder.clear();
        }
    }

    private boolean isIgnoreUrlMerchant(HttpServletRequest request) {
        // 快速匹配，保证性能
        if (CollUtil.contains(merchantProperties.getIgnoreUrls(), request.getRequestURI())) {
            return true;
        }
        // 逐个 Ant 路径匹配
        for (String url : merchantProperties.getIgnoreUrls()) {
            if (pathMatcher.match(url, request.getRequestURI())) {
                return true;
            }
        }
        return false;
    }

    private boolean isIgnoreUrlStore(HttpServletRequest request) {
        // 快速匹配，保证性能
        if (CollUtil.contains(storeProperties.getIgnoreUrls(), request.getRequestURI())) {
            return true;
        }
        // 逐个 Ant 路径匹配
        for (String url : storeProperties.getIgnoreUrls()) {
            if (pathMatcher.match(url, request.getRequestURI())) {
                return true;
            }
        }
        return false;
    }

}
