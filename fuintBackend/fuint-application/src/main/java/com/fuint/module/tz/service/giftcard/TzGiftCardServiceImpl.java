package com.fuint.module.tz.service.giftcard;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.util.*;
import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import cn.iocoder.yudao.framework.common.exception.util.DesUtil;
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
import com.fuint.common.enums.SettingTypeEnum;
import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.filter.store.StoreContextHolder;
import com.fuint.common.service.SendSmsService;
import com.fuint.common.service.SettingService;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.module.system.service.dictdata.SystemDictDataService;
import com.fuint.module.tz.controller.admin.giftcard.vo.*;
import com.fuint.module.tz.controller.app.vo.OfflineOrderParam;
import com.fuint.module.tz.controller.app.vo.ShopGiftCardDataVo;
import com.fuint.module.tz.service.giftcarduserecord.TzGiftCardUseRecordStaticService;
import com.fuint.repository.mapper.MtMerchantMapper;
import com.fuint.repository.mapper.MtUserMapper;
import com.fuint.repository.model.*;
import com.fuint.repository.system.mapper.dictdata.SystemDictDataMapper;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.mapper.giftcarduserecord.TzGiftCardUseRecordMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_NOT_EXISTS;


/**
 * 礼品卡 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardServiceImpl extends ServiceImpl<TzGiftCardMapper, TzGiftCardDO> implements TzGiftCardService {

    @Resource
    private TzGiftCardMapper tzGiftCardMapper;

    @Resource
    private TzGiftCardUseRecordMapper giftCardUseRecordMapper;

    @Resource
    private TzGiftCardGroupMapper tzGiftCardGroupMapper;

    @Resource
    private SystemDictDataMapper systemDictDataMapper;

    @Resource
    private SettingService settingService;

    @Resource
    private SendSmsService sendSmsService;

    @Resource
    private SystemDictDataService systemDictDataService;

    @Resource
    private TzGiftCardCacheService tzGiftCardCacheService;

    @Resource
    private MtUserMapper mtUserMapper;

    @Resource
    private MtMerchantMapper mtMerchantMapper;

    @Resource
    private TzGiftCardUseRecordStaticService tzGiftCardUseRecordStaticService;

    @Resource
    private DesUtil desUtil;

    private static Cache<String, Integer> check2MinCache = CacheBuilder.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();

    private static final Logger giftLog = LoggerFactory.getLogger("giftLog");

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCard(TzGiftCardSaveReqVO createReqVO) {
        // 插入
        TzGiftCardDO giftCard = BeanUtils.toBean(createReqVO, TzGiftCardDO.class);
        tzGiftCardMapper.insert(giftCard);


        // 返回
        return giftCard.getGiftCardId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCard(TzGiftCardSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardDO old = this.validateGiftCardExists(updateReqVO.getGiftCardId());
        // 更新
        TzGiftCardDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardDO.class);
        tzGiftCardMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardStatus(TzGiftCardUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getGiftCardId() && CollUtil.isEmpty(updateReqVO.getGiftCardIds())) {
            return;
        }
        // 更新
        tzGiftCardMapper.update(new LambdaUpdateWrapper<TzGiftCardDO>()
            .eq(null != updateReqVO.getGiftCardId(), TzGiftCardDO::getGiftCardId, updateReqVO.getGiftCardId())
            .in(CollUtil.isNotEmpty(updateReqVO.getGiftCardIds()), TzGiftCardDO::getGiftCardId, updateReqVO.getGiftCardIds())
            .set(StrUtil.isNotBlank(updateReqVO.getGiftCardCreateType()), TzGiftCardDO::getGiftCardCreateType, updateReqVO.getGiftCardCreateType())
            .set(null != updateReqVO.getSellChannel(), TzGiftCardDO::getSellChannel, updateReqVO.getSellChannel())
            .set(null != updateReqVO.getGiftCardType(), TzGiftCardDO::getGiftCardType, updateReqVO.getGiftCardType())
            .set(null != updateReqVO.getTotalAmount(), TzGiftCardDO::getTotalAmount, updateReqVO.getTotalAmount())
            .set(null != updateReqVO.getValidTimeType(), TzGiftCardDO::getValidTimeType, updateReqVO.getValidTimeType())
            .set(null != updateReqVO.getSuitableProdType(), TzGiftCardDO::getSuitableProdType, updateReqVO.getSuitableProdType())
            .set(null != updateReqVO.getOverdueStatus(), TzGiftCardDO::getOverdueStatus, updateReqVO.getOverdueStatus())
            .set(null != updateReqVO.getPutonStatus(), TzGiftCardDO::getPutonStatus, updateReqVO.getPutonStatus())
            .set(null != updateReqVO.getUseStatus(), TzGiftCardDO::getUseStatus, updateReqVO.getUseStatus())
            .set(null != updateReqVO.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, updateReqVO.getZhuanyongFlag())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCard(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardDO db = tzGiftCardMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardDO validateGiftCardExists(Long id) {
        TzGiftCardDO vo = tzGiftCardMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardDO getGiftCard(Long id) {
        TzGiftCardDO res = tzGiftCardMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardDO getGiftCard(TzGiftCardPageReqVO reqVO) {
        QueryWrapper<TzGiftCardDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardDO.class);
        query.last("limit 1");
        TzGiftCardDO res = tzGiftCardMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardDO> getGiftCardList(TzGiftCardPageReqVO reqVO) {
        QueryWrapper<TzGiftCardDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardDO.class);
        List<TzGiftCardDO> res = tzGiftCardMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardDO> getGiftCardPage(TzGiftCardPageReqVO pageReqVO) {
        return getGiftCardPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardDO> getGiftCardPage(TzGiftCardPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardDO> query = (QueryWrapper<TzGiftCardDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardDO.class);
        IPage<TzGiftCardDO> mpPage = tzGiftCardMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardDO> res = mpPage.getRecords();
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
     * @param file 导入的数据文件
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseEntity importData(MultipartFile file, Integer giftCardType, Long mechantId) {
        if (file == null) {
            throw new BusinessCheckException("请选择导入的数据文件！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardRespVO> list = ei.getDataList(TzGiftCardRespVO.class);
            if (CollUtil.isNotEmpty(list)) {

                String failMsg = "";
                MtUser user = null;
                TzGiftCardDO giftCardCurr = null;
                List<SystemDictDataDO> placeTypeList = systemDictDataService.getDictList("tz_gift_card_sell_channel");
                String placeTypeListStrs = StringUtils.join(placeTypeList.stream().map(SystemDictDataDO::getValue).collect(Collectors.toList()), ",");
                List<SystemDictDataDO> placeTypeStatusList = systemDictDataService.getDictList("tz_gift_card_puton_status");
                String placeTypeStatusListStrs = StringUtils.join(placeTypeList.stream().map(SystemDictDataDO::getValue).collect(Collectors.toList()), ",");
                List<MtMerchant> mtMerchantDOS = mtMerchantMapper
                    .selectList(new LambdaQueryWrapper<MtMerchant>()
                        .eq(MtMerchant::getStatus, "A")
                        .eq(null != mechantId, MtMerchant::getId, mechantId)
                    );
                String nowStr = DateTime.now().toString("yyMM");
                for (MtMerchant mtMerchantDO : mtMerchantDOS) {
                    for (TzGiftCardRespVO card : list) {
                        try {
                            TzGiftCardDO giftCard = BeanUtils.toBean(card, TzGiftCardDO.class);
                            // 查询编号
                            Long cardNo = giftCard.getCardNo();
                            BigDecimal totalAmount = giftCard.getTotalAmount();
                            if (null == cardNo || null == totalAmount
                                || null == giftCard.getStartTime() || null == giftCard.getEndTime()) {
                                throw new RuntimeException("数据不全：卡号，金额，有效期必填");
                            }
                            if (null != giftCard.getUser() && StringUtils.isNotBlank(giftCard.getUser().getMobile())) {
                                user = mtUserMapper.selectOne(new LambdaQueryWrapper<MtUser>().eq(MtUser::getMobile, giftCard.getUser().getMobile()));
                                if (null == user) {
                                    try {
                                        user = mtUserMapper.selectOne(new LambdaQueryWrapper<MtUser>().eq(MtUser::getName, giftCard.getUser().getName()));
                                    } catch (Exception e) {
                                    }
                                    if (null == user) {
                                        throw new RuntimeException("绑定用户不存在：" + giftCard.getUser().getMobile());
                                    }
                                }
                                if (null != user) {
                                    giftCard.setUserId(user.getId() + "");
                                }
                                giftCard.setReceiveTime(new Date());
                            }

                            if (giftCard.getEndTime().before(giftCard.getStartTime())) {
                                throw new RuntimeException(cardNo + "有效期开始不能小于结束日期");
                            }

                            if (null == cardNo || cardNo < 1000000 || cardNo >= 10000000) {
                                throw new RuntimeException(cardNo + "卡号必须是7位数字,最小1000000,最大9999999");
                            }
                            if (totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
                                throw new RuntimeException(cardNo + "卡面金额必须大于0");
                            }

                            // 生成卡号
                            // 制卡，卡号，要求
                            //1段  子公司                1位
                            //2段  时间日期  年月      4位
                            //3段  卡面值                 1位
                            //4段  卡号                    6位
                            Long cardNoGen = NumberUtil.parseLong(mtMerchantDO.getId() + nowStr + cardNo);

                            giftCardCurr = tzGiftCardMapper.selectOne(new LambdaQueryWrapper<TzGiftCardDO>().eq(TzGiftCardDO::getCardNo, cardNoGen));
                            if (null != giftCardCurr) {
                                throw new RuntimeException(String.format("卡号%s已经在系统存在，请勿重复导入", cardNoGen));
                            } else {
                                giftCard.setCardNo(cardNoGen);
                                giftCard.setCardSn("DF" + IdUtil.simpleUUID().toUpperCase());
                                giftCard.setSalt(RandomUtil.randomString(4));
                                giftCard.setCardPass(desUtil.encodeWithIv(RandomStringUtils.randomAlphanumeric(6).toLowerCase(), desUtil.genIv(giftCard.getSalt())));
                                SystemDictDataDO dictData = systemDictDataService.getDictData("tz_gift_card_gift_card_create_type", giftCard.getGiftCardCreateType() + "");
                                if (null == dictData || StrUtil.isBlank(dictData.getRemark())) {
                                    giftCard.setGiftCardName("兴创");
                                } else {
                                    giftCard.setGiftCardName(dictData.getRemark());
                                }
                                if (giftCard.getEndTime().before(new Date())) {
                                    giftCard.setOverdueStatus(0);
                                } else {
                                    giftCard.setOverdueStatus(1);
                                }
                                giftCard.setSellChannel(0);
                                giftCard.setPutonStatus(-1);
                                giftCard.setSubTitle(giftCard.getGiftCardName());
                                giftCard.setUseAmount(BigDecimal.ZERO);
                                giftCard.setGiftCardType(giftCardType);
                                giftCard.setMerchantId((long) mtMerchantDO.getId());
                                giftCard.setMerchantNo(mtMerchantDO.getNo());
                                tzGiftCardMapper.insert(giftCard);
                            }

                            successNum++;
//                            successMsg.append("\n" + successNum + "、导入成功");
                        } catch (Exception e) {
                            failureNum++;
                            String msg = "<br />" + failureNum + "条导入失败：";
                            msg += e.getMessage();
                            failureMsg.append(msg);
                            log.error(msg, e);
                        }
                    }
                }

            } else {
                failureNum++;
                failureMsg.append("<br />数据模板解析失败（请使用导入界面的下载模板填写数据导入）或者模板数据为空");
            }
        } catch (Exception e) {
            failureNum += 1;
            failureMsg.append("<br />" + e.getMessage());
            log.error(e.getMessage(), e);
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new BusinessCheckException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条");
        }
        return ResponseEntity.ok(successMsg);
    }

    @Override
    public List<TzGiftCardDO> getStaticDataDateType(TzGiftCardPageReqVO giftCardUseRecord) {
        return List.of();
    }


    @Override
    public GiftCardStaticVo getStaticData(TzGiftCardPageReqVO giftCard, DateTime startDate) {
        /*LambdaQueryWrapper queryWrapper = null;

        if (null != giftCard) {
            queryWrapper = new LambdaQueryWrapper<TzGiftCardUseRecordDO>()
                    .eq(null != giftCard.getStoreId() && giftCard.getStoreId() > 0, TzGiftCardUseRecordDO::getStoreId, giftCard.getStoreId())
                    .eq(StringUtils.isNotBlank(giftCard.getCashierId()), TzGiftCardUseRecordDO::getCashierId, giftCard.getCashierId())
                    .eq(StringUtils.isNotBlank(giftCard.getUserId()), TzGiftCardUseRecordDO::getUserId, giftCard.getUserId())
            ;
        }*/
        if (null == giftCard) {
            giftCard = new TzGiftCardPageReqVO();
        }
        if (null == startDate) {
            startDate = DateTime.now();
        }
        GiftCardStaticVo vo = new GiftCardStaticVo();
        List<StaticCommonItemVo> totalAmounts = new ArrayList<>();
        vo.setTotalAmounts(totalAmounts);
        boolean hideTotalFlag = giftCard.isSellerFlag() || giftCard.isSettlementFlag() || null != giftCard.getGiftCardId() || null != giftCard.getUserId() || null != giftCard.getStoreId() || null != giftCard.getCashierId();
        // 查询总计
        TzGiftCardDO total = null;
        String yearMonthDay = startDate.toString("yyyy-MM-dd");
