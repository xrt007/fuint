package com.fuint.repository.system.mapper.dicttype;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypePageReqVO;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;


/**
 * 字典类型 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface SystemDictTypeMapper extends BaseMapperX<SystemDictTypeDO> {

    default PageResult<SystemDictTypeDO> selectPage(SystemDictTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemDictTypeDO>()
                .likeIfPresent(SystemDictTypeDO::getName, reqVO.getName())
                .eqIfPresent(SystemDictTypeDO::getType, reqVO.getType())
                .eqIfPresent(SystemDictTypeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SystemDictTypeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SystemDictTypeDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(SystemDictTypeDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(SystemDictTypeDO::getId));
    }

    default SystemDictTypeDO selectByType(String type) {
        return selectOne(SystemDictTypeDO::getType, type);
    }

    default SystemDictTypeDO selectByName(String name) {
        return selectOne(SystemDictTypeDO::getName, name);
    }

    @Update("UPDATE system_dict_type SET deleted = 1, deleted_time = #{deletedTime} WHERE id = #{id}")
    void updateToDelete(@Param("id") Long id, @Param("deletedTime") LocalDateTime deletedTime);

}
