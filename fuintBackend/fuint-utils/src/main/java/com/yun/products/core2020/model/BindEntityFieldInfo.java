package com.yun.products.core2020.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class BindEntityFieldInfo {

        /**
         * 字段名
         */
        private String column;
        /**
         * 属性名
         */
        private String property;
}
