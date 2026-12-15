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
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.util.AntPathMatcher;

/**
 * 安全中心配置 (Spring Security 6 Lambda DSL)
 */
@Configuration
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class SecurityConfig {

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

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            .cors(Customizer.withDefaults())
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(authenticationEntryPoint())
                .accessDeniedHandler(accessDeniedHandler())
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    HttpMethod.GET,
                    "/",
                    "/static/**",
                    "/*.html",
                    "/profile/**"
                ).permitAll()
                .requestMatchers("/error").permitAll()
                .requestMatchers(
                    "/swagger-ui.html",
                    "/swagger-ui/**",
                    "/swagger-resources/**",
                    "/webjars/**",
                    "/v3/api-docs/**",
                    "/doc.html",
                    "/actuator/health",
                    "/druid/**",
                    "/logging/**",
                    "/backendApi/login/**",
                    "/backendApi/captcha/**",
                    "/clientApi/captcha/**",
                    "/clientApi/**",
                    "/merchantApi/**"
                ).permitAll()
                .anyRequest().authenticated()
            );

        httpSecurity.addFilterBefore(
            authenticationTokenFilter(globalExceptionHandler, storeProperties, merchantProperties, merchantApi, storeApi),
            UsernamePasswordAuthenticationFilter.class
        );
        return httpSecurity.build();
    }

    @Bean
    public StoreIgnoreAspect storeIgnoreAspect() {
        return new StoreIgnoreAspect();
    }

    @Bean
    public MerchantIgnoreAspect merchantIgnoreAspect() {
        return new MerchantIgnoreAspect();
    }

    @Bean
    public TenantLineInnerInterceptor tenantLineInnerInterceptor(StoreProperties storeProperties,
                                                                 MerchantProperties merchantProperties,
                                                                 MybatisPlusInterceptor interceptor) {
        TenantLineInnerInterceptor inner = new TenantLineInnerInterceptor(new MerchantDatabaseInterceptor(merchantProperties));
        MyBatisUtils.addInterceptor(interceptor, inner, 0);
        inner = new TenantLineInnerInterceptor(new StoreDatabaseInterceptor(storeProperties));
        MyBatisUtils.addInterceptor(interceptor, inner, 1);
        return inner;
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public TokenAuthenticationFilter authenticationTokenFilter(GlobalExceptionHandler globalExceptionHandler,
                                                               StoreProperties storeProperties,
                                                               MerchantProperties merchantProperties,
                                                               MerchantApi merchantApi,
                                                               StoreApi storeApi) {
        return new TokenAuthenticationFilter(globalExceptionHandler, merchantApi, merchantProperties, storeApi, storeProperties, new AntPathMatcher());
    }

    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new AuthenticationEntryPointImpl();
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new AccessDeniedHandlerImpl();
    }

    @Bean
    public DesUtil desUtil() {
        return new DesUtil();
    }
}
