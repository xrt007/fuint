package com.fuint;

import com.fuint.common.filter.merchant.MerchantProperties;
import com.fuint.common.filter.store.StoreProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 启动程序 (JDK 21 + Spring Boot 3.4 现代化演进版)
 */
@EnableScheduling
@SpringBootApplication(scanBasePackages = {"com.fuint", "cn.iocoder.yudao", "cn.hutool.extra.spring"})
@Slf4j
@EnableConfigurationProperties({MerchantProperties.class, StoreProperties.class})
public class fuintApplication {

    public static void main(String[] args) {
        SpringApplication.run(fuintApplication.class, args);
        log.info("==================================================\n" +
            "兴创会员与礼品卡系统（Spring Boot 3.4 + JDK 21）启动成功！\n" +
            "OpenAPI 3 文档：http://localhost:18800/swagger-ui/index.html\n" +
            "==================================================");
    }
}
