package com.fuint.module.tz.service.giftcarduserecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.alibaba.fastjson.JSON;
import com.baomidou.lock.annotation.Lock4j;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.service.SettingService;
import com.fuint.common.util.RedisUtil;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.*;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.mapper.giftcarduserecord.TzGiftCardUseRecordMapper;
import com.fuint.repository.tz.mapper.giftcarduserecordpay.TzGiftCardUseRecordPayMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.tangzc.mpe.bind.Binder;
import com.tangzc.mpe.bind.Deeper;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_USE_RECORD_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_USE_RECORD_NOT_EXISTS;


/**
 * 礼品卡使用记录 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardUseRecordServiceImpl extends ServiceImpl<TzGiftCardUseRecordMapper, TzGiftCardUseRecordDO> implements TzGiftCardUseRecordService {
    private static final Logger giftLog = LoggerFactory.getLogger("giftLog");

    @Resource
    private TzGiftCardUseRecordMapper tzGiftCardUseRecordMapper;

    @Resource
    private TzGiftCardGroupMapper tzGiftCardGroupMapper;

    @Resource
    private TzGiftCardUseRecordPayMapper tzGiftCardUseRecordPayMapper;

    @Resource
    private TzGiftCardCacheService tzGiftCardCacheService;

    @Resource
    private SettingService settingService;

    private static final String CACHE_GIFT_CARD_USE_RECORD_PRE = "cache_gift_card_use_record_pre";
    private static final String CACHE_GIFT_CARD_USE_RECORD_PRE_CACHIER = "cache_gift_card_use_record_pre_cachier";

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardUseRecord(TzGiftCardUseRecordSaveReqVO createReqVO) {
        // 插入
        TzGiftCardUseRecordDO giftCardUseRecord = BeanUtils.toBean(createReqVO, TzGiftCardUseRecordDO.class);
        tzGiftCardUseRecordMapper.insert(giftCardUseRecord);


        // 返回
        return giftCardUseRecord.getGiftCardUseRecordId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardUseRecord(TzGiftCardUseRecordSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardUseRecordDO old = this.validateGiftCardUseRecordExists(updateReqVO.getGiftCardUseRecordId());
        // 更新
        TzGiftCardUseRecordDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardUseRecordDO.class);
        tzGiftCardUseRecordMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardUseRecordStatus(TzGiftCardUseRecordUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getGiftCardUseRecordId() && CollUtil.isEmpty(updateReqVO.getGiftCardUseRecordIds())) {
            return;
        }
        // 更新
        tzGiftCardUseRecordMapper.update(new TzGiftCardUseRecordDO(), new LambdaUpdateWrapper<TzGiftCardUseRecordDO>()
                .eq(null != updateReqVO.getGiftCardUseRecordId(), TzGiftCardUseRecordDO::getGiftCardUseRecordId, updateReqVO.getGiftCardUseRecordId())
                .in(CollUtil.isNotEmpty(updateReqVO.getGiftCardUseRecordIds()), TzGiftCardUseRecordDO::getGiftCardUseRecordId, updateReqVO.getGiftCardUseRecordIds())
                .set(null != updateReqVO.getType(), TzGiftCardUseRecordDO::getType, updateReqVO.getType())
                .set(null != updateReqVO.getStatus(), TzGiftCardUseRecordDO::getStatus, updateReqVO.getStatus())
                .set(null != updateReqVO.getSettlementStatus(), TzGiftCardUseRecordDO::getSettlementStatus, updateReqVO.getSettlementStatus())
                .set(null != updateReqVO.getDelFlag(), TzGiftCardUseRecordDO::getDelFlag, updateReqVO.getDelFlag())
                .set(null != updateReqVO.getUserType(), TzGiftCardUseRecordDO::getUserType, updateReqVO.getUserType())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardUseRecord(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardUseRecordDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardUseRecordDO db = tzGiftCardUseRecordMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardUseRecordMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardUseRecordDO validateGiftCardUseRecordExists(Long id) {
        TzGiftCardUseRecordDO vo = tzGiftCardUseRecordMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_USE_RECORD_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardUseRecordDO getGiftCardUseRecord(Long id) {
        TzGiftCardUseRecordDO res = tzGiftCardUseRecordMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardUseRecordDO getGiftCardUseRecord(TzGiftCardUseRecordPageReqVO reqVO) {
        QueryWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardUseRecordDO.class);
        query.last("limit 1");
        TzGiftCardUseRecordDO res = tzGiftCardUseRecordMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardUseRecordDO> getGiftCardUseRecordList(TzGiftCardUseRecordPageReqVO reqVO) {
        QueryWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardUseRecordDO.class);
        List<TzGiftCardUseRecordDO> res = tzGiftCardUseRecordMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardUseRecordDO> getGiftCardUseRecordPage(TzGiftCardUseRecordPageReqVO pageReqVO) {
        return getGiftCardUseRecordPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardUseRecordDO> getGiftCardUseRecordPage(TzGiftCardUseRecordPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardUseRecordDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardUseRecordDO.class);
        query.orderByDesc(TzGiftCardUseRecordBaseVO.Fields.useTime);
        IPage<TzGiftCardUseRecordDO> mpPage = tzGiftCardUseRecordMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardUseRecordDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
                Binder.bindOn(Deeper.with(res).in(TzGiftCardUseRecordDO::getGiftCard), TzGiftCardDO::getGroup);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     *
     * @param file            导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_USE_RECORD_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardUseRecordRespVO> list = ei.getDataList(TzGiftCardUseRecordRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardUseRecordDO> dos = BeanUtils.toBean(list, TzGiftCardUseRecordDO.class);
                String failMsg = "";
                for (TzGiftCardUseRecordDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardUseRecordMapper.insert(data);
                        successNum++;
                        successMsg.append("<br/>" + successNum + "、导入成功");
                    } catch (Exception e) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + "、导入失败：";
                        msg += e.getMessage();
                        failureMsg.append(msg);
                        log.error(msg, e);
                    }
                }
            } else {
                failureNum++;
                failureMsg.append("数据模板解析失败（请使用导入界面的下载模板填写数据导入）或者模板数据为空");
            }
        } catch (Exception e) {
            failureNum += 1;
            failureMsg.append(e.getMessage());
            log.error(e.getMessage(), e);
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw ServiceExceptionUtil.exception(GIFT_CARD_USE_RECORD_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public List<TzGiftCardUseRecordDO> getStaticDataDateType(TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        MPJLambdaWrapper<TzGiftCardUseRecordDO> wrapper = new MPJLambdaWrapper<TzGiftCardUseRecordDO>()
                .selectSum(TzGiftCardUseRecordDO::getAmount)
                .selectSum(TzGiftCardUseRecordDO::getSettlementDeductionMoney)
                .selectSum(TzGiftCardUseRecordDO::getSettlementTotalAmountLeft)
                .selectCount(TzGiftCardUseRecordDO::getGiftCardId, "totalNum")
                .eq(TzGiftCardUseRecordDO::getStatus, 2);
        String dateType = giftCardUseRecord.getDateType();
        if (dateType.equals("month")) {
            wrapper.select(" date_format( use_time, '%Y-%m' ) useTimeStr ");
            wrapper.groupBy(" date_format( use_time, '%Y-%m' ) ");
        } else {
            wrapper.select(" date_format( use_time, '%Y-%m-%d' ) useTimeStr ");
            wrapper.groupBy(" date_format( use_time, '%Y-%m-%d' ) ");
        }
        return tzGiftCardUseRecordMapper.selectJoinList(wrapper);
    }

    @Override
    public void changeSettlementStatusBatch(TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        Integer settle = giftCardUseRecord.getSettlementStatus();
        if (null == settle) {
            throw ServiceExceptionUtil.exception("参数错误，状态必须填写");
        }
        giftCardUseRecord.setSettlementStatus(null);
        DateTime now = DateTime.now();
        int todayTimeFlag = giftCardUseRecord.getTodayTimeFlag();
        if (settle == 2) {
            // 批量设置为已结算
//            giftCardUseRecord.setSettlementDate(new Date());
            giftCardUseRecord.setSettlementStatus(1);
//            giftCardUseRecordMapper.updateSettlementStatusByConditionSelective(giftCardUseRecord);

            MPJLambdaWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildJoinQuery(giftCardUseRecord, TzGiftCardUseRecordDO.class);
            Date[] enableTime = giftCardUseRecord.getEnableTime();
            Long groupId = giftCardUseRecord.getGroupId();
            Long giftCardNo = giftCardUseRecord.getGiftCardNo();
            if (null != enableTime || null != giftCardNo || null != groupId) {
                query.selectAll(TzGiftCardUseRecordDO.class);
                query.leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId);
                if (null != enableTime) {
                    query.between(TzGiftCardDO::getEnableTime, enableTime[0], enableTime[1]);
                }
                if (null != giftCardNo) {
                    query.eq(TzGiftCardDO::getCardNo, giftCardNo);
                }
                if (null != groupId) {
                    query.eq(TzGiftCardDO::getGroupId, groupId);
                }
            }
            if (todayTimeFlag > 0) {
                query.ge(TzGiftCardUseRecordDO::getUseTime, now.toDateStr() + " 00:00:00");
            }
            List<TzGiftCardUseRecordDO> resList = tzGiftCardUseRecordMapper.selectJoinList(query);
            if (CollUtil.isNotEmpty(resList)) {
                Binder.bindOn(resList, TzGiftCardUseRecordDO::getShop);
                Map<Long, TzGiftCardUseRecordPayDO> payMap = new HashMap<>();
                Double ZERO_D = 0.0D;
                List<Long> groupIdList = resList.stream().filter(it -> null != it.getShop() && it.getShop().getGiftCardGroupId() != null)
                        .map(it -> it.getShop().getGiftCardGroupId()).collect(Collectors.toList());
                Map<Long, TzGiftCardGroupDO> giftCardGroupMap = new HashMap<>();
                if (CollUtil.isNotEmpty(groupIdList)) {
                    List<TzGiftCardGroupDO> giftCardGroups = tzGiftCardGroupMapper.selectList(new LambdaUpdateWrapper<TzGiftCardGroupDO>().in(TzGiftCardGroupDO::getId, groupIdList));
                    giftCardGroupMap = giftCardGroups.stream().collect(Collectors.toMap(TzGiftCardGroupDO::getId, it -> it, (k1, k2) -> k1));
                }
                for (TzGiftCardUseRecordDO tmp : resList) {
                    LambdaUpdateWrapper<TzGiftCardUseRecordDO> updateWrapper = new LambdaUpdateWrapper<TzGiftCardUseRecordDO>()
                            .set(TzGiftCardUseRecordDO::getSettlementStatus, 2)
                            .set(TzGiftCardUseRecordDO::getSettlementDate, now)
                            .eq(TzGiftCardUseRecordDO::getGiftCardUseRecordId, tmp.getGiftCardUseRecordId())
                            .eq(TzGiftCardUseRecordDO::getStatus, 2)
                            .eq(TzGiftCardUseRecordDO::getSettlementStatus, 1);
                    // 查询配置
                    ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting(tmp.getMerchantId(), tmp.getStoreId());
                    if (null != configCardSetting) {
                        Double pointDeduction = configCardSetting.getPointDeduction();
                        if (null == pointDeduction) {
                            pointDeduction = 0.0D;
                        }
                        tmp.setSettlementPointDeduction(BigDecimal.valueOf(pointDeduction));
                        tmp.setSettlementDeductionMoney(tmp.getAmount().multiply(BigDecimal.valueOf(pointDeduction))
                                .setScale(4, RoundingMode.HALF_UP));
                        tmp.setSettlementTotalAmountLeft(tmp.getAmount().subtract(tmp.getSettlementDeductionMoney())
                                .setScale(4, RoundingMode.HALF_UP));

                        updateWrapper.set(TzGiftCardUseRecordDO::getSettlementPointDeduction, tmp.getSettlementPointDeduction())
                                .set(TzGiftCardUseRecordDO::getSettlementDeductionMoney, tmp.getSettlementDeductionMoney())
                                .set(TzGiftCardUseRecordDO::getSettlementTotalAmountLeft, tmp.getSettlementTotalAmountLeft())
                        ;
                    }
                    update(updateWrapper);
                    // 计算付款管理数据
                    TzGiftCardUseRecordPayDO giftCardUseRecordPay = payMap.get(tmp.getStoreId());
                    if (null == giftCardUseRecordPay) {
                        giftCardUseRecordPay = new TzGiftCardUseRecordPayDO();
                        giftCardUseRecordPay.setStoreId(tmp.getStoreId());
                        MtStore shop = tmp.getShop();
                        if (null != shop) {
                            giftCardUseRecordPay.setShopName(shop.getName());
                            giftCardUseRecordPay.setMobile(shop.getPhone());
                            giftCardUseRecordPay.setAccountName(shop.getBankCardName());
                            giftCardUseRecordPay.setAccountCode(shop.getBankCardNo());
                            giftCardUseRecordPay.setBankName(shop.getBankName());
                            giftCardUseRecordPay.setBankNo(shop.getBankNo());
                            giftCardUseRecordPay.setGiftCardGroupId(shop.getGiftCardGroupId());
                            giftCardUseRecordPay.setMerchantId((long)shop.getMerchantId());
                            giftCardUseRecordPay.setMerchantNo(shop.getMerchantId().toString());
                        } else {
                            giftCardUseRecordPay.setMerchantId(tmp.getMerchantId());
                            giftCardUseRecordPay.setMerchantNo(tmp.getMerchantNo());
                        }
                        giftCardUseRecordPay.setAmount(tmp.getAmount());
                        if (null != configCardSetting) {
                            Double pointDeduction = configCardSetting.getPointDeduction();
                            if (null == pointDeduction) {
                                pointDeduction = 0.0D;
                            }
                            giftCardUseRecordPay.setSettlementPointDeduction(BigDecimal.valueOf(pointDeduction));
                        } else {
                            giftCardUseRecordPay.setSettlementPointDeduction(BigDecimal.ZERO);
                        }
                        giftCardUseRecordPay.setSettlementDate(now);
                        giftCardUseRecordPay.setCreateDate(now);
                        giftCardUseRecordPay.setUpdateDate(now);

                        payMap.put(tmp.getStoreId(), giftCardUseRecordPay);
                    } else {
                        giftCardUseRecordPay.setAmount(NumberUtil.add(tmp.getAmount(), giftCardUseRecordPay.getAmount()));
                    }
                }

                // 批量插入付款管理数据
                Map<Long, TzGiftCardGroupDO> finalGiftCardGroupMap = giftCardGroupMap;
                payMap.forEach((storeId, entity) -> {
                    BigDecimal pointDeduction = entity.getSettlementPointDeduction();
                    BigDecimal deductionMoney = entity.getAmount().multiply(pointDeduction)
                            .setScale(4, RoundingMode.HALF_UP);
                    entity.setSettlementDeductionMoney(deductionMoney);
                    entity.setSettlementTotalAmountLeft(entity.getAmount().subtract(deductionMoney)
                            .setScale(4, RoundingMode.HALF_UP));

                    TzGiftCardGroupDO giftCardGroup = finalGiftCardGroupMap.get(entity.getGiftCardGroupId());
                    if (null != giftCardGroup) {
                        entity.setGiftCardGroupName(giftCardGroup.getName());
                    }
                    entity.setStatus(1);
                    // 插入付款管理数据
                    tzGiftCardUseRecordPayMapper.insert(entity);
                });

            }
        } else if (settle == 1) {
            //批量设置为已入帐
//            giftCardUseRecord.setCaclDate(new Date());
//            giftCardUseRecord.setSettlementStatusUpdate(0);
            giftCardUseRecord.setSettlementStatus(0);

            MPJLambdaWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildJoinQuery(giftCardUseRecord, TzGiftCardUseRecordDO.class);
            Date[] enableTime = giftCardUseRecord.getEnableTime();
            Long groupId = giftCardUseRecord.getGroupId();
            Long giftCardNo = giftCardUseRecord.getGiftCardNo();
            if (null != enableTime || null != giftCardNo || null != groupId) {
                query.selectAll(TzGiftCardUseRecordDO.class);
                query.leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId);
                if (null != enableTime) {
                    query.between(TzGiftCardDO::getEnableTime, enableTime[0], enableTime[1]);
                }
                if (null != giftCardNo) {
                    query.eq(TzGiftCardDO::getCardNo, giftCardNo);
                }
                if (null != groupId) {
                    query.eq(TzGiftCardDO::getGroupId, groupId);
                }
            }
            if (todayTimeFlag > 0) {
                query.ge(TzGiftCardUseRecordDO::getUseTime, now.toDateStr() + " 00:00:00");
            }
            List<TzGiftCardUseRecordDO> resList = tzGiftCardUseRecordMapper.selectJoinList(query);
            if (CollUtil.isNotEmpty(resList)) {
                for (TzGiftCardUseRecordDO tmp : resList) {
                    LambdaUpdateWrapper<TzGiftCardUseRecordDO> updateWrapper = new LambdaUpdateWrapper<TzGiftCardUseRecordDO>()
                            .set(TzGiftCardUseRecordDO::getSettlementStatus, 1)
                            .set(TzGiftCardUseRecordDO::getCaclDate, now)
                            .eq(TzGiftCardUseRecordDO::getGiftCardUseRecordId, tmp.getGiftCardUseRecordId())
                            .eq(TzGiftCardUseRecordDO::getSettlementStatus, 0)
                            .eq(TzGiftCardUseRecordDO::getStatus, 2);
                    update(updateWrapper);
                }
            }
        }
    }

    @Override
    public List<TzGiftCardUseRecordDO> exportCommonData(TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        MPJLambdaWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildJoinQuery(giftCardUseRecord, TzGiftCardUseRecordDO.class);
        Date[] enableTime = giftCardUseRecord.getEnableTime();
        Long groupId = giftCardUseRecord.getGroupId();
        Long giftCardNo = giftCardUseRecord.getGiftCardNo();
        if (null != enableTime || null != giftCardNo || null != groupId) {
            query.selectAll(TzGiftCardUseRecordDO.class);
            query.leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId);
            if (null != enableTime) {
                query.between(TzGiftCardDO::getEnableTime, enableTime[0], enableTime[1]);
            }
            if (null != giftCardNo) {
                query.eq(TzGiftCardDO::getCardNo, giftCardNo);
            }
            if (null != groupId) {
                query.eq(TzGiftCardDO::getGroupId, groupId);
            }
        }
        query.select(TzGiftCardUseRecordDO::getStoreId);
        query.selectFunc(() -> "sum(amount)", TzGiftCardUseRecordDO::getAmount);
        query.selectFunc(() -> "sum(abs(settlement_deduction_money))   ", TzGiftCardUseRecordDO::getSettlementDeductionMoney);
        query.selectFunc(() -> "sum(abs(settlement_total_amount_left))  ", TzGiftCardUseRecordDO::getSettlementTotalAmountLeft);

        query.leftJoin(MtStore.class, MtStore::getId, TzGiftCardUseRecordDO::getStoreId);
        query.selectAs(MtStore::getName, "shop.name");
        query.selectAs(MtStore::getPhone, "shop.phone");
        query.selectAs(MtStore::getBankName, "shop.bankName");
        query.selectAs(MtStore::getBankCardName, "shop.bankCardName");
        query.selectAs(MtStore::getBankCardNo, "shop.bankCardNo");
        query.selectAs(MtStore::getBankNo, "shop.bankNo");
        List<String> cashierIdList = giftCardUseRecord.getCashierIdList();
        if (CollUtil.isNotEmpty(cashierIdList)) {
            query.in(TzGiftCardUseRecordDO::getCashierId, cashierIdList);
        }
        query.eq(StrUtil.isNotBlank(giftCardUseRecord.getCashierId()), TzGiftCardUseRecordDO::getCashierId, giftCardUseRecord.getCashierId());

        String dateStartToday = giftCardUseRecord.getDateStartToday();
        query.ge(StrUtil.isNotBlank(dateStartToday), TzGiftCardUseRecordDO::getUseTime, dateStartToday);

        query.groupBy(TzGiftCardUseRecordDO::getStoreId);
        int exportType = giftCardUseRecord.getExportType();
        if (exportType == 1) {
            query.selectFunc(() -> "date_format(settlement_date,'%Y-%m-%d') ", TzGiftCardUseRecordDO::getSettlementDate);
            query.groupBy("date_format(settlement_date,'%Y-%m-%d')");
        }
        return tzGiftCardUseRecordMapper.selectJoinList(query);
    }

    @Override
    public List<TzGiftCardUseRecordDO> exportCommonShopData(TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        MPJLambdaWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildJoinQuery(giftCardUseRecord, TzGiftCardUseRecordDO.class);
        Date[] enableTime = giftCardUseRecord.getEnableTime();
        Long groupId = giftCardUseRecord.getGroupId();
        Long giftCardNo = giftCardUseRecord.getGiftCardNo();
        if (null != enableTime || null != giftCardNo || null != groupId) {
            query.selectAll(TzGiftCardUseRecordDO.class);
            query.leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId);
            if (null != enableTime) {
                query.between(TzGiftCardDO::getEnableTime, enableTime[0], enableTime[1]);
            }
            if (null != giftCardNo) {
                query.eq(TzGiftCardDO::getCardNo, giftCardNo);
            }
            if (null != groupId) {
                query.eq(TzGiftCardDO::getGroupId, groupId);
            }
        }
        query.select(TzGiftCardUseRecordDO::getSettlementStatus);
        query.selectFunc(() -> "sum(amount)", TzGiftCardUseRecordDO::getAmount);
        query.selectFunc(() -> "count(0)", TzGiftCardUseRecordDO::getTotalNum);
        query.selectFunc(() -> "sum(abs(settlement_deduction_money))   ", TzGiftCardUseRecordDO::getSettlementDeductionMoney);
        query.selectFunc(() -> "sum(abs(settlement_total_amount_left))  ", TzGiftCardUseRecordDO::getSettlementTotalAmountLeft);

        query.leftJoin(MtStore.class, MtStore::getId, TzGiftCardUseRecordDO::getStoreId);
        query.selectAs(MtStore::getName, "shop.name");
        query.selectAs(MtStore::getPhone, "shop.phone");
        query.selectAs(MtStore::getBankName, "shop.bankName");
        query.selectAs(MtStore::getBankCardName, "shop.bankCardName");
        query.selectAs(MtStore::getBankCardNo, "shop.bankCardNo");
        query.selectAs(MtStore::getBankNo, "shop.bankNo");
        List<String> cashierIdList = giftCardUseRecord.getCashierIdList();
        if (CollUtil.isNotEmpty(cashierIdList)) {
            query.in(TzGiftCardUseRecordDO::getCashierId, cashierIdList);
        }
        query.eq(StrUtil.isNotBlank(giftCardUseRecord.getCashierId()), TzGiftCardUseRecordDO::getCashierId, giftCardUseRecord.getCashierId());

        String dateStartToday = giftCardUseRecord.getDateStartToday();
        query.ge(StrUtil.isNotBlank(dateStartToday), TzGiftCardUseRecordDO::getUseTime, dateStartToday);

        query.groupBy(TzGiftCardUseRecordDO::getStoreId, TzGiftCardUseRecordDO::getSettlementStatus);
        String dateType = giftCardUseRecord.getDateType();
        if (dateType.equals("0")) {
            query.selectFunc(() -> "date_format(use_time,'%Y-%m-%d') ", TzGiftCardUseRecordDO::getUseTime);
            query.groupBy("date_format(use_time,'%Y-%m-%d')");
        } else if (dateType.equals("1")) {
            query.selectFunc(() -> "date_format(use_time,'%Y-%m') ", TzGiftCardUseRecordDO::getUseTime);
            query.groupBy("date_format(use_time,'%Y-%m')");
        }
        return tzGiftCardUseRecordMapper.selectJoinList(query);
    }

}