//        if (!hideTotalFlag) {
            if (giftCard.isRoleGiftCardManager()) {
//                total = tzGiftCardMapper.getStaticData(giftCard);
//                totalAmounts.add(new StaticCommonItemVo("总发卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
//                totalAmounts.add(new StaticCommonItemVo("总计发卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
//                // 待制卡金额
//                giftCard.setPutonStatus(-1);
//                total = tzGiftCardMapper.getStaticData(giftCard);
//                totalAmounts.add(new StaticCommonItemVo("待制卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
//                totalAmounts.add(new StaticCommonItemVo("待制卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
                // 制卡金额
                giftCard.setDateStaticType("gen_time");
                total = tzGiftCardMapper.getStaticData(giftCard);
                double totalMoney = null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue();
                totalAmounts.add(new StaticCommonItemVo("总制卡金额", totalMoney));
                double count = null == total || null == total.getTotalCount() ? 0L : total.getTotalCount();
                totalAmounts.add(new StaticCommonItemVo("总制卡数", count));
                totalAmounts.add(new StaticCommonItemVo("累计制卡金额", totalMoney, "leiji"));
                totalAmounts.add(new StaticCommonItemVo("累计制卡数", count, "leiji"));
            }
            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                // 入库金额
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(0L);
                giftCard.setSellManagerStartNo(null);
                giftCard.setDateStaticType("store_manager_get_time");
