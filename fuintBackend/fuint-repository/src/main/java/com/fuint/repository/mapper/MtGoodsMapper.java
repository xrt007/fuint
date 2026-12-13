package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.goods.vo.MtGoodsPageReqVO;
import com.fuint.repository.bean.GoodsBean;
import com.fuint.repository.bean.GoodsTopBean;
import com.fuint.repository.model.MtGoods;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;


/**
 *  商品 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtGoodsMapper extends BaseMapperX<MtGoods> {

    List<MtGoods> getStoreGoodsList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("cateId") Integer cateId);

    List<MtGoods> searchStoreGoodsList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("keyword") String keyword);

    MtGoods getByGoodsNo(@Param("merchantId") Integer merchantId, @Param("goodsNo") String goodsNo);

    Boolean updateInitSale(@Param("goodsId") Integer goodsId);

    List<GoodsBean> selectGoodsList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("cateId") Integer cateId, @Param("keyword") String keyword);

    List<GoodsTopBean> getGoodsSaleTopList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    void removeMerchantGoods(@Param("merchantId") Integer merchantId);

    default PageResult<MtGoods> selectPage(MtGoodsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtGoods>()
                .eqIfPresent(MtGoods::getType, reqVO.getType())
                .eqIfPresent(MtGoods::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(MtGoods::getStoreId, reqVO.getStoreId())
                .likeIfPresent(MtGoods::getName, reqVO.getName())
                .eqIfPresent(MtGoods::getCateId, reqVO.getCateId())
                .eqIfPresent(MtGoods::getGoodsNo, reqVO.getGoodsNo())
                .eqIfPresent(MtGoods::getIsSingleSpec, reqVO.getIsSingleSpec())
                .eqIfPresent(MtGoods::getLogo, reqVO.getLogo())
                .eqIfPresent(MtGoods::getImages, reqVO.getImages())
                .eqIfPresent(MtGoods::getPrice, reqVO.getPrice())
                .eqIfPresent(MtGoods::getLinePrice, reqVO.getLinePrice())
                .eqIfPresent(MtGoods::getStock, reqVO.getStock())
                .eqIfPresent(MtGoods::getWeight, reqVO.getWeight())
                .eqIfPresent(MtGoods::getCouponIds, reqVO.getCouponIds())
                .betweenIfPresent(MtGoods::getServiceTime, reqVO.getServiceTime())
                .eqIfPresent(MtGoods::getInitSale, reqVO.getInitSale())
                .eqIfPresent(MtGoods::getSalePoint, reqVO.getSalePoint())
                .eqIfPresent(MtGoods::getCanUsePoint, reqVO.getCanUsePoint())
                .eqIfPresent(MtGoods::getIsMemberDiscount, reqVO.getIsMemberDiscount())
                .eqIfPresent(MtGoods::getSort, reqVO.getSort())
                .eqIfPresent(MtGoods::getDescription, reqVO.getDescription())
                .betweenIfPresent(MtGoods::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtGoods::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtGoods::getOperator, reqVO.getOperator())
                .eqIfPresent(MtGoods::getStatus, reqVO.getStatus())
                .orderByDesc(MtGoods::getId));
    }

}
