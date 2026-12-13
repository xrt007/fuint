package com.fuint.repository.tz.mapper.shopproptype;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.tz.controller.admin.shopproptype.vo.TzShopPropTypePageReqVO;
import com.fuint.repository.tz.model.shopproptype.TzShopPropTypeDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * 店铺属性 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzShopPropTypeMapper extends BaseMapperX<TzShopPropTypeDO> {

    default PageResult<TzShopPropTypeDO> selectPage(TzShopPropTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzShopPropTypeDO>()
                .likeIfPresent(TzShopPropTypeDO::getPropName, reqVO.getPropName())
                .eqIfPresent(TzShopPropTypeDO::getPropType, reqVO.getPropType())
                .eqIfPresent(TzShopPropTypeDO::getIsSys, reqVO.getIsSys())
                .eqIfPresent(TzShopPropTypeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzShopPropTypeDO::getTreeSort, reqVO.getTreeSort())
                .betweenIfPresent(TzShopPropTypeDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzShopPropTypeDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzShopPropTypeDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(TzShopPropTypeDO::getId));
    }

}