//                String yearMonthDay = DateTime.now().toString("yyyy-MM-dd");
//                giftCard.setYearMonthDay(yearMonthDay);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("总入库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("总入库卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setDateStaticType(null);

            // 出库金额
            giftCard.setDateStaticType("store_manager_get_time");
            giftCard.setStoreManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            total = tzGiftCardMapper.getStaticData(giftCard);
            totalAmounts.add(new StaticCommonItemVo("总出库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
            totalAmounts.add(new StaticCommonItemVo("总出库卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setDateStaticType(null);


            double amountKaikaLeiji = 0;
            double countKaikaLeiji = 0;
            double countKaikaLeijiXiaofei = 0;
//            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                // 开卡金额
                giftCard.setDateStaticType("enable_time");
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                amountKaikaLeiji = null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue();
                totalAmounts.add(new StaticCommonItemVo("累计开卡金额", amountKaikaLeiji, "leiji"));
                countKaikaLeiji = null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount();
                totalAmounts.add(new StaticCommonItemVo("累计开卡卡数", countKaikaLeiji, "leiji"));

                giftCard.setUseAmountStartNo(0.0);
                total = tzGiftCardMapper.getStaticData(giftCard);
                giftCard.setUseAmountStartNo(null);
                countKaikaLeijiXiaofei = null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount();
//            }

            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setDateStaticType(null);
            giftCard.setYearMonthDay(null);
            giftCard.setYearMonth(null);

            giftCard.setYearMonthDay(yearMonthDay);
            if (giftCard.isRoleGiftCardManager()) {
                // 今日
//                total = tzGiftCardMapper.getStaticData(giftCard);
//                totalAmounts.add(new StaticCommonItemVo("今日发卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
//                totalAmounts.add(new StaticCommonItemVo("今日发卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));

                giftCard.setDateStaticType("gen_time");
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("今日制卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("今日制卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                giftCard.setDateStaticType("store_manager_get_time");
                giftCard.setStoreManagerStartNo(0L);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("今日入库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("今日入库数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }

            giftCard.setStoreManagerStartNo(null);
            giftCard.setDateStaticType("sell_manager_get_time");
            giftCard.setSellManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            total = tzGiftCardMapper.getStaticData(giftCard);
            totalAmounts.add(new StaticCommonItemVo("今日出库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
            totalAmounts.add(new StaticCommonItemVo("今日出库数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                giftCard.setSellManagerStartNo(null);
                giftCard.setStoreManagerStartNo(null);
                giftCard.setDateStaticType("enable_time");
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("今日开卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("今日开卡卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }

            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setDateStaticType(null);
            giftCard.setYearMonthDay(null);
            giftCard.setYearMonth(null);

            giftCard.setYearMonth(startDate.toString("yyyy-MM"));
            if (giftCard.isRoleGiftCardManager()) {
                giftCard.setDateStaticType("gen_time");
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("当月制卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("当月制卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                giftCard.setDateStaticType("store_manager_get_time");
                giftCard.setStoreManagerStartNo(0L);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("当月入库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("当月入库数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            giftCard.setDateStaticType("sell_manager_get_time");
            giftCard.setSellManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            total = tzGiftCardMapper.getStaticData(giftCard);
            totalAmounts.add(new StaticCommonItemVo("当月出库金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
            totalAmounts.add(new StaticCommonItemVo("当月出库数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                giftCard.setDateStaticType("enable_time");
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                total = tzGiftCardMapper.getStaticData(giftCard);
                totalAmounts.add(new StaticCommonItemVo("当月开卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue()));
                totalAmounts.add(new StaticCommonItemVo("当月开卡卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount()));
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);

//        }


        // 消费 统计
        TzGiftCardUseRecordDO giftCardUseRecord = new TzGiftCardUseRecordDO();
        giftCardUseRecord.setUserId(giftCard.getUserId());
        giftCardUseRecord.setStoreId(giftCard.getStoreId());
        giftCardUseRecord.setCashierId(giftCard.getCashierId());
        giftCardUseRecord.setGiftCardId(giftCard.getGiftCardId());
        giftCardUseRecord.setGiftCardIdObjGiftCardType(giftCard.getGiftCardType());

        giftCardUseRecord.setSettlementStatus(2);
        giftCardUseRecord.setStatus(2);
        TzGiftCardUseRecordDO giftCardUseRecordTotal = tzGiftCardUseRecordStaticService.getStaticData(giftCardUseRecord);
        double count = null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue();
        totalAmounts.add(new StaticCommonItemVo("沉淀资金", amountKaikaLeiji - count, "leiji"));
        totalAmounts.add(new StaticCommonItemVo("沉淀卡数", countKaikaLeiji - countKaikaLeijiXiaofei, "leiji"));
        totalAmounts.add(new StaticCommonItemVo("累计结算金额", count, "leiji"));

        // 消费 统计 按商户
        giftCardUseRecord.setGroupByMerchantId(true);
        List<TzGiftCardUseRecordDO> giftCardUseRecordTotalList = tzGiftCardUseRecordStaticService.getStaticDataList(giftCardUseRecord);
        Map<Long, TzGiftCardUseRecordDO> recordTotalMap = new HashMap<>();
        if (CollUtil.isNotEmpty(giftCardUseRecordTotalList)) {
            recordTotalMap = giftCardUseRecordTotalList.stream().collect(Collectors.toMap(TzGiftCardUseRecordDO::getMerchantId, it-> it));
        }
        List<MtMerchant> merchantDOList = mtMerchantMapper.selectList(new LambdaQueryWrapper<MtMerchant>()
            .eq(MtMerchant::getStatus, "A")
        );
        Map<Long, MtMerchant> merchantDOMap = new HashMap<>();
        if (CollUtil.isNotEmpty(merchantDOList)) {
            merchantDOMap = merchantDOList.stream().collect(Collectors.toMap(it-> (long)it.getId(), merchantDO -> merchantDO, (k1, k2) -> k1));
        }
        Map<Long, TzGiftCardUseRecordDO> finalRecordTotalMap = recordTotalMap;
        merchantDOMap.forEach((k, v) -> {
            TzGiftCardUseRecordDO tmp = finalRecordTotalMap.get(k);
            double countTmp = null == tmp || null == tmp.getAmount() ? 0.0 : tmp.getAmount().doubleValue();
            totalAmounts.add(new StaticCommonItemVo("累计结算("+v.getName()+")", countTmp, "leiji"));
        });

        if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
            // 开卡金额
            giftCard.setYearMonthDay(yearMonthDay);
            giftCard.setDateStaticType("enable_time");
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            total = tzGiftCardMapper.getStaticData(giftCard);
            totalAmounts.add(new StaticCommonItemVo("今日开卡金额", null == total || null == total.getTotalAmount() ? 0.0 : total.getTotalAmount().doubleValue(), "leiji"));
            totalAmounts.add(new StaticCommonItemVo("今日开卡卡数", null == total || null == total.getTotalCount() ? 0.0 : total.getTotalCount(), "leiji"));
        }

        giftCardUseRecord.setYearMonthDay(yearMonthDay);
        giftCardUseRecordTotal = tzGiftCardUseRecordStaticService.getStaticData(giftCardUseRecord);
        count = null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue();
        totalAmounts.add(new StaticCommonItemVo("今日结算金额", count, "leiji"));

//        if (giftCard.isRoleGiftCardManager()) {
//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setStatus(1);
//            giftCardUseRecordTotal = giftCardUseRecordService.getStaticData(giftCardUseRecord);
//            totalAmounts.add(new StaticCommonItemVo("冻结金额", null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue()));
//
//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setAmountEndNo(0.0);
//            giftCardUseRecord.setStatus(2);
//            giftCardUseRecordTotal = giftCardUseRecordService.getStaticData(giftCardUseRecord);
//            totalAmounts.add(new StaticCommonItemVo("已退款金额", null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue()));
//        }


//        giftCardUseRecord.setAmountEndNo(null);
//        giftCardUseRecord.setSettlementStatus(0);
//        giftCardUseRecord.setStatus(2);
//        giftCardUseRecordTotal = tzGiftCardUseRecordStaticService.getStaticData(giftCardUseRecord);
//        totalAmounts.add(new StaticCommonItemVo("待入账金额", null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue()));
//
//        giftCardUseRecord.setSettlementStatus(1);
//        giftCardUseRecord.setStatus(2);
//        giftCardUseRecordTotal = tzGiftCardUseRecordStaticService.getStaticData(giftCardUseRecord);
//        totalAmounts.add(new StaticCommonItemVo("已入账金额", null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getAmount() ? 0.0 : giftCardUseRecordTotal.getAmount().doubleValue()));

//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setStatus(2);
//            giftCardUseRecordTotal = giftCardUseRecordService.getStaticData(giftCardUseRecord);
//            totalAmounts.add(new StaticCommonItemVo("扣点总金额", null == giftCardUseRecordTotal || null == giftCardUseRecordTotal.getSettlementDeductionMoney() ? 0.0 : giftCardUseRecordTotal.getSettlementDeductionMoney().doubleValue()));

//        if (giftCard.isRoleGiftCardManager()) {
//            List<StaticCommonItemVo> totalAmountGroups = new ArrayList<>();
//            vo.setTotalAmountMoneyTypeGroups(totalAmountGroups);
//
//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setGroupByTotalAmount(true);
//            List<TzGiftCardUseRecordDO> resList = giftCardUseRecordService.getStaticDataList(giftCardUseRecord);
//            List<SysDictData> dictDataList = DictUtils.getDictList("tz_gift_card_total_amount");
//            Map<String, TzGiftCardUseRecordDO> dataMap = new HashMap<>();
//            if (CollectionUtils.isNotEmpty(resList)) {
//                dataMap = MapUtil.toMap(resList, "giftCardTotalAmount");
//            }
//            for (SysDictData tmp : dictDataList) {
//                totalAmountGroups.add(new StaticCommonItemVo(tmp.getDictValue() + "卡消费金额", null == dataMap.get(tmp.getDictValue()) ? 0.0 : dataMap.get(tmp.getDictValue()).getAmount().doubleValue()));
//            }
//
//            if (!hideTotalFlag) {
//                List<TzGiftCardDO> giftCards = tzGiftCardMapper.selectListRaw("select count(0) total_count, gc.total_amount from tz_gift_card gc group by gc.total_amount ");
//                Map<Double, TzGiftCardDO> dataMapT = new HashMap<>();
//                if (CollectionUtils.isNotEmpty(giftCards)) {
//                    dataMapT = MapUtil.toMap(giftCards, "totalAmount");
//                }
//                for (SysDictData tmp : dictDataList) {
//                    Double key = Double.valueOf(tmp.getDictValue());
//                    TzGiftCardDO tmpG = dataMapT.get(key);
//                    Double tmpBig = null == tmpG || tmpG.getTotalCount() == null ? 0.0 : tmpG.getTotalCount();
//                    totalAmountGroups.add(new StaticCommonItemVo(tmp.getDictValue() + "卡数", tmpBig));
//                    totalAmountGroups.add(new StaticCommonItemVo(tmp.getDictValue() + "卡金额", Arith.mul(tmpBig, key)));
//                }
//            }
//        }
        return vo;
    }


    @Override
    public GiftCardStaticVo getStaticDataGroups(TzGiftCardPageReqVO giftCard) {
        /*LambdaQueryWrapper queryWrapper = null;

        if (null != giftCard) {
            queryWrapper = new LambdaQueryWrapper<TzGiftCardUseRecordDO>()
                    .eq(null != giftCard.getStoreId() && giftCard.getStoreId() > 0, TzGiftCardUseRecordDO::getStoreId, giftCard.getStoreId())
                    .eq(StringUtils.isNotBlank(giftCard.getCashierId()), TzGiftCardUseRecordDO::getCashierId, giftCard.getCashierId())
                    .eq(StringUtils.isNotBlank(giftCard.getUserId()), TzGiftCardUseRecordDO::getUserId, giftCard.getUserId())
            ;
        }*/
        if (null == giftCard) {
            giftCard = new TzGiftCardPageReqVO();
        }
        // 开启分组统计
        GiftCardStaticVo vo = new GiftCardStaticVo();
        boolean hideTotalFlag = giftCard.isSellerFlag() || giftCard.isSettlementFlag() || null != giftCard.getGiftCardId() || null != giftCard.getUserId() || null != giftCard.getStoreId() || null != giftCard.getCashierId();
        // 获取所有分组列表
        List<TzGiftCardGroupDO> giftCardGroups = tzGiftCardGroupMapper.selectList(new LambdaQueryWrapper<TzGiftCardGroupDO>()
            .eq(TzGiftCardGroupDO::getStatus, 0)
        );
        if (CollUtil.isEmpty(giftCardGroups)) {
            return vo;
        }
        Map<String, TzGiftCardGroupDO> giftCardGroupNames = new HashMap<>();
        Map<String, List<StaticCommonItemVo>> giftCardGroupNameMap = new HashMap<>();
        vo.setGiftCardGroups(giftCardGroupNameMap);

        // init
        for (TzGiftCardGroupDO giftCardGroup : giftCardGroups) {
            giftCardGroupNameMap.put(giftCardGroup.getName(), new ArrayList<>());
            giftCardGroupNames.put(giftCardGroup.getName(), giftCardGroup);
        }
        giftCardGroupNameMap.put("未知", new ArrayList<>());


        List<StaticCommonItemVo> totalAmounts = new ArrayList<>();
        vo.setTotalAmounts(totalAmounts);
        // 查询总计
        TzGiftCardDO total = null;
        List<TzGiftCardDO> totalList = null;
        if (!hideTotalFlag) {
            if (giftCard.isRoleGiftCardManager()) {
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "总发卡");
                // 待制卡金额
//                giftCard.setPutonStatus(-1);
//                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
//                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "待制卡");
//                // 制卡金额
//                giftCard.setPutonStatus(null);
//                giftCard.setPutonStatusStart(0);
//                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
//                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "已制卡");
            }
            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                // 入库金额
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(0L);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "入库");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            // 出库金额
            giftCard.setPutonStatus(null);
            giftCard.setPutonStatusStart(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setSellManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
            addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "出库");
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                // 开卡金额
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(null);
                giftCard.setSellManagerStartNo(null);
                giftCard.setPutonStatusList(new ArrayList<>(Arrays.asList(1, 2)));
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "开卡");
            }

            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            if (giftCard.isRoleGiftCardManager()) {
                // 今日
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(null);
                giftCard.setSellManagerStartNo(null);
                String yearMonthDay = DateTime.now().toString("yyyy-MM-dd");
                giftCard.setYearMonthDay(yearMonthDay);
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "今日发卡");

                giftCard.setDateStaticType("gen_time");
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(0);
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "今日制卡");
            }

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                giftCard.setDateStaticType("store_manager_get_time");
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(0L);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "今日入库");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);


            giftCard.setDateStaticType("sell_manager_get_time");
            giftCard.setPutonStatus(null);
            giftCard.setPutonStatusStart(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setSellManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
            addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "今日出库");
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);


            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(null);
                giftCard.setSellManagerStartNo(null);
                giftCard.setPutonStatusList(new ArrayList<>(Arrays.asList(1, 2)));
                giftCard.setDateStaticType("enable_time");
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "今日开卡");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            giftCard.setYearMonth(DateTime.now().toString("yyyy-MM"));
            if (giftCard.isRoleGiftCardManager()) {
                giftCard.setYearMonthDay(null);
                giftCard.setDateStaticType(null);
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "当月发卡");

                giftCard.setDateStaticType("gen_time");
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(0);
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "当月制卡");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleStoreManager()) {
                giftCard.setDateStaticType("store_manager_get_time");
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setSellManagerStartNo(null);
                giftCard.setStoreManagerStartNo(0L);
                if (giftCard.isRoleStoreManager() && !giftCard.isRoleGiftCardManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "当月入库");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);

            giftCard.setDateStaticType("sell_manager_get_time");
            giftCard.setPutonStatus(null);
            giftCard.setPutonStatusStart(null);
            giftCard.setStoreManagerStartNo(null);
            giftCard.setSellManagerStartNo(0L);
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    giftCard.setStoreManagerId(giftCard.getCurrentUserId());
                } else if (giftCard.isRoleSellManager()) {
                    giftCard.setSellManagerId(giftCard.getCurrentUserId());
                }
            }
            totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
            addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "当月出库");
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);
            giftCard.setSellManagerStartNo(null);
            giftCard.setStoreManagerStartNo(null);

            if (giftCard.isRoleGiftCardManager() || giftCard.isRoleSellManager()) {
                giftCard.setPutonStatus(null);
                giftCard.setPutonStatusStart(null);
                giftCard.setStoreManagerStartNo(null);
                giftCard.setSellManagerStartNo(null);
                giftCard.setPutonStatusList(new ArrayList<>(Arrays.asList(1, 2)));
                giftCard.setDateStaticType("enable_time");
                if (!giftCard.isRoleGiftCardManager()) {
                    if (giftCard.isRoleSellManager()) {
                        giftCard.setSellManagerId(giftCard.getCurrentUserId());
                    }
                }
                totalList = tzGiftCardMapper.getStaticDataByGroup(giftCard);
                addTotalList(totalList, giftCardGroupNameMap, giftCardGroupNames, "当月开卡");
            }
            giftCard.setStoreManagerId(null);
            giftCard.setSellManagerId(null);

        }


        if (giftCard.isRoleGiftCardManager()) {
            // 消费 统计
            TzGiftCardUseRecordDO giftCardUseRecord = new TzGiftCardUseRecordDO();
            giftCardUseRecord.setUserId(giftCard.getUserId());
            giftCardUseRecord.setStoreId(giftCard.getStoreId());
            giftCardUseRecord.setCashierId(giftCard.getCashierId());
            giftCardUseRecord.setGiftCardId(giftCard.getGiftCardId());
            giftCardUseRecord.setGiftCardIdObjGiftCardType(giftCard.getGiftCardType());

            giftCardUseRecord.setSettlementStatus(2);
            giftCardUseRecord.setStatus(2);
            List<TzGiftCardUseRecordDO> giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "已结算");

            giftCardUseRecord.setSettlementStatus(null);
            giftCardUseRecord.setStatus(1);
            giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "冻结");

            giftCardUseRecord.setSettlementStatus(null);
            giftCardUseRecord.setAmountEndNo(0.0);
            giftCardUseRecord.setStatus(2);
            giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "已退款");

            giftCardUseRecord.setAmountEndNo(null);
            giftCardUseRecord.setSettlementStatus(0);
            giftCardUseRecord.setStatus(2);
            giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "待入账");

            giftCardUseRecord.setSettlementStatus(1);
            giftCardUseRecord.setStatus(2);
            giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "已入账");

