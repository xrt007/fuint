package com.fuint.repository.tz.mapper.shoppropbind;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindPageReqVO;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 商家属性绑定 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzShopPropBindMapper extends BaseMapperX<TzShopPropBindDO> {

    default PageResult<TzShopPropBindDO> selectPage(TzShopPropBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzShopPropBindDO>()
                .eqIfPresent(TzShopPropBindDO::getPropType, reqVO.getPropType())
                .likeIfPresent(TzShopPropBindDO::getPropName, reqVO.getPropName())
                .eqIfPresent(TzShopPropBindDO::getStoreId, reqVO.getStoreId())
                .betweenIfPresent(TzShopPropBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TzShopPropBindDO::getId));
    }

    default List<TzShopPropBindDO> selectByPropType(String propType) {
        return selectList(new LambdaQueryWrapper<TzShopPropBindDO>().eq(TzShopPropBindDO::getPropType, propType));
    }

    default List<TzShopPropBindDO> selectByPropName(String propName) {
        return selectList(new LambdaQueryWrapper<TzShopPropBindDO>().eq(TzShopPropBindDO::getPropName, propName));
    }
}
