package com.fuint.module.tz.controller.admin.shoppropdata;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataRespVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataUpdateStatusReqVO;
import com.fuint.module.tz.service.shoppropdata.TzShopPropDataService;
import com.fuint.repository.tz.model.shoppropdata.TzShopPropDataDO;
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

@Api(tags = "店铺属性内容管理-管理后台")
@RestController
@RequestMapping("/tz/shopPropData")
@Validated
@Slf4j
@AllArgsConstructor
public class TzShopPropDataController {

    @Resource
    private TzShopPropDataService tzShopPropDataService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:create')")
    public CommonResult<Long> createShopPropData(@Valid @RequestBody TzShopPropDataSaveReqVO createReqVO) {
        Long id = createReqVO.getPropId();
        if (id != null && id > 0) {
            tzShopPropDataService.updateShopPropData(createReqVO);
            return success(id);
        } else {
            return success(tzShopPropDataService.createShopPropData(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:update')")
    public CommonResult<Boolean> updateShopPropData(@Valid @RequestBody TzShopPropDataSaveReqVO updateReqVO) {
        Long id = updateReqVO.getPropId();
        if (id != null && id > 0) {
            tzShopPropDataService.updateShopPropData(updateReqVO);
        } else {
            tzShopPropDataService.createShopPropData(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:update')")
    public CommonResult<Boolean> updateShopPropDataStatus(@Valid @RequestBody TzShopPropDataUpdateStatusReqVO updateReqVO) {
        tzShopPropDataService.updateShopPropDataStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-店铺属性内容", hidden = true)
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:delete')")
    public CommonResult<Boolean> deleteShopPropData(@RequestBody List<Long> ids) {
        tzShopPropDataService.deleteShopPropData(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-店铺属性内容", hidden = true)
    //@PreAuthorize("@ss.hasPermission('tz:shopPropData:query')")
    public CommonResult<TzShopPropDataRespVO> getShopPropData(TzShopPropDataPageReqVO reqVO) {
        TzShopPropDataDO shopPropData = tzShopPropDataService.getShopPropData(reqVO);
        return success(BeanUtils.toBean(shopPropData, TzShopPropDataRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:query')")
    public CommonResult<PageResult<TzShopPropDataRespVO>> getShopPropDataPage(@Valid TzShopPropDataPageReqVO reqVO) {
        PageResult<TzShopPropDataDO> pageResult = tzShopPropDataService.getShopPropDataPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzShopPropDataRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-店铺属性内容", hidden = true)
    public CommonResult<PageResult<TzShopPropDataRespVO>> getShopPropDataPageSimple(@Valid TzShopPropDataPageReqVO reqVO) {
        return getShopPropDataPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:query')")
    public CommonResult<List<TzShopPropDataRespVO>> getShopPropDataList(@Valid TzShopPropDataPageReqVO reqVO) {
        List<TzShopPropDataDO> list = tzShopPropDataService.getShopPropDataList(reqVO);
        return success(BeanUtils.toBean(list, TzShopPropDataRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺属性内容", hidden = true)
    @PermitAll
    public CommonResult<List<TzShopPropDataRespVO>> getShopPropDataListSimple(@Valid TzShopPropDataPageReqVO reqVO) {
        return getShopPropDataList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-店铺属性内容", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:export')")
    public void exportData(TzShopPropDataPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzShopPropDataDO> list = tzShopPropDataService.getShopPropDataList(reqVO);
        // 导出 Excel
        List<TzShopPropDataRespVO> datas = BeanUtils.toBean(list, TzShopPropDataRespVO.class);
        String fileName = "店铺属性内容" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("店铺属性内容", TzShopPropDataRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-店铺属性内容", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzShopPropDataRespVO> datas = new ArrayList<>();
        String fileName = "店铺属性内容模板.xlsx";
        try (ExcelExport ee = new ExcelExport("店铺属性内容", TzShopPropDataRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-店铺属性内容", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropData:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzShopPropDataService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
