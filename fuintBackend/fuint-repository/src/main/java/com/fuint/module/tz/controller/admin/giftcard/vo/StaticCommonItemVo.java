package com.fuint.module.tz.controller.admin.giftcard.vo;

import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

@Data
public class StaticCommonItemVo {

    private String title;

    private String type = "default";

    private String icon;

    @NumberFormat(pattern = "###0.0000")
    private Double count;

    public StaticCommonItemVo(String title, Double count) {
        this.title = title;
        this.count = count;
        this.type = "default";
    }

    public StaticCommonItemVo(String title, Double count, String type) {
        this.title = title;
        this.count = count;
        this.type = type;
    }

    public StaticCommonItemVo(String title, Double count, String icon, String type) {
        this.title = title;
        this.count = count;
        this.icon = icon;
        this.type = "default";
    }

}
