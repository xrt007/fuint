package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffPageReqVO;
import com.fuint.repository.model.MtStaff;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;


/**
 * 店铺员工表 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtStaffMapper extends BaseMapperX<MtStaff> {

    int updateStatus(@Param("id") Integer id, @Param("status") String status, @Param("updateTime") Date updateTime);

    MtStaff queryStaffByMobile(@Param("mobile") String mobile);

    MtStaff queryStaffByUserId(@Param("userId") Integer userId);

    default PageResult<MtStaff> selectPage(MtStaffPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtStaff>()
                .eqIfPresent(MtStaff::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(MtStaff::getStoreId, reqVO.getStoreId())
                .eqIfPresent(MtStaff::getUserId, reqVO.getUserId())
                .eqIfPresent(MtStaff::getCategory, reqVO.getCategory())
                .eqIfPresent(MtStaff::getMobile, reqVO.getMobile())
                .likeIfPresent(MtStaff::getRealName, reqVO.getRealName())
                .eqIfPresent(MtStaff::getWechat, reqVO.getWechat())
                .betweenIfPresent(MtStaff::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtStaff::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtStaff::getAuditedStatus, reqVO.getAuditedStatus())
                .betweenIfPresent(MtStaff::getAuditedTime, reqVO.getAuditedTime())
                .eqIfPresent(MtStaff::getDescription, reqVO.getDescription())
                .orderByDesc(MtStaff::getId));
    }

}
