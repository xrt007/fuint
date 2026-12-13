package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.store.vo.MtStorePageReqVO;
import com.fuint.module.tz.controller.app.vo.ShopDataVo;
import com.fuint.repository.bean.StoreDistanceBean;
import com.fuint.repository.model.MtStore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
 * 店铺表 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtStoreMapper extends BaseMapperX<MtStore> {


    MtStore queryStoreByName(@Param("name") String name);

    void resetDefaultStore(@Param("merchantId") Integer merchantId);

    List<MtStore> findStoresByIds(@Param("ids") List<Integer> ids);

    List<StoreDistanceBean> queryByDistance(@Param("merchantId") Integer merchantId, @Param("keyword") String keyword, @Param("latitude") String latitude, @Param("longitude") String longitude);

    default PageResult<MtStore> selectPage(MtStorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtStore>()
                .eqIfPresent(MtStore::getMerchantId, reqVO.getMerchantId())
                .likeIfPresent(MtStore::getName, reqVO.getName())
                .eqIfPresent(MtStore::getQrCode, reqVO.getQrCode())
                .eqIfPresent(MtStore::getLogo, reqVO.getLogo())
                .eqIfPresent(MtStore::getIsDefault, reqVO.getIsDefault())
                .eqIfPresent(MtStore::getContact, reqVO.getContact())
                .eqIfPresent(MtStore::getWxMchId, reqVO.getWxMchId())
                .eqIfPresent(MtStore::getWxApiV2, reqVO.getWxApiV2())
                .eqIfPresent(MtStore::getWxCertPath, reqVO.getWxCertPath())
                .eqIfPresent(MtStore::getAlipayAppId, reqVO.getAlipayAppId())
                .eqIfPresent(MtStore::getAlipayPrivateKey, reqVO.getAlipayPrivateKey())
                .eqIfPresent(MtStore::getAlipayPublicKey, reqVO.getAlipayPublicKey())
                .eqIfPresent(MtStore::getPhone, reqVO.getPhone())
                .eqIfPresent(MtStore::getAddress, reqVO.getAddress())
                .eqIfPresent(MtStore::getLatitude, reqVO.getLatitude())
                .eqIfPresent(MtStore::getLongitude, reqVO.getLongitude())
                .eqIfPresent(MtStore::getDistance, reqVO.getDistance())
                .eqIfPresent(MtStore::getHours, reqVO.getHours())
                .eqIfPresent(MtStore::getLicense, reqVO.getLicense())
                .eqIfPresent(MtStore::getCreditCode, reqVO.getCreditCode())
                .likeIfPresent(MtStore::getBankName, reqVO.getBankName())
                .likeIfPresent(MtStore::getBankCardName, reqVO.getBankCardName())
                .eqIfPresent(MtStore::getBankCardNo, reqVO.getBankCardNo())
                .eqIfPresent(MtStore::getDescription, reqVO.getDescription())
                .betweenIfPresent(MtStore::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtStore::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtStore::getStatus, reqVO.getStatus())
                .eqIfPresent(MtStore::getOperator, reqVO.getOperator())
                .orderByDesc(MtStore::getId));
    }

    default Integer getMerchantIdByStoreId(Integer storeId) {
        MtStore mtStore = selectOne(MtStore::getId, storeId);
        return mtStore != null ? mtStore.getMerchantId() : 0;
    }

}
