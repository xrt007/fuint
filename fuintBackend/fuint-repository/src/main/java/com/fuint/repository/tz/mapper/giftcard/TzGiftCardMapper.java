package com.fuint.repository.tz.mapper.giftcard;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardPageReqVO;
import com.fuint.module.tz.controller.app.vo.ShopGiftCardDataVo;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 礼品卡 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardMapper extends BaseMapperX<TzGiftCardDO> {

    default PageResult<TzGiftCardDO> selectPage(TzGiftCardPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardDO>()
            .eqIfPresent(TzGiftCardDO::getStoreId, reqVO.getStoreId())
            .likeIfPresent(TzGiftCardDO::getGiftCardName, reqVO.getGiftCardName())
            .eqIfPresent(TzGiftCardDO::getSubTitle, reqVO.getSubTitle())
            .eqIfPresent(TzGiftCardDO::getCardSn, reqVO.getCardSn())
            .eqIfPresent(TzGiftCardDO::getCardNo, reqVO.getCardNo())
            .eqIfPresent(TzGiftCardDO::getCardPass, reqVO.getCardPass())
            .eqIfPresent(TzGiftCardDO::getSalt, reqVO.getSalt())
            .eqIfPresent(TzGiftCardDO::getGiftCardCreateType, reqVO.getGiftCardCreateType())
            .eqIfPresent(TzGiftCardDO::getSellChannel, reqVO.getSellChannel())
            .eqIfPresent(TzGiftCardDO::getGiftCardType, reqVO.getGiftCardType())
            .eqIfPresent(TzGiftCardDO::getCashCondition, reqVO.getCashCondition())
            .eqIfPresent(TzGiftCardDO::getTotalAmount, reqVO.getTotalAmount())
            .eqIfPresent(TzGiftCardDO::getUseAmount, reqVO.getUseAmount())
            .eqIfPresent(TzGiftCardDO::getBuyAmount, reqVO.getBuyAmount())
            .eqIfPresent(TzGiftCardDO::getValidTimeType, reqVO.getValidTimeType())
            .betweenIfPresent(TzGiftCardDO::getStartTime, reqVO.getStartTime())
            .betweenIfPresent(TzGiftCardDO::getEndTime, reqVO.getEndTime())
            .eqIfPresent(TzGiftCardDO::getAfterReceiveDays, reqVO.getAfterReceiveDays())
            .eqIfPresent(TzGiftCardDO::getValidDays, reqVO.getValidDays())
            .eqIfPresent(TzGiftCardDO::getStocks, reqVO.getStocks())
            .eqIfPresent(TzGiftCardDO::getSuitableProdType, reqVO.getSuitableProdType())
            .eqIfPresent(TzGiftCardDO::getLimitNum, reqVO.getLimitNum())
            .eqIfPresent(TzGiftCardDO::getVersion, reqVO.getVersion())
            .eqIfPresent(TzGiftCardDO::getOverdueStatus, reqVO.getOverdueStatus())
            .eqIfPresent(TzGiftCardDO::getPutonStatus, reqVO.getPutonStatus())
            .eqIfPresent(TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerId())
            .eqIfPresent(TzGiftCardDO::getSellManagerId, reqVO.getSellManagerId())
            .eqIfPresent(TzGiftCardDO::getUserId, reqVO.getUserId())
            .eqIfPresent(TzGiftCardDO::getGroupId, reqVO.getGroupId())
            .likeIfPresent(TzGiftCardDO::getRealName, reqVO.getRealName())
            .eqIfPresent(TzGiftCardDO::getIdCard, reqVO.getIdCard())
            .eqIfPresent(TzGiftCardDO::getBindMobile, reqVO.getBindMobile())
            .eqIfPresent(TzGiftCardDO::getUseStatus, reqVO.getUseStatus())
            .betweenIfPresent(TzGiftCardDO::getStoreManagerGetTime, reqVO.getStoreManagerGetTime())
            .betweenIfPresent(TzGiftCardDO::getSellManagerGetTime, reqVO.getSellManagerGetTime())
            .betweenIfPresent(TzGiftCardDO::getGenTime, reqVO.getGenTime())
            .betweenIfPresent(TzGiftCardDO::getEnableTime, reqVO.getEnableTime())
            .betweenIfPresent(TzGiftCardDO::getReceiveTime, reqVO.getReceiveTime())
            .betweenIfPresent(TzGiftCardDO::getCreateDate, reqVO.getCreateDate())
            .betweenIfPresent(TzGiftCardDO::getUpdateDate, reqVO.getUpdateDate())
            .eqIfPresent(TzGiftCardDO::getZhuanyongFlag, reqVO.getZhuanyongFlag())
            .betweenIfPresent(TzGiftCardDO::getHuishouDate, reqVO.getHuishouDate())
            .betweenIfPresent(TzGiftCardDO::getHuankaDate, reqVO.getHuankaDate())
            .eqIfPresent(TzGiftCardDO::getMerchantId, reqVO.getMerchantId())
            .eqIfPresent(TzGiftCardDO::getMerchantNo, reqVO.getMerchantNo())
            .orderByDesc(TzGiftCardDO::getGiftCardId));
    }

    default List<TzGiftCardDO> selectByShopId(Long storeId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getStoreId, storeId));
    }

    default List<TzGiftCardDO> selectByStoreManagerId(Long storeManagerId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getStoreManagerId, storeManagerId));
    }

    default List<TzGiftCardDO> selectBySellManagerId(Long sellManagerId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getSellManagerId, sellManagerId));
    }

    default List<TzGiftCardDO> selectByUserId(String userId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getUserId, userId));
    }

    default List<TzGiftCardDO> selectByGroupId(Long groupId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getGroupId, groupId));
    }

    default List<TzGiftCardDO> selectByMerchantId(Long merchantId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getMerchantId, merchantId));
    }

    default TzGiftCardDO selectByCardSn(String cardSn) {
        return selectOne(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getCardSn, cardSn));
    }

    default TzGiftCardDO selectByCardNo(Long cardNo) {
        return selectOne(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getCardNo, cardNo));
    }


    default TzGiftCardDO getStaticData(TzGiftCardPageReqVO reqVO) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = reqVO.getDateStaticType();
        if (StrUtil.isNotBlank(dateStaticType)) {
            dateStaticType = "create_date";
        }
        return selectJoinOne(TzGiftCardDO.class, new MPJLambdaWrapper<TzGiftCardDO>()
            .selectCount(TzGiftCardDO::getGiftCardId, "totalCount")
            .selectSum(TzGiftCardDO::getTotalAmount)
            .eq(null != reqVO.getPutonStatus(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatus())
            .ge(null != reqVO.getPutonStatusStart(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusStart())
            .in(CollUtil.isNotEmpty(reqVO.getPutonStatusList()), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusList())
            .gt(null != reqVO.getStoreManagerStartNo(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerStartNo())
            .gt(null != reqVO.getSellManagerStartNo(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerStartNo())
            .eq(null != reqVO.getStoreManagerId(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerId())
            .eq(null != reqVO.getSellManagerId(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerId())
            .apply(StrUtil.isNotBlank(yearMonthDay), "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'")
            .apply(StrUtil.isNotBlank(yearMonth), "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'")
            .last("limit 1")
        );
    }

    default List<TzGiftCardDO> getStaticDataByGroup(TzGiftCardPageReqVO reqVO) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = reqVO.getDateStaticType();
        if (StrUtil.isNotBlank(dateStaticType)) {
            dateStaticType = "create_date";
        }
        return selectJoinList(TzGiftCardDO.class, new MPJLambdaWrapper<TzGiftCardDO>()
            .selectCount(TzGiftCardDO::getGiftCardId, "totalCount")
            .selectSum(TzGiftCardDO::getTotalAmount)
            .select(TzGiftCardDO::getGroupId)
            .eq(null != reqVO.getPutonStatus(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatus())
            .ge(null != reqVO.getPutonStatusStart(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusStart())
            .in(CollUtil.isNotEmpty(reqVO.getPutonStatusList()), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusList())
            .gt(null != reqVO.getStoreManagerStartNo(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerStartNo())
            .gt(null != reqVO.getSellManagerStartNo(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerStartNo())
            .eq(null != reqVO.getStoreManagerId(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerId())
            .eq(null != reqVO.getSellManagerId(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerId())
            .apply(StrUtil.isNotBlank(yearMonthDay), "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'")
            .apply(StrUtil.isNotBlank(yearMonth), "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'")
            .groupBy(TzGiftCardDO::getGroupId)
            .last("limit 1")
        );
    }

    default List<TzGiftCardDO> getStaticDataListZhika(TzGiftCardPageReqVO reqVO, String putonStatus) {
        String yearMonthDay = reqVO.getYearMonthDay();
        String yearMonth = reqVO.getYearMonth();
        String dateStaticType = reqVO.getDateStaticType();

        boolean yearMonthDayFlag = StrUtil.isNotBlank(yearMonthDay);
        boolean yearMonthFlag = StrUtil.isNotBlank(yearMonth);
        MPJLambdaWrapper<TzGiftCardDO> wrapper = new MPJLambdaWrapper<TzGiftCardDO>()
            .selectSum(TzGiftCardDO::getTotalAmount, "totalAmountSum")
            .eq(null != reqVO.getPutonStatus(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatus())
            .ge(null != reqVO.getPutonStatusStart(), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusStart())
            .in(CollUtil.isNotEmpty(reqVO.getPutonStatusList()), TzGiftCardDO::getPutonStatus, reqVO.getPutonStatusList())
            .gt(null != reqVO.getStoreManagerStartNo(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerStartNo())
            .gt(null != reqVO.getSellManagerStartNo(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerStartNo())
            .eq(null != reqVO.getStoreManagerId(), TzGiftCardDO::getStoreManagerId, reqVO.getStoreManagerId())
            .eq(null != reqVO.getSellManagerId(), TzGiftCardDO::getSellManagerId, reqVO.getSellManagerId())

            .groupBy(TzGiftCardDO::getGroupId);
        if (yearMonthDayFlag || yearMonthFlag) {
            if (StrUtil.isBlank(dateStaticType)) {
                dateStaticType = "create_date";
            }
            wrapper.apply(yearMonthDayFlag, "date_format(" + dateStaticType + ",'%Y-%m-%d') = '" + yearMonthDay + "'");
            wrapper.apply(yearMonthFlag, "date_format(" + dateStaticType + ",'%Y-%m') = '" + yearMonth + "'");
        }
        if (reqVO.isCountFlag()) {
            wrapper.selectCount(TzGiftCardDO::getGiftCardId, "totalCount");
        }
        if (reqVO.isGroupByTotalAmount()) {
            wrapper.select(TzGiftCardDO::getTotalAmount);
            wrapper.groupBy(TzGiftCardDO::getTotalAmount);
        }
        wrapper.selectAs(putonStatus, TzGiftCardDO::getPutonStatus);
        if (reqVO.isGroupByGroup()) {
            wrapper.groupBy(TzGiftCardDO::getGroupId);
        }
        if (reqVO.isCountFlag()) {
            wrapper.select(TzGiftCardDO::getGroupId);
        }
        if (StrUtil.isBlank(dateStaticType) && !yearMonthDayFlag && !yearMonthFlag) {
            wrapper.isNotNull(dateStaticType);
            if (dateStaticType.equalsIgnoreCase("enable_time")) {
                wrapper.isNull("huishou_date").isNull("huanka_date")
                    .ne(TzGiftCardDO::getPutonStatus, 2)
                ;
            }
        }
        return selectJoinList(TzGiftCardDO.class, wrapper);
    }

    ShopGiftCardDataVo staticDataShop(@Param("cashierId") Long cashierId, @Param("storeId") Integer storeId, @Param("allTimeFlag") Integer allTimeFlag, @Param("dateStartToday") String dateStartToday);
}
