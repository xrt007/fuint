package com.fuint.module.system.controller.admin.dicttype;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypePageReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeRespVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeSaveReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeUpdateStatusReqVO;
import com.fuint.module.system.service.dicttype.SystemDictTypeService;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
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

@Api(tags = "字典类型管理-管理后台")
@RestController
@RequestMapping("/system/dictType")
@Validated
@Slf4j
@AllArgsConstructor
public class SystemDictTypeController {

    @Resource
    private SystemDictTypeService systemDictTypeService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-字典类型")
//    @PreAuthorize("@ss.hasPermission('system:dictType:create')")
    public CommonResult<Long> createDictType(@Valid @RequestBody SystemDictTypeSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            systemDictTypeService.updateDictType(createReqVO);
            return success(id);
        } else {
            return success(systemDictTypeService.createDictType(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-字典类型")
//    @PreAuthorize("@ss.hasPermission('system:dictType:update')")
    public CommonResult<Boolean> updateDictType(@Valid @RequestBody SystemDictTypeSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            systemDictTypeService.updateDictType(updateReqVO);
        } else {
            systemDictTypeService.createDictType(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-字典类型")
//    @PreAuthorize("@ss.hasPermission('system:dictType:update')")
    public CommonResult<Boolean> updateDictTypeStatus(@Valid @RequestBody SystemDictTypeUpdateStatusReqVO updateReqVO) {
        systemDictTypeService.updateDictTypeStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-字典类型")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('system:dictType:delete')")
    public CommonResult<Boolean> deleteDictType(@RequestBody List<Long> ids) {
        systemDictTypeService.deleteDictType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-字典类型")
    //@PreAuthorize("@ss.hasPermission('system:dictType:query')")
    public CommonResult<SystemDictTypeRespVO> getDictType(SystemDictTypePageReqVO reqVO) {
        SystemDictTypeDO dictType = systemDictTypeService.getDictType(reqVO);
        return success(BeanUtils.toBean(dictType, SystemDictTypeRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-字典类型")
//    @PreAuthorize("@ss.hasPermission('system:dictType:query')")
    public CommonResult<PageResult<SystemDictTypeRespVO>> getDictTypePage(@Valid SystemDictTypePageReqVO reqVO) {
        PageResult<SystemDictTypeDO> pageResult = systemDictTypeService.getDictTypePage(reqVO);
        return success(BeanUtils.toBean(pageResult, SystemDictTypeRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-字典类型", hidden = true)
    public CommonResult<PageResult<SystemDictTypeRespVO>> getDictTypePageSimple(@Valid SystemDictTypePageReqVO reqVO) {
        return getDictTypePage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-字典类型")
//    @PreAuthorize("@ss.hasPermission('system:dictType:query')")
    public CommonResult<List<SystemDictTypeRespVO>> getDictTypeList(@Valid SystemDictTypePageReqVO reqVO) {
        List<SystemDictTypeDO> list = systemDictTypeService.getDictTypeList(reqVO);
        return success(BeanUtils.toBean(list, SystemDictTypeRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-字典类型", hidden = true)
    @PermitAll
    public CommonResult<List<SystemDictTypeRespVO>> getDictTypeListSimple(@Valid SystemDictTypePageReqVO reqVO) {
        return getDictTypeList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-字典类型", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('system:dictType:export')")
    public void exportData(SystemDictTypePageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemDictTypeDO> list = systemDictTypeService.getDictTypeList(reqVO);
        // 导出 Excel
        List<SystemDictTypeRespVO> datas = BeanUtils.toBean(list, SystemDictTypeRespVO.class);
        String fileName = "字典类型" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("字典类型", SystemDictTypeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-字典类型", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<SystemDictTypeRespVO> datas = new ArrayList<>();
        String fileName = "字典类型模板.xlsx";
        try (ExcelExport ee = new ExcelExport("字典类型", SystemDictTypeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-字典类型", hidden = true)
//    @PreAuthorize("@ss.hasPermission('system:dictType:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = systemDictTypeService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
