package com.fuint.common.config;

import cn.iocoder.yudao.framework.common.exception.util.DesUtil;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.fuint.common.filter.TokenAuthenticationFilter;
import com.fuint.common.filter.handler.AccessDeniedHandlerImpl;
import com.fuint.common.filter.handler.AuthenticationEntryPointImpl;
import com.fuint.common.filter.merchant.MerchantProperties;
import com.fuint.common.filter.merchant.aop.MerchantIgnoreAspect;
import com.fuint.common.filter.merchant.db.MerchantDatabaseInterceptor;
import com.fuint.common.filter.store.StoreProperties;
import com.fuint.common.filter.store.aop.StoreIgnoreAspect;
import com.fuint.common.filter.store.db.StoreDatabaseInterceptor;
import com.fuint.common.service.MerchantApi;
import com.fuint.common.service.StoreApi;
import com.fuint.framework.exception.GlobalExceptionHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.util.AntPathMatcher;

import javax.annotation.Resource;

/**
 * 安全中心配置
 * <p>
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Resource
    private GlobalExceptionHandler globalExceptionHandler;

    @Resource
    private MerchantApi merchantApi;

    @Resource
    private MerchantProperties merchantProperties;

    @Resource
    private StoreApi storeApi;

    @Resource
    private StoreProperties storeProperties;

    /**
     * 解决 无法直接注入 AuthenticationManager
     *
     * @return
     * @throws Exception
     */
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    /**
     * anyRequest          |   匹配所有请求路径
     * access              |   SpringEl表达式结果为true时可以访问
     * anonymous           |   匿名可以访问
     * denyAll             |   用户不能访问
     * fullyAuthenticated  |   用户完全认证可以访问（非remember-me下自动登录）
     * hasAnyAuthority     |   如果有参数，参数表示权限，则其中任何一个权限可以访问
     * hasAnyRole          |   如果有参数，参数表示角色，则其中任何一个角色可以访问
     * hasAuthority        |   如果有参数，参数表示权限，则其权限可以访问
     * hasIpAddress        |   如果有参数，参数表示IP地址，如果用户IP和参数匹配，则可以访问
     * hasRole             |   如果有参数，参数表示角色，则其角色可以访问
     * permitAll           |   用户可以任意访问
     * rememberMe          |   允许通过remember-me登录的用户访问
     * authenticated       |   用户登录后可访问
     */
    @Override
    protected void configure(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            // 开启跨域
            .cors().and()
            // CSRF禁用，因为不使用session
            .csrf().disable()
            // 基于token，所以不需要session
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
            .headers().frameOptions().disable().and()
            // 一堆自定义的 Spring Security 处理器
            .exceptionHandling().authenticationEntryPoint(authenticationEntryPoint())
            .accessDeniedHandler(accessDeniedHandler()).and()
            // 过滤请求
            .authorizeRequests()
            // 允许匿名访问
//                .antMatchers(
//                        "/clientApi/**",
//                        "/backendApi/**",
//                        "/merchantApi/**"
//                        ).anonymous()
            .antMatchers(
                HttpMethod.GET,
                "/",
                "/static/**",
                "/*.html",
                "/**/*.html",
                "/**/*.css",
                "/**/*.js",
                "/profile/**"
            ).permitAll()
            .antMatchers("/swagger-ui.html").permitAll()
            .antMatchers("/swagger-resources/**").permitAll()
            .antMatchers("/webjars/**").permitAll()
            .antMatchers("/*/api-docs").permitAll()
            .antMatchers("/druid/**").permitAll()
            .antMatchers("/logging/**").permitAll()
            .antMatchers("/backendApi/login/**", "/clientApi/captcha/**").permitAll()
            .antMatchers(
                "/clientApi/**",
                "/merchantApi/**"
            ).permitAll()
            // 除上面外的所有请求全部需要鉴权认证
            .anyRequest().authenticated()
            .and()
            .headers().frameOptions().disable();


        // 添加 Token Filter
        httpSecurity.addFilterBefore(authenticationTokenFilter(globalExceptionHandler, storeProperties, merchantProperties, merchantApi, storeApi), UsernamePasswordAuthenticationFilter.class);

    }

    @Bean
    public StoreIgnoreAspect storeIgnoreAspect() {
        return new StoreIgnoreAspect();
    }

    @Bean
    public MerchantIgnoreAspect merchantIgnoreAspect() {
        return new MerchantIgnoreAspect();
    }

    // ========== DB ==========

    @Bean
    public TenantLineInnerInterceptor tenantLineInnerInterceptor(StoreProperties storeProperties,
                                                                 MerchantProperties merchantProperties,
                                                                 MybatisPlusInterceptor interceptor) {
        TenantLineInnerInterceptor inner = new TenantLineInnerInterceptor(new MerchantDatabaseInterceptor(merchantProperties));
        // 添加到 interceptor 中
        // 需要加在首个，主要是为了在分页插件前面。这个是 MyBatis Plus 的规定
        MyBatisUtils.addInterceptor(interceptor, inner, 0);
        inner = new TenantLineInnerInterceptor(new StoreDatabaseInterceptor(storeProperties));
        MyBatisUtils.addInterceptor(interceptor, inner, 1);
        return inner;
    }

    /**
     * 强散列哈希加密实现
     */
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public TokenAuthenticationFilter authenticationTokenFilter(GlobalExceptionHandler globalExceptionHandler,
                                                               StoreProperties storeProperties,
                                                               MerchantProperties merchantProperties,
                                                               MerchantApi merchantApi,
                                                               StoreApi storeApi
    ) {
        return new TokenAuthenticationFilter(globalExceptionHandler, merchantApi, merchantProperties, storeApi, storeProperties, new AntPathMatcher());
    }

    /**
     * 认证失败处理类 Bean
     */
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new AuthenticationEntryPointImpl();
    }

    /**
     * 权限不够处理器 Bean
     */
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new AccessDeniedHandlerImpl();
    }

    @Bean
    public DesUtil desUtil() {
        return new DesUtil();
    }

}
