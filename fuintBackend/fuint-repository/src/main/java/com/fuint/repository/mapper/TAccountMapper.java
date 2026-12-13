package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.account.vo.TAccountPageReqVO;
import com.fuint.repository.model.TAccount;
import org.apache.ibatis.annotations.Mapper;


/**
 * 后台账号 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface TAccountMapper extends BaseMapperX<TAccount> {

    default PageResult<TAccount> selectPage(TAccountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TAccount>()
                .eqIfPresent(TAccount::getAccountKey, reqVO.getAccountKey())
                .likeIfPresent(TAccount::getAccountName, reqVO.getAccountName())
                .eqIfPresent(TAccount::getPassword, reqVO.getPassword())
                .eqIfPresent(TAccount::getAccountStatus, reqVO.getAccountStatus())
                .eqIfPresent(TAccount::getIsActive, reqVO.getIsActive())
                .betweenIfPresent(TAccount::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TAccount::getModifyDate, reqVO.getModifyDate())
                .eqIfPresent(TAccount::getSalt, reqVO.getSalt())
                .eqIfPresent(TAccount::getRoleIds, reqVO.getRoleIds())
                .eqIfPresent(TAccount::getLocked, reqVO.getLocked())
                .eqIfPresent(TAccount::getOwnerId, reqVO.getOwnerId())
                .likeIfPresent(TAccount::getRealName, reqVO.getRealName())
                .eqIfPresent(TAccount::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TAccount::getStoreId, reqVO.getStoreId())
                .eqIfPresent(TAccount::getStaffId, reqVO.getStaffId())
                .orderByDesc(TAccount::getAcctId));
    }

}
