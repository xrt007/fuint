package com.fuint.module.tz.controller.admin.giftcardrecharge;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargePageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeRespVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcardrecharge.TzGiftCardRechargeService;
import com.fuint.repository.tz.model.giftcardrecharge.TzGiftCardRechargeDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

@Api(tags = "礼品卡充值记录管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardRecharge")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardRechargeController {

    @Resource
    private TzGiftCardRechargeService tzGiftCardRechargeService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡充值记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:create')")
    public CommonResult<Long> createGiftCardRecharge(@Valid @RequestBody TzGiftCardRechargeSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardRechargeService.updateGiftCardRecharge(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardRechargeService.createGiftCardRecharge(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡充值记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:update')")
    public CommonResult<Boolean> updateGiftCardRecharge(@Valid @RequestBody TzGiftCardRechargeSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardRechargeService.updateGiftCardRecharge(updateReqVO);
        } else {
            tzGiftCardRechargeService.createGiftCardRecharge(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡充值记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:update')")
    public CommonResult<Boolean> updateGiftCardRechargeStatus(@Valid @RequestBody TzGiftCardRechargeUpdateStatusReqVO updateReqVO) {
        tzGiftCardRechargeService.updateGiftCardRechargeStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡充值记录")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:delete')")
    public CommonResult<Boolean> deleteGiftCardRecharge(@RequestBody List<Long> ids) {
        tzGiftCardRechargeService.deleteGiftCardRecharge(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡充值记录")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:query')")
    public CommonResult<TzGiftCardRechargeRespVO> getGiftCardRecharge(TzGiftCardRechargePageReqVO reqVO) {
        TzGiftCardRechargeDO giftCardRecharge = tzGiftCardRechargeService.getGiftCardRecharge(reqVO);
        return success(BeanUtils.toBean(giftCardRecharge, TzGiftCardRechargeRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡充值记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:query')")
    public CommonResult<PageResult<TzGiftCardRechargeRespVO>> getGiftCardRechargePage(@Valid TzGiftCardRechargePageReqVO reqVO) {
        PageResult<TzGiftCardRechargeDO> pageResult = tzGiftCardRechargeService.getGiftCardRechargePage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardRechargeRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡充值记录", hidden = true)
    public CommonResult<PageResult<TzGiftCardRechargeRespVO>> getGiftCardRechargePageSimple(@Valid TzGiftCardRechargePageReqVO reqVO) {
        return getGiftCardRechargePage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡充值记录")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:query')")
    public CommonResult<List<TzGiftCardRechargeRespVO>> getGiftCardRechargeList(@Valid TzGiftCardRechargePageReqVO reqVO) {
        List<TzGiftCardRechargeDO> list = tzGiftCardRechargeService.getGiftCardRechargeList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardRechargeRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡充值记录", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardRechargeRespVO>> getGiftCardRechargeListSimple(@Valid TzGiftCardRechargePageReqVO reqVO) {
        return getGiftCardRechargeList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡充值记录", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:export')")
    public void exportData(TzGiftCardRechargePageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardRechargeDO> list = tzGiftCardRechargeService.getGiftCardRechargeList(reqVO);
        // 导出 Excel
        List<TzGiftCardRechargeRespVO> datas = BeanUtils.toBean(list, TzGiftCardRechargeRespVO.class);
        String fileName = "礼品卡充值记录" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡充值记录", TzGiftCardRechargeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡充值记录", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardRechargeRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡充值记录模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡充值记录", TzGiftCardRechargeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-礼品卡充值记录", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecharge:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardRechargeService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