//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setStatus(2);
//            giftCardUseRecordTotal = giftCardUseRecordMapper.getStaticDataListGroup(giftCardUseRecord);
//            addTotalListUserRecord(giftCardUseRecordTotal, giftCardGroupNameMap, giftCardGroupNames, "扣点总");

//            List<StaticCommonItemVo> totalAmountGroups = new ArrayList<>();
//            vo.setTotalAmountMoneyTypeGroups(totalAmountGroups);
//
//            giftCardUseRecord.setSettlementStatus(null);
//            giftCardUseRecord.setGroupByTotalAmount(true);
//            List<TzGiftCardUseRecordDO> resList = giftCardUseRecordMapper.getStaticDataList(giftCardUseRecord);
//            List<SystemDictDataDO> dictDataList = DictUtils.getDictList("tz_gift_card_total_amount");
//            Map<String, TzGiftCardUseRecordDO> dataMap = new HashMap<>();
//            if (CollectionUtils.isNotEmpty(resList)) {
//                dataMap = MapUtil.toMap(resList, "giftCardTotalAmount");
//            }
//            for (SystemDictDataDO tmp : dictDataList) {
//                totalAmountGroups.add(new StaticCommonItemVo(tmp.getValue() + "卡消费金额", null == dataMap.get(tmp.getValue()) ? 0.0 : dataMap.get(tmp.getValue()).getAmount().doubleValue()));
//            }
//
//            if (!hideTotalFlag) {
//                List<TzGiftCardDO> giftCards = tzGiftCardMapper.selectListRaw("select count(0) total_count, gc.total_amount from tz_gift_card gc group by gc.total_amount ");
//                Map<Double, TzGiftCardDO> dataMapT = new HashMap<>();
//                if (CollectionUtils.isNotEmpty(giftCards)) {
//                    dataMapT = MapUtil.toMap(giftCards, "totalAmount");
//                }
//                for (SystemDictDataDO tmp : dictDataList) {
//                    Double key = Double.valueOf(tmp.getValue());
//                    TzGiftCardDO tmpG = dataMapT.get(key);
//                    Double tmpBig = null == tmpG || tmpG.getTotalCount() == null ? 0.0 : tmpG.getTotalCount();
//                    totalAmountGroups.add(new StaticCommonItemVo(tmp.getValue() + "卡数", tmpBig));
//                    totalAmountGroups.add(new StaticCommonItemVo(tmp.getValue() + "卡金额", Arith.mul(tmpBig, key)));
//                }
//            }
        }
        return vo;
    }


    @Override
    public Map<String, List<StaticCommonItemVo>> getStaticDataPutonStatus(TzGiftCardPageReqVO giftCard) {

        // 按金额和类型分类统计
        giftCard = new TzGiftCardPageReqVO();
        giftCard.setCountFlag(true);
        giftCard.setGroupByTotalAmount(true);
        if (!giftCard.isRoleGiftCardManager()) {
            if (giftCard.isRoleStoreManager()) {
                giftCard.setStoreManagerId(giftCard.getCurrentUserId());
            } else if (giftCard.isRoleSellManager()) {
                giftCard.setSellManagerId(giftCard.getCurrentUserId());
            }
        }

        // 只查询已经开卡的用户
        giftCard.setEndTimeNotNull(true);
        giftCard.setDateStaticType("gen_time");
        List<TzGiftCardDO> totalList = tzGiftCardMapper.getStaticDataListZhika(giftCard, "0");

        Map<String, List<StaticCommonItemVo>> totalAmountCardPutonStatusMap = new HashMap<>();

        List<SystemDictDataDO> dictDataList = systemDictDataMapper.selectListByStatusAndDictType(0, "tz_gift_card_total_amount");
        List<SystemDictDataDO> dictDataPutonStatusList = systemDictDataMapper.selectListByStatusAndDictType(0, "tz_gift_card_puton_status");
        dictDataList.sort(Comparator.comparing(SystemDictDataDO::getTreeSort));
        Map<String, Map<String, TzGiftCardDO>> dataMapGiftCard = new HashMap<>();
        if (CollUtil.isNotEmpty(totalList)) {
            dataMapGiftCard = totalList.stream().collect(Collectors.groupingBy(it -> String.valueOf(it.getPutonStatus()), Collectors.toMap(it -> String.valueOf(it.getTotalAmount().intValue()), it -> it)));
        }
        for (SystemDictDataDO putonDict : dictDataPutonStatusList) {
            if (!putonDict.getValue().equals("0")) {
                continue;
            }
            if (!giftCard.isRoleGiftCardManager()) {
                if (giftCard.isRoleStoreManager()) {
                    if (!putonDict.getValue().equals("0") && !putonDict.getValue().equals("5") && !putonDict.getValue().equals("6")) {
                        continue;
                    }
                } else if (giftCard.isRoleSellManager()) {
                    if (!putonDict.getValue().equals("1") && !putonDict.getValue().equals("5") && !putonDict.getValue().equals("6")) {
                        continue;
                    }
                }
            }
            Map<String, TzGiftCardDO> tmpDataMap = dataMapGiftCard.get(putonDict.getValue());
            if (null == tmpDataMap) {
                tmpDataMap = new HashMap<>();
            }
            List<StaticCommonItemVo> tmpDataList = new ArrayList<>();
            totalAmountCardPutonStatusMap.put(putonDict.getLabel(), tmpDataList);
            for (SystemDictDataDO tmp : dictDataList) {
                TzGiftCardDO tmpG = tmpDataMap.get(tmp.getValue());
                Double tmpBig = null == tmpG || tmpG.getTotalCount() == null ? 0.0 : tmpG.getTotalCount();
                Double tmpBigTotal = null == tmpG || tmpG.getTotalAmountSum() == null ? 0.0 : tmpG.getTotalAmountSum().doubleValue();
                tmpDataList.add(new StaticCommonItemVo(tmp.getValue() + "卡数", tmpBig));
                tmpDataList.add(new StaticCommonItemVo(tmp.getValue() + "卡金额", tmpBigTotal));
            }
        }
        return totalAmountCardPutonStatusMap;
    }


    public void addTotalList(List<TzGiftCardDO> totalList, Map<String, List<StaticCommonItemVo>> giftCardGroupNameMap, Map<String, TzGiftCardGroupDO> giftCardGroupNames, String suffer) {
        Map<Long, TzGiftCardDO> dataMap = new HashMap<>();
        if (CollUtil.isNotEmpty(totalList)) {
            dataMap = totalList.stream().collect(Collectors.toMap(TzGiftCardDO::getGroupId, it -> it, (k1, k2) -> k1));
        }
        Map<Long, TzGiftCardDO> finalDataMap = dataMap;
        giftCardGroupNameMap.forEach((key, val) -> {
            TzGiftCardGroupDO giftCardGroup = giftCardGroupNames.get(key);
            Long id = null;
            if (null != giftCardGroup) {
                id = giftCardGroup.getId();
            }
            TzGiftCardDO giftCard = finalDataMap.get(id);
            double totalAmount = null == giftCard || null == giftCard.getTotalAmount() ? 0.0 : giftCard.getTotalAmount().doubleValue();
            double totalCount = null == giftCard || null == giftCard.getTotalCount() ? 0.0 : giftCard.getTotalCount();

            val.add(new StaticCommonItemVo(suffer + "金额", totalAmount));
            val.add(new StaticCommonItemVo(suffer + "数", totalCount));
        });
    }

    public void addTotalListUserRecord(List<TzGiftCardUseRecordDO> totalList, Map<String, List<StaticCommonItemVo>> giftCardGroupNameMap, Map<String, TzGiftCardGroupDO> giftCardGroupNames, String suffer) {
        Map<Long, TzGiftCardUseRecordDO> dataMap = new HashMap<>();
        if (CollUtil.isNotEmpty(totalList)) {
            dataMap = totalList.stream().collect(Collectors.toMap(TzGiftCardUseRecordDO::getGroupId, it -> it, (k1, k2) -> k1));
        }
        Map<Long, TzGiftCardUseRecordDO> finalDataMap = dataMap;
        giftCardGroupNameMap.forEach((key, val) -> {
            TzGiftCardGroupDO giftCardGroup = giftCardGroupNames.get(key);
            Long id = null;
            if (null != giftCardGroup) {
                id = giftCardGroup.getId();
            }
            TzGiftCardUseRecordDO giftCard = finalDataMap.get(id);
            double totalAmount = null == giftCard || null == giftCard.getAmount() ? 0.0 : giftCard.getAmount().doubleValue();

            val.add(new StaticCommonItemVo(suffer + "金额", totalAmount));
        });
    }

    @Override
    public List<TzGiftCardDO> getGiftCardNames(List<Long> giftCardIdsAll) {
        return tzGiftCardMapper.selectList(new LambdaQueryWrapper<TzGiftCardDO>()
            .in(TzGiftCardDO::getGiftCardId, giftCardIdsAll)
            .select(TzGiftCardDO::getGiftCardId, TzGiftCardDO::getCardNo, TzGiftCardDO::getTotalAmount)
        );
    }


    @Override
    public void sendAlertSmsToAdminUnputon(String userId, String shopName, TzGiftCardDO giftCard, MtStore shopDetail, MtStaff mtStaff, String userMobile) {
        log.debug("sendAlertSmsToAdminUnputon: user={} shopName={} cardNo={} data={}", userId, shopName, null != giftCard ? giftCard.getCardNo() : "", userMobile);
        try {
            ConfigCardSetting configCardSetting = settingService.getConfigJsonObj((long) shopDetail.getId(), SettingTypeEnum.GIFG_CARD_SETTING.getKey(), SettingTypeEnum.GIFG_CARD_SETTING.getKey(), ConfigCardSetting.class);
            if (null != configCardSetting && StrUtil.isNotBlank(configCardSetting.getAdminMobiles())) {
                String[] mobiles = configCardSetting.getAdminMobiles().split(",");
                if (null != mobiles && mobiles.length > 0) {
                    for (String mobile : mobiles) {
                        List<String> mobileList = new ArrayList<>();
                        mobileList.add(mobile);
                        Map<String, String> params = new HashMap<>();
                        params.put("cardNo", null != giftCard ? giftCard.getCardNo() + "" : "-");
                        params.put("zhuanyongFlag", null != giftCard && giftCard.getZhuanyongFlag() != null && giftCard.getZhuanyongFlag() == 1 ? "专用" : "非专用");
                        params.put("status", systemDictDataService.getDictLabel("tz_gift_card_puton_status", (null != giftCard ? giftCard.getPutonStatus() : -1) + "", "未知"));
                        params.put("shopName", shopName);
                        params.put("shouYinYuanMobile", mtStaff.getMobile());
                        sendSmsService.sendSms(shopDetail.getMerchantId(), "gift-card-alert-shop-use", mobileList, params);
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    @Override
    public void sendAlertSmsToAdmin(double per, String userId, MtStore shopDetail) {
        log.debug("sendAlertSmsToAdmin: user={} data={}", userId, null != shopDetail ? shopDetail.getName() : "");
        try {
            ConfigCardSetting configCardSetting = settingService.getConfigJsonObj((long) shopDetail.getId(), SettingTypeEnum.GIFG_CARD_SETTING.getKey(), SettingTypeEnum.GIFG_CARD_SETTING.getKey(), ConfigCardSetting.class);
            if (null != configCardSetting && null != configCardSetting.getSafeAlterLine() && 0.0 < configCardSetting.getSafeAlterLine() && StrUtil.isNotBlank(configCardSetting.getAdminMobiles())) {
                if (per * 100 >= configCardSetting.getSafeAlterLine()) {
                    String[] mobiles = configCardSetting.getAdminMobiles().split(",");
                    if (null != mobiles && mobiles.length > 0) {
                        for (String mobile : mobiles) {
                            List<String> mobileList = new ArrayList<>();
                            mobileList.add(mobile);
                            Map<String, String> params = new HashMap<>();
                            params.put("name", shopDetail.getName());
                            sendSmsService.sendSms(shopDetail.getMerchantId(), "gift-card-alert-admin", mobileList, params);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    @Override
    public boolean checkUseFlag(Integer storeId, String type) {
        try {
            ConfigCardSetting configCardSetting = settingService.getConfigJsonObj((long) storeId, SettingTypeEnum.GIFG_CARD_SETTING.getKey(), SettingTypeEnum.GIFG_CARD_SETTING.getKey(), ConfigCardSetting.class);
            log.info("sysConf GIFG_CARD_SETTING={}", configCardSetting);
            if (null != configCardSetting) {
                if (null != configCardSetting.getUseTimeRange()) {
                    DateTime now = DateTime.now();
                    Date start = null;
                    Date end = null;
                    if (configCardSetting.getUseTimeRange().size() == 1) {
                        start = configCardSetting.getUseTimeRange().get(0);
                    }
                    if (configCardSetting.getUseTimeRange().size() == 2) {
                        start = configCardSetting.getUseTimeRange().get(0);
                        end = configCardSetting.getUseTimeRange().get(1);
                    }
                    if (null != start && new DateTime(start)
                        .setField(DateField.YEAR, now.getYear())
                        .setField(DateField.MONTH, now.getMonth())
                        .setField(DateField.DAY_OF_MONTH
                            , now.getDay()).isAfterOrEquals(now)) {
                        // 当前时间不能使用
                        return false;
                    }
                    if (null != end && new DateTime(end).setField(DateField.YEAR, now.getYear())
                        .setField(DateField.MONTH, now.getMonth())
                        .setField(DateField.DAY_OF_MONTH
                            , now.getDay()).isAfterOrEquals(now)) {
                        // 当前时间不能使用
                        return false;
                    }
                }
                if (null == configCardSetting.getUseLimit()) {
                    return false;
                }
                if (!configCardSetting.getUseLimit().contains(type)) {
                    return false;
                }
            }
        } catch (Exception e) {

        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String submitOrder(OfflineOrderParam orderParam, MtStaff staff, MtUser cachier, MtStore shopDetail) {
        Map<String, Object> params = new HashMap<>();

        Integer storeId = shopDetail.getId();

        TzGiftCardDO giftCard = tzGiftCardMapper.selectById(orderParam.getGiftCardId());

        if (null == giftCard) {
            throw new BusinessCheckException("参数错误，当前礼品卡不存在或者使用中");
        }
//        if (giftCard.getUseStatus() == null || giftCard.getUseStatus() != 0) {
//            throw new BusinessCheckException("礼品卡未使用");
//        }
        if (giftCard.getOverdueStatus() == 0 || giftCard.getEndTime().before(new Date())) {
            throw new BusinessCheckException("礼品卡已过期");
        }

//        String keySuf10 = giftCard.getCardNo() + "card";
//        if (check6SecCache.getIfPresent(keySuf10) != null) {
//            throw new BusinessCheckException("刷卡太频繁，请10s后再试");
//        } else {
//            check6SecCache.put(keySuf10, 1);
//        }
//
//        keySuf10 = "storeId" + shopDetail.getStoreId() + cachier.getUserId();
//        if (check6SecCache.getIfPresent(keySuf10) != null) {
//            throw new BusinessCheckException("刷卡太频繁，请10s后再试");
//        } else {
//            check6SecCache.put(keySuf10, 1);
//        }

        Binder.bindOn(giftCard, TzGiftCardDO::getGroup);

        if (giftCard.getZhuanyongFlag() != null && giftCard.getZhuanyongFlag() == 1) {
            TzGiftCardGroupDO groupIdObj = giftCard.getGroup();
            String groupName = "未知";
            if (null != groupIdObj) {
                groupName = groupIdObj.getName().trim();
            }
            log.info("zhuanyong card {} {} {} {} {}", groupName, shopDetail.getName(), giftCard.getCardNo(), giftCard.getGroupId(), shopDetail.getGiftCardGroupId());
            // 查询店铺
            if (!(null != giftCard.getGroupId()
                && shopDetail.getGiftCardGroupId() != null && shopDetail.getGiftCardGroupId().equals(giftCard.getGroupId())
            )) {
                log.warn("zhuanyong card shop name {} {}", groupName, shopDetail.getName());
                throw new BusinessCheckException("【" + groupName + "】专用卡");
            }
        }

        // 校验
//        if (StrUtil.isNotBlank(giftCard.getBindMobile())) {
//            if (StrUtil.isBlank(orderParam.getValidateCode())) {
//                throw new BusinessCheckException("请输入手机验证码");
//            } else {
//                boolean smsCheckFlag = smsLogService.checkValidCode(giftCard.getBindMobile(), orderParam.getValidateCode(), SmsType.VALID);
//                if (!smsCheckFlag) {
//                    throw new BusinessCheckException("请输入正确的手机验证码");
//                }
//            }
//        } else if (StrUtil.isBlank(giftCard.getBindMobile()) && giftCard.getGiftCardType() == 2) {
//            if (StrUtil.isBlank(orderParam.getCardPass())) {
//                throw new BusinessCheckException("请输入密码");
//            } else if (!desUtil.matchesWithIv(orderParam.getCardPass(), giftCard.getCardPass(), desUtil.genIv(giftCard.getSalt()))) {
//                throw new BusinessCheckException("卡密码错误");
//            }
//        }
        if (giftCard.getPutonStatus() == 2) {
            throw new BusinessCheckException("当前礼品卡已经禁用，请联络万悦客服");
        }

        if (giftCard.getPutonStatus() != 1) {
            sendAlertSmsToAdminUnputon(cachier.getId() + "", shopDetail != null ? shopDetail.getName() : "",
                giftCard, shopDetail, staff, cachier.getMobile());
            throw new BusinessCheckException("非法卡，请联络万悦客服");
        }

        // 创建订单
        MtUser user = mtUserMapper.selectById(giftCard.getUserId());
        if (user == null) {
            user = new MtUser();
            user.setId(0);
        }

        BigDecimal totalMoney = orderParam.getTotalMoney();
        // 单笔限制
        Double oneLimit = null;
        Double totalUsedShop = null;
        Double oneDayLimit = null;
        boolean limitFlag = false;
        ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting((long) shopDetail.getMerchantId(), (long) shopDetail.getId());
        if (null != configCardSetting) {
            oneLimit = configCardSetting.getOneLimit();
            totalUsedShop = configCardSetting.getTotalUsedShop();
            oneDayLimit = configCardSetting.getOneDayLimit();
            limitFlag = configCardSetting.isLimitFlag();
        }
        giftLog.info("submitOrder storeId={} cachierId={} oneLimit={} totalUsedShop={} oneDayLimit={} limitFlag={}",
            shopDetail.getId(), cachier.getId(), oneLimit, totalMoney, oneDayLimit, limitFlag);
        if (limitFlag) {
            throw new BusinessCheckException("今日礼品卡使用超限，请明天在来使用吧");
        }
        if (null == oneLimit || oneLimit <= 0.0) {
            throw new BusinessCheckException("商家未配置礼品卡限制，暂无法使用礼品卡");
        }
        // 计算金额
        BigDecimal reduceAmount = NumberUtil.sub(giftCard.getTotalAmount(), giftCard.getUseAmount());
        if (null == reduceAmount || reduceAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessCheckException("当前礼品卡无可用金额");
        }

        // 限制使用金额
        if (reduceAmount.doubleValue() > oneLimit) {
            reduceAmount = BigDecimal.valueOf((oneLimit < 0.0 ? 0.0 : oneLimit));
//            throw new BusinessCheckException("当前最多可以使用：" + (oneLimit < 0.0 ? 0.0 : oneLimit));
        }

        if (totalMoney.compareTo(reduceAmount) > 0) {
            throw new BusinessCheckException("支付失败，当前最多可以使用：" + reduceAmount);
        }
        if (totalMoney.doubleValue() > oneLimit) {
            throw new BusinessCheckException("支付失败，当前最多可以使用：" + oneLimit);
        }

        double oneDayLimitNow = tzGiftCardCacheService.cacheUpdateShopGiftCardTotalToday((long) shopDetail.getId(), Math.abs(totalMoney.doubleValue()));
        giftLog.info("submitOrder storeId={} cachierId={} oneDayLimit={} oneDayLimitNow={} totalMoney={}",
            shopDetail.getId(), cachier.getId(), oneDayLimit, oneDayLimitNow, totalMoney);
        if (oneDayLimit != null && oneDayLimitNow > oneDayLimit) {
            throw new BusinessCheckException("今日礼品卡使用超限，请明天在来使用吧");
        }


        // 当天收银员对同一张卡，只能消费一次
        String sysConfigLimit = settingService.getConfigString((long) storeId, "GIFTCARD_SHOP_CACHIER_CARDNO_LIMIT");
        if (null != sysConfigLimit && sysConfigLimit.equals("1")) {
            String keySuf = "" + storeId + cachier.getId() + giftCard.getCardNo();
            String cachierToday = tzGiftCardCacheService.cacheGetCachisherGiftCardToday(keySuf);
            if (null == cachierToday) {
                tzGiftCardCacheService.cacheSetIncCachisherGiftCardToday(keySuf);
            } else {
                //
                throw new BusinessCheckException("当天收银员对同一张卡，只能收款一次");
            }
        }

//        String giftcardCardnoLimit = settingService.getConfigString((long) storeId, "GIFTCARD_CARDNO_LIMIT");
//        if (null == giftcardCardnoLimit || giftcardCardnoLimit.equals("0")) {
//            String keySuf = giftCard.getCardNo() + "";
//            if (check2MinCache.getIfPresent(keySuf) != null) {
//                throw new BusinessCheckException("请2分钟后再刷卡");
//            } else {
//                check2MinCache.put(keySuf, 1);
//            }
//        }

        if (null != totalUsedShop && null != oneDayLimit
            && totalMoney.compareTo(reduceAmount) > 0) {
            sendAlertSmsToAdmin(NumberUtil.div(totalUsedShop + totalMoney.doubleValue(), totalUsedShop.doubleValue()), cachier.getId() + "", shopDetail);
        }

        BigDecimal leftAmount = reduceAmount;

        giftCard.setLeftAmount(leftAmount.setScale(2).toString());
        BigDecimal leftAmountNow = null;

        if (totalMoney.compareTo(reduceAmount) <= 0) {
            leftAmountNow = reduceAmount.subtract(totalMoney);
            reduceAmount = totalMoney;
        } else {
            leftAmountNow = BigDecimal.ZERO;
        }
        // 到店付

        // 更新礼品卡使用记录
        tzGiftCardMapper.update(new LambdaUpdateWrapper<TzGiftCardDO>()
            .eq(TzGiftCardDO::getGiftCardId, giftCard.getGiftCardId())
            .setSql("use_amount = use_amount + {0}", reduceAmount)
        );
        // 创建 礼品卡使用记录
        TzGiftCardUseRecordDO giftCardUseRecord = new TzGiftCardUseRecordDO();
        giftCardUseRecord.setGiftCardId(giftCard.getGiftCardId());
        giftCardUseRecord.setUserId(user.getId() + "");
        giftCardUseRecord.setStoreId((long) shopDetail.getId());
        giftCardUseRecord.setCashierId(cachier.getId() + "");
        giftCardUseRecord.setOrderNumber(IdUtil.fastSimpleUUID());
        giftCardUseRecord.setAmount(reduceAmount);
        giftCardUseRecord.setTotalAmount(totalMoney);
        giftCardUseRecord.setBeforeAmount(null != giftCard.getLeftAmount() ? leftAmount : BigDecimal.ZERO);
        giftCardUseRecord.setAfterAmount(leftAmountNow);
        giftCardUseRecord.setUseTime(new Date());
        if (null == orderParam.getType() || orderParam.getType() < 0) {
            giftCardUseRecord.setType(1);
        } else {
            giftCardUseRecord.setType(orderParam.getType());
        }
        giftCardUseRecord.setStatus(2);
        giftCardUseRecord.setUserType(0);
        giftCardUseRecord.setSettlementStatus(0);
        giftCardUseRecord.setRemark("小程序到店付礼品卡消费：" + (StringUtils.isBlank(orderParam.getRemarks()) ? "" : orderParam.getRemarks()));
        Integer merchantId = shopDetail.getMerchantId();
        giftCardUseRecord.setMerchantId((long) merchantId);
        MtMerchant mtMerchant = mtMerchantMapper.selectById(merchantId);
        giftCardUseRecord.setMerchantNo(mtMerchant.getNo());
        Long merchantIdGift = giftCard.getMerchantId();
        MtMerchant mtMerchantGift = mtMerchantMapper.selectById(merchantIdGift);
        giftCardUseRecord.setCardMerchantId(merchantIdGift.intValue());
        giftCardUseRecord.setCardMerchantNo(mtMerchantGift.getNo());
        giftCardUseRecordMapper.insert(giftCardUseRecord);

        return String.format("总金额：%s元\n礼品卡：%s元", totalMoney.setScale(2).toString(), reduceAmount.setScale(2).toString());
    }


    @Override
    public File qrCodeCreateBatch(TzGiftCardPageReqVO giftCard) throws IOException {
        List<TzGiftCardDO> giftCards = getGiftCardList(giftCard);
        if (CollUtil.isNotEmpty(giftCards)) {
            Set<Long> ids = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            tzGiftCardMapper.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                .set(TzGiftCardDO::getPutonStatus, 0)
                .set(TzGiftCardDO::getGenTime, new Date())
                .in(TzGiftCardDO::getGiftCardId, ids)
                .eq(TzGiftCardDO::getPutonStatus, -1)
            );
            String tmpDict = Paths.get(FileUtils.getTempDirectoryPath(), "giftCardQrcode" + System.currentTimeMillis()).toString();
            File temDictFile = new File(tmpDict);
            if (!temDictFile.exists()) {
                temDictFile.mkdirs();
            }
            // 底图
            BufferedImage picImage = null;
            picImage = ImageIO.read(this.getClass().getResourceAsStream("/qrcode_template_white.png"));
            // 二维码
            for (TzGiftCardDO gift : giftCards) {
                try {
                    byte[] bytes = QrCodeUtil.generatePng(giftCard.getUrlPrefix() + gift.getCardSn(), new QrConfig(430, 430));
                    /*try {
                        attachFileService.uploadFile(bytes, "giftCard/" + gift.getCardNo() + ".png");
                    } catch (Exception e1) {
                        log.error(e1.getMessage(), e1);
                    }*/
                    File tmpFile = new File(tmpDict + "/" + gift.getCardNo() + ".jpg");
                    BufferedImage couponImage = ImageIO.read(new ByteArrayInputStream(bytes));
                    BufferedImage modifyImage = GiftCardQrcodeHelper.mergeImage(picImage, ImgUtil.scale(couponImage, 185, 185), gift.getCardNo() + "");
                    ImageIO.write(modifyImage, "jpg", tmpFile);
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                }
            }
            return ZipUtil.zip(tmpDict);
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Throwable.class)
    public void doSetStoreManager(TzGiftCardPageReqVO giftCard, TAccount storeManager, TAccount updateUser) {
        giftCard.setPutonStatus(0);
        giftCard.setStoreManagerId(0L);
        List<TzGiftCardDO> giftCards = getGiftCardList(giftCard);
        if (CollUtil.isNotEmpty(giftCards)) {
            Set<Long> giftCardIds = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            TzGiftCardDO giftCardEntity = new TzGiftCardDO();
            giftCardEntity.setStoreManagerId((long) storeManager.getAcctId());
            giftCardEntity.setPutonStatus(6);
            giftCardEntity.setStoreManagerGetTime(new Date());
            giftCardEntity.setUpdateBy(updateUser.getAcctId() + "");
            tzGiftCardMapper.update(giftCardEntity, new LambdaUpdateWrapper<TzGiftCardDO>().in(TzGiftCardDO::getGiftCardId, giftCardIds));
        }
    }

    @Override
    @Transactional(rollbackFor = Throwable.class)
    public void doSetSellManager(TzGiftCardPageReqVO giftCard, TAccount sellManager, TAccount updateUser) {
        giftCard.setStoreManagerId((long) updateUser.getAcctId());
        giftCard.setStoreManagerStartNo(0L);
        giftCard.setPutonStatus(6);
        giftCard.setSellManagerId(0L);
        List<TzGiftCardDO> giftCards = getGiftCardList(giftCard);
        if (CollUtil.isNotEmpty(giftCards)) {
            Set<Long> giftCardIds = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            TzGiftCardDO giftCardEntity = new TzGiftCardDO();
            giftCardEntity.setStoreManagerId((long) sellManager.getAcctId());
            giftCardEntity.setPutonStatus(9);
            giftCardEntity.setSellManagerGetTime(new Date());
            giftCardEntity.setUpdateBy(updateUser.getAcctId() + "");
            tzGiftCardMapper.update(giftCardEntity, new LambdaUpdateWrapper<TzGiftCardDO>().in(TzGiftCardDO::getGiftCardId, giftCardIds));
        }
    }

    @Override
    @Transactional(rollbackFor = Throwable.class)
    public void doSellManagerSetOpened(TzGiftCardPageReqVO giftCard, TAccount updateUser) {
        giftCard.setSellManagerId((long) updateUser.getAcctId());
        giftCard.setStoreManagerStartNo(0L);
        giftCard.setSellManagerStartNo(0L);
        giftCard.setPutonStatus(9);
        List<TzGiftCardDO> giftCards = getGiftCardList(giftCard);
        if (CollUtil.isNotEmpty(giftCards)) {
            Set<Long> giftCardIds = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            TzGiftCardDO giftCardEntity = new TzGiftCardDO();
            giftCardEntity.setPutonStatus(1);
            giftCardEntity.setEnableTime(new Date());
            giftCardEntity.setUpdateBy(updateUser.getAcctId() + "");
            tzGiftCardMapper.update(giftCardEntity, new LambdaUpdateWrapper<TzGiftCardDO>().in(TzGiftCardDO::getGiftCardId, giftCardIds));
        }
    }


    @Override
    public void doSetZhuanyongFlag(TzGiftCardPageReqVO giftCard, Integer zhuanyongFlag, TAccount updateUser) {
        giftCard.setStoreManagerId((long) updateUser.getAcctId());
        giftCard.setPutonStatus(null);
        List<TzGiftCardDO> giftCards = getGiftCardList(giftCard);
        if (CollUtil.isNotEmpty(giftCards)) {
            Set<Long> giftCardIds = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            TzGiftCardDO giftCardEntity = new TzGiftCardDO();
            giftCardEntity.setZhuanyongFlag(zhuanyongFlag);
            giftCardEntity.setUpdateBy(updateUser.getAcctId() + "");
            tzGiftCardMapper.update(giftCardEntity, new LambdaUpdateWrapper<TzGiftCardDO>().in(TzGiftCardDO::getGiftCardId, giftCardIds));
        }
    }

    @Override
    public ShopGiftCardDataVo staticDataShop(Long cashierId, Integer storeId, Integer allTimeFlag, String dateStartToday) {
        return tzGiftCardMapper.staticDataShop(cashierId, storeId, allTimeFlag, dateStartToday);
    }

    @Override
    public void commissionSettlementHandle(DateTime start, int type) {
        MerchantContextHolder.setIgnore(true);
        StoreContextHolder.setIgnore(true);
        giftCardUseRecordMapper.update(new TzGiftCardUseRecordDO(),
            new LambdaUpdateWrapper<TzGiftCardUseRecordDO>()
                .eq(TzGiftCardUseRecordDO::getStatus, 2)
                .eq(TzGiftCardUseRecordDO::getSettlementStatus, 0)
                .le(TzGiftCardUseRecordDO::getUseTime, start.toString())
                .set(TzGiftCardUseRecordDO::getSettlementStatus, 1)
                .set(TzGiftCardUseRecordDO::getCaclDate, DateTime.now())
        );
    }

    @Override
    public void changeCouponStatus() {
        Date date = new Date();
        TzGiftCardDO giftCard = new TzGiftCardDO();
        giftCard.setOverdueStatus(0);
        tzGiftCardMapper.update(giftCard, new LambdaUpdateWrapper<TzGiftCardDO>().lt(TzGiftCardDO::getEndTime, date).eq(TzGiftCardDO::getOverdueStatus, 1));
    }


}
