package com.fuint.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 3 接口文档配置 (SpringDoc)
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI fuintOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("兴创会员与礼品卡系统（fuint v2.0）OpenAPI 3 接口文档")
                .description("涵盖 /clientApi 会员小程序端、/backendApi 管理后台端、/tz 兴创礼品卡与双向兑换中心、皮肤引擎与首页 DIY 装修中心。")
                .version("2.0.0")
                .contact(new Contact().name("兴创技术团队").url("https://www.fuint.cn")));
    }
}
