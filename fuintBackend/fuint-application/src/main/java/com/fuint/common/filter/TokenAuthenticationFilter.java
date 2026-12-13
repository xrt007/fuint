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
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.exception.GlobalExceptionHandler;
import com.fuint.framework.web.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
        Long storeId = request.getHeader("storeId") == null ? 0 : Long.parseLong(request.getHeader("storeId"));
        String merchantNo = request.getHeader("merchantNo");

        String requestURI = request.getRequestURI();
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
                    // TODO mockUser
                    // 1.2 模拟 Login 功能，方便日常开发调试
//                    if (accountInfo == null) {
//                        accountInfo = mockLoginUser(request, token, userType);
//                    }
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
                    // TODO mockUser
                    // 1.2 模拟 Login 功能，方便日常开发调试
//                    if (accountInfo == null) {
//                        accountInfo = mockLoginUser(request, token, userType);
//                    }
                    // 2. 设置当前用户
                    if (accountInfo != null) {
                        TokenUtil.setLoginUser(accountInfo, request);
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

                if (!merchantIgnoreFlag) {
                    // 2. 如果请求未带租户的编号，不允许访问。
//            if (merchantId == null) {
//                log.error("[doFilterInternal][URL({}/{}) 未传递租户编号]", request.getRequestURI(), request.getMethod());
//                ServletUtils.writeJSON(response, CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),
//                        "请求的租户标识未传递，请进行排查"));
//                return;
//            }
                    // 3. 校验租户是合法，例如说被禁用、到期
                    if (!isIgnoreUrlMerchant(request)) {
                        try {
                            merchantApi.validateMerchant(merchantId);
                        } catch (Throwable ex) {
                            log.error(ex.getMessage());
                            ServletUtils.writeJSON(response, CommonResult.error(ex.getMessage()));
                            return;
                        }
                    }
                }

                if (!storeIgnoreFlag) {
                    // 2. 如果请求未带租户的编号，不允许访问。
//            if (merchantId == null) {
//                log.error("[doFilterInternal][URL({}/{}) 未传递租户编号]", request.getRequestURI(), request.getMethod());
//                ServletUtils.writeJSON(response, CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),
//                        "请求的租户标识未传递，请进行排查"));
//                return;
//            }
                    // 3. 校验租户是合法，例如说被禁用、到期
                    if (!isIgnoreUrlStore(request)) {
                        try {
                            storeApi.validateStore(storeId);
                        } catch (Throwable ex) {
                            log.error(ex.getMessage());
                            ServletUtils.writeJSON(response, CommonResult.error(ex.getMessage()));
                            return;
                        }
                    }
                }
            } catch (Exception ex) {
                ResponseObject result = globalExceptionHandler.handleException(ex, request);
                ServletUtils.writeJSON(response, result);
                return;
            }
        }

        // 继续过滤链
        chain.doFilter(request, response);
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
