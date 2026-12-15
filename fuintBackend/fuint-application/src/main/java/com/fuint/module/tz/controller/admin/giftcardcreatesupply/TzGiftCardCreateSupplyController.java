package com.fuint.module.tz.controller.admin.giftcardcreatesupply;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.common.service.AccountService;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.*;
import com.fuint.module.tz.service.giftcardcreatesupply.TzGiftCardCreateSupplyService;
import com.fuint.repository.tz.model.giftcardcreatesupply.TzGiftCardCreateSupplyDO;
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

@Api(tags = "制卡申请管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardCreateSupply")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardCreateSupplyController {

    @Resource
    private TzGiftCardCreateSupplyService tzGiftCardCreateSupplyService;

    @Resource
    private AccountService sysUserService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-制卡申请")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:create')")
    public CommonResult<Long> createGiftCardCreateSupply(@Valid @RequestBody TzGiftCardCreateSupplySaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardCreateSupplyService.updateGiftCardCreateSupply(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardCreateSupplyService.createGiftCardCreateSupply(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-制卡申请")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:update')")
    public CommonResult<Boolean> updateGiftCardCreateSupply(@Valid @RequestBody TzGiftCardCreateSupplySaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardCreateSupplyService.updateGiftCardCreateSupply(updateReqVO);
        } else {
            tzGiftCardCreateSupplyService.createGiftCardCreateSupply(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-制卡申请")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:update')")
    public CommonResult<Boolean> updateGiftCardCreateSupplyStatus(@Valid @RequestBody TzGiftCardCreateSupplyUpdateStatusReqVO updateReqVO) {
        tzGiftCardCreateSupplyService.updateGiftCardCreateSupplyStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-制卡申请")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:delete')")
    public CommonResult<Boolean> deleteGiftCardCreateSupply(@RequestBody List<Long> ids) {
        tzGiftCardCreateSupplyService.deleteGiftCardCreateSupply(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-制卡申请")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:query')")
    public CommonResult<TzGiftCardCreateSupplyRespVO> getGiftCardCreateSupply(TzGiftCardCreateSupplyPageReqVO reqVO) {
        TzGiftCardCreateSupplyDO giftCardCreateSupply = tzGiftCardCreateSupplyService.getGiftCardCreateSupply(reqVO);
        return success(BeanUtils.toBean(giftCardCreateSupply, TzGiftCardCreateSupplyRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-制卡申请")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:query')")
    public CommonResult<PageResult<TzGiftCardCreateSupplyRespVO>> getGiftCardCreateSupplyPage(@Valid TzGiftCardCreateSupplyPageReqVO reqVO) {
        PageResult<TzGiftCardCreateSupplyDO> pageResult = tzGiftCardCreateSupplyService.getGiftCardCreateSupplyPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardCreateSupplyRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-制卡申请", hidden = true)
    public CommonResult<PageResult<TzGiftCardCreateSupplyRespVO>> getGiftCardCreateSupplyPageSimple(@Valid TzGiftCardCreateSupplyPageReqVO reqVO) {
        return getGiftCardCreateSupplyPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-制卡申请")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:query')")
    public CommonResult<List<TzGiftCardCreateSupplyRespVO>> getGiftCardCreateSupplyList(@Valid TzGiftCardCreateSupplyPageReqVO reqVO) {
        List<TzGiftCardCreateSupplyDO> list = tzGiftCardCreateSupplyService.getGiftCardCreateSupplyList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardCreateSupplyRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-制卡申请", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardCreateSupplyRespVO>> getGiftCardCreateSupplyListSimple(@Valid TzGiftCardCreateSupplyPageReqVO reqVO) {
        return getGiftCardCreateSupplyList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-制卡申请", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:export')")
    public void exportData(TzGiftCardCreateSupplyPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardCreateSupplyDO> list = tzGiftCardCreateSupplyService.getGiftCardCreateSupplyList(reqVO);
        // 导出 Excel
        List<TzGiftCardCreateSupplyRespVO> datas = BeanUtils.toBean(list, TzGiftCardCreateSupplyRespVO.class);
        String fileName = "制卡申请" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("制卡申请", TzGiftCardCreateSupplyRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-制卡申请", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardCreateSupplyRespVO> datas = new ArrayList<>();
        String fileName = "制卡申请模板.xlsx";
        try (ExcelExport ee = new ExcelExport("制卡申请", TzGiftCardCreateSupplyRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-制卡申请", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardCreateSupply:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardCreateSupplyService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

    @PostMapping("/submitShenhe")
    //@PreAuthorize("@ss.hasPermission('giftcard:tz-gift-card-create-supply:shenhe')")
    @ApiOperation(value = "审核", notes = "审核")
    public ResponseEntity<Object> submitShenhe(@RequestBody TzGiftCardCreateSupplyShenheReqVO supply) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager(userId);
        if (!giftCardManager) {
            throw new RuntimeException("权限不足，无法审核！");
        }
        return ResponseEntity.ok(tzGiftCardCreateSupplyService.submitShenhe(supply));
    }

}
