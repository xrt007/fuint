package com.fuint.module.tz.controller.admin.shoppropbind;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindRespVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindUpdateStatusReqVO;
import com.fuint.module.tz.service.shoppropbind.TzShopPropBindService;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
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

@Api(tags = "商家属性绑定管理-管理后台")
@RestController
@RequestMapping("/tz/shopPropBind")
@Validated
@Slf4j
@AllArgsConstructor
public class TzShopPropBindController {

    @Resource
    private TzShopPropBindService tzShopPropBindService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:create')")
    public CommonResult<Long> createShopPropBind(@Valid @RequestBody TzShopPropBindSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzShopPropBindService.updateShopPropBind(createReqVO);
            return success(id);
        } else {
            return success(tzShopPropBindService.createShopPropBind(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:update')")
    public CommonResult<Boolean> updateShopPropBind(@Valid @RequestBody TzShopPropBindSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzShopPropBindService.updateShopPropBind(updateReqVO);
        } else {
            tzShopPropBindService.createShopPropBind(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:update')")
    public CommonResult<Boolean> updateShopPropBindStatus(@Valid @RequestBody TzShopPropBindUpdateStatusReqVO updateReqVO) {
        tzShopPropBindService.updateShopPropBindStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-商家属性绑定", hidden = true)
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:delete')")
    public CommonResult<Boolean> deleteShopPropBind(@RequestBody List<Long> ids) {
        tzShopPropBindService.deleteShopPropBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-商家属性绑定", hidden = true)
    //@PreAuthorize("@ss.hasPermission('tz:shopPropBind:query')")
    public CommonResult<TzShopPropBindRespVO> getShopPropBind(TzShopPropBindPageReqVO reqVO) {
        TzShopPropBindDO shopPropBind = tzShopPropBindService.getShopPropBind(reqVO);
        return success(BeanUtils.toBean(shopPropBind, TzShopPropBindRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:query')")
    public CommonResult<PageResult<TzShopPropBindRespVO>> getShopPropBindPage(@Valid TzShopPropBindPageReqVO reqVO) {
        PageResult<TzShopPropBindDO> pageResult = tzShopPropBindService.getShopPropBindPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzShopPropBindRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-商家属性绑定", hidden = true)
    public CommonResult<PageResult<TzShopPropBindRespVO>> getShopPropBindPageSimple(@Valid TzShopPropBindPageReqVO reqVO) {
        return getShopPropBindPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:query')")
    public CommonResult<List<TzShopPropBindRespVO>> getShopPropBindList(@Valid TzShopPropBindPageReqVO reqVO) {
        List<TzShopPropBindDO> list = tzShopPropBindService.getShopPropBindList(reqVO);
        return success(BeanUtils.toBean(list, TzShopPropBindRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-商家属性绑定", hidden = true)
    @PermitAll
    public CommonResult<List<TzShopPropBindRespVO>> getShopPropBindListSimple(@Valid TzShopPropBindPageReqVO reqVO) {
        return getShopPropBindList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-商家属性绑定", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:export')")
    public void exportData(TzShopPropBindPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzShopPropBindDO> list = tzShopPropBindService.getShopPropBindList(reqVO);
        // 导出 Excel
        List<TzShopPropBindRespVO> datas = BeanUtils.toBean(list, TzShopPropBindRespVO.class);
        String fileName = "商家属性绑定" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("商家属性绑定", TzShopPropBindRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-商家属性绑定", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzShopPropBindRespVO> datas = new ArrayList<>();
        String fileName = "商家属性绑定模板.xlsx";
        try (ExcelExport ee = new ExcelExport("商家属性绑定", TzShopPropBindRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-商家属性绑定", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:shopPropBind:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzShopPropBindService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
