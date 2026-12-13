package com.fuint.repository.tz.mapper.giftcarduserecordpay;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.TzGiftCardUseRecordPayPageReqVO;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


/**
 * 礼品卡付款记录 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardUseRecordPayMapper extends BaseMapperX<TzGiftCardUseRecordPayDO> {

    default PageResult<TzGiftCardUseRecordPayDO> selectPage(TzGiftCardUseRecordPayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardUseRecordPayDO>()
                .eqIfPresent(TzGiftCardUseRecordPayDO::getStoreId, reqVO.getStoreId())
                .likeIfPresent(TzGiftCardUseRecordPayDO::getShopName, reqVO.getShopName())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getMobile, reqVO.getMobile())
                .likeIfPresent(TzGiftCardUseRecordPayDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getAccountCode, reqVO.getAccountCode())
                .likeIfPresent(TzGiftCardUseRecordPayDO::getBankName, reqVO.getBankName())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getAmount, reqVO.getAmount())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getSettlementPointDeduction, reqVO.getSettlementPointDeduction())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getSettlementDeductionMoney, reqVO.getSettlementDeductionMoney())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getSettlementTotalAmountLeft, reqVO.getSettlementTotalAmountLeft())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getCaclDateStart, reqVO.getCaclDateStart())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getCaclDateEnd, reqVO.getCaclDateEnd())
                .betweenIfPresent(TzGiftCardUseRecordPayDO::getSettlementDate, reqVO.getSettlementDate())
                .betweenIfPresent(TzGiftCardUseRecordPayDO::getPayDate, reqVO.getPayDate())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(TzGiftCardUseRecordPayDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardUseRecordPayDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getGiftCardGroupId, reqVO.getGiftCardGroupId())
                .likeIfPresent(TzGiftCardUseRecordPayDO::getGiftCardGroupName, reqVO.getGiftCardGroupName())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getSettlementNotPay, reqVO.getSettlementNotPay())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getSettlementNotPayHistory, reqVO.getSettlementNotPayHistory())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TzGiftCardUseRecordPayDO::getMerchantNo, reqVO.getMerchantNo())
                .orderByDesc(TzGiftCardUseRecordPayDO::getId));
    }

    default List<TzGiftCardUseRecordPayDO> selectByShopId(Long storeId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>().eq(TzGiftCardUseRecordPayDO::getStoreId, storeId));
    }

    default List<TzGiftCardUseRecordPayDO> selectByGiftCardGroupId(Long giftCardGroupId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>().eq(TzGiftCardUseRecordPayDO::getGiftCardGroupId, giftCardGroupId));
    }

    default List<TzGiftCardUseRecordPayDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>().eq(TzGiftCardUseRecordPayDO::getMerchantId, merchantId));
    }


    @Select("select status, sum(amount) amount, sum(settlement_deduction_money) settlementDeductionMoney, sum(settlement_total_amount_left) settlementTotalAmountLeft " +
            " from tz_gift_card_use_record_pay ${ew.customSqlSegment} ")
    List<TzGiftCardUseRecordPayDO> getStaticDataList(@Param(Constants.WRAPPER) Wrapper<TzGiftCardUseRecordPayDO> wrapper);

}
