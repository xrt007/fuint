package com.fuint.module.tz.controller.admin.giftcarduserecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.math.MathUtil;
import cn.hutool.core.util.NumberUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.alibaba.fastjson.JSON;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.*;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.module.tz.service.giftcarduserecord.TzGiftCardUseRecordService;
import com.fuint.repository.model.MtStaff;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.tz.mapper.giftcarduserecord.TzGiftCardUseRecordMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.fuint.repository.tz.vo.GiftCardUseRecordDetailVo;
import com.fuint.repository.tz.vo.GiftCardUseRecordShopDaysVo;
import com.fuint.utils.StringUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.tangzc.mpe.bind.Binder;
import com.tangzc.mpe.bind.Deeper;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "礼品卡使用记录管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardUseRecord")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardUseRecordController {

    @Resource
    private TzGiftCardUseRecordService tzGiftCardUseRecordService;

    @Resource
    private TzGiftCardUseRecordMapper tzGiftCardUseRecordMapper;

    @Resource
    private TzGiftCardCacheService tzGiftCardCacheService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡使用记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:create')")
    public CommonResult<Long> createGiftCardUseRecord(@Valid @RequestBody TzGiftCardUseRecordSaveReqVO createReqVO) {
        Long id = createReqVO.getGiftCardUseRecordId();
        if (id != null && id > 0) {
            tzGiftCardUseRecordService.updateGiftCardUseRecord(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardUseRecordService.createGiftCardUseRecord(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡使用记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:update')")
    public CommonResult<Boolean> updateGiftCardUseRecord(@Valid @RequestBody TzGiftCardUseRecordSaveReqVO updateReqVO) {
        Long id = updateReqVO.getGiftCardUseRecordId();
        if (id != null && id > 0) {
            tzGiftCardUseRecordService.updateGiftCardUseRecord(updateReqVO);
        } else {
            tzGiftCardUseRecordService.createGiftCardUseRecord(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡使用记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:update')")
    public CommonResult<Boolean> updateGiftCardUseRecordStatus(@Valid @RequestBody TzGiftCardUseRecordUpdateStatusReqVO updateReqVO) {
        tzGiftCardUseRecordService.updateGiftCardUseRecordStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡使用记录")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:delete')")
    public CommonResult<Boolean> deleteGiftCardUseRecord(@RequestBody List<Long> ids) {
        tzGiftCardUseRecordService.deleteGiftCardUseRecord(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡使用记录")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:query')")
    public CommonResult<TzGiftCardUseRecordRespVO> getGiftCardUseRecord(TzGiftCardUseRecordPageReqVO reqVO) {
        TzGiftCardUseRecordDO giftCardUseRecord = tzGiftCardUseRecordService.getGiftCardUseRecord(reqVO);
        return success(BeanUtils.toBean(giftCardUseRecord, TzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡使用记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:query')")
    public CommonResult<PageResult<TzGiftCardUseRecordRespVO>> getGiftCardUseRecordPage(@Valid TzGiftCardUseRecordPageReqVO reqVO) {
        PageResult<TzGiftCardUseRecordDO> pageResult = tzGiftCardUseRecordService.getGiftCardUseRecordPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡使用记录", hidden = true)
    public CommonResult<PageResult<TzGiftCardUseRecordRespVO>> getGiftCardUseRecordPageSimple(@Valid TzGiftCardUseRecordPageReqVO reqVO) {
        return getGiftCardUseRecordPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡使用记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:query')")
    public CommonResult<List<TzGiftCardUseRecordRespVO>> getGiftCardUseRecordList(@Valid TzGiftCardUseRecordPageReqVO reqVO) {
        List<TzGiftCardUseRecordDO> list = tzGiftCardUseRecordService.getGiftCardUseRecordList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡使用记录", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardUseRecordRespVO>> getGiftCardUseRecordListSimple(@Valid TzGiftCardUseRecordPageReqVO reqVO) {
        return getGiftCardUseRecordList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡使用记录", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:export')")
    public void exportData(TzGiftCardUseRecordPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardUseRecordDO> list = tzGiftCardUseRecordService.getGiftCardUseRecordList(reqVO);
        // 导出 Excel
        List<TzGiftCardUseRecordRespVO> datas = BeanUtils.toBean(list, TzGiftCardUseRecordRespVO.class);
        String fileName = "礼品卡使用记录" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡使用记录", TzGiftCardUseRecordRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡使用记录", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardUseRecordRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡使用记录模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡使用记录", TzGiftCardUseRecordRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-礼品卡使用记录", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecord:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardUseRecordService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

    /**
     * 每天统计数据
     * 每月统计数据
     */
    @PostMapping(value = "downloadStaticDataDateType")
    public void downloadStaticDataDateType(TzGiftCardUseRecordPageReqVO giftCardUseRecord, HttpServletResponse response) {
        List<TzGiftCardUseRecordDO> staticDataDateTypeList = tzGiftCardUseRecordService.getStaticDataDateType(giftCardUseRecord);
        List<TzGiftCardUseRecordRespVO> staticDataDateTypeListData = BeanUtils.toBean(staticDataDateTypeList, TzGiftCardUseRecordRespVO.class);
        String dataType = "按天";
        if (StringUtil.isNotBlank(giftCardUseRecord.getDateType()) && giftCardUseRecord.getDateType().equals(DateTypeEnum.month.toString())) {
            dataType = "按月";
        }
        String fileName = "礼品卡消费统计" + dataType + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        ExcelExport ee = new ExcelExport("礼品卡消费统计" + dataType, 2, TzGiftCardUseRecordRespVO.class);
        ee.setDataList(staticDataDateTypeListData).write(response, fileName);
    }

    /**
     * 每天统计数据
     * 每月统计数据
     */
    @RequestMapping(value = "getStaticDataDateType")
    public ResponseEntity<CommonResult<List<TzGiftCardUseRecordRespVO>>> getStaticDataDateType(TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        List<TzGiftCardUseRecordDO> staticDataDateTypeList = tzGiftCardUseRecordService.getStaticDataDateType(giftCardUseRecord);
        List<TzGiftCardUseRecordRespVO> staticDataDateTypeListData = BeanUtils.toBean(staticDataDateTypeList, TzGiftCardUseRecordRespVO.class);
        return ResponseEntity.ok(CommonResult.success(staticDataDateTypeListData));
    }


    /**
     * 修改礼品卡使用记录
     *
     * @param giftCardUseRecord 礼品卡使用记录
     * @return 是否修改成功
     */
    @PutMapping("/changeSettlementStatusBatch")
    @PreAuthorize("@pms.hasPermission('platform:giftCardUseRecord:update')")
    public ResponseEntity<Boolean> changeSettlementStatusBatch(@RequestBody @Valid TzGiftCardUseRecordPageReqVO giftCardUseRecord) {
        tzGiftCardUseRecordService.changeSettlementStatusBatch(giftCardUseRecord);
        return ResponseEntity.ok(true);
    }

    /**
     * 礼品卡商家结算
     */
    @PostMapping(value = "exportData")
    @PreAuthorize("@pms.hasPermission('platform:giftCardUseRecord:exportData')")
    public void exportData(TzGiftCardUseRecordPageReqVO giftCardUseRecord, HttpServletResponse response) {
        log.warn("礼品卡商家结算 {}", JSON.toJSONString(giftCardUseRecord));
        List<TzGiftCardUseRecordDO> giftCardUseRecords = null;

        giftCardUseRecords = tzGiftCardUseRecordService.exportCommonData(giftCardUseRecord);

        if (null == giftCardUseRecords) {
            giftCardUseRecords = new ArrayList<>();
        } else {
            Date now = new Date();
            for (TzGiftCardUseRecordDO tmp : giftCardUseRecords) {
                tmp.setCaclDate(now);
                tmp.setSettlementDateStart(giftCardUseRecord.getSettlementDateStart());
                tmp.setSettlementDateEnd(giftCardUseRecord.getSettlementDateEnd());
                Double pointDeduction = null;
                ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting(tmp.getMerchantId(), tmp.getStoreId());
                if (null != configCardSetting) {
                    pointDeduction = configCardSetting.getPointDeduction();
                }
                if (null == pointDeduction) {
                    pointDeduction = 0.0D;
                }
                tmp.setSettlementPointDeduction(BigDecimal.valueOf(pointDeduction));
                BigDecimal deductionMoney = tmp.getAmount().multiply(BigDecimal.valueOf(pointDeduction))
                        .setScale(4, RoundingMode.HALF_UP);
                tmp.setSettlementDeductionMoneyStr(deductionMoney.toString());
                tmp.setSettlementTotalAmountLeftStr(tmp.getAmount().subtract(deductionMoney)
                        .setScale(4, RoundingMode.HALF_UP).toString());
            }
        }

        try {
            if (giftCardUseRecord.getExportType() == 0) {
                String fileName = "礼品卡商家结算" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
                ExcelExport ee = new ExcelExport("礼品卡结算数据", TzGiftCardUseRecordDO.class);
                ee.setDataList(giftCardUseRecords).write(response, fileName);
            } else {
                String fileName = "礼品卡商家历史结算" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
                ExcelExport ee = new ExcelExport("礼品卡历史结算数据", 1, TzGiftCardUseRecordDO.class);
                ee.setDataList(giftCardUseRecords).write(response, fileName);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    /**
     * 礼品卡商家结算明细
     */
    @PostMapping(value = "exportDataDetail")
    @PreAuthorize("@pms.hasPermission('platform:giftCardUseRecord:exportDataDetail')")
    public void exportDataDetail(TzGiftCardUseRecordPageReqVO giftCardUseRecord, HttpServletResponse response) {
        log.warn("礼品卡商家结算明细 {}", JSON.toJSONString(giftCardUseRecord));
        List<TzGiftCardUseRecordDO> giftCardUseRecords = null;
        try {
            MPJLambdaWrapper<TzGiftCardUseRecordDO> query = QueryHelperMybatisPlus.buildJoinQuery(giftCardUseRecord, TzGiftCardUseRecordDO.class);
            Date[] enableTime = giftCardUseRecord.getEnableTime();
            Long groupId = giftCardUseRecord.getGroupId();
            Long giftCardNo = giftCardUseRecord.getGiftCardNo();
            query.leftJoin(TzGiftCardDO.class, TzGiftCardDO::getGiftCardId, TzGiftCardUseRecordDO::getGiftCardId);
            query.selectAs(TzGiftCardDO::getGroupId, "giftCard.groupId");
            query.selectAs(TzGiftCardDO::getGiftCardId, "giftCard.giftCardId");
            if (null != enableTime || null != giftCardNo || null != groupId) {
                query.selectAll(TzGiftCardUseRecordDO.class);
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
            giftCardUseRecords = tzGiftCardUseRecordMapper.selectJoinList(query);
            Binder.bindOn(giftCardUseRecords, TzGiftCardUseRecordDO::getCashier, TzGiftCardUseRecordDO::getUser);
            Binder.bindOn(Deeper.with(giftCardUseRecords).in(TzGiftCardUseRecordDO::getGiftCard), TzGiftCardDO::getGroup);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        List<GiftCardUseRecordDetailVo> resList = new ArrayList<>();
        if (null != giftCardUseRecords) {
            GiftCardUseRecordDetailVo tmpVo = null;
            for (TzGiftCardUseRecordDO tmp : giftCardUseRecords) {
                if (null == tmp.getUser()) {
                    tmp.setUser(new MtUser());
                    tmp.getUser().setName("一类用户");
                }
                if (null == tmp.getCashier()) {
                    tmp.setCashier(new MtStaff());
                    tmp.getCashier().setRealName("一类收银员");
                }
                tmpVo = BeanUtils.toBean(tmp, GiftCardUseRecordDetailVo.class);
                if (null != tmp.getGiftCard() && null != tmp.getGiftCard().getGroup()) {
                    // 查询分组
                    tmpVo.setCardGroupName(tmp.getGiftCard().getGroup().getName());
                }
                resList.add(tmpVo);
            }
        }

        String fileName = "礼品卡商家结算明细" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡结算数据明细", GiftCardUseRecordDetailVo.class)) {
            ee.setDataList(resList).write(response, fileName);
        }
    }

    /**
     * 礼品卡商家按天统计
     */
    @PostMapping(value = "giftCardShopDays")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:staticDownload')")
    public void giftCardShopDays(TzGiftCardUseRecordPageReqVO giftCard, HttpServletResponse response) {
        giftCard.setDateType("0");
        log.warn("礼品卡商家按天统计 {}", JSON.toJSONString(giftCard));
        List<GiftCardUseRecordShopDaysVo> giftCardUseRecordShopDaysVos = getGiftCardUseRecordShopVos(giftCard);

        String fileName = "礼品卡商家按天统计" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡商家按天统计", GiftCardUseRecordShopDaysVo.class)) {
            ee.setDataList(giftCardUseRecordShopDaysVos).write(response, fileName);
        }
    }

    /**
     * 礼品卡商家按月统计
     */
    @PostMapping(value = "giftCardShopMonths")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:staticDownload')")
    public void giftCardShopMonths(TzGiftCardUseRecordPageReqVO giftCard, HttpServletResponse response) {
        giftCard.setDateType("1");
        log.warn("礼品卡商家按月统计 {}", JSON.toJSONString(giftCard));
        List<GiftCardUseRecordShopDaysVo> giftCardUseRecordShopDaysVos = getGiftCardUseRecordShopVos(giftCard);

        String fileName = "礼品卡商家按月统计" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡商家按月统计", GiftCardUseRecordShopDaysVo.class)) {
            ee.setDataList(giftCardUseRecordShopDaysVos).write(response, fileName);
        }
    }

    private List<GiftCardUseRecordShopDaysVo> getGiftCardUseRecordShopVos(TzGiftCardUseRecordPageReqVO giftCard) {
        Map<String, GiftCardUseRecordShopDaysVo> giftCardUseRecordMap = new HashMap<>();
        List<TzGiftCardUseRecordDO> giftCardUseRecords;
        GiftCardUseRecordShopDaysVo tmp;
        giftCardUseRecords = tzGiftCardUseRecordService.exportCommonShopData(giftCard);

        if (CollUtil.isNotEmpty(giftCardUseRecords)) {
            Binder.bindOn(giftCardUseRecords, TzGiftCardUseRecordDO::getShop);
//            Binder.bindOn(Deeper.with(giftCardUseRecords).in(TzGiftCardUseRecordDO::getGiftCard), TzGiftCardDO::getGroup);
            for (TzGiftCardUseRecordDO giftCardUseRecord : giftCardUseRecords) {
                tmp = giftCardUseRecordMap.get(giftCardUseRecord.getUseTimeStr() + giftCardUseRecord.getStoreId());
                if (tmp == null) {
                    tmp = new GiftCardUseRecordShopDaysVo();
                    tmp.setUseTimeStr(giftCardUseRecord.getUseTimeStr());
                    tmp.setShop(giftCardUseRecord.getShop());
                    tmp.setSettlementDateStart(giftCard.getSettlementDateStart());
                    tmp.setSettlementDateEnd(giftCard.getSettlementDateEnd());
                    giftCardUseRecordMap.put(giftCardUseRecord.getUseTimeStr() + giftCardUseRecord.getStoreId(), tmp);
                }
                switch (giftCardUseRecord.getSettlementStatus()) {
                    case 0:
                        // 未入账
                        tmp.setAmountNotCount(giftCardUseRecord.getAmount() == null ? 0.0 : giftCardUseRecord.getAmount().doubleValue());
                        tmp.setTotalNumNotCount(giftCardUseRecord.getTotalNum() == null ? 0 : giftCardUseRecord.getTotalNum());

                        tmp.setAmount(NumberUtil.add(tmp.getAmount(), tmp.getAmountNotCount()));
                        tmp.setTotalNum(tmp.getTotalNum() + tmp.getTotalNumNotCount());
                        break;
                    case 1:
                        // 已入账
                        tmp.setAmountCount(giftCardUseRecord.getAmount() == null ? 0.0 : giftCardUseRecord.getAmount().doubleValue());
                        tmp.setTotalNumCount(giftCardUseRecord.getTotalNum() == null ? 0 : giftCardUseRecord.getTotalNum());

                        tmp.setAmount(NumberUtil.add(tmp.getAmount(), tmp.getAmountCount()));
                        tmp.setTotalNum(tmp.getTotalNum() + tmp.getTotalNumCount());
                        break;
                    case 2:
                        // 已结算
                        tmp.setAmountSettled(giftCardUseRecord.getAmount() == null ? 0.0 : giftCardUseRecord.getAmount().doubleValue());
                        tmp.setTotalNumSettled(giftCardUseRecord.getTotalNum() == null ? 0 : giftCardUseRecord.getTotalNum());

                        tmp.setAmount(NumberUtil.add(tmp.getAmount(), tmp.getAmountSettled()));
                        tmp.setTotalNum(tmp.getTotalNum() + tmp.getTotalNumSettled());
                        break;
                }
            }
        }

        return new ArrayList<>(giftCardUseRecordMap.values());
    }

}
