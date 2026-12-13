package com.yun.products.core2020.utils;

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.FIFOCache;
import cn.hutool.core.annotation.AnnotationUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.util.*;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.enums.SqlKeyword;
import com.baomidou.mybatisplus.core.metadata.TableFieldInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.github.yulichang.annotation.Condition;
import com.github.yulichang.annotation.EntityMapping;
import com.github.yulichang.extension.mapping.mapper.MPJMappingWrapper;
import com.github.yulichang.wrapper.JoinAbstractLambdaWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.github.yulichang.wrapper.interfaces.MFunction;
import com.yun.products.core2020.annotations.Query;
import com.yun.products.core2020.model.BindEntityFieldInfo;
import com.yun.products.core2020.model.BindEntityInfo;
import com.yun.products.core2020.model.QueryParam;
import lombok.extern.slf4j.Slf4j;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.util.*;

@Slf4j
public class QueryHelperMybatisPlus {
    protected static final FIFOCache<Class, Map<String, List<BindEntityInfo>>> CACHE_JOIN_INFO = CacheUtil.newFIFOCache(100, DateUnit.DAY.getMillis());

    /**
     * mybatis-plus QueryWrapper构造方法
     *
     * @param criteria 实现`Criteria`接口的查询实体
     */
    public static <Q, T, Children extends QueryWrapper<T>> QueryWrapper<T> buildQuery(Q criteria, Class<T> clazz) {
        try {
            return buildQuery(new QueryWrapper<T>((T) clazz.getDeclaredConstructor().newInstance()), criteria);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <Q, T, Children extends QueryWrapper<T>> QueryWrapper<T> buildQuery(QueryWrapper<T> queryWrapper, Q criteria) {
        if (criteria != null) {

            final Class<?> typeClass = criteria.getClass();
            // 包含父级字段
            final Field[] fields = ReflectUtil.getFields(typeClass);
            for (Field field : fields) {

                int modifiers = field.getModifiers();
                if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                    continue;
                }

                // 获取字段所有注解
                Query annotation = AnnotationUtil.getAnnotation(field, Query.class);
                if (null == annotation) {
                    continue;
                }
                List<Query> queryList = Arrays.asList(annotation);
                Object value = ReflectUtil.getFieldValue(criteria, field);

                for (Query query : queryList) {
                    List<String> colNames = new ArrayList<>();
                    List<String> colNamesTmp = Arrays.asList(query.propName());
                    if (AnnotationUtil.hasAnnotation(field, EntityMapping.class)) {
                        continue;
                    }
                    if (CollUtil.isNotEmpty(colNamesTmp)) {
                        colNamesTmp.stream().filter(it -> StrUtil.isNotBlank(it)).forEach(it -> {
                            colNames.add(it.trim());
                        });
                    } else {
                        colNames.add(field.getName());
                    }

                    String blurry = query.blurry();

                    if (CollUtil.isEmpty(colNames) && ObjectUtil.isEmpty(blurry)) {
                        continue;
                    }
                    // 多字段模糊查询
                    if (value == null || (value instanceof Collection && CollUtil.isEmpty((Collection) value))) {
                        continue;
                    }

                    // 模糊多字段
                    if (ObjectUtil.isNotEmpty(blurry)) {
                        String[] blurrys = blurry.split(",");
                        //queryWrapper.or();
                        queryWrapper.and(wrapper -> {
                            for (String blurry1 : blurrys) {
                                String column = blurry1;
                                wrapper.or();
                                wrapper.like(column, value);
                            }
                        });
                        continue;
                    }

                    // 为空不在这里处理
                    if (!StringPool.EMPTY.equals(value) || (value instanceof String && StrUtil.isNotBlank((String) value))) {
                        queryWrapper = getQueryWrapper(queryWrapper, value, query, colNames);
                    }
                    // 这里处理为空的逻辑
                    queryWrapper = getQueryWrapperExtra(queryWrapper, value, query, colNames);

                    buildQueryOverride(field, query, colNames, queryWrapper, criteria);
                }
            }

        }

        // join 逻辑
//        genJoin(queryWrapper, entityClass, criteria);

        return queryWrapper;
    }

    protected static <Q, T, Children extends QueryWrapper<T>> QueryWrapper<T> getQueryWrapperExtra(QueryWrapper<T> queryWrapper, Object value, Query query, List<String> colNames) {
        if (Objects.isNull(value)) {
            return queryWrapper;
        }
        Boolean valBool = BooleanUtil.toBooleanObject(value.toString());
        if (Objects.isNull(valBool) || !valBool) {
            return queryWrapper;
        }

        switch (query.type()) {
            case IS_NULL:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNull(it);
                    });
                });
                break;
            case IS_NULL_OR_EMPTY:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNull(it).or().eq(it, StringPool.EMPTY);
                    });
                });
                break;
            case IS_NOT_NULL:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNotNull(it);
                    });
                });
                break;
            case IS_NOT_NULL_AND_NOT_EMPTY:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNotNull(it).ne(it, StringPool.EMPTY);
                    });
                });
                break;
        }
        return queryWrapper;
    }

    protected static <Q, T, Children extends QueryWrapper<T>> QueryWrapper<T> getQueryWrapper(QueryWrapper<T> queryWrapper, Object value, Query query, List<String> colNames) {
        switch (query.type()) {
            case LIKE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().like(it, value);
                    });
                });
                break;
            case LIKE_LEFT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().likeLeft(it, value);
                    });
                });
                break;
            case LIKE_RIGHT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().likeRight(it, value);
                    });
                });
                break;
            case IN:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        if (value instanceof Collection) {
                            qu.or().in(it, (Collection) value);
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator()) && StrUtil.contains((String) value, query.separator())) {
                            List<String> strings = StrUtil.splitTrim((String) value, query.separator());
                            qu.or().in(it, strings);
                        } else {
                            qu.or().in(it, value);
                        }
                    });
                });
                break;
            case NOT_IN:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        if (value instanceof Collection) {
                            qu.or().notIn(it, (Collection) value);
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator()) && StrUtil.contains((String) value, query.separator())) {
                            List<String> strings = StrUtil.splitTrim((String) value, query.separator());
                            qu.or().notIn(it, strings);
                        } else {
                            qu.or().notIn(it, value);
                        }
                    });
                });
                break;
            case GT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().gt(it, value);
                    });
                });
                break;
            case GE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().ge(it, value);
                    });
                });
                break;
            case LE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().le(it, value);
                    });
                });
                break;
            case LT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().lt(it, value);
                    });
                });
                break;
            case NOT_LIKE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().notLike(it, value);
                    });
                });
                break;
            case BETWEEN:
                boolean betweenFlag = false;
                if ((value instanceof Collection && ((Collection) value).size() > 0) || (value instanceof Object[] && ((Object[]) value).length > 0)) {
                    betweenFlag = true;
                } else if (value instanceof String && StrUtil.isNotBlank((String) value)) {
                    betweenFlag = true;
                }
                queryWrapper = queryWrapper.and(betweenFlag, qu -> {
                    colNames.forEach(it -> {
                        QueryWrapper<T> or = qu.or();
                        if (value instanceof Collection) {
                            List valueTmp = new ArrayList((Collection) value);
                            Object start = null;
                            Object end = null;
                            if (valueTmp.size() == 1) {
                                start = valueTmp.get(0);
                            } else if (valueTmp.size() >= 2) {
                                start = valueTmp.get(0);
                                end = valueTmp.get(1);
                            }
                            if (null != start) {
                                or.ge(it, start);
                            }
                            if (null != end) {
                                or.le(it, end);
                            }
                        } else if (value instanceof Object[]) {
                            List valueTmp = CollUtil.newArrayList((Object[]) value);
                            Object start = null;
                            Object end = null;
                            if (valueTmp.size() == 1) {
                                start = valueTmp.get(0);
                            } else if (valueTmp.size() >= 2) {
                                start = valueTmp.get(0);
                                end = valueTmp.get(1);
                            }
                            if (null != start) {
                                or.ge(it, start);
                            }
                            if (null != end) {
                                or.le(it, end);
                            }
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator())) {
                            String start = null;
                            String end = null;
                            if (StrUtil.contains((String) value, query.separator())) {
                                List<String> valueTmp = StrUtil.splitTrim((String) value, query.separator());
                                if (valueTmp.size() == 1) {
                                    start = valueTmp.get(0);
                                } else if (valueTmp.size() >= 2) {
                                    start = valueTmp.get(0);
                                    end = valueTmp.get(1);
                                }
                            } else {
                                start = (String) value;
                            }
                            if (null != start) {
                                or.ge(it, start);
                            }
                            if (null != end) {
                                or.le(it, end);
                            }
                        } else {
                            log.warn("Query.Type.BETWEEN 使用方式错误：List数据，或者String使用Query.separator分割数据");
                        }
                    });
                });
                break;
            case NE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().ne(it, value);
                    });
                });
                break;
            case EQ:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().eq(it, value);
                    });
                });
                break;
        }
        return queryWrapper;
    }

    protected static <T, Q, Children extends QueryWrapper<T>> void buildQueryOverride(Field field, Query query, List<String> colNames, QueryWrapper<T> queryWrapper, Q criteria) {
        // 覆盖实现
    }

    public static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> buildJoinQuery(Q criteria, Class<T> entityClass) {
        return buildJoinQuery(new MPJLambdaWrapper<T>(entityClass), entityClass, criteria, null, true, false);
    }

    public static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> buildJoinQuery(Q criteria, Class<T> entityClass, boolean withSelect) {
        return buildJoinQuery(new MPJLambdaWrapper<T>(entityClass), entityClass, criteria, null, true, withSelect);
    }

    public static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> buildJoinQuery(MPJLambdaWrapper<T> queryWrapper, Class<?> entityClass, Q criteria) {
        return buildJoinQuery(queryWrapper, entityClass, criteria, null, true, false);
    }

    public static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> buildJoinQuery(MPJLambdaWrapper<T> queryWrapper, Class<?> entityClass, Q criteria, String alias, boolean withJoin, boolean withSelect) {
        if (criteria != null) {

            Class<?> typeClass = criteria.getClass();
            if (criteria instanceof List) {
                log.warn("list build join query unsupported");
                return queryWrapper;
            }
            if (StrUtil.isBlank(alias)) {
                alias = queryWrapper.getAlias();
            }
            // 包含父级字段
            final Field[] fields = ReflectUtil.getFields(typeClass);
            for (Field field : fields) {

                int modifiers = field.getModifiers();
                if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                    continue;
                }

                // 获取字段所有注解
                Query annotation = AnnotationUtil.getAnnotation(field, Query.class);
                if (null == annotation) {
                    continue;
                }
                List<Query> queryList = Arrays.asList(annotation);
                Object value = ReflectUtil.getFieldValue(criteria, field);

                for (Query query : queryList) {
                    List<String> colNames = new ArrayList<>();
                    List<String> colNamesTmp = Arrays.asList(query.propName());
                    if (AnnotationUtil.hasAnnotation(field, EntityMapping.class)) {
                        continue;
                    }
                    if (CollUtil.isNotEmpty(colNamesTmp)) {
                        colNamesTmp.stream().filter(it -> StrUtil.isNotBlank(it)).forEach(it -> {
                            colNames.add(it.trim());
                        });
                    } else {
                        colNames.add(field.getName());
                    }

                    String blurry = query.blurry();

                    if (CollUtil.isEmpty(colNames) && ObjectUtil.isEmpty(blurry)) {
                        continue;
                    }
                    // 多字段模糊查询
                    if (value == null || (value instanceof Collection && CollUtil.isEmpty((Collection) value))) {
                        continue;
                    }

                    // 模糊多字段
                    if (ObjectUtil.isNotEmpty(blurry)) {
                        String[] blurrys = blurry.split(",");
                        //queryWrapper.or();
                        String finalAlias = alias;
                        queryWrapper.and(wrapper -> {
                            for (String blurry1 : blurrys) {
                                String column = blurry1;
                                wrapper.or();
                                wrapper.like(getColumn(column, finalAlias), value);
                            }
                        });
                        continue;
                    }

                    // 为空不在这里处理
                    if (!StringPool.EMPTY.equals(value) || (value instanceof String && StrUtil.isNotBlank((String) value))) {
                        queryWrapper = getQueryWrapperJoin(queryWrapper, value, query, colNames, alias);
                    }
                    // 这里处理为空的逻辑
                    queryWrapper = getQueryWrapperExtraJoin(queryWrapper, value, query, colNames, alias);

                    buildQueryOverrideJoin(field, query, colNames, queryWrapper, criteria, alias);
                }
            }

        }

        // join 逻辑
        if (withJoin) {
            genJoin(queryWrapper, entityClass, criteria, alias, withSelect);
        }

        return queryWrapper;
    }

    protected static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> getQueryWrapperExtraJoin(MPJLambdaWrapper<T> queryWrapper,
                                                                                                               Object value, Query query, List<String> colNames, String alias) {
        if (Objects.isNull(value)) {
            return queryWrapper;
        }
        Boolean valBool = BooleanUtil.toBooleanObject(value.toString());
        if (Objects.isNull(valBool) || !valBool) {
            return queryWrapper;
        }

        switch (query.type()) {
            case IS_NULL:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNull(getColumn(it, alias));
                    });
                });
                break;
            case IS_NULL_OR_EMPTY:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNull(getColumn(it, alias)).or().eq(getColumn(it, alias), StringPool.EMPTY);
                    });
                });
                break;
            case IS_NOT_NULL:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNotNull(getColumn(it, alias));
                    });
                });
                break;
            case IS_NOT_NULL_AND_NOT_EMPTY:
                queryWrapper = queryWrapper.and(qu -> {
                    colNames.forEach(it -> {
                        qu.or().isNotNull(getColumn(it, alias)).ne(getColumn(it, alias), StringPool.EMPTY);
                    });
                });
                break;
        }
        return queryWrapper;
    }

    protected static String getColumn(String column, String alias) {
        if (StrUtil.isNotBlank(alias)) {
            return alias + "." + column;
        }
        return column;
    }

    protected static <Q, T, Children extends MPJLambdaWrapper<T>> MPJLambdaWrapper<T> getQueryWrapperJoin(MPJLambdaWrapper<T> queryWrapper,
                                                                                                          Object value, Query query, List<String> colNames, String alias) {
        switch (query.type()) {
            case LIKE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().like(getColumn(it, alias), value);
                    });
                });
                break;
            case LIKE_LEFT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().likeLeft(getColumn(it, alias), value);
                    });
                });
                break;
            case LIKE_RIGHT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().likeRight(getColumn(it, alias), value);
                    });
                });
                break;
            case IN:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        if (value instanceof Collection) {
                            qu.or().in(getColumn(it, alias), (Collection) value);
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator()) && StrUtil.contains((String) value, query.separator())) {
                            List<String> strings = StrUtil.splitTrim((String) value, query.separator());
                            qu.or().in(getColumn(it, alias), strings);
                        } else {
                            qu.or().in(getColumn(it, alias), value);
                        }
                    });
                });
                break;
            case NOT_IN:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        if (value instanceof Collection) {
                            qu.or().notIn(getColumn(it, alias), (Collection) value);
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator()) && StrUtil.contains((String) value, query.separator())) {
                            List<String> strings = StrUtil.splitTrim((String) value, query.separator());
                            qu.or().notIn(getColumn(it, alias), strings);
                        } else {
                            qu.or().notIn(getColumn(it, alias), value);
                        }
                    });
                });
                break;
            case GT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().gt(getColumn(it, alias), value);
                    });
                });
                break;
            case GE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().ge(getColumn(it, alias), value);
                    });
                });
                break;
            case LE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().le(getColumn(it, alias), value);
                    });
                });
                break;
            case LT:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().lt(getColumn(it, alias), value);
                    });
                });
                break;
            case NOT_LIKE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().notLike(getColumn(it, alias), value);
                    });
                });
                break;
            case BETWEEN:
                boolean betweenFlag = false;
                if ((value instanceof Collection && ((Collection) value).size() > 0) || (value instanceof Object[] && ((Object[]) value).length > 0)) {
                    betweenFlag = true;
                } else if (value instanceof String && StrUtil.isNotBlank((String) value)) {
                    betweenFlag = true;
                }
                queryWrapper = queryWrapper.and(betweenFlag, qu -> {
                    colNames.forEach(it -> {
                        MPJLambdaWrapper<T> or = qu.or();
                        if (value instanceof Collection) {
                            List valueTmp = new ArrayList((Collection) value);
                            Object start = null;
                            Object end = null;
                            if (valueTmp.size() == 1) {
                                start = valueTmp.get(0);
                            } else if (valueTmp.size() >= 2) {
                                start = valueTmp.get(0);
                                end = valueTmp.get(1);
                            }
                            if (null != start) {
                                or.ge(getColumn(it, alias), start);
                            }
                            if (null != end) {
                                or.le(getColumn(it, alias), end);
                            }
                        } else if (value instanceof Object[]) {
                            List valueTmp = CollUtil.newArrayList((Object[]) value);
                            Object start = null;
                            Object end = null;
                            if (valueTmp.size() == 1) {
                                start = valueTmp.get(0);
                            } else if (valueTmp.size() >= 2) {
                                start = valueTmp.get(0);
                                end = valueTmp.get(1);
                            }
                            if (null != start) {
                                or.ge(getColumn(it, alias), start);
                            }
                            if (null != end) {
                                or.le(getColumn(it, alias), end);
                            }
                        } else if (value instanceof String && StrUtil.isNotBlank(query.separator())) {
                            String start = null;
                            String end = null;
                            if (StrUtil.contains((String) value, query.separator())) {
                                List<String> valueTmp = StrUtil.splitTrim((String) value, query.separator());
                                if (valueTmp.size() == 1) {
                                    start = valueTmp.get(0);
                                } else if (valueTmp.size() >= 2) {
                                    start = valueTmp.get(0);
                                    end = valueTmp.get(1);
                                }
                            } else {
                                start = (String) value;
                            }
                            if (null != start) {
                                or.ge(getColumn(it, alias), start);
                            }
                            if (null != end) {
                                or.le(getColumn(it, alias), end);
                            }
                        } else {
                            log.warn("Query.Type.BETWEEN 使用方式错误：List数据，或者String使用Query.separator分割数据");
                        }
                    });
                });
                break;
            case NE:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().ne(getColumn(it, alias), value);
                    });
                });
                break;
            case EQ:
                queryWrapper = queryWrapper.and(ObjectUtil.isNotEmpty(value), qu -> {
                    colNames.forEach(it -> {
                        qu.or().eq(getColumn(it, alias), value);
                    });
                });
                break;
        }
        return queryWrapper;
    }

    protected static <T, Q, Children extends MPJLambdaWrapper<T>> void buildQueryOverrideJoin(Field field, Query query, List<String> colNames,
                                                                                              MPJLambdaWrapper<T> queryWrapper, Q criteria, String alias) {
        // 覆盖实现
    }

    protected static <Q, T, Children extends MPJLambdaWrapper<T>> void genJoin(MPJLambdaWrapper<T> joinQueryWrapper, Class<?> entityClass, Q criteria, String alias, boolean withSelect) {

        if (null == entityClass) {
            log.warn("JoinQueryWrapper需要传递entityClass参数，此处忽略join查询");
            return;
        }
        boolean extraFlag = null != entityClass;

        TableInfo tableInfoRaw = TableInfoHelper.getTableInfo(entityClass);
        if (withSelect) {
            joinQueryWrapper.selectAll(entityClass);
        }
        String queryJoinGroup = (criteria instanceof QueryParam) ? ((QueryParam) criteria).getQueryJoinGroup() : Query.QueryGroup.DEFAULT;

        // join 逻辑
        Map<String, List<BindEntityInfo>> bindEntityMap = null;
        bindEntityMap = CACHE_JOIN_INFO.get(entityClass);
        if (null == bindEntityMap) {
            bindEntityMap = getBindEntityMap(criteria, entityClass);
            CACHE_JOIN_INFO.put(entityClass, bindEntityMap);
        }
        if (CollUtil.isNotEmpty(bindEntityMap)) {
            List<BindEntityInfo> bindEntityInfos = bindEntityMap.get(queryJoinGroup);
            if (CollUtil.isNotEmpty(bindEntityInfos)) {
                for (BindEntityInfo it : bindEntityInfos) {
                    // TODO 设置join
                    Object value = ReflectUtil.getFieldValue(criteria, it.getField());
                    if (null == value) {
                        continue;
                    }
                    if (value instanceof List) {
                        log.warn("list build join query unsupported");
                        continue;
                    }

                    EntityMapping bindEntity = it.getBindEntity();
                    Query query = it.getQuery();
                    Class<?> joinClass = it.getJoinClass();
                    Class<?> joinEntityClass = it.getJoinEntityClass();
                    TableInfo tableInfoJoin = it.getTableInfoJoin();
                    String tableInfoJoinTableName = tableInfoJoin.getTableName();

                    Query.JoinType joinType = Query.JoinType.LEFT;
                    Field fieldCurrent = it.getField();
                    String filedCurrentName = fieldCurrent.getName();
                    if (null != query) {
                        joinType = query.joinType();
                        if (!query.queryJoinGroup().equals(queryJoinGroup)) {
                            continue;
                        }
                    }

                    // select
                    if (withSelect) {
                        String[] select = bindEntity.select();
                        String tableName = tableInfoRaw.getTableName();
                        boolean selectField = false;
                        if (ArrayUtil.isNotEmpty(select)) {
                            for (String field : select) {
                                if (StrUtil.isBlank(field)) {
                                    continue;
                                }
                                selectField = true;
                                BindEntityFieldInfo tableFieldInfo = getTableFieldInfoColumn(tableInfoJoin, field);
                                joinQueryWrapper.select(String.format("%s.%s as '%s.%s'", tableInfoJoinTableName, tableFieldInfo.getColumn(), filedCurrentName, tableFieldInfo.getProperty()));
                            }
                        }
                        if (!selectField) {
                            joinQueryWrapper.selectAll(joinEntityClass);
                        }
                    }

                    MFunction<JoinAbstractLambdaWrapper<T, ?>> wrapperFunction = new MFunction<JoinAbstractLambdaWrapper<T, ?>>() {
                        @Override
                        public JoinAbstractLambdaWrapper<T, ?> apply(JoinAbstractLambdaWrapper<T, ?> wrapper) {
                            wrapper.apply(alias + "." + it.getThisColumn() + "=" + tableInfoJoinTableName + "." + it.getJoinColumn());
                            if (it.isHasCondition()) {
                                it.getConditionList().forEach((c) -> {
                                    switch (c.getKeyword()) {
                                        case EQ:
                                            wrapper.eq(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case NE:
                                            wrapper.ne(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case GT:
                                            wrapper.gt(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case LT:
                                            wrapper.lt(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case GE:
                                            wrapper.ge(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case LE:
                                            wrapper.le(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case IN:
                                            wrapper.in(c.getColumn(), (Object[]) c.getVal());
                                            break;
                                        case NOT_IN:
                                            wrapper.notIn(c.getColumn(), (Object[]) c.getVal());
                                            break;
                                        case LIKE:
                                            wrapper.like(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case NOT_LIKE:
                                            wrapper.notLike(c.getColumn(), c.getVal()[0]);
                                            break;
                                        case IS_NULL:
                                            wrapper.isNull(c.getColumn());
                                            break;
                                        case IS_NOT_NULL:
                                            wrapper.isNotNull(c.getColumn());
                                            break;
                                        case BETWEEN:
                                            wrapper.between(c.getColumn(), c.getVal()[0], c.getVal()[1]);
                                            break;
                                        case NOT_BETWEEN:
                                            wrapper.notBetween(c.getColumn(), c.getVal()[0], c.getVal()[1]);
                                            break;
                                    }
                                });
                            }
                            //此处不用链式调用，提高效率
//                            if (infoWrapper.isHasFirst()) {
//                                wrapper.first(infoWrapper.getFirst());
//                            }
//                            if (infoWrapper.isHasOrderByAsc()) {
//                                //mybatis plus 3.4.3 之后支持数组，但之前版本仅支持可变参数，为了兼容，多个循环处理
//                                infoWrapper.getOrderByAsc().forEach(wrapper::orderByAsc);
//                            }
//                            if (infoWrapper.isHasOrderByDesc()) {
//                                //mybatis plus 3.4.3 之后支持数组，但之前版本仅支持可变参数，为了兼容，多个循环处理
//                                infoWrapper.getOrderByDesc().forEach(wrapper::orderByDesc);
//                            }
//                            if (infoWrapper.isHasLast()) {
//                                wrapper.last(infoWrapper.getLast());
//                            }
//                                if (infoWrapper.isHasSelect()) {
//                                    wrapper.select(infoWrapper.getSelect());
//                                }
//                            if (infoWrapper.isHasApply()) {
//                                infoWrapper.getApplyList().forEach(a -> wrapper.apply(a.getSql(), (Object[]) a.getVal()));
//                            }

                            return wrapper;
                        }
                    };
                    switch (joinType) {
                        case INNER:
                            joinQueryWrapper.innerJoin(joinEntityClass, tableInfoJoinTableName, wrapperFunction);
                            break;
                        case LEFT:
                            joinQueryWrapper.leftJoin(joinEntityClass, tableInfoJoinTableName, wrapperFunction);
                            break;
                        case RIGHT:
                            joinQueryWrapper.rightJoin(joinEntityClass, tableInfoJoinTableName, wrapperFunction);
                            break;
                    }

                    // 查询
                    buildJoinQuery(joinQueryWrapper, joinEntityClass, value, tableInfoJoinTableName, false, false);
                }
            }
        }
    }


    private static Class<?> getEntityClass(Field field) {
        Class<? extends Field> aClass = field.getClass();
        if (aClass.isAssignableFrom(List.class)) {
            return ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0].getClass();
        } else {
            return field.getClass();
        }
    }

    protected static String getTableName(Class<?> cls) {
        TableName annotation = AnnotationUtil.getAnnotation(cls, TableName.class);
        String tableName = annotation.value();
        if (StrUtil.isBlank(tableName)) {
            tableName = StrUtil.toUnderlineCase(cls.getSimpleName()).toLowerCase();
        }
        String[] split = tableName.split(StringPool.SPACE);
        if (split.length > 1) {
            tableName = split[0];
        }
        String schema = annotation.schema();
        if (StrUtil.isNotBlank(schema)) {
            return String.format("%s.%s", schema, tableName);
        }
        return tableName;
    }

    protected static String[] getAllFields(Class<?> cls) {
        List<String> resList = new ArrayList<>();
        Field[] fields = ReflectUtil.getFields(cls);
        String fieldName = null;
        for (Field field : fields) {
            TableField tableField = AnnotationUtil.getAnnotation(field, TableField.class);
            if (null != tableField) {
                if (tableField.exist()) {
                    fieldName = tableField.value();
                    if (StrUtil.isBlank(fieldName)) {
                        fieldName = field.getName();
                    }
                    List<String> split = StrUtil.split(fieldName, StringPool.DOT);
                    resList.add(split.get(split.size() - 1));
                }
            } else {
                TableId tableId = AnnotationUtil.getAnnotation(field, TableId.class);
                fieldName = tableId.value();
                if (StrUtil.isBlank(fieldName)) {
                    fieldName = field.getName();
                }
                List<String> split = StrUtil.split(fieldName, StringPool.DOT);
                resList.add(split.get(split.size() - 1));
            }
        }
        return resList.toArray(new String[0]);
    }

    protected static BindEntityFieldInfo getTableFieldInfoColumn(TableInfo tableInfo, String column) {
        boolean b = tableInfo.getKeyColumn().equals(column) || tableInfo.getKeyProperty().equals(column);
        if (b) {
            return new BindEntityFieldInfo(tableInfo.getKeyColumn(), tableInfo.getKeyProperty());
        }
        TableFieldInfo tableFieldInfo = tableInfo.getFieldList().stream().filter(i -> i.getColumn().equals(column) || i.getProperty().equals(column)).findFirst().get();
        return new BindEntityFieldInfo(tableFieldInfo.getColumn(), tableFieldInfo.getProperty());
    }

    protected static <Q, T> Map<String, List<BindEntityInfo>> getBindEntityMap(Q criteria, Class<T> entityClass) {
        Map<String, List<BindEntityInfo>> bindEntityMap = new HashMap<>();
        Field[] fields = ReflectUtil.getFields(criteria.getClass());
        for (Field field : fields) {
            int modifiers = field.getModifiers();
            if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                continue;
            }
            Annotation[] annotations = AnnotationUtil.getAnnotations(field, false);
            if (ArrayUtil.isNotEmpty(annotations)) {
                for (Annotation annotation : annotations) {
                    if (annotation instanceof EntityMapping) {
                        EntityMapping bindEntity = (EntityMapping) annotation;
                        Query queryAnnotation = AnnotationUtil.getAnnotation(field, Query.class);
                        String[] group = null != queryAnnotation ? queryAnnotation.queryJoinGroup() : new String[]{Query.QueryGroup.DEFAULT};
                        if (ArrayUtil.isNotEmpty(group)) {
                            for (String g : group) {
                                List<BindEntityInfo> bindEntities = bindEntityMap.get(g);
                                Class<?> joinEntityClass = bindEntity.tag();
                                TableInfo tableInfoJoin = TableInfoHelper.getTableInfo(joinEntityClass);
                                TableInfo tableInfo = TableInfoHelper.getTableInfo(entityClass);
                                // 生成condition
                                Condition[] conditions = bindEntity.condition();
                                List<MPJMappingWrapper.Condition> conditionList = null;
                                if (ArrayUtil.isNotEmpty(conditions)) {
                                    conditionList = new ArrayList<>();
                                    for (Condition condition : conditions) {
                                        if (StrUtil.isBlank(condition.column())) {
                                            continue;
                                        }
                                        String column = condition.column();
                                        BindEntityFieldInfo tableFieldInfo = getTableFieldInfoColumn(tableInfoJoin, column);
                                        conditionList.add(new MPJMappingWrapper.Condition(SqlKeyword.valueOf(condition.keyWord().name()), tableFieldInfo.getColumn(), condition.value()));
                                    }
                                }

                                BindEntityInfo.BindEntityInfoBuilder builder = BindEntityInfo.builder()
                                        .query(queryAnnotation)
                                        .bindEntity(bindEntity)
                                        .joinClass(getEntityClass(field))
                                        .joinEntityClass(joinEntityClass)
                                        .conditionList(conditionList)
                                        .tableInfoJoin(tableInfoJoin)
                                        .field(field).group(g);
                                String thisField = bindEntity.thisField();
                                BindEntityFieldInfo tableFieldInfoThis = getTableFieldInfoColumn(tableInfo, thisField);
                                builder.thisColumn(tableFieldInfoThis.getColumn());
                                String joinField = bindEntity.joinField();
                                BindEntityFieldInfo tableFieldInfoJoin = getTableFieldInfoColumn(tableInfoJoin, joinField);
                                builder.joinColumn(tableFieldInfoJoin.getColumn());
                                BindEntityInfo build = builder.build();
                                if (CollUtil.isEmpty(bindEntities)) {
                                    bindEntities = new ArrayList<>();
                                    bindEntities.add(build);
                                    bindEntityMap.put(g, bindEntities);
                                } else {
                                    // 查询是否有重复的
                                    boolean dupFlag = false;
                                    for (int i = 0; i < bindEntities.size(); i++) {
                                        BindEntityInfo entity = bindEntities.get(i);
                                        if (entity.getField().equals(field) && entity.getGroup().equals(g)) {
                                            log.warn("字段{}分组{}存在重复的BindEntity配置", field.getName(), g);
                                            bindEntities.set(i, build);
                                            dupFlag = true;
                                            break;
                                        }
                                    }
                                    if (!dupFlag) {
                                        bindEntities.add(build);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return bindEntityMap;
    }

}
