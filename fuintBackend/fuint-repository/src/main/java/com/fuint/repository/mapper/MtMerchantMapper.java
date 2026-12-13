package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantPageReqVO;
import com.fuint.repository.model.MtMerchant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
 * 商户表 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtMerchantMapper extends BaseMapperX<MtMerchant> {

    MtMerchant queryMerchantByName(@Param("name") String name);

    MtMerchant queryMerchantByNo(@Param("merchantNo") String merchantNo);

    default PageResult<MtMerchant> selectPage(MtMerchantPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtMerchant>()
                .eqIfPresent(MtMerchant::getType, reqVO.getType())
                .eqIfPresent(MtMerchant::getLogo, reqVO.getLogo())
                .eqIfPresent(MtMerchant::getNo, reqVO.getNo())
                .likeIfPresent(MtMerchant::getName, reqVO.getName())
                .eqIfPresent(MtMerchant::getContact, reqVO.getContact())
                .eqIfPresent(MtMerchant::getPhone, reqVO.getPhone())
                .eqIfPresent(MtMerchant::getAddress, reqVO.getAddress())
                .eqIfPresent(MtMerchant::getWxAppId, reqVO.getWxAppId())
                .eqIfPresent(MtMerchant::getWxAppSecret, reqVO.getWxAppSecret())
                .eqIfPresent(MtMerchant::getWxOfficialAppId, reqVO.getWxOfficialAppId())
                .eqIfPresent(MtMerchant::getWxOfficialAppSecret, reqVO.getWxOfficialAppSecret())
                .eqIfPresent(MtMerchant::getDescription, reqVO.getDescription())
                .betweenIfPresent(MtMerchant::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtMerchant::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtMerchant::getStatus, reqVO.getStatus())
                .eqIfPresent(MtMerchant::getOperator, reqVO.getOperator())
                .orderByDesc(MtMerchant::getId));
    }

}
