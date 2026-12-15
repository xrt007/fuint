package com.fuint.module.system.controller.admin.dictdata;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataPageReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataRespVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataSaveReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataUpdateStatusReqVO;
import com.fuint.module.system.service.dictdata.SystemDictDataService;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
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

@Api(tags = "字典数据管理-管理后台")
@RestController
@RequestMapping("/system/dictData")
@Validated
@Slf4j
@AllArgsConstructor
public class SystemDictDataController {

    @Resource
    private SystemDictDataService systemDictDataService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-字典数据")
//    @PreAuthorize("@ss.hasPermission('system:dictData:create')")
    public CommonResult<Long> createDictData(@Valid @RequestBody SystemDictDataSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            systemDictDataService.updateDictData(createReqVO);
            return success(id);
        } else {
            return success(systemDictDataService.createDictData(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-字典数据")
//    @PreAuthorize("@ss.hasPermission('system:dictData:update')")
    public CommonResult<Boolean> updateDictData(@Valid @RequestBody SystemDictDataSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            systemDictDataService.updateDictData(updateReqVO);
        } else {
            systemDictDataService.createDictData(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-字典数据")
//    @PreAuthorize("@ss.hasPermission('system:dictData:update')")
    public CommonResult<Boolean> updateDictDataStatus(@Valid @RequestBody SystemDictDataUpdateStatusReqVO updateReqVO) {
        systemDictDataService.updateDictDataStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-字典数据")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('system:dictData:delete')")
    public CommonResult<Boolean> deleteDictData(@RequestBody List<Long> ids) {
        systemDictDataService.deleteDictData(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-字典数据")
    //@PreAuthorize("@ss.hasPermission('system:dictData:query')")
    public CommonResult<SystemDictDataRespVO> getDictData(SystemDictDataPageReqVO reqVO) {
        SystemDictDataDO dictData = systemDictDataService.getDictData(reqVO);
        return success(BeanUtils.toBean(dictData, SystemDictDataRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-字典数据")
//    @PreAuthorize("@ss.hasPermission('system:dictData:query')")
    public CommonResult<PageResult<SystemDictDataRespVO>> getDictDataPage(@Valid SystemDictDataPageReqVO reqVO) {
        PageResult<SystemDictDataDO> pageResult = systemDictDataService.getDictDataPage(reqVO);
        return success(BeanUtils.toBean(pageResult, SystemDictDataRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-字典数据", hidden = true)
    public CommonResult<PageResult<SystemDictDataRespVO>> getDictDataPageSimple(@Valid SystemDictDataPageReqVO reqVO) {
        return getDictDataPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-字典数据")
//    @PreAuthorize("@ss.hasPermission('system:dictData:query')")
    public CommonResult<List<SystemDictDataRespVO>> getDictDataList(@Valid SystemDictDataPageReqVO reqVO) {
        List<SystemDictDataDO> list = systemDictDataService.getDictDataList(reqVO);
        return success(BeanUtils.toBean(list, SystemDictDataRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-字典数据", hidden = true)
    @PermitAll
    public CommonResult<List<SystemDictDataRespVO>> getDictDataListSimple(@Valid SystemDictDataPageReqVO reqVO) {
        return getDictDataList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-字典数据", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('system:dictData:export')")
    public void exportData(SystemDictDataPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemDictDataDO> list = systemDictDataService.getDictDataList(reqVO);
        // 导出 Excel
        List<SystemDictDataRespVO> datas = BeanUtils.toBean(list, SystemDictDataRespVO.class);
        String fileName = "字典数据" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("字典数据", SystemDictDataRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-字典数据", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<SystemDictDataRespVO> datas = new ArrayList<>();
        String fileName = "字典数据模板.xlsx";
        try (ExcelExport ee = new ExcelExport("字典数据", SystemDictDataRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-字典数据", hidden = true)
//    @PreAuthorize("@ss.hasPermission('system:dictData:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = systemDictDataService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
