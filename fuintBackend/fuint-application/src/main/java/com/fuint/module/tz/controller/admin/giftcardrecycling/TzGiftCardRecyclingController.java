package com.fuint.module.tz.controller.admin.giftcardrecycling;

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
import com.fuint.common.service.AccountService;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingRespVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.module.tz.service.giftcardrecycling.TzGiftCardRecyclingService;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardrecycling.TzGiftCardRecyclingDO;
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
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "礼品卡回收管理-管理后台")
@RestController
@RequestMapping("/tz/giftCardRecycling")
@Validated
@Slf4j
@AllArgsConstructor
public class TzGiftCardRecyclingController {

    @Resource
    private TzGiftCardRecyclingService tzGiftCardRecyclingService;

    @Resource
    private TzGiftCardService tzGiftCardService;

    @Resource
    private AccountService accountService;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡回收")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:create')")
    public CommonResult<Long> createGiftCardRecycling(@Valid @RequestBody TzGiftCardRecyclingSaveReqVO createReqVO) {
        Long id = createReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardRecyclingService.updateGiftCardRecycling(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardRecyclingService.createGiftCardRecycling(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡回收")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:update')")
    public CommonResult<Boolean> updateGiftCardRecycling(@Valid @RequestBody TzGiftCardRecyclingSaveReqVO updateReqVO) {
        Long id = updateReqVO.getId();
        if (id != null && id > 0) {
            tzGiftCardRecyclingService.updateGiftCardRecycling(updateReqVO);
        } else {
            tzGiftCardRecyclingService.createGiftCardRecycling(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡回收")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:update')")
    public CommonResult<Boolean> updateGiftCardRecyclingStatus(@Valid @RequestBody TzGiftCardRecyclingUpdateStatusReqVO updateReqVO) {
        tzGiftCardRecyclingService.updateGiftCardRecyclingStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡回收")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:delete')")
    public CommonResult<Boolean> deleteGiftCardRecycling(@RequestBody List<Long> ids) {
        tzGiftCardRecyclingService.deleteGiftCardRecycling(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡回收")
    //@PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:query')")
    public CommonResult<TzGiftCardRecyclingRespVO> getGiftCardRecycling(TzGiftCardRecyclingPageReqVO reqVO) {
        TzGiftCardRecyclingDO giftCardRecycling = tzGiftCardRecyclingService.getGiftCardRecycling(reqVO);
        return success(BeanUtils.toBean(giftCardRecycling, TzGiftCardRecyclingRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡回收")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:query')")
    public CommonResult<PageResult<TzGiftCardRecyclingRespVO>> getGiftCardRecyclingPage(@Valid TzGiftCardRecyclingPageReqVO reqVO) {
        PageResult<TzGiftCardRecyclingDO> pageResult = tzGiftCardRecyclingService.getGiftCardRecyclingPage(reqVO);
        setShopAndGiftCardData(pageResult.getList());
        return success(BeanUtils.toBean(pageResult, TzGiftCardRecyclingRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡回收", hidden = true)
    public CommonResult<PageResult<TzGiftCardRecyclingRespVO>> getGiftCardRecyclingPageSimple(@Valid TzGiftCardRecyclingPageReqVO reqVO) {
        return getGiftCardRecyclingPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡回收")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:query')")
    public CommonResult<List<TzGiftCardRecyclingRespVO>> getGiftCardRecyclingList(@Valid TzGiftCardRecyclingPageReqVO reqVO) {
        List<TzGiftCardRecyclingDO> list = tzGiftCardRecyclingService.getGiftCardRecyclingList(reqVO);
        setShopAndGiftCardData(list);
        return success(BeanUtils.toBean(list, TzGiftCardRecyclingRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡回收", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardRecyclingRespVO>> getGiftCardRecyclingListSimple(@Valid TzGiftCardRecyclingPageReqVO reqVO) {
        return getGiftCardRecyclingList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-礼品卡回收", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:export')")
    public void exportData(TzGiftCardRecyclingPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TzGiftCardRecyclingDO> list = tzGiftCardRecyclingService.getGiftCardRecyclingList(reqVO);
        // 导出 Excel
        List<TzGiftCardRecyclingRespVO> datas = BeanUtils.toBean(list, TzGiftCardRecyclingRespVO.class);
        String fileName = "礼品卡回收" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡回收", TzGiftCardRecyclingRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡回收", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<TzGiftCardRecyclingRespVO> datas = new ArrayList<>();
        String fileName = "礼品卡回收模板.xlsx";
        try (ExcelExport ee = new ExcelExport("礼品卡回收", TzGiftCardRecyclingRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-礼品卡回收", hidden = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCardRecycling:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = tzGiftCardRecyclingService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }


    private void setShopAndGiftCardData(List<TzGiftCardRecyclingDO> records) {
        if (CollUtil.isNotEmpty(records)) {

            List<Long> giftCardIdsAll = records.stream().map(it -> {
                String gids = it.getGiftCardIds();
                List<Long> giftCardIds = StrUtil.isNotBlank(gids) ? JSON.parseArray(gids, Long.class) : new ArrayList<>();
                it.setGiftCardIdList(giftCardIds);
                return giftCardIds;
            }).filter(it -> it != null).flatMap(it -> it.stream()).distinct().collect(Collectors.toList());
            List<TzGiftCardDO> giftCardNames = new ArrayList<>();

            if (CollUtil.isNotEmpty(giftCardIdsAll)) {
                giftCardNames = tzGiftCardService.getGiftCardNames(giftCardIdsAll);
            }
            List<TzGiftCardDO> finalGiftCardNames = giftCardNames;
            for (TzGiftCardRecyclingDO it : records) {
                List<Long> giftCardIdList = it.getGiftCardIdList();
                String createBy = it.getCreateBy();
                if (StrUtil.isNotBlank(createBy) && StrUtil.isNumeric(createBy)) {
                    TAccount sysUser = accountService.getById(Long.parseLong(createBy));
                    if (null != sysUser) {
                        it.setCreateBy(sysUser.getRealName() + "_" + sysUser.getAccountName());
                    }
                }
                if (null != giftCardIdList) {
                    it.setGiftCardList(finalGiftCardNames.stream().filter(giftCardId -> giftCardIdList.contains(giftCardId.getGiftCardId())).collect(Collectors.toList()));
                }
            }
        }
    }

    @PostMapping("/submit")
    @ApiOperation(value = "提交审核", notes = "礼品卡回收")
    public ResponseEntity<Object> submit(@RequestBody TzGiftCardRecyclingSaveReqVO giftCardWorkFlow) {
        Long userId = TokenUtil.getLoginUserId();
        TzGiftCardDO params = giftCardWorkFlow.getParams();
        if (null == params || (null == params.getCardNoStart() && null == params.getCardNoEnd() && StrUtil.isBlank(params.getMerchantNo()))) {
            throw new RuntimeException("参数错误, 请输入查询参数！");
        }
        List<TzGiftCardDO> list = tzGiftCardService.list(new LambdaQueryWrapper<TzGiftCardDO>()
                .ge(null != params.getCardNoStart(), TzGiftCardDO::getCardNo, params.getCardNoStart())
                .le(null != params.getCardNoEnd(), TzGiftCardDO::getCardNo, params.getCardNoEnd())
                .eq(StrUtil.isNotBlank(params.getMerchantNo()), TzGiftCardDO::getMerchantNo, params.getMerchantNo())
                .ge(TzGiftCardDO::getPutonStatus, 0)
        );
        if (CollUtil.isEmpty(list)) {
            throw new RuntimeException("当前没有符合条件的礼品卡,请重新输入条件查询！");
        }
        giftCardWorkFlow.setGiftCardIds(JSON.toJSONString(list.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toList())));
        return ResponseEntity.ok(tzGiftCardRecyclingService.createGiftCardRecycling(giftCardWorkFlow));
    }

    @PostMapping("/submitShenhe")
    @PreAuthorize("@pms.hasPermission('giftcard:giftCardRecycling:shenhe')")
    @ApiOperation(value = "审核", notes = "礼品卡回收")
    public ResponseEntity<Object> submitShenhe(@RequestBody TzGiftCardRecyclingSaveReqVO giftCardRecycling) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = accountService.isGiftCardManager(userId);
        if (!giftCardManager) {
            throw new RuntimeException("权限不足，无法审核！");
        }
        return ResponseEntity.ok(tzGiftCardRecyclingService.submitShenhe(giftCardRecycling));
    }

}
