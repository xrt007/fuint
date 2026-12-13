package com.fuint.common.bean;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 微信支付Bean
 * <p>
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Component
//@PropertySource("file:${env.properties.path}/${env.profile}/application.properties")
@ConfigurationProperties(prefix = "wxpay")
@Data
public class WxPayBean {

    // 服务商商户appId
    private String spAppId;
    private String appId;
    private String appSecret;
    // 服务商商户mchId
    private String spMchId;
    private String mchId;
    private String apiV2;
    private String certPath;
    private String domain; // 填写完整的回调地址

}
