package com.fuint.module.tz.controller.admin.giftcardprod;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdRespVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcardprod.TzGiftCardProdService;
import com.fuint.repository.tz.model.giftcardprod.TzGiftCardProdDO;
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

@Api(tags = "礼品卡商品关联信息管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardProd")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardProdController {

    @Resource
    private TzGiftCardProdService tzGiftCardProdService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡商品关联信息")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:create')")
    public CommonResult<Long> createGiftCardProd(@Valid @RequestBody TzGiftCardProdSaveReqVO createReqVO) {
        Long id = createReqVO.getGiftCardProdId();
        if (id != null && id > 0) {
            tzGiftCardProdService.updateGiftCardProd(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardProdService.createGiftCardProd(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡商品关联信息")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:update')")
    public CommonResult<Boolean> updateGiftCardProd(@Valid @RequestBody TzGiftCardProdSaveReqVO updateReqVO) {
        Long id = updateReqVO.getGiftCardProdId();
        if (id != null && id > 0) {
            tzGiftCardProdService.updateGiftCardProd(updateReqVO);
        } else {
            tzGiftCardProdService.createGiftCardProd(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡商品关联信息")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:update')")
    public CommonResult<Boolean> updateGiftCardProdStatus(@Valid @RequestBody TzGiftCardProdUpdateStatusReqVO updateReqVO) {
        tzGiftCardProdService.updateGiftCardProdStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡商品关联信息")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:delete')")
    public CommonResult<Boolean> deleteGiftCardProd(@RequestBody List<Long> ids) {
        tzGiftCardProdService.deleteGiftCardProd(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡商品关联信息")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardProd:query')")
    public CommonResult<TzGiftCardProdRespVO> getGiftCardProd(TzGiftCardProdPageReqVO reqVO) {
        TzGiftCardProdDO giftCardProd = tzGiftCardProdService.getGiftCardProd(reqVO);
        return success(BeanUtils.toBean(giftCardProd, TzGiftCardProdRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡商品关联信息")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:query')")
    public CommonResult<PageResult<TzGiftCardProdRespVO>> getGiftCardProdPage(@Valid TzGiftCardProdPageReqVO reqVO) {
        PageResult<TzGiftCardProdDO> pageResult = tzGiftCardProdService.getGiftCardProdPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardProdRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡商品关联信息", hidden = true)
    public CommonResult<PageResult<TzGiftCardProdRespVO>> getGiftCardProdPageSimple(@Valid TzGiftCardProdPageReqVO reqVO) {
        return getGiftCardProdPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡商品关联信息")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:query')")
    public CommonResult<List<TzGiftCardProdRespVO>> getGiftCardProdList(@Valid TzGiftCardProdPageReqVO reqVO) {
        List<TzGiftCardProdDO> list = tzGiftCardProdService.getGiftCardProdList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardProdRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡商品关联信息", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardProdRespVO>> getGiftCardProdListSimple(@Valid TzGiftCardProdPageReqVO reqVO) {
        return getGiftCardProdList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡商品关联信息", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:export')")
    public void exportData(TzGiftCardProdPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardProdDO> list = tzGiftCardProdService.getGiftCardProdList(reqVO);
        // 导出 Excel
        List<TzGiftCardProdRespVO> datas = BeanUtils.toBean(list, TzGiftCardProdRespVO.class);
        String fileName = "礼品卡商品关联信息" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡商品关联信息", TzGiftCardProdRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡商品关联信息", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardProdRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡商品关联信息模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡商品关联信息", TzGiftCardProdRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-礼品卡商品关联信息", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardProd:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardProdService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
