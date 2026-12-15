package com.fuint.module.tz.controller.admin.giftcardgroup;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupRespVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcardgroup.TzGiftCardGroupService;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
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

@Api(tags = "礼品卡分组管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardGroup")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardGroupController {

    @Resource
    private TzGiftCardGroupService tzGiftCardGroupService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡分组")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:create')")
    public CommonResult<Long> createGiftCardGroup(@Valid @RequestBody TzGiftCardGroupSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardGroupService.updateGiftCardGroup(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardGroupService.createGiftCardGroup(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡分组")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:update')")
    public CommonResult<Boolean> updateGiftCardGroup(@Valid @RequestBody TzGiftCardGroupSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardGroupService.updateGiftCardGroup(updateReqVO);
        } else {
            tzGiftCardGroupService.createGiftCardGroup(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡分组")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:update')")
    public CommonResult<Boolean> updateGiftCardGroupStatus(@Valid @RequestBody TzGiftCardGroupUpdateStatusReqVO updateReqVO) {
        tzGiftCardGroupService.updateGiftCardGroupStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡分组")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:delete')")
    public CommonResult<Boolean> deleteGiftCardGroup(@RequestBody List<Long> ids) {
        tzGiftCardGroupService.deleteGiftCardGroup(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡分组")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardGroup:query')")
    public CommonResult<TzGiftCardGroupRespVO> getGiftCardGroup(TzGiftCardGroupPageReqVO reqVO) {
        TzGiftCardGroupDO giftCardGroup = tzGiftCardGroupService.getGiftCardGroup(reqVO);
        return success(BeanUtils.toBean(giftCardGroup, TzGiftCardGroupRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡分组")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:query')")
    public CommonResult<PageResult<TzGiftCardGroupRespVO>> getGiftCardGroupPage(@Valid TzGiftCardGroupPageReqVO reqVO) {
        PageResult<TzGiftCardGroupDO> pageResult = tzGiftCardGroupService.getGiftCardGroupPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardGroupRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡分组", hidden = true)
    public CommonResult<PageResult<TzGiftCardGroupRespVO>> getGiftCardGroupPageSimple(@Valid TzGiftCardGroupPageReqVO reqVO) {
        return getGiftCardGroupPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡分组")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:query')")
    public CommonResult<List<TzGiftCardGroupRespVO>> getGiftCardGroupList(@Valid TzGiftCardGroupPageReqVO reqVO) {
        List<TzGiftCardGroupDO> list = tzGiftCardGroupService.getGiftCardGroupList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardGroupRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡分组", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardGroupRespVO>> getGiftCardGroupListSimple(@Valid TzGiftCardGroupPageReqVO reqVO) {
        return getGiftCardGroupList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡分组", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:export')")
    public void exportData(TzGiftCardGroupPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardGroupDO> list = tzGiftCardGroupService.getGiftCardGroupList(reqVO);
        // 导出 Excel
        List<TzGiftCardGroupRespVO> datas = BeanUtils.toBean(list, TzGiftCardGroupRespVO.class);
        String fileName = "礼品卡分组" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡分组", TzGiftCardGroupRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡分组", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardGroupRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡分组模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡分组", TzGiftCardGroupRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-礼品卡分组", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardGroup:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardGroupService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
