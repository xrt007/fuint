package com.fuint.repository.tz.mapper.giftcarduserecord;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordPageReqVO;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 礼品卡使用记录 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardUseRecordMapper extends BaseMapperX<TzGiftCardUseRecordDO> {

    default PageResult<TzGiftCardUseRecordDO> selectPage(TzGiftCardUseRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardUseRecordDO>()
                .eqIfPresent(TzGiftCardUseRecordDO::getGiftCardId, reqVO.getGiftCardId())
                .eqIfPresent(TzGiftCardUseRecordDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TzGiftCardUseRecordDO::getStoreId, reqVO.getStoreId())
                .eqIfPresent(TzGiftCardUseRecordDO::getCashierId, reqVO.getCashierId())
                .eqIfPresent(TzGiftCardUseRecordDO::getOrderNumber, reqVO.getOrderNumber())
                .eqIfPresent(TzGiftCardUseRecordDO::getAmount, reqVO.getAmount())
                .eqIfPresent(TzGiftCardUseRecordDO::getTotalAmount, reqVO.getTotalAmount())
                .eqIfPresent(TzGiftCardUseRecordDO::getBeforeAmount, reqVO.getBeforeAmount())
                .eqIfPresent(TzGiftCardUseRecordDO::getAfterAmount, reqVO.getAfterAmount())
                .betweenIfPresent(TzGiftCardUseRecordDO::getUseTime, reqVO.getUseTime())
                .eqIfPresent(TzGiftCardUseRecordDO::getType, reqVO.getType())
                .eqIfPresent(TzGiftCardUseRecordDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TzGiftCardUseRecordDO::getSettlementStatus, reqVO.getSettlementStatus())
                .betweenIfPresent(TzGiftCardUseRecordDO::getCaclDate, reqVO.getCaclDate())
                .betweenIfPresent(TzGiftCardUseRecordDO::getSettlementDate, reqVO.getSettlementDate())
                .eqIfPresent(TzGiftCardUseRecordDO::getRemark, reqVO.getRemark())
                .eqIfPresent(TzGiftCardUseRecordDO::getDelFlag, reqVO.getDelFlag())
                .eqIfPresent(TzGiftCardUseRecordDO::getSettlementPointDeduction, reqVO.getSettlementPointDeduction())
                .eqIfPresent(TzGiftCardUseRecordDO::getSettlementDeductionMoney, reqVO.getSettlementDeductionMoney())
                .eqIfPresent(TzGiftCardUseRecordDO::getSettlementTotalAmountLeft, reqVO.getSettlementTotalAmountLeft())
                .eqIfPresent(TzGiftCardUseRecordDO::getUserType, reqVO.getUserType())
                .eqIfPresent(TzGiftCardUseRecordDO::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(TzGiftCardUseRecordDO::getCardMerchantId, reqVO.getCardMerchantId())
                .eqIfPresent(TzGiftCardUseRecordDO::getMerchantNo, reqVO.getMerchantNo())
                .eqIfPresent(TzGiftCardUseRecordDO::getCardMerchantNo, reqVO.getCardMerchantNo())
                .orderByDesc(TzGiftCardUseRecordDO::getGiftCardUseRecordId));
    }

    default List<TzGiftCardUseRecordDO> selectByCashierId(String cashierId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getCashierId, cashierId));
    }

    default List<TzGiftCardUseRecordDO> selectByShopId(Long storeId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getStoreId, storeId));
    }

    default List<TzGiftCardUseRecordDO> selectByUserId(String userId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getUserId, userId));
    }

    default List<TzGiftCardUseRecordDO> selectByGiftCardId(Long giftCardId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getGiftCardId, giftCardId));
    }

    default List<TzGiftCardUseRecordDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getMerchantId, merchantId));
    }

    default List<TzGiftCardUseRecordDO> selectByCardMerchantId(Integer cardMerchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardUseRecordDO>().eq(TzGiftCardUseRecordDO::getCardMerchantId, cardMerchantId));
    }

    default TzGiftCardUseRecordDO getStaticData(TzGiftCardUseRecordDO reqVO) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = reqVO.getDateStaticType();
        boolean yearMonthDayFlag = StrUtil.isNotBlank(yearMonthDay);
        boolean yearMonthFlag = StrUtil.isNotBlank(yearMonth);
        MPJLambdaWrapper<TzGiftCardUseRecordDO> wrapper = new MPJLambdaWrapper<TzGiftCardUseRecordDO>()
                .selectCount(TzGiftCardUseRecordDO::getGiftCardUseRecordId, "totalNum")
                .eq(StrUtil.isNotBlank(reqVO.getUserId()), TzGiftCardUseRecordDO::getUserId, reqVO.getUserId())
                .eq(null != reqVO.getStoreId(), TzGiftCardUseRecordDO::getStoreId, reqVO.getStoreId())
                .eq(StrUtil.isNotBlank(reqVO.getCashierId()), TzGiftCardUseRecordDO::getCashierId, reqVO.getCashierId())
                .eq(null != reqVO.getGiftCardId(), TzGiftCardUseRecordDO::getGiftCardId, reqVO.getGiftCardId())
                .eq(null != reqVO.getSettlementStatus(), TzGiftCardUseRecordDO::getSettlementStatus, reqVO.getSettlementStatus())
                .eq(null != reqVO.getStatus(), TzGiftCardUseRecordDO::getStatus, reqVO.getStatus())
                .ge(null != reqVO.getAmountEnd(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEnd())
                .gt(null != reqVO.getAmountEndNo(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEndNo())
                .last("limit 1");
        if (reqVO.getStatus() == null || reqVO.getStatus() != 1) {
            wrapper.selectFunc(() -> "sum(amount)", TzGiftCardUseRecordDO::getAmount);
            wrapper.selectFunc(() -> "sum(abs(settlement_deduction_money))   ", TzGiftCardUseRecordDO::getSettlementDeductionMoney);
            wrapper.selectFunc(() -> "sum(abs(settlement_total_amount_left))  ", TzGiftCardUseRecordDO::getSettlementTotalAmountLeft);
        }
        if (reqVO.getStatus() == 1) {
            wrapper.selectFunc(() -> "sum(abs(amount))", TzGiftCardUseRecordDO::getAmount);
            wrapper.selectFunc(() -> "sum(abs(settlement_deduction_money))   ", TzGiftCardUseRecordDO::getSettlementDeductionMoney);
            wrapper.selectFunc(() -> "sum(abs(settlement_total_amount_left))  ", TzGiftCardUseRecordDO::getSettlementTotalAmountLeft);
        }
        if (yearMonthDayFlag || yearMonthFlag) {
            if (StrUtil.isBlank(dateStaticType)) {
                dateStaticType = "use_time";
            }
            wrapper.apply(yearMonthDayFlag, "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'");
            wrapper.apply(yearMonthFlag, "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'");
        }
        if (StrUtil.isBlank(dateStaticType) && !yearMonthDayFlag && !yearMonthFlag) {
            wrapper.isNotNull(dateStaticType);
        }
        if (StrUtil.isNotBlank(dateStaticType) && dateStaticType.equalsIgnoreCase("enable_time")) {
            wrapper.isNull("huishou_date").isNull("huanka_date")
                .ne(TzGiftCardDO::getPutonStatus, 2)
            ;
        }
        return selectJoinOne(TzGiftCardUseRecordDO.class, wrapper);
    }

    default List<TzGiftCardUseRecordDO> getStaticDataList(TzGiftCardUseRecordDO reqVO) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = "use_time";
        MPJLambdaWrapper<TzGiftCardUseRecordDO> wrapper = new MPJLambdaWrapper<TzGiftCardUseRecordDO>()
                .selectCount(TzGiftCardUseRecordDO::getGiftCardUseRecordId, "totalNum")
                .selectFunc(() -> "sum(amount)", TzGiftCardUseRecordDO::getAmount)
                .selectFunc(() -> "sum(abs(settlement_deduction_money))   ", TzGiftCardUseRecordDO::getSettlementDeductionMoney)
                .selectFunc(() -> "sum(abs(settlement_total_amount_left))  ", TzGiftCardUseRecordDO::getSettlementTotalAmountLeft)
                .eq(StrUtil.isNotBlank(reqVO.getUserId()), TzGiftCardUseRecordDO::getUserId, reqVO.getUserId())
                .eq(null != reqVO.getStoreId(), TzGiftCardUseRecordDO::getStoreId, reqVO.getStoreId())
                .eq(StrUtil.isNotBlank(reqVO.getCashierId()), TzGiftCardUseRecordDO::getCashierId, reqVO.getCashierId())
                .eq(null != reqVO.getGiftCardId(), TzGiftCardUseRecordDO::getGiftCardId, reqVO.getGiftCardId())
                .eq(null != reqVO.getSettlementStatus(), TzGiftCardUseRecordDO::getSettlementStatus, reqVO.getSettlementStatus())
                .eq(null != reqVO.getStatus(), TzGiftCardUseRecordDO::getStatus, reqVO.getStatus())
                .ge(null != reqVO.getAmountEnd(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEnd())
                .gt(null != reqVO.getAmountEndNo(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEndNo())
                .apply(StrUtil.isNotBlank(yearMonthDay), "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'")
                .apply(StrUtil.isNotBlank(yearMonth), "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'")
                .groupBy(reqVO.isGroupByTotalAmount(), "total_amount")
                .groupBy(reqVO.isGroupByMerchantId(), "merchant_id")
            ;
        if (reqVO.isCountFlag()) {
            wrapper.selectFunc(() -> "count(0)", TzGiftCardUseRecordDO::getTotalNum);
        }
        if (reqVO.isGroupByTotalAmount()) {
            wrapper.selectAs(TzGiftCardUseRecordDO::getTotalAmount, TzGiftCardUseRecordDO::getGiftCardTotalAmount);
        }
        if (reqVO.isGroupByMerchantId()) {
            wrapper.selectAs(TzGiftCardUseRecordDO::getMerchantId, TzGiftCardUseRecordDO::getMerchantId);
        }
        return selectJoinList(TzGiftCardUseRecordDO.class, wrapper);
    }


    default List<TzGiftCardUseRecordDO> getStaticDataListGroup(TzGiftCardUseRecordDO reqVO) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = "use_time";
        return selectJoinList(TzGiftCardUseRecordDO.class, new MPJLambdaWrapper<TzGiftCardUseRecordDO>()
                .selectCount(TzGiftCardUseRecordDO::getGiftCardUseRecordId, TzGiftCardUseRecordDO::getTotalNum)
                .selectFunc("sum(%s)", arg-> arg.accept(TzGiftCardUseRecordDO::getAmount), TzGiftCardUseRecordDO::getAmount)
                .selectFunc("sum(%s)", arg-> arg.accept(TzGiftCardUseRecordDO::getSettlementDeductionMoney), TzGiftCardUseRecordDO::getSettlementDeductionMoney)
                .selectFunc("sum(%s)", arg-> arg.accept(TzGiftCardUseRecordDO::getSettlementTotalAmountLeft), TzGiftCardUseRecordDO::getSettlementTotalAmountLeft)
                .selectFunc("sum(%s)", arg-> arg.accept(TzGiftCardUseRecordDO::getTotalAmount), TzGiftCardUseRecordDO::getGiftCardTotalAmount)
                .select(TzGiftCardDO::getGroupId)
                .leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId)
                .eq(StrUtil.isNotBlank(reqVO.getUserId()), TzGiftCardUseRecordDO::getUserId, reqVO.getUserId())
                .eq(null != reqVO.getGiftCardIdObjGiftCardType(), TzGiftCardDO::getGiftCardType, reqVO.getGiftCardIdObjGiftCardType())
                .eq(null != reqVO.getStoreId(), TzGiftCardUseRecordDO::getStoreId, reqVO.getStoreId())
                .eq(StrUtil.isNotBlank(reqVO.getCashierId()), TzGiftCardUseRecordDO::getCashierId, reqVO.getCashierId())
                .eq(null != reqVO.getGiftCardId(), TzGiftCardUseRecordDO::getGiftCardId, reqVO.getGiftCardId())
                .eq(null != reqVO.getSettlementStatus(), TzGiftCardUseRecordDO::getSettlementStatus, reqVO.getSettlementStatus())
                .eq(null != reqVO.getStatus(), TzGiftCardUseRecordDO::getStatus, reqVO.getStatus())
                .ge(null != reqVO.getAmountEnd(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEnd())
                .gt(null != reqVO.getAmountEndNo(), TzGiftCardUseRecordDO::getAmount, reqVO.getAmountEndNo())
                .apply(StrUtil.isNotBlank(yearMonthDay), "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'")
                .apply(StrUtil.isNotBlank(yearMonth), "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'")
                .groupBy(TzGiftCardDO::getGroupId)
        );
    }

}
