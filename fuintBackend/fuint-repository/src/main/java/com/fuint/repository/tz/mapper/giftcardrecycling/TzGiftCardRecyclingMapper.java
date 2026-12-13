package com.fuint.repository.tz.mapper.giftcardrecycling;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingPageReqVO;
import com.fuint.repository.tz.model.giftcardrecycling.TzGiftCardRecyclingDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 礼品卡回收 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardRecyclingMapper extends BaseMapperX<TzGiftCardRecyclingDO> {

    default PageResult<TzGiftCardRecyclingDO> selectPage(TzGiftCardRecyclingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardRecyclingDO>()
                .eqIfPresent(TzGiftCardRecyclingDO::getGiftCardIds, reqVO.getGiftCardIds())
                .eqIfPresent(TzGiftCardRecyclingDO::getType, reqVO.getType())
                .eqIfPresent(TzGiftCardRecyclingDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzGiftCardRecyclingDO::getShenheRemarks, reqVO.getShenheRemarks())
                .betweenIfPresent(TzGiftCardRecyclingDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardRecyclingDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzGiftCardRecyclingDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(TzGiftCardRecyclingDO::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TzGiftCardRecyclingDO::getMerchantNo, reqVO.getMerchantNo())
                .orderByDesc(TzGiftCardRecyclingDO::getId));
    }

    default List<TzGiftCardRecyclingDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardRecyclingDO>().eq(TzGiftCardRecyclingDO::getMerchantId, merchantId));
    }
}
