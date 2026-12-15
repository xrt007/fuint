package com.fuint.module.backendApi.controller;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.common.service.SettingService;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingPageReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingRespVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingSaveReqVO;
import com.fuint.module.mt.controller.admin.setting.vo.MtSettingUpdateStatusReqVO;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtSetting;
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

@Api(tags = "全局设置管理-管理后台")
@RestController
@RequestMapping("/mt/setting")
@Validated
@Slf4j
@AllArgsConstructor
public class BackendSettingController {

    @Resource
    private SettingService settingService;

    @Resource
    private MtStoreMapper mtStoreMapper;

    @PostMapping("/create")
    @ApiOperation(value = "创建-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:create')")
    public CommonResult<Integer> createSetting(@Valid @RequestBody MtSettingSaveReqVO createReqVO) {
        Integer id = createReqVO.getId();
        if (null == createReqVO.getStoreId() || createReqVO.getStoreId() == 0) {
            createReqVO.setStoreId(0);
            if (null == createReqVO.getMerchantId()) {
                createReqVO.setMerchantId(0);
            }
        } else {
            Integer merchantIdByStoreId = mtStoreMapper.getMerchantIdByStoreId(createReqVO.getStoreId());
            createReqVO.setMerchantId(merchantIdByStoreId == null ? 0 : merchantIdByStoreId);
        }
        String name = createReqVO.getName();
        if (StrUtil.isBlank(name)) {
            createReqVO.setName(createReqVO.getType());
        }
        if (id != null && id > 0) {
            settingService.updateSetting(createReqVO);
            return success(id);
        } else {
            return success(settingService.createSetting(createReqVO));
        }
    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:update')")
    public CommonResult<Boolean> updateSetting(@Valid @RequestBody MtSettingSaveReqVO updateReqVO) {
        Integer id = updateReqVO.getId();
        if (null == updateReqVO.getStoreId() || updateReqVO.getStoreId() == 0) {
            updateReqVO.setStoreId(0);
            if (null == updateReqVO.getMerchantId()) {
                updateReqVO.setMerchantId(0);
            }
        } else {
            Integer merchantIdByStoreId = mtStoreMapper.getMerchantIdByStoreId(updateReqVO.getStoreId());
            updateReqVO.setMerchantId(merchantIdByStoreId == null ? 0 : merchantIdByStoreId);
        }
        String name = updateReqVO.getName();
        if (StrUtil.isBlank(name)) {
            updateReqVO.setName(updateReqVO.getType());
        }
        if (id != null && id > 0) {
            settingService.updateSetting(updateReqVO);
        } else {
            settingService.createSetting(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:update')")
    public CommonResult<Boolean> updateSettingStatus(@Valid @RequestBody MtSettingUpdateStatusReqVO updateReqVO) {
        settingService.updateSettingStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-全局设置", hidden = true)
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:delete')")
    public CommonResult<Boolean> deleteSetting(@RequestBody List<Integer> ids) {
        settingService.deleteSetting(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-全局设置", hidden = true)
    //@PreAuthorize("@ss.hasPermission('mt:setting:query')")
    public CommonResult<MtSettingRespVO> getSetting(MtSettingPageReqVO reqVO) {
        if (null == reqVO.getStoreId()) {
            reqVO.setStoreId(0);
            if (null == reqVO.getMerchantId()) {
                reqVO.setMerchantId(0);
            }
        } else {
            Integer merchantIdByStoreId = mtStoreMapper.getMerchantIdByStoreId(reqVO.getStoreId());
            reqVO.setMerchantId(merchantIdByStoreId);
        }
        MtSetting setting = settingService.getSetting(reqVO);
        return success(BeanUtils.toBean(setting, MtSettingRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:query')")
    public CommonResult<PageResult<MtSettingRespVO>> getSettingPage(@Valid MtSettingPageReqVO reqVO) {
        PageResult<MtSetting> pageResult = settingService.getSettingPage(reqVO);
        return success(BeanUtils.toBean(pageResult, MtSettingRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-全局设置", hidden = true)
    public CommonResult<PageResult<MtSettingRespVO>> getSettingPageSimple(@Valid MtSettingPageReqVO reqVO) {
        return getSettingPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:query')")
    public CommonResult<List<MtSettingRespVO>> getSettingList(@Valid MtSettingPageReqVO reqVO) {
        List<MtSetting> list = settingService.getSettingList(reqVO);
        return success(BeanUtils.toBean(list, MtSettingRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-全局设置", hidden = true)
    @PermitAll
    public CommonResult<List<MtSettingRespVO>> getSettingListSimple(@Valid MtSettingPageReqVO reqVO) {
        return getSettingList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-全局设置", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('mt:setting:export')")
    public void exportData(MtSettingPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MtSetting> list = settingService.getSettingList(reqVO);
        // 导出 Excel
        List<MtSettingRespVO> datas = BeanUtils.toBean(list, MtSettingRespVO.class);
        String fileName = "全局设置" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("全局设置", MtSettingRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-全局设置", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<MtSettingRespVO> datas = new ArrayList<>();
        String fileName = "全局设置模板.xlsx";
        try (ExcelExport ee = new ExcelExport("全局设置", MtSettingRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-全局设置", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:setting:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = settingService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
