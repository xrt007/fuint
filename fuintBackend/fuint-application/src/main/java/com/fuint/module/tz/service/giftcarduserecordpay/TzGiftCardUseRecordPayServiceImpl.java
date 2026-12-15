package com.fuint.module.tz.service.giftcarduserecordpay;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.setting.dialect.PropsUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.giftcard.vo.GiftCardStaticVo;
import com.fuint.module.tz.controller.admin.giftcard.vo.StaticCommonItemVo;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.*;
import com.fuint.repository.tz.mapper.giftcarduserecordpay.TzGiftCardUseRecordPayMapper;
import com.fuint.repository.tz.mapper.shoppropbind.TzShopPropBindMapper;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_USE_RECORD_PAY_NOT_EXISTS;


/**
 * 礼品卡付款记录 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardUseRecordPayServiceImpl extends ServiceImpl<TzGiftCardUseRecordPayMapper, TzGiftCardUseRecordPayDO> implements TzGiftCardUseRecordPayService {

    @Resource
    private TzGiftCardUseRecordPayMapper tzGiftCardUseRecordPayMapper;

    @Resource
    private TzShopPropBindMapper shopPropBindMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardUseRecordPay(TzGiftCardUseRecordPaySaveReqVO createReqVO) {
        // 插入
        TzGiftCardUseRecordPayDO giftCardUseRecordPay = BeanUtils.toBean(createReqVO, TzGiftCardUseRecordPayDO.class);
        tzGiftCardUseRecordPayMapper.insert(giftCardUseRecordPay);


        // 返回
        return giftCardUseRecordPay.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardUseRecordPay(TzGiftCardUseRecordPaySaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardUseRecordPayDO old = this.validateGiftCardUseRecordPayExists(updateReqVO.getId());
        // 更新
        TzGiftCardUseRecordPayDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardUseRecordPayDO.class);
        tzGiftCardUseRecordPayMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardUseRecordPayStatus(TzGiftCardUseRecordPayUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardUseRecordPayMapper.update(new LambdaUpdateWrapper<TzGiftCardUseRecordPayDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardUseRecordPayDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardUseRecordPayDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getStatus(), TzGiftCardUseRecordPayDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardUseRecordPay(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardUseRecordPayDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardUseRecordPayDO db = tzGiftCardUseRecordPayMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardUseRecordPayMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardUseRecordPayDO validateGiftCardUseRecordPayExists(Long id) {
        TzGiftCardUseRecordPayDO vo = tzGiftCardUseRecordPayMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_USE_RECORD_PAY_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardUseRecordPayDO getGiftCardUseRecordPay(Long id) {
        TzGiftCardUseRecordPayDO res = tzGiftCardUseRecordPayMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardUseRecordPayDO getGiftCardUseRecordPay(TzGiftCardUseRecordPayPageReqVO reqVO) {
        QueryWrapper<TzGiftCardUseRecordPayDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardUseRecordPayDO.class);
        query.last("limit 1");
        TzGiftCardUseRecordPayDO res = tzGiftCardUseRecordPayMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayList(TzGiftCardUseRecordPayPageReqVO reqVO) {
        QueryWrapper<TzGiftCardUseRecordPayDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardUseRecordPayDO.class);

        String shopProp = reqVO.getShopProp();
        if (StrUtil.isNotBlank(shopProp)) {
            List<TzShopPropBindDO> shopPropBinds = shopPropBindMapper.selectList(new LambdaQueryWrapper<TzShopPropBindDO>()
                .like(TzShopPropBindDO::getPropName, shopProp)
                .select(TzShopPropBindDO::getStoreId)
            );
            if (CollUtil.isEmpty(shopPropBinds)) {
                return null;
            }
            List<Long> shopIds = CollUtil.getFieldValues(shopPropBinds, "storeId", Long.class);
            query.in(TzGiftCardUseRecordPayBaseVO.Fields.storeId, shopIds);
        }
        List<TzGiftCardUseRecordPayDO> res = tzGiftCardUseRecordPayMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
            List<Long> shopIds = CollUtil.getFieldValues(res, "storeId", Long.class);
            List<TzShopPropBindDO> shopPropBinds = shopPropBindMapper.selectList(new LambdaQueryWrapper<TzShopPropBindDO>().in(TzShopPropBindDO::getStoreId, shopIds));
            Map<Long, List<TzShopPropBindDO>> shopPropBindMap = shopPropBinds.stream().collect(Collectors.groupingBy(TzShopPropBindDO::getStoreId));
            for (TzGiftCardUseRecordPayDO dto : res) {
                List<TzShopPropBindDO> shopPropBindList = shopPropBindMap.get(dto.getStoreId());
                if (CollUtil.isNotEmpty(shopPropBindList)) {
                    List<String> propNameList = CollUtil.getFieldValues(res, "propName", String.class);
                    dto.setShopProp(StrUtil.join(",", propNameList));
                }
                dto.setShopPropBindList(shopPropBindList);
            }
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayPage(TzGiftCardUseRecordPayPageReqVO pageReqVO) {
        return getGiftCardUseRecordPayPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayPage(TzGiftCardUseRecordPayPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardUseRecordPayDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardUseRecordPayDO> query = (QueryWrapper<TzGiftCardUseRecordPayDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardUseRecordPayDO.class);

        String shopProp = pageReqVO.getShopProp();
        if (StrUtil.isNotBlank(shopProp)) {
            List<TzShopPropBindDO> shopPropBinds = shopPropBindMapper.selectList(new LambdaQueryWrapper<TzShopPropBindDO>()
                .like(TzShopPropBindDO::getPropName, shopProp)
                .select(TzShopPropBindDO::getStoreId)
            );
            if (CollUtil.isEmpty(shopPropBinds)) {
                return null;
            }
            List<Long> shopIds = CollUtil.getFieldValues(shopPropBinds, "storeId", Long.class);
            query.in(TzGiftCardUseRecordPayBaseVO.Fields.storeId, shopIds);
        }
        IPage<TzGiftCardUseRecordPayDO> mpPage = tzGiftCardUseRecordPayMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardUseRecordPayDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     *
     * @param file            导入的数据文件
     */
    @Transactional(readOnly = false)
    @Override
    public ResponseEntity<String> importData(MultipartFile file, Integer statusNow) {
        if (file == null) {
            throw new RuntimeException("请选择导入的数据文件！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardUseRecordPayRespVO> list = ei.getDataList(TzGiftCardUseRecordPayRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                // 已付款改成未付款
                Map<Long, TzGiftCardUseRecordPayRespVO> importMap = list.stream().collect(Collectors.toMap(TzGiftCardUseRecordPayRespVO::getId, it -> it, (k1, k2) -> k1));
                List<Long> updateIds = list.stream().filter(it -> it.getStatus() == 0).map(TzGiftCardUseRecordPayRespVO::getId).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(updateIds)) {
                    log.info("tzGiftCardUseRecordPayMapper importData update status 未付款 {}", updateIds);
                    List<TzGiftCardUseRecordPayDO> giftCardUseRecordPays = tzGiftCardUseRecordPayMapper.selectList(new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>()
                            .in(TzGiftCardUseRecordPayDO::getId, updateIds)
                            .eq(TzGiftCardUseRecordPayDO::getStatus, 1)
                    );
                    if (CollUtil.isNotEmpty(giftCardUseRecordPays)) {
                        for (TzGiftCardUseRecordPayDO giftCardUseRecordPay : giftCardUseRecordPays) {
                            Long id = giftCardUseRecordPay.getId();
                            TzGiftCardUseRecordPayRespVO giftCardUseRecordPayImport = importMap.get(id);
                            String settlementNotPayHistory = giftCardUseRecordPay.getSettlementNotPayHistory();
                            if (StrUtil.isBlank(settlementNotPayHistory)) {
                                settlementNotPayHistory = "";
                            }
                            String remark = giftCardUseRecordPayImport.getRemark();
                            if (StrUtil.isBlank(remark)) {
                                remark = "";
                            }
                            BigDecimal settlementNotPayImport = giftCardUseRecordPayImport.getSettlementNotPay();
                            tzGiftCardUseRecordPayMapper.update(null, new LambdaUpdateWrapper<TzGiftCardUseRecordPayDO>()
                                    .eq(TzGiftCardUseRecordPayDO::getId, id)
                                    .set(TzGiftCardUseRecordPayDO::getStatus, 0)
                                    .set(null != settlementNotPayImport && settlementNotPayImport.compareTo(BigDecimal.ZERO) >= 0, TzGiftCardUseRecordPayDO::getSettlementNotPay, settlementNotPayImport)
                                    .set(TzGiftCardUseRecordPayDO::getSettlementNotPayHistory, settlementNotPayHistory + "," + remark + settlementNotPayImport)
                            );
                        }
                    }

                    successNum += updateIds.size();
                }

                // 未付款改成已付款
                updateIds = list.stream().filter(it -> it.getStatus() == 1).map(TzGiftCardUseRecordPayRespVO::getId).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(updateIds)) {
                    log.info("tzGiftCardUseRecordPayMapper importData update status 已付款 {}", updateIds);
                    List<TzGiftCardUseRecordPayDO> giftCardUseRecordPays = tzGiftCardUseRecordPayMapper.selectList(new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>()
                            .in(TzGiftCardUseRecordPayDO::getId, updateIds)
                            .eq(TzGiftCardUseRecordPayDO::getStatus, 0)
                    );
                    if (CollUtil.isNotEmpty(giftCardUseRecordPays)) {
                        for (TzGiftCardUseRecordPayDO giftCardUseRecordPay : giftCardUseRecordPays) {
                            Long id = giftCardUseRecordPay.getId();
                            TzGiftCardUseRecordPayRespVO giftCardUseRecordPayImport = importMap.get(id);
                            String settlementNotPayHistory = giftCardUseRecordPay.getSettlementNotPayHistory();
                            if (StrUtil.isBlank(settlementNotPayHistory)) {
                                settlementNotPayHistory = "";
                            }
                            String remark = giftCardUseRecordPayImport.getRemark();
                            if (StrUtil.isBlank(remark)) {
                                remark = "";
                            }
                            BigDecimal settlementNotPayImport = giftCardUseRecordPayImport.getSettlementNotPay();
                            tzGiftCardUseRecordPayMapper.update(null, new LambdaUpdateWrapper<TzGiftCardUseRecordPayDO>()
                                    .eq(TzGiftCardUseRecordPayDO::getId, id)
                                    .set(TzGiftCardUseRecordPayDO::getStatus, 1)
                                    .set(TzGiftCardUseRecordPayDO::getSettlementNotPay, 0)
                                    .set(TzGiftCardUseRecordPayDO::getSettlementNotPayHistory, settlementNotPayHistory + "," + remark + settlementNotPayImport + "," + 0)
                            );
                        }
                    }
                    successNum += updateIds.size();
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
            throw new RuntimeException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return ResponseEntity.ok(successMsg.toString());
    }

    @Override
    public GiftCardStaticVo getStaticData(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        // TODO 这里实现具体导入逻辑
        if (null == giftCardUseRecordPay) {
            giftCardUseRecordPay = new TzGiftCardUseRecordPayPageReqVO();
        }
        GiftCardStaticVo vo = new GiftCardStaticVo();
        List<StaticCommonItemVo> totalAmounts = new ArrayList<>();
        vo.setTotalAmounts(totalAmounts);
        // 查询总计
        List<TzGiftCardUseRecordPayDO> totalList = null;

        LambdaQueryWrapper<TzGiftCardUseRecordPayDO> wrapper = new LambdaQueryWrapper<TzGiftCardUseRecordPayDO>()
                .eq(giftCardUseRecordPay.getId() != null && giftCardUseRecordPay.getId() > 0, TzGiftCardUseRecordPayDO::getId, giftCardUseRecordPay.getId())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getShopName()), TzGiftCardUseRecordPayDO::getShopName, giftCardUseRecordPay.getShopName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getMobile()), TzGiftCardUseRecordPayDO::getMobile, giftCardUseRecordPay.getMobile())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountName()), TzGiftCardUseRecordPayDO::getAccountName, giftCardUseRecordPay.getAccountName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountCode()), TzGiftCardUseRecordPayDO::getAccountCode, giftCardUseRecordPay.getAccountCode())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getBankName()), TzGiftCardUseRecordPayDO::getBankName, giftCardUseRecordPay.getBankName());
        Date[] settlementDateRange = giftCardUseRecordPay.getSettlementDate();
        if (null != settlementDateRange && settlementDateRange.length == 2) {
            wrapper.between(TzGiftCardUseRecordPayDO::getSettlementDate, settlementDateRange[0], settlementDateRange[1]);
        }
        wrapper.groupBy(TzGiftCardUseRecordPayDO::getStatus);

        totalList = tzGiftCardUseRecordPayMapper.getStaticDataList(wrapper);
        if (CollUtil.isNotEmpty(totalList)) {
            for (TzGiftCardUseRecordPayDO cardUseRecordPay : totalList) {
                String statusDesc = cardUseRecordPay.getStatus() == 0 ? "未支付" : "已支付";
                // 未支付
                totalAmounts.add(new StaticCommonItemVo(statusDesc + "-扣点金额", cardUseRecordPay.getSettlementDeductionMoney() == null ? 0.0 : cardUseRecordPay.getSettlementDeductionMoney().setScale(4, RoundingMode.HALF_UP).doubleValue()));
                totalAmounts.add(new StaticCommonItemVo(statusDesc + "-总金额", cardUseRecordPay.getAmount() == null ? 0.0 : cardUseRecordPay.getAmount().setScale(4, RoundingMode.HALF_UP).doubleValue()));
                totalAmounts.add(new StaticCommonItemVo(statusDesc + "-最终金额", cardUseRecordPay.getSettlementTotalAmountLeft() == null ? 0.0 : cardUseRecordPay.getSettlementTotalAmountLeft().setScale(4, RoundingMode.HALF_UP).doubleValue()));
            }
        }
        return vo;
    }

    @Override
    public void useRecordPaySubmit(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        String[] settlementDateRange = giftCardUseRecordPay.getSettlementDateRange();
        LambdaUpdateWrapper<TzGiftCardUseRecordPayDO> wrapper = new LambdaUpdateWrapper<TzGiftCardUseRecordPayDO>()
                .set(TzGiftCardUseRecordPayDO::getStatus, 1)
                .set(TzGiftCardUseRecordPayDO::getPayDate, new Date())
                .eq(TzGiftCardUseRecordPayDO::getStatus, 0)
                .eq(giftCardUseRecordPay.getId() != null && giftCardUseRecordPay.getId() > 0, TzGiftCardUseRecordPayDO::getId, giftCardUseRecordPay.getId())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getShopName()), TzGiftCardUseRecordPayDO::getShopName, giftCardUseRecordPay.getShopName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getMobile()), TzGiftCardUseRecordPayDO::getMobile, giftCardUseRecordPay.getMobile())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountName()), TzGiftCardUseRecordPayDO::getAccountName, giftCardUseRecordPay.getAccountName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountCode()), TzGiftCardUseRecordPayDO::getAccountCode, giftCardUseRecordPay.getAccountCode())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getBankName()), TzGiftCardUseRecordPayDO::getBankName, giftCardUseRecordPay.getBankName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getGiftCardGroupName()), TzGiftCardUseRecordPayDO::getGiftCardGroupName, giftCardUseRecordPay.getGiftCardGroupName());
        if (null != settlementDateRange && settlementDateRange.length == 2) {
            wrapper.between(TzGiftCardUseRecordPayDO::getSettlementDate, settlementDateRange[0], settlementDateRange[1]);
        }
        update(wrapper);

    }

    @Override
    public void useRecordPayNotSubmit(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        Double settlementPay = giftCardUseRecordPay.getSettlementPay();
        if (null == settlementPay) {
            settlementPay = 0.00D;
        }
        LambdaUpdateWrapper<TzGiftCardUseRecordPayDO> wrapper = new LambdaUpdateWrapper<TzGiftCardUseRecordPayDO>();

        String shopProp = giftCardUseRecordPay.getShopProp();
        if (StrUtil.isNotBlank(shopProp)) {
//            List<TzShopPropBindDO> shopPropBinds = shopPropBindMapper.selectList(new LambdaQueryWrapper<TzShopPropBindDO>()
//                    .like(TzShopPropBindDO::getPropName, shopProp)
//                    .select(TzShopPropBindDO::getStoreId)
//            );
//            if (CollUtil.isEmpty(shopPropBinds)) {
//                return;
//            }
//            List<Long> shopIds = PropertyUtil.getPropertyList(shopPropBinds, "storeId");
//            wrapper.in(TzGiftCardUseRecordPayDO::getStoreId, shopIds);
        }
        wrapper.set(TzGiftCardUseRecordPayDO::getStatus, 0)
                .setSql(" settlement_not_pay = settlement_total_amount_left - " + settlementPay +
                        " , settlement_not_pay_history = concat(settlement_not_pay_history, " + settlementPay + ")" +
                        "")
//                .eq(TzGiftCardUseRecordPayDO::getStatus, 1)
                .eq(giftCardUseRecordPay.getId() != null && giftCardUseRecordPay.getId() > 0, TzGiftCardUseRecordPayDO::getId, giftCardUseRecordPay.getId())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getShopName()), TzGiftCardUseRecordPayDO::getShopName, giftCardUseRecordPay.getShopName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getMobile()), TzGiftCardUseRecordPayDO::getMobile, giftCardUseRecordPay.getMobile())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountName()), TzGiftCardUseRecordPayDO::getAccountName, giftCardUseRecordPay.getAccountName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getAccountCode()), TzGiftCardUseRecordPayDO::getAccountCode, giftCardUseRecordPay.getAccountCode())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getBankName()), TzGiftCardUseRecordPayDO::getBankName, giftCardUseRecordPay.getBankName())
                .like(StrUtil.isNotBlank(giftCardUseRecordPay.getGiftCardGroupName()), TzGiftCardUseRecordPayDO::getGiftCardGroupName, giftCardUseRecordPay.getGiftCardGroupName());
        String[] settlementDateRange = giftCardUseRecordPay.getSettlementDateRange();
        if (null != settlementDateRange && settlementDateRange.length == 2) {
            wrapper.between(TzGiftCardUseRecordPayDO::getSettlementDate, settlementDateRange[0], settlementDateRange[1]);
        }
        update(wrapper);
    }

}
