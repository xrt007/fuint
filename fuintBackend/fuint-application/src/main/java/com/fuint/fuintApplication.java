package com.fuint;

import com.fuint.common.filter.merchant.MerchantProperties;
import com.fuint.common.filter.store.StoreProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.tuckey.web.filters.urlrewrite.UrlRewriteFilter;

/**
 * 启动程序
 * <p>
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@EnableScheduling
@SpringBootApplication(scanBasePackages = {"com.fuint", "cn.iocoder.yudao", "cn.hutool.extra.spring"})
@Slf4j
@EnableConfigurationProperties({MerchantProperties.class, StoreProperties.class})
public class fuintApplication {

    public static final String REWRITE_FILTER_NAME = "rewriteFilter";
    public static final String REWRITE_FILTER_CONF_PATH = "urlRewrite.xml";

    public static void main(String[] args) {
        SpringApplication.run(fuintApplication.class, args);
        log.info("==================================================\n" +
            "恭喜，fuint系统启动成功啦！  \n" +
            "系统官网：https://www.fuint.cn  \n" +
            "接口文档：http://localhost:8080/swagger-ui.html \n" +
            "==================================================\n  \n");
    }

    @Bean
    public FilterRegistrationBean rewriteFilterConfig() {
        FilterRegistrationBean reg = new FilterRegistrationBean();
        reg.setName(REWRITE_FILTER_NAME);
        reg.setFilter(new UrlRewriteFilter());
        reg.addInitParameter("confPath", REWRITE_FILTER_CONF_PATH);
        reg.addInitParameter("confReloadCheckInterval", "-1");
        reg.addInitParameter("statusPath", "/redirect");
        reg.addInitParameter("statusEnabledOnHosts", "*");
        reg.addInitParameter("logLevel", "WARN");
        return reg;
    }
}
