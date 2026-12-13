package com.fuint.repository.system.mapper.dictdata;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataPageReqVO;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;


/**
 * 字典数据 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface SystemDictDataMapper extends BaseMapperX<SystemDictDataDO> {

    default PageResult<SystemDictDataDO> selectPage(SystemDictDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemDictDataDO>()
                .eqIfPresent(SystemDictDataDO::getParentCode, reqVO.getParentCode())
                .eqIfPresent(SystemDictDataDO::getParentCodes, reqVO.getParentCodes())
                .eqIfPresent(SystemDictDataDO::getTreeSort, reqVO.getTreeSort())
                .eqIfPresent(SystemDictDataDO::getTreeSorts, reqVO.getTreeSorts())
                .eqIfPresent(SystemDictDataDO::getTreeLeaf, reqVO.getTreeLeaf())
                .eqIfPresent(SystemDictDataDO::getTreeLevel, reqVO.getTreeLevel())
                .eqIfPresent(SystemDictDataDO::getTreeNames, reqVO.getTreeNames())
                .eqIfPresent(SystemDictDataDO::getLabel, reqVO.getLabel())
                .eqIfPresent(SystemDictDataDO::getValue, reqVO.getValue())
                .eqIfPresent(SystemDictDataDO::getDictType, reqVO.getDictType())
                .eqIfPresent(SystemDictDataDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SystemDictDataDO::getColorType, reqVO.getColorType())
                .eqIfPresent(SystemDictDataDO::getCssClass, reqVO.getCssClass())
                .eqIfPresent(SystemDictDataDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SystemDictDataDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(SystemDictDataDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(SystemDictDataDO::getId));
    }

    default List<SystemDictDataDO> selectByDictType(String dictType) {
        return selectList(new LambdaQueryWrapper<SystemDictDataDO>().eq(SystemDictDataDO::getDictType, dictType));
    }


    default SystemDictDataDO selectByDictTypeAndValue(String dictType, String value) {
        return selectOne(SystemDictDataDO::getDictType, dictType, SystemDictDataDO::getValue, value);
    }

    default SystemDictDataDO selectByDictTypeAndLabel(String dictType, String label) {
        return selectOne(SystemDictDataDO::getDictType, dictType, SystemDictDataDO::getLabel, label);
    }

    default List<SystemDictDataDO> selectByDictTypeAndValues(String dictType, Collection<String> values) {
        return selectList(new LambdaQueryWrapper<SystemDictDataDO>().eq(SystemDictDataDO::getDictType, dictType)
                .in(SystemDictDataDO::getValue, values));
    }

    default long selectCountByDictType(String dictType) {
        return selectCount(SystemDictDataDO::getDictType, dictType);
    }

    default List<SystemDictDataDO> selectListByStatusAndDictType(Integer status, String dictType) {
        return selectList(new LambdaQueryWrapperX<SystemDictDataDO>()
                .eqIfPresent(SystemDictDataDO::getStatus, status)
                .eqIfPresent(SystemDictDataDO::getDictType, dictType));
    }

}
