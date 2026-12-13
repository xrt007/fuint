package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingPageReqVO;
import com.fuint.repository.model.MtSetting;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 全局设置表 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtSettingMapper extends BaseMapperX<MtSetting> {

    default PageResult<MtSetting> selectPage(MtSettingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtSetting>()
                .eqIfPresent(MtSetting::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(MtSetting::getStoreId, reqVO.getStoreId())
                .eqIfPresent(MtSetting::getType, reqVO.getType())
                .likeIfPresent(MtSetting::getName, reqVO.getName())
                .eqIfPresent(MtSetting::getValue, reqVO.getValue())
                .eqIfPresent(MtSetting::getDescription, reqVO.getDescription())
                .betweenIfPresent(MtSetting::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtSetting::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtSetting::getOperator, reqVO.getOperator())
                .eqIfPresent(MtSetting::getStatus, reqVO.getStatus())
                .orderByDesc(MtSetting::getId));
    }

    List<MtSetting> querySettingByType(@Param("merchantId") Integer merchantId, @Param("type") String type);

    MtSetting querySettingByName(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("type") String type, @Param("name") String name);

}
