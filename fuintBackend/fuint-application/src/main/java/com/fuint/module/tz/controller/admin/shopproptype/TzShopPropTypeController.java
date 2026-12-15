package com.fuint.module.tz.controller.admin.shopproptype;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.shopproptype.vo.*;
import com.fuint.module.tz.service.shopproptype.TzShopPropTypeService;
import com.fuint.repository.tz.model.shopproptype.TzShopPropTypeDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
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

@Api(tags = "店铺属性管理-管理后台")
@RestController
@RequestMapping("/tz/shopPropType")
@Validated
@Slf4j
@AllArgsConstructor
public class TzShopPropTypeController {

    @Resource
    private TzShopPropTypeService tzShopPropTypeService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:create')")
    public CommonResult<Long> createShopPropType(@Valid @RequestBody TzShopPropTypeSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzShopPropTypeService.updateShopPropType(createReqVO);
            return success(id);
        } else {
            return success(tzShopPropTypeService.createShopPropType(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:update')")
    public CommonResult<Boolean> updateShopPropType(@Valid @RequestBody TzShopPropTypeSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzShopPropTypeService.updateShopPropType(updateReqVO);
        } else {
            tzShopPropTypeService.createShopPropType(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:update')")
    public CommonResult<Boolean> updateShopPropTypeStatus(@Valid @RequestBody TzShopPropTypeUpdateStatusReqVO updateReqVO) {
        tzShopPropTypeService.updateShopPropTypeStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-店铺属性", hidden = true)
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:delete')")
    public CommonResult<Boolean> deleteShopPropType(@RequestBody List<Long> ids) {
        tzShopPropTypeService.deleteShopPropType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-店铺属性", hidden = true)
    //@PreAuthorize("@ss.hasPermission('tz:shopPropType:query')")
    public CommonResult<TzShopPropTypeRespVO> getShopPropType(TzShopPropTypePageReqVO reqVO) {
        TzShopPropTypeDO shopPropType = tzShopPropTypeService.getShopPropType(reqVO);
        return success(BeanUtils.toBean(shopPropType, TzShopPropTypeRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:query')")
    public CommonResult<PageResult<TzShopPropTypeRespVO>> getShopPropTypePage(@Valid TzShopPropTypePageReqVO reqVO) {
        PageResult<TzShopPropTypeDO> pageResult = tzShopPropTypeService.getShopPropTypePage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzShopPropTypeRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-店铺属性", hidden = true)
    public CommonResult<PageResult<TzShopPropTypeRespVO>> getShopPropTypePageSimple(@Valid TzShopPropTypePageReqVO reqVO) {
        return getShopPropTypePage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:query')")
    public CommonResult<List<TzShopPropTypeRespVO>> getShopPropTypeList(@Valid TzShopPropTypePageReqVO reqVO) {
        List<TzShopPropTypeDO> list = tzShopPropTypeService.getShopPropTypeList(reqVO);
        return success(BeanUtils.toBean(list, TzShopPropTypeRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺属性", hidden = true)
    @PermitAll
    public CommonResult<List<TzShopPropTypeRespVO>> getShopPropTypeListSimple(@Valid TzShopPropTypePageReqVO reqVO) {
        return getShopPropTypeList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-店铺属性", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:export')")
    public void exportData(TzShopPropTypePageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzShopPropTypeDO> list = tzShopPropTypeService.getShopPropTypeList(reqVO);
        // 导出 Excel
        List<TzShopPropTypeRespVO> datas = BeanUtils.toBean(list, TzShopPropTypeRespVO.class);
        String fileName = "店铺属性" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("店铺属性", TzShopPropTypeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-店铺属性", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzShopPropTypeRespVO> datas = new ArrayList<>();
        String fileName = "店铺属性模板.xlsx";
        try (ExcelExport ee = new ExcelExport("店铺属性", TzShopPropTypeRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-店铺属性", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropType:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzShopPropTypeService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

    /**
     * 分页查询
     *
     * @param propType 属性类型
     * @return 分页数据
     */
    @GetMapping("/listByPropType")
    @ApiOperation(value = "获取属性信息", notes = "根据分类的pid获取属性")
    @ApiImplicitParam(name = "propType", value = "属性类型（为null或者空则查询所有）", required = true, dataType = "String")
    public ResponseEntity<List<ShopPropVo>> listByPropType(@RequestParam(value = "propType", required = false) String propType) {
        return ResponseEntity.ok(tzShopPropTypeService.listByPropType(propType));
    }

}
