package com.fuint.repository.tz.mapper.shoppropdata;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataPageReqVO;
import com.fuint.repository.tz.model.shoppropdata.TzShopPropDataDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 店铺属性内容 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzShopPropDataMapper extends BaseMapperX<TzShopPropDataDO> {

    default PageResult<TzShopPropDataDO> selectPage(TzShopPropDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzShopPropDataDO>()
                .eqIfPresent(TzShopPropDataDO::getTreeSort, reqVO.getTreeSort())
                .eqIfPresent(TzShopPropDataDO::getPropLabel, reqVO.getPropLabel())
                .eqIfPresent(TzShopPropDataDO::getPropValue, reqVO.getPropValue())
                .eqIfPresent(TzShopPropDataDO::getPropType, reqVO.getPropType())
                .eqIfPresent(TzShopPropDataDO::getIsSys, reqVO.getIsSys())
                .eqIfPresent(TzShopPropDataDO::getDescription, reqVO.getDescription())
                .eqIfPresent(TzShopPropDataDO::getIconUrl, reqVO.getIconUrl())
                .eqIfPresent(TzShopPropDataDO::getAdFlag, reqVO.getAdFlag())
                .eqIfPresent(TzShopPropDataDO::getIndexShow, reqVO.getIndexShow())
                .eqIfPresent(TzShopPropDataDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TzShopPropDataDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzShopPropDataDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzShopPropDataDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(TzShopPropDataDO::getPropId));
    }

    default List<TzShopPropDataDO> selectByPropType(String propType) {
        return selectList(new LambdaQueryWrapper<TzShopPropDataDO>().eq(TzShopPropDataDO::getPropType, propType));
    }
}
