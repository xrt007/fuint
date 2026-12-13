package com.fuint.common.filter.store.db;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.filter.store.StoreProperties;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 基于 MyBatis Plus 多租户的功能，实现 DB 层面的多租户的功能
 *
 * @author 阿凡骑
 */
public class StoreDatabaseInterceptor implements TenantLineHandler {

    private final Set<String> ignoreTables = new HashSet<>();
    private final Set<String> includeTables = new HashSet<>();

    public StoreDatabaseInterceptor(StoreProperties properties) {
        // 不同 DB 下，大小写的习惯不同，所以需要都添加进去
        properties.getIgnoreTables().forEach(table -> {
            ignoreTables.add(table.toLowerCase());
            ignoreTables.add(table.toUpperCase());
        });
        // 在 OracleKeyGenerator 中，生成主键时，会查询这个表，查询这个表后，会自动拼接 TENANT_ID 导致报错
        ignoreTables.add("DUAL");
        properties.getIncludeTables().forEach(table -> {
            includeTables.add(table.toLowerCase());
            includeTables.add(table.toUpperCase());
        });
    }

    @Override
    public Expression getTenantId() {
        return new LongValue(StoreContextHolder.getRequiredStoreId());
    }

    @Override
    public boolean ignoreTable(String tableName) {
//        if (List.of("mt_user_grade", "mt_message").stream().anyMatch(it-> tableName.startsWith(it))) {
//            return true;
//        }
        boolean res = StoreContextHolder.isIgnore() // 情况一，全局忽略多租户
            || ignoreTables.stream().anyMatch(it-> tableName.replaceAll("`", "").trim().startsWith(it));
//                || !CollUtil.contains(includeTables, tableName)
            ;
        return res; // 情况二，忽略多租户的表
    }

    @Override
    public String getTenantIdColumn() {
        return "store_id";
    }
}
