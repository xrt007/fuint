package com.fuint.repository.tz.mapper.giftcardrecharge;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargePageReqVO;
import com.fuint.repository.tz.model.giftcardrecharge.TzGiftCardRechargeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 礼品卡充值记录 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardRechargeMapper extends BaseMapperX<TzGiftCardRechargeDO> {

    default PageResult<TzGiftCardRechargeDO> selectPage(TzGiftCardRechargePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardRechargeDO>()
                .eqIfPresent(TzGiftCardRechargeDO::getGiftCardId, reqVO.getGiftCardId())
                .eqIfPresent(TzGiftCardRechargeDO::getAmount, reqVO.getAmount())
                .eqIfPresent(TzGiftCardRechargeDO::getBeforeAmount, reqVO.getBeforeAmount())
                .eqIfPresent(TzGiftCardRechargeDO::getAfterAmount, reqVO.getAfterAmount())
                .eqIfPresent(TzGiftCardRechargeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(TzGiftCardRechargeDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardRechargeDO::getUpdateDate, reqVO.getUpdateDate())
                .orderByDesc(TzGiftCardRechargeDO::getId));
    }

    default List<TzGiftCardRechargeDO> selectByGiftCardId(Long giftCardId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardRechargeDO>().eq(TzGiftCardRechargeDO::getGiftCardId, giftCardId));
    }
}
