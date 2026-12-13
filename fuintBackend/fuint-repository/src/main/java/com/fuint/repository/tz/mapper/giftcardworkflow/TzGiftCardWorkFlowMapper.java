package com.fuint.repository.tz.mapper.giftcardworkflow;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowPageReqVO;
import com.fuint.repository.tz.model.giftcardworkflow.TzGiftCardWorkFlowDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 专用卡管理 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardWorkFlowMapper extends BaseMapperX<TzGiftCardWorkFlowDO> {

    default PageResult<TzGiftCardWorkFlowDO> selectPage(TzGiftCardWorkFlowPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardWorkFlowDO>()
                .likeIfPresent(TzGiftCardWorkFlowDO::getName, reqVO.getName())
                .eqIfPresent(TzGiftCardWorkFlowDO::getShopIds, reqVO.getShopIds())
                .eqIfPresent(TzGiftCardWorkFlowDO::getGiftCardIds, reqVO.getGiftCardIds())
                .likeIfPresent(TzGiftCardWorkFlowDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(TzGiftCardWorkFlowDO::getBusinessLicensePic, reqVO.getBusinessLicensePic())
                .likeIfPresent(TzGiftCardWorkFlowDO::getConcatName, reqVO.getConcatName())
                .eqIfPresent(TzGiftCardWorkFlowDO::getConcatMobile, reqVO.getConcatMobile())
                .eqIfPresent(TzGiftCardWorkFlowDO::getType, reqVO.getType())
                .eqIfPresent(TzGiftCardWorkFlowDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzGiftCardWorkFlowDO::getShenheRemarks, reqVO.getShenheRemarks())
                .betweenIfPresent(TzGiftCardWorkFlowDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardWorkFlowDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzGiftCardWorkFlowDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(TzGiftCardWorkFlowDO::getGroupId, reqVO.getGroupId())
                .eqIfPresent(TzGiftCardWorkFlowDO::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TzGiftCardWorkFlowDO::getMerchantNo, reqVO.getMerchantNo())
                .orderByDesc(TzGiftCardWorkFlowDO::getId));
    }

    default List<TzGiftCardWorkFlowDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardWorkFlowDO>().eq(TzGiftCardWorkFlowDO::getMerchantId, merchantId));
    }
}
