package com.fuint.module.tz.controller.admin.giftcardworkflow;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.service.AccountService;
import com.fuint.common.service.StoreService;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowRespVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.module.tz.service.giftcardworkflow.TzGiftCardWorkFlowService;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.model.giftcardworkflow.TzGiftCardWorkFlowDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "专用卡管理管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardWorkFlow")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardWorkFlowController {

    @Resource
    private TzGiftCardWorkFlowService tzGiftCardWorkFlowService;

    @Resource
    private TzGiftCardService tzGiftCardService;

    @Resource
    private TzGiftCardGroupMapper tzGiftCardGroupMapper;

    @Resource
    private AccountService sysUserService;

    @Resource
    private StoreService storeService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-专用卡管理")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:create')")
    public CommonResult<Long> createGiftCardWorkFlow(@Valid @RequestBody TzGiftCardWorkFlowSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardWorkFlowService.updateGiftCardWorkFlow(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardWorkFlowService.createGiftCardWorkFlow(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-专用卡管理")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:update')")
    public CommonResult<Boolean> updateGiftCardWorkFlow(@Valid @RequestBody TzGiftCardWorkFlowSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardWorkFlowService.updateGiftCardWorkFlow(updateReqVO);
        } else {
            tzGiftCardWorkFlowService.createGiftCardWorkFlow(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-专用卡管理")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:update')")
    public CommonResult<Boolean> updateGiftCardWorkFlowStatus(@Valid @RequestBody TzGiftCardWorkFlowUpdateStatusReqVO updateReqVO) {
        tzGiftCardWorkFlowService.updateGiftCardWorkFlowStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-专用卡管理")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:delete')")
    public CommonResult<Boolean> deleteGiftCardWorkFlow(@RequestBody List<Long> ids) {
        tzGiftCardWorkFlowService.deleteGiftCardWorkFlow(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-专用卡管理")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:query')")
    public CommonResult<TzGiftCardWorkFlowRespVO> getGiftCardWorkFlow(TzGiftCardWorkFlowPageReqVO reqVO) {
        TzGiftCardWorkFlowDO giftCardWorkFlow = tzGiftCardWorkFlowService.getGiftCardWorkFlow(reqVO);
        return success(BeanUtils.toBean(giftCardWorkFlow, TzGiftCardWorkFlowRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-专用卡管理")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:query')")
    public CommonResult<PageResult<TzGiftCardWorkFlowRespVO>> getGiftCardWorkFlowPage(@Valid TzGiftCardWorkFlowPageReqVO reqVO) {
        PageResult<TzGiftCardWorkFlowDO> pageResult = tzGiftCardWorkFlowService.getGiftCardWorkFlowPage(reqVO);
        setShopAndGiftCardData(pageResult.getList());
        return success(BeanUtils.toBean(pageResult, TzGiftCardWorkFlowRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-专用卡管理", hidden = true)
    public CommonResult<PageResult<TzGiftCardWorkFlowRespVO>> getGiftCardWorkFlowPageSimple(@Valid TzGiftCardWorkFlowPageReqVO reqVO) {
        return getGiftCardWorkFlowPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-专用卡管理")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:query')")
    public CommonResult<List<TzGiftCardWorkFlowRespVO>> getGiftCardWorkFlowList(@Valid TzGiftCardWorkFlowPageReqVO reqVO) {
        List<TzGiftCardWorkFlowDO> list = tzGiftCardWorkFlowService.getGiftCardWorkFlowList(reqVO);
        setShopAndGiftCardData(list);
        return success(BeanUtils.toBean(list, TzGiftCardWorkFlowRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-专用卡管理", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardWorkFlowRespVO>> getGiftCardWorkFlowListSimple(@Valid TzGiftCardWorkFlowPageReqVO reqVO) {
        return getGiftCardWorkFlowList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-专用卡管理", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:export')")
    public void exportData(TzGiftCardWorkFlowPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardWorkFlowDO> list = tzGiftCardWorkFlowService.getGiftCardWorkFlowList(reqVO);
        // 导出 Excel
        List<TzGiftCardWorkFlowRespVO> datas = BeanUtils.toBean(list, TzGiftCardWorkFlowRespVO.class);
        String fileName = "专用卡管理" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("专用卡管理", TzGiftCardWorkFlowRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-专用卡管理", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardWorkFlowRespVO> datas = new ArrayList<>();
        String fileName = "专用卡管理模板.xlsx";
        try (ExcelExport ee = new ExcelExport("专用卡管理", TzGiftCardWorkFlowRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-专用卡管理", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardWorkFlow:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardWorkFlowService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

    private void setShopAndGiftCardData(List<TzGiftCardWorkFlowDO> records) {
        if (CollUtil.isNotEmpty(records)) {
            List<Long> shopIdsAll = records.stream().map(it -> {
                String shopIdsStr = it.getShopIds();
                List<Long> shopIds = null;
                if (StrUtil.isNotBlank(shopIdsStr)) {
                    shopIds = JSON.parseArray(shopIdsStr, Long.class);
                    it.setShopIdList(shopIds);
                }
                return shopIds;
            }).filter(Objects::nonNull).flatMap(Collection::stream).distinct().collect(Collectors.toList());
            List<Long> giftCardIdsAll = records.stream().map(it -> {
                String gids = it.getGiftCardIds();
                List<Long> giftCardIds = StrUtil.isNotBlank(gids) ? JSON.parseArray(gids, Long.class) : new ArrayList<>();
                it.setGiftCardIdList(giftCardIds);
                return giftCardIds;
            }).filter(Objects::nonNull).flatMap(Collection::stream).distinct().collect(Collectors.toList());
            List<MtStore> shopNames = new ArrayList<>();
            List<TzGiftCardDO> giftCardNames = new ArrayList<>();
            if (CollUtil.isNotEmpty(shopIdsAll)) {
                shopNames = storeService.getShopNames(shopIdsAll);
            }
            if (CollUtil.isNotEmpty(giftCardIdsAll)) {
                giftCardNames = tzGiftCardService.getGiftCardNames(giftCardIdsAll);
            }
            List<MtStore> finalShopNames = shopNames;
            List<TzGiftCardDO> finalGiftCardNames = giftCardNames;
            for (TzGiftCardWorkFlowDO it : records) {
                List<Long> shopIds = it.getShopIdList();
                List<Long> giftCardIdList = it.getGiftCardIdList();
                String createBy = it.getCreateBy();
                if (StrUtil.isNotBlank(createBy) && StrUtil.isNumeric(createBy)) {
                    TAccount sysUser = sysUserService.getAccountInfoById(Integer.parseInt(createBy));
                    if (null != sysUser) {
                        it.setCreateBy(sysUser.getRealName() + "_" + sysUser.getAccountName());
                    }
                }
                Long groupId = it.getGroupId();
                if (null != groupId) {
                    TzGiftCardGroupDO giftCardGroup = tzGiftCardGroupMapper.selectById(groupId);
                    if (null != giftCardGroup) {
                        it.setGiftCardGroup(giftCardGroup);
                    }
                }
                if (null != shopIds) {
                    it.setShopList(finalShopNames.stream().filter(storeId -> shopIds.contains((long)storeId.getId())).collect(Collectors.toList()));
                }
                if (null != giftCardIdList) {
                    it.setGiftCardList(finalGiftCardNames.stream().filter(giftCardId -> giftCardIdList.contains(giftCardId.getGiftCardId())).collect(Collectors.toList()));
                }
            }
        }
    }

    @PostMapping("/submit")
    @ApiOperation(value = "提交审核", notes = "专用卡审核")
    public ResponseEntity<Object> submit(@RequestBody TzGiftCardWorkFlowSaveReqVO giftCardWorkFlow) {
        Long userId = TokenUtil.getLoginUserId();
        TzGiftCardDO params = giftCardWorkFlow.getParams();
        if (null == params || (null == params.getCardNoStart() && null == params.getCardNoEnd() && StrUtil.isBlank(params.getMerchantNo()))) {
            throw new RuntimeException("参数错误, 请输入查询参数！");
        }
        Integer type = giftCardWorkFlow.getType();
        List<TzGiftCardDO> list = tzGiftCardService.list(new LambdaQueryWrapper<TzGiftCardDO>()
                .ge(null != params.getCardNoStart(), TzGiftCardDO::getCardNo, params.getCardNoStart())
                .le(null != params.getCardNoEnd(), TzGiftCardDO::getCardNo, params.getCardNoEnd())
                .eq(StrUtil.isNotBlank(params.getMerchantNo()), TzGiftCardDO::getMerchantNo, params.getMerchantNo())
                .eq(TzGiftCardDO::getZhuanyongFlag, type)
        );
        if (CollUtil.isEmpty(list)) {
            throw new RuntimeException("当前没有符合条件的礼品卡,请重新输入条件查询！");
        }
        List<Long> shopIdList = giftCardWorkFlow.getShopIdList();
        if (CollUtil.isNotEmpty(shopIdList)) {
            giftCardWorkFlow.setShopIds(JSON.toJSONString(shopIdList));
        }
        giftCardWorkFlow.setGiftCardIds(JSON.toJSONString(list.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toList())));
        return ResponseEntity.ok(tzGiftCardWorkFlowService.createGiftCardWorkFlow(giftCardWorkFlow));
    }

    @PostMapping("/submitShenhe")
    @PreAuthorize("@pms.hasPermission('giftcard:giftCardWorkFlow:shenhe')")
    @ApiOperation(value = "审核", notes = "专用卡审核")
    public ResponseEntity<Object> submitShenhe(@RequestBody TzGiftCardWorkFlowSaveReqVO giftCardWorkFlow) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager(userId);
        if (!giftCardManager) {
            throw new RuntimeException("权限不足，无法审核！");
        }
        return ResponseEntity.ok(tzGiftCardWorkFlowService.submitShenhe(giftCardWorkFlow));
    }

}
