package com.fuint.module.tz.controller.admin.giftcarduserecordpay;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import com.alibaba.excel.util.ListUtils;
import com.fuint.module.tz.controller.admin.giftcard.vo.GiftCardStaticVo;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.*;
import com.fuint.module.tz.service.giftcarduserecordpay.TzGiftCardUseRecordPayService;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "礼品卡付款记录管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardUseRecordPay")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardUseRecordPayController {

    @Resource
    private TzGiftCardUseRecordPayService tzGiftCardUseRecordPayService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡付款记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:create')")
    public CommonResult<Long> createGiftCardUseRecordPay(@Valid @RequestBody TzGiftCardUseRecordPaySaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardUseRecordPayService.updateGiftCardUseRecordPay(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardUseRecordPayService.createGiftCardUseRecordPay(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡付款记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:update')")
    public CommonResult<Boolean> updateGiftCardUseRecordPay(@Valid @RequestBody TzGiftCardUseRecordPaySaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardUseRecordPayService.updateGiftCardUseRecordPay(updateReqVO);
        } else {
            tzGiftCardUseRecordPayService.createGiftCardUseRecordPay(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡付款记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:update')")
    public CommonResult<Boolean> updateGiftCardUseRecordPayStatus(@Valid @RequestBody TzGiftCardUseRecordPayUpdateStatusReqVO updateReqVO) {
        tzGiftCardUseRecordPayService.updateGiftCardUseRecordPayStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡付款记录")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:delete')")
    public CommonResult<Boolean> deleteGiftCardUseRecordPay(@RequestBody List<Long> ids) {
        tzGiftCardUseRecordPayService.deleteGiftCardUseRecordPay(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡付款记录")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:query')")
    public CommonResult<TzGiftCardUseRecordPayRespVO> getGiftCardUseRecordPay(TzGiftCardUseRecordPayPageReqVO reqVO) {
        TzGiftCardUseRecordPayDO giftCardUseRecordPay = tzGiftCardUseRecordPayService.getGiftCardUseRecordPay(reqVO);
        return success(BeanUtils.toBean(giftCardUseRecordPay, TzGiftCardUseRecordPayRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡付款记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:query')")
    public CommonResult<PageResult<TzGiftCardUseRecordPayRespVO>> getGiftCardUseRecordPayPage(@Valid TzGiftCardUseRecordPayPageReqVO reqVO) {
        PageResult<TzGiftCardUseRecordPayDO> pageResult = tzGiftCardUseRecordPayService.getGiftCardUseRecordPayPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardUseRecordPayRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡付款记录", hidden = true)
    public CommonResult<PageResult<TzGiftCardUseRecordPayRespVO>> getGiftCardUseRecordPayPageSimple(@Valid TzGiftCardUseRecordPayPageReqVO reqVO) {
        return getGiftCardUseRecordPayPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡付款记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:query')")
    public CommonResult<List<TzGiftCardUseRecordPayRespVO>> getGiftCardUseRecordPayList(@Valid TzGiftCardUseRecordPayPageReqVO reqVO) {
        List<TzGiftCardUseRecordPayDO> list = tzGiftCardUseRecordPayService.getGiftCardUseRecordPayList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardUseRecordPayRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡付款记录", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardUseRecordPayRespVO>> getGiftCardUseRecordPayListSimple(@Valid TzGiftCardUseRecordPayPageReqVO reqVO) {
        return getGiftCardUseRecordPayList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡付款记录", hidden = true)
    @PostMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardUseRecordPay:export')")
    public void exportData(TzGiftCardUseRecordPayPageReqVO reqVO, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardUseRecordPayDO> list = tzGiftCardUseRecordPayService.getGiftCardUseRecordPayList(reqVO);
        // 导出 Excel
        List<TzGiftCardUseRecordPayRespVO> datas = BeanUtils.toBean(list, TzGiftCardUseRecordPayRespVO.class);
        String fileName = "礼品卡付款记录" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡付款记录", TzGiftCardUseRecordPayRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡付款记录", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardUseRecordPayRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡付款记录模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡付款记录", TzGiftCardUseRecordPayRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ResponseBody
    @PostMapping(value = "importData")
    @ApiOperation(value = "导入数据礼品卡付款记录-预留接口", notes = "导入数据礼品卡付款记录，预留接口需要自行实现")
    public ResponseEntity<String> importData(MultipartFile file, Integer statusNow) {
        try {
            return tzGiftCardUseRecordPayService.importData(file, statusNow);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("posfull:" + ex.getMessage());
        }
    }


    /**
     * 统计礼品卡付款记录
     *
     * @param giftCardUseRecordPay 礼品卡付款记录
     * @return 统计数据
     */
    @PostMapping("/staticData")
    @ApiOperation(value = "统计礼品卡付款记录-预留接口", notes = "统计礼品卡付款记录，预留接口需要自行实现")
    public ResponseEntity<CommonResult<GiftCardStaticVo>> getStaticData(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        return ResponseEntity.ok(CommonResult.success(tzGiftCardUseRecordPayService.getStaticData(giftCardUseRecordPay)));
    }


    @PostMapping(value = "exportWangyin")
    @ApiOperation(value = "导入网银付款", notes = "导出数据礼品卡付款记录，预留接口需要自行实现")
    public void exportWangyin(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay, HttpServletResponse response) {
        List<TzGiftCardUseRecordPayDO> giftCardUseRecordPays = null;
        try {
            giftCardUseRecordPays = tzGiftCardUseRecordPayService.getGiftCardUseRecordPayList(giftCardUseRecordPay);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

//        Map<String, String> lianhanghaoMap = new HashMap<>();
//        try {
//            ExcelImport lianhanghao = new ExcelImport("lianhanghao.xlsx", GiftCardUseRecordPayBaseController.class.getResourceAsStream("/lianhanghao.xlsx"), 2, GiftCardUseRecordPayWangyin.class);
//            List<GiftCardUseRecordPayWangyin> dataList = lianhanghao.getDataList(GiftCardUseRecordPayWangyin.class, 10);
//            lianhanghaoMap = dataList.stream().collect(Collectors.toMap(GiftCardUseRecordPayWangyin::getBankName, k-> k.getBankNo(), (k1, k2) -> k1));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }

        List<GiftCardUseRecordPayWangyin> dataList = BeanUtils.toBean(giftCardUseRecordPays, GiftCardUseRecordPayWangyin.class);
        int index = 1;
        for (GiftCardUseRecordPayWangyin it : dataList) {
//            it.setBankNo(lianhanghaoMap.get(it.getBankName()));
            String bankName = it.getBankName();
            it.setIndex(index++);
            it.setAccountType(bankName.contains("农商") ? 1 : 0);
        }

        String fileName = "礼品卡网银付款" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡网银付款", 2, GiftCardUseRecordPayWangyin.class)) {
            ee.setDataList(dataList).write(response, fileName);
        }
    }

    @ResponseBody
    @PostMapping(value = "useRecordPaySubmit")
    @ApiOperation(value = "设置已付款", notes = "设置已付款")
    public ResponseEntity<String> useRecordPaySubmit(@RequestBody TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        try {
            tzGiftCardUseRecordPayService.useRecordPaySubmit(giftCardUseRecordPay);
            return ResponseEntity.ok("true");
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @ResponseBody
    @PostMapping(value = "useRecordPayNotSubmit")
    @ApiOperation(value = "设置未付款", notes = "设置未付款")
    public ResponseEntity<String> useRecordPayNotSubmit(@RequestBody TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay) {
        try {
            tzGiftCardUseRecordPayService.useRecordPayNotSubmit(giftCardUseRecordPay);
            return ResponseEntity.ok("true");
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

}
