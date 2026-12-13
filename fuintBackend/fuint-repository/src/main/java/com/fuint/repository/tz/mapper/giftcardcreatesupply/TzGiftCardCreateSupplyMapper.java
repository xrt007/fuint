package com.fuint.repository.tz.mapper.giftcardcreatesupply;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.TzGiftCardCreateSupplyPageReqVO;
import com.fuint.repository.tz.model.giftcardcreatesupply.TzGiftCardCreateSupplyDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 制卡申请 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardCreateSupplyMapper extends BaseMapperX<TzGiftCardCreateSupplyDO> {

    default PageResult<TzGiftCardCreateSupplyDO> selectPage(TzGiftCardCreateSupplyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardCreateSupplyDO>()
                .eqIfPresent(TzGiftCardCreateSupplyDO::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getStartNo, reqVO.getStartNo())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getTotalAmount, reqVO.getTotalAmount())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getNum, reqVO.getNum())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getValidYear, reqVO.getValidYear())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getShenheRemarks, reqVO.getShenheRemarks())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getGiftCardIds, reqVO.getGiftCardIds())
                .betweenIfPresent(TzGiftCardCreateSupplyDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardCreateSupplyDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzGiftCardCreateSupplyDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(TzGiftCardCreateSupplyDO::getId));
    }

    default List<TzGiftCardCreateSupplyDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardCreateSupplyDO>().eq(TzGiftCardCreateSupplyDO::getMerchantId, merchantId));
    }
}
