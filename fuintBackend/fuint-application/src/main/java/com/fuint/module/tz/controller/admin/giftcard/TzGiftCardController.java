package com.fuint.module.tz.controller.admin.giftcard;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IORuntimeException;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import cn.iocoder.yudao.framework.common.exception.util.DesUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import cn.iocoder.yudao.framework.excel.core.excel.annotation.ExcelField;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.service.AccountService;
import com.fuint.common.service.SettingService;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.tz.api.GiftCardApi;
import com.fuint.module.tz.controller.admin.giftcard.vo.*;
import com.fuint.module.tz.service.giftcard.TzGiftCardService;
import com.fuint.repository.model.MtSetting;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.utils.StringUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "礼品卡管理-管理后台")
@RestController
@RequestMapping("/tz/giftCard")
@Validated
@Slf4j
public class TzGiftCardController {

    @Resource
    private TzGiftCardService tzGiftCardService;

    @Resource
    private GiftCardApi giftCardApi;

    @Resource
    private AccountService sysUserService;

    @Resource
    private SettingService settingService;

    @Value("${gift-card.url}")
    private String baseUrl;

    @Resource
    private DesUtil desUtil;

    @PostMapping("/create")
    @ApiOperation(value = "创建-礼品卡")
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:create')")
    public CommonResult<Long> createGiftCard(@Valid @RequestBody TzGiftCardSaveReqVO createReqVO) {
        Long id = createReqVO.getGiftCardId();
        if (id != null && id > 0) {
            tzGiftCardService.updateGiftCard(createReqVO);
            return success(id);
        } else {
            return success(tzGiftCardService.createGiftCard(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-礼品卡")
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:update')")
    public CommonResult<Boolean> updateGiftCard(@Valid @RequestBody TzGiftCardSaveReqVO updateReqVO) {
        Long id = updateReqVO.getGiftCardId();
        if (id != null && id > 0) {
            tzGiftCardService.updateGiftCard(updateReqVO);
        } else {
            tzGiftCardService.createGiftCard(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡")
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:update')")
    public CommonResult<Boolean> updateGiftCardStatus(@Valid @RequestBody TzGiftCardUpdateStatusReqVO updateReqVO) {
        tzGiftCardService.updateGiftCardStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-礼品卡")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:delete')")
    public CommonResult<Boolean> deleteGiftCard(@RequestBody List<Long> ids) {
        tzGiftCardService.deleteGiftCard(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡")
    //@PreAuthorize("@ss.hasPermission('tz:giftCard:query')")
    public CommonResult<TzGiftCardRespVO> getGiftCard(TzGiftCardPageReqVO reqVO) {
        TzGiftCardDO giftCard = tzGiftCardService.getGiftCard(reqVO);
        return success(BeanUtils.toBean(giftCard, TzGiftCardRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡")
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:query')")
    public CommonResult<PageResult<TzGiftCardRespVO>> getGiftCardPage(@Valid TzGiftCardPageReqVO reqVO) {
        PageResult<TzGiftCardDO> pageResult = tzGiftCardService.getGiftCardPage(reqVO);
        return success(BeanUtils.toBean(pageResult, TzGiftCardRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡", hidden = true)
    public CommonResult<PageResult<TzGiftCardRespVO>> getGiftCardPageSimple(@Valid TzGiftCardPageReqVO reqVO) {
        return getGiftCardPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡")
//    @PreAuthorize("@ss.hasPermission('tz:giftCard:query')")
    public CommonResult<List<TzGiftCardRespVO>> getGiftCardList(@Valid TzGiftCardPageReqVO reqVO) {
        List<TzGiftCardDO> list = tzGiftCardService.getGiftCardList(reqVO);
        return success(BeanUtils.toBean(list, TzGiftCardRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡", hidden = true)
    @PermitAll
    public CommonResult<List<TzGiftCardRespVO>> getGiftCardListSimple(@Valid TzGiftCardPageReqVO reqVO) {
        return getGiftCardList(reqVO);
    }


    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-礼品卡", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(TzGiftCardPageReqVO giftCard, HttpServletResponse response) {
        TzGiftCardDO empUser = new TzGiftCardDO();
        List<TzGiftCardDO> list = CollUtil.newArrayList(empUser);

        String titlePre = "礼品卡模板";
        if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 2) {
            // 积分卡有密码
            titlePre = "积分卡模板";
        } else if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 3) {
            // 会员卡
            titlePre = "会员卡模板";
        }
        String fileName = titlePre + ".xlsx";
        try (ExcelExport ee = new ExcelExport(titlePre, TzGiftCardRespVO.class, ExcelField.Type.IMPORT)) {
            ee.setDataList(list).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ResponseBody
    @PostMapping(value = "importData")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:import')")
    public ResponseEntity<String> importData(MultipartFile file, Integer giftCardType, Long mechantId) {
        try {
            return tzGiftCardService.importData(file, giftCardType, mechantId);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("posfull:" + ex.getMessage());
        }
    }

    /**
     * 每天统计数据
     * 每月统计数据
     */
    @PostMapping(value = "downloadStaticDataDateType")
    public void downloadStaticDataDateType(TzGiftCardPageReqVO cardPageReqVO, HttpServletResponse response) {
        // 增加数据权限
        Long userId = TokenUtil.getLoginUserId();
        giftCardApi.setDataScopeCondition(cardPageReqVO, userId);

        List<TzGiftCardDO> staticDataDateType = tzGiftCardService.getStaticDataDateType(cardPageReqVO);
        GiftCardDataTypeEnum giftCardDataTypeEnum = GiftCardDataTypeEnum.valueOf(cardPageReqVO.getDataType());
        String dataType = "";
        switch (giftCardDataTypeEnum) {
            case ruku:
                dataType = "入库";
                break;
            case chuku:
                dataType = "出库";
                break;
            case kaika:
                dataType = "开卡";
                break;
        }
        String fileName = "礼品卡统计" + dataType + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        ExcelExport ee = new ExcelExport("礼品卡统计" + dataType, 3, TzGiftCardRespVO.class);
        ee.setDataList(staticDataDateType).write(response, fileName);
    }

    /**
     * 每天统计数据
     * 每月统计数据
     */
    @RequestMapping(value = "getStaticDataDateType")
    public ResponseEntity<CommonResult<List<TzGiftCardRespVO>>> getStaticDataDateType(TzGiftCardPageReqVO giftCard) {
        // 增加数据权限
        Long userId = TokenUtil.getLoginUserId();
        giftCardApi.setDataScopeCondition(giftCard, userId);

        List<TzGiftCardDO> staticDataDateType = tzGiftCardService.getStaticDataDateType(giftCard);

        return ResponseEntity.ok(CommonResult.success(BeanUtils.toBean(staticDataDateType, TzGiftCardRespVO.class)));
    }

    /**
     * 统计
     *
     * @param giftCard 礼品卡
     * @return 统计结果
     */
    @PostMapping("/staticData")
    public ResponseEntity<CommonResult<GiftCardStaticVo>> getStaticData(TzGiftCardPageReqVO giftCard) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager(userId);
        giftCard.setRoleGiftCardManager(giftCardManager);
        giftCard.setRoleStoreManager(giftCardManager || sysUserService.isStoreManager(userId));
        giftCard.setRoleSellManager(giftCardManager || sysUserService.isSellManager(userId));
        giftCard.setCurrentUserId(userId);
        return ResponseEntity.ok(CommonResult.success(tzGiftCardService.getStaticData(giftCard, StrUtil.isNotBlank(giftCard.getStartDateStr()) ? DateUtil.parse(giftCard.getStartDateStr()) : null)));
    }

    /**
     * 统计
     *
     * @param giftCard 礼品卡
     * @return 统计结果
     */
    @PostMapping("/staticDataGroups")
    public ResponseEntity<CommonResult<GiftCardStaticVo>> staticDataGroups(TzGiftCardPageReqVO giftCard) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager((long) userId);
        giftCard.setRoleGiftCardManager(giftCardManager);
        giftCard.setRoleStoreManager(giftCardManager || sysUserService.isStoreManager((long)userId));
        giftCard.setRoleSellManager(giftCardManager || sysUserService.isSellManager((long)userId));
        giftCard.setCurrentUserId(userId);
        return ResponseEntity.ok(CommonResult.success(tzGiftCardService.getStaticDataGroups(giftCard)));
    }

    /**
     * 统计，按礼品卡状态和金额分类统计
     *
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @PostMapping("/staticDataPutonStatus")
    public ResponseEntity<CommonResult<Map<String, List<StaticCommonItemVo>>>> getStaticDataPutonStatus(TzGiftCardPageReqVO giftCard) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager((long) userId);
        giftCard.setRoleGiftCardManager(giftCardManager);
        giftCard.setRoleStoreManager(giftCardManager || sysUserService.isStoreManager((long)userId));
        giftCard.setRoleSellManager(giftCardManager || sysUserService.isSellManager((long)userId));
        giftCard.setCurrentUserId(userId);
        return ResponseEntity.ok(CommonResult.success(tzGiftCardService.getStaticDataPutonStatus(giftCard)));
    }

    /**
     * 礼品卡绑定用户
     *
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @ApiOperation("礼品卡绑定用户")
    @PutMapping("/bindUser")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:bind')")
    public ResponseEntity<Object> bindUser(@RequestBody TzGiftCardPageReqVO giftCard) {
        TzGiftCardDO giftCardP = tzGiftCardService.getById(giftCard.getGiftCardId());
        if (null == giftCardP) {
            return ResponseEntity.badRequest().body("礼品卡不存在");
        }
        if (giftCardP.getOverdueStatus() == 0) {
            return ResponseEntity.badRequest().body("礼品卡已过期，不能绑定用户");
        }
        TzGiftCardDO giftCardUpdate = new TzGiftCardDO();
        if (null == giftCard.getUserId()) {
            giftCardUpdate.setReceiveTime(null);
        } else {
            giftCardUpdate.setReceiveTime(DateTime.now());
        }
        tzGiftCardService.update(giftCardUpdate, new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getUserId, giftCard.getUserId())
            .set(TzGiftCardDO::getReceiveTime, giftCardUpdate.getReceiveTime())
            .eq(TzGiftCardDO::getGiftCardId, giftCard.getGiftCardId()));
        return ResponseEntity.ok(true);
    }


    /**
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @ApiOperation("批量启用/禁用礼品卡")
    @PutMapping("/enableBatch")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:enable')")
    public ResponseEntity<Object> enableBatch(@RequestBody TzGiftCardPageReqVO giftCard) {
        long count = tzGiftCardService.count(new LambdaQueryWrapper<TzGiftCardDO>()
            .eq(null != giftCard.getCardNo(), TzGiftCardDO::getCardNo, giftCard.getCardNo())
            .eq(null != giftCard.getPutonStatusUpdate(), TzGiftCardDO::getPutonStatus, giftCard.getPutonStatusUpdate())
            .ge(null != giftCard.getCardNoStart(), TzGiftCardDO::getCardNo, giftCard.getCardNoStart())
            .le(null != giftCard.getCardNoEnd(), TzGiftCardDO::getCardNo, giftCard.getCardNoEnd())
            .eq(null != giftCard.getSellChannel(), TzGiftCardDO::getSellChannel, giftCard.getSellChannel())
            .eq(null != giftCard.getTotalAmount(), TzGiftCardDO::getTotalAmount, giftCard.getTotalAmount())
            .eq(null != giftCard.getGroupId(), TzGiftCardDO::getGroupId, giftCard.getGroupId())
            .eq(null != giftCard.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, giftCard.getZhuanyongFlag())
            .eq(giftCard.getPutonStatus() == 1, TzGiftCardDO::getPutonStatus, 2)
            .eq(giftCard.getPutonStatus() == 2, TzGiftCardDO::getPutonStatus, 1)
            .like(StrUtil.isNotBlank(giftCard.getRealName()), TzGiftCardDO::getRealName, giftCard.getRealName())
            .like(StrUtil.isNotBlank(giftCard.getIdCard()), TzGiftCardDO::getIdCard, giftCard.getIdCard())
            .like(StrUtil.isNotBlank(giftCard.getBindMobile()), TzGiftCardDO::getBindMobile, giftCard.getBindMobile())
            .eq(StrUtil.isNotBlank(giftCard.getUserId()), TzGiftCardDO::getUserId, giftCard.getUserId())
        );
        if (count == 0) {
            return ResponseEntity.ok(true);
        }

        int shopBatchNumLimitInt = settingService.getConfigInteger("shop_batch_num_limit", "shop_batch_num_limit", 2000);
        if (count > shopBatchNumLimitInt) {
            return ResponseEntity.badRequest().body("批量操作单次操作卡数量不能超过" + shopBatchNumLimitInt + "个");
        }
        tzGiftCardService.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getPutonStatus, giftCard.getPutonStatus())
            .set(giftCard.getPutonStatus() == 1, TzGiftCardDO::getEnableTime, new Date())
            .eq(null != giftCard.getCardNo(), TzGiftCardDO::getCardNo, giftCard.getCardNo())
            .eq(null != giftCard.getPutonStatusUpdate(), TzGiftCardDO::getPutonStatus, giftCard.getPutonStatusUpdate())
            .ge(null != giftCard.getCardNoStart(), TzGiftCardDO::getCardNo, giftCard.getCardNoStart())
            .le(null != giftCard.getCardNoEnd(), TzGiftCardDO::getCardNo, giftCard.getCardNoEnd())
            .eq(null != giftCard.getSellChannel(), TzGiftCardDO::getSellChannel, giftCard.getSellChannel())
            .eq(null != giftCard.getTotalAmount(), TzGiftCardDO::getTotalAmount, giftCard.getTotalAmount())
            .eq(null != giftCard.getGroupId(), TzGiftCardDO::getGroupId, giftCard.getGroupId())
            .eq(null != giftCard.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, giftCard.getZhuanyongFlag())
            .eq(giftCard.getPutonStatus() == 1, TzGiftCardDO::getPutonStatus, 2)
            .eq(giftCard.getPutonStatus() == 2, TzGiftCardDO::getPutonStatus, 1)
            .like(StrUtil.isNotBlank(giftCard.getRealName()), TzGiftCardDO::getRealName, giftCard.getRealName())
            .like(StrUtil.isNotBlank(giftCard.getIdCard()), TzGiftCardDO::getIdCard, giftCard.getIdCard())
            .like(StrUtil.isNotBlank(giftCard.getBindMobile()), TzGiftCardDO::getBindMobile, giftCard.getBindMobile())
            .eq(StringUtil.isNotBlank(giftCard.getUserId()), TzGiftCardDO::getUserId, giftCard.getUserId())
        );
        return ResponseEntity.ok(true);
    }

    /**
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @ApiOperation("启用/禁用礼品卡")
    @PutMapping("/enable")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:enable')")
    public ResponseEntity<Object> enable(@RequestBody TzGiftCardDO giftCard) {
        TzGiftCardDO giftCardP = tzGiftCardService.getById(giftCard.getGiftCardId());
        if (null == giftCardP) {
            return ResponseEntity.badRequest().body("礼品卡不存在");
        }

        tzGiftCardService.update(giftCard, new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getPutonStatus, giftCard.getPutonStatus())
            .eq(TzGiftCardDO::getGiftCardId, giftCard.getGiftCardId())
            .eq(giftCard.getPutonStatus() == 1, TzGiftCardDO::getPutonStatus, 2)
            .eq(giftCard.getPutonStatus() == 2, TzGiftCardDO::getPutonStatus, 1))
        ;
        return ResponseEntity.ok(true);
    }

    @ApiOperation("礼品卡配置")
    @GetMapping("/settingGiftCard")
    public CommonResult<MtSetting> settingGiftCard(MtSetting setting) {
        MtSetting settingDb = settingService.querySettingByName(1, setting.getType(), setting.getName());
        if (settingDb == null) {
            settingDb = settingService.querySettingByName(0, setting.getType(), setting.getName());
        }
        return CommonResult.success(settingDb);
    }

    @ApiOperation("删除礼品卡")
    @DeleteMapping("/deleteBatch")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:delete')")
    public ResponseEntity<Boolean> removeBatch(@RequestBody List<Long> ids) {
        return ResponseEntity.ok(tzGiftCardService.removeByIds(ids));
    }


    /**
     * 导出数据
     */
    @RequestMapping(value = "exportData")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:export')")
    public void exportData(TzGiftCardPageReqVO giftCard, HttpServletResponse response) {
        List<TzGiftCardDO> giftCards = null;
        try {
            Long userId = TokenUtil.getLoginUserId();
            setDataScopeCondition(giftCard, userId);

            giftCards = tzGiftCardService.getGiftCardList(giftCard);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        if (null == giftCards) {
            giftCards = new ArrayList<>();
        } else {

        }

        String titlePre = "礼品卡";
        if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 2) {
            // 积分卡有密码
            titlePre = "积分卡";
        } else if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 3) {
            // 会员卡
            titlePre = "会员卡";
        }
        String fileName = titlePre + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport(titlePre + "数据", TzGiftCardRespVO.class)) {
            ee.setDataList(giftCards).write(response, fileName);
        }
    }

    private void setDataScopeCondition(TzGiftCardPageReqVO giftCard, Long userId) {
        boolean isGiftCardManager = sysUserService.isGiftCardManager(userId);
        if (!isGiftCardManager) {
            boolean isStoreManager = sysUserService.isStoreManager(userId);
            boolean isSellManager = sysUserService.isSellManager(userId);
            if (isStoreManager) {
                // 库管
                giftCard.setStoreManagerId(userId);
            } else if (isSellManager) {
                // 销售
                giftCard.setSellManagerId(userId);
            }
        }
    }


    /**
     * 礼品卡批量设置分组
     *
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @ApiOperation("礼品卡批量设置分组")
    @PutMapping("/batchSetGroup")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:setgroup')")
    public ResponseEntity<Object> batchSetGroup(@RequestBody TzGiftCardPageReqVO giftCard) {

        if (null == giftCard.getGroupIdNew() || giftCard.getGroupIdNew() <= 0) {
            return ResponseEntity.badRequest().body("请选择一个分组");
        }

        tzGiftCardService.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getGroupId, giftCard.getGroupIdNew())
            .eq(null != giftCard.getCardNo(), TzGiftCardDO::getCardNo, giftCard.getCardNo())
            .eq(null != giftCard.getPutonStatusUpdate(), TzGiftCardDO::getPutonStatus, giftCard.getPutonStatusUpdate())
            .ge(null != giftCard.getCardNoStart(), TzGiftCardDO::getCardNo, giftCard.getCardNoStart())
            .le(null != giftCard.getCardNoEnd(), TzGiftCardDO::getCardNo, giftCard.getCardNoEnd())
            .eq(null != giftCard.getSellChannel(), TzGiftCardDO::getSellChannel, giftCard.getSellChannel())
            .eq(null != giftCard.getTotalAmount(), TzGiftCardDO::getTotalAmount, giftCard.getTotalAmount())
            .eq(null != giftCard.getGroupId(), TzGiftCardDO::getGroupId, giftCard.getGroupId())
            .eq(null != giftCard.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, giftCard.getZhuanyongFlag())
            .like(StrUtil.isNotBlank(giftCard.getRealName()), TzGiftCardDO::getRealName, giftCard.getRealName())
            .like(StrUtil.isNotBlank(giftCard.getIdCard()), TzGiftCardDO::getIdCard, giftCard.getIdCard())
            .like(StrUtil.isNotBlank(giftCard.getBindMobile()), TzGiftCardDO::getBindMobile, giftCard.getBindMobile())
            .eq(StrUtil.isNotBlank(giftCard.getUserId()), TzGiftCardDO::getUserId, giftCard.getUserId())
        );
        return ResponseEntity.ok(true);
    }

    /**
     * 礼品卡批量设置实名
     *
     * @param giftCard 礼品卡
     * @return 是否修改成功
     */
    @ApiOperation("礼品卡批量设置实名")
    @PutMapping("/batchSetUserInfo")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:setuserinfo')")
    public ResponseEntity<Object> batchSetUserInfo(@RequestBody TzGiftCardPageReqVO giftCard) {
        tzGiftCardService.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getRealName, giftCard.getRealNameNew())
            .set(TzGiftCardDO::getIdCard, giftCard.getIdCardNew())
            .set(TzGiftCardDO::getBindMobile, giftCard.getBindMobileNew())
            .eq(null != giftCard.getCardNo(), TzGiftCardDO::getCardNo, giftCard.getCardNo())
            .eq(null != giftCard.getPutonStatusUpdate(), TzGiftCardDO::getPutonStatus, giftCard.getPutonStatusUpdate())
            .ge(null != giftCard.getCardNoStart(), TzGiftCardDO::getCardNo, giftCard.getCardNoStart())
            .le(null != giftCard.getCardNoEnd(), TzGiftCardDO::getCardNo, giftCard.getCardNoEnd())
            .eq(null != giftCard.getSellChannel(), TzGiftCardDO::getSellChannel, giftCard.getSellChannel())
            .eq(null != giftCard.getTotalAmount(), TzGiftCardDO::getTotalAmount, giftCard.getTotalAmount())
            .eq(null != giftCard.getGroupId(), TzGiftCardDO::getGroupId, giftCard.getGroupId())
            .eq(null != giftCard.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, giftCard.getZhuanyongFlag())
            .like(StrUtil.isNotBlank(giftCard.getRealName()), TzGiftCardDO::getRealName, giftCard.getRealName())
            .like(StrUtil.isNotBlank(giftCard.getIdCard()), TzGiftCardDO::getIdCard, giftCard.getIdCard())
            .like(StrUtil.isNotBlank(giftCard.getBindMobile()), TzGiftCardDO::getBindMobile, giftCard.getBindMobile())
            .eq(StrUtil.isNotBlank(giftCard.getUserId()), TzGiftCardDO::getUserId, giftCard.getUserId())
        );
        return ResponseEntity.ok(true);
    }


    /**
     * 导出数据
     */
    @RequestMapping(value = "downloadStaticGiftCard")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:export')")
    public void downloadStaticGiftCard(TzGiftCardPageReqVO giftCard, HttpServletResponse response) {
        Long userId = TokenUtil.getLoginUserId();
        boolean giftCardManager = sysUserService.isGiftCardManager((long) userId);
        giftCard.setRoleGiftCardManager(giftCardManager);
        giftCard.setRoleStoreManager(giftCardManager || sysUserService.isStoreManager((long)userId));
        giftCard.setRoleSellManager(giftCardManager || sysUserService.isSellManager((long)userId));
        GiftCardStaticVo giftCardStaticVo = tzGiftCardService.getStaticData(giftCard, StrUtil.isNotBlank(giftCard.getStartDateStr()) ? DateUtil.parse(giftCard.getStartDateStr()) : null);
        List<String> headers = new ArrayList<>();
        List<Double> datas = new ArrayList<>();
        if (null != giftCardStaticVo.getTotalAmounts()) {
            for (StaticCommonItemVo vo : giftCardStaticVo.getTotalAmounts()) {
                headers.add(vo.getTitle());
                datas.add(vo.getCount());
            }
        }
        if (null != giftCardStaticVo.getTotalAmountMoneyTypeGroups()) {
            for (StaticCommonItemVo vo : giftCardStaticVo.getTotalAmountMoneyTypeGroups()) {
                headers.add(vo.getTitle());
                datas.add(vo.getCount());
            }
        }

        String fileName = "礼品卡总统计" + DateUtils.getDate("yyyyMMddHHmmss") + ".xls";
        //通过工具类创建writer
        ExcelWriter writer = ExcelUtil.getWriter();
        Sheet sheet = writer.getSheet();
        int idx = 0;
        for (String t : headers) {
            sheet.setColumnWidth(idx++, 20 * 256);
        }
        // 待发货
        writer.merge(headers.size() - 1, "礼品卡总统计");
        writer.writeRow(headers);
        int row = 2;
        int col = 0;
        for (Double data : datas) {
            writer.writeCellValue(col++, row, data);
        }
        //response为HttpServletResponse对象
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        //test.xls是弹出下载对话框的文件名，不能为中文，中文请自行编码
        response.setHeader("Content-Disposition", "attachment;filename=" + URLUtil.encode(fileName));

        ServletOutputStream servletOutputStream = null;
        try {
            servletOutputStream = response.getOutputStream();
            writer.flush(servletOutputStream);
            servletOutputStream.flush();
        } catch (IORuntimeException | IOException e) {
            log.error(e.getMessage(), e);
        } finally {
            writer.close();
            try {
                if (servletOutputStream != null) {
                    servletOutputStream.close();
                }
            } catch (IOException e) {
                log.error(e.getMessage(), e);
            }
        }
    }

    /**
     * 导出数据
     */
    @RequestMapping(value = "qrCodeCreateExcel")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:qrdownload')")
    @Transactional(rollbackFor = Exception.class)
    public void qrCodeCreateExcel(TzGiftCardPageReqVO giftCard, HttpServletResponse response) {
        List<TzGiftCardDO> giftCards = null;
        try {
            giftCard.setPutonStatus(-1);
            giftCards = tzGiftCardService.getGiftCardList(giftCard);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        if (CollUtil.isEmpty(giftCards)) {
            giftCards = new ArrayList<>();
        } else {
            boolean typeFlag = null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 2;
            for (TzGiftCardDO tmp : giftCards) {
                tmp.setCardUrl(baseUrl + tmp.getCardSn());
                if (typeFlag) {
                    tmp.setCardPass(desUtil.decodeWithIv(tmp.getCardPass(), desUtil.genIv(tmp.getSalt())));
                }
            }
            Set<Long> ids = giftCards.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toSet());
            if (CollUtil.isNotEmpty(ids)) {
                tzGiftCardService.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                    .set(TzGiftCardDO::getPutonStatus, 0)
                    .set(TzGiftCardDO::getGenTime, new Date())
                    .in(TzGiftCardDO::getGiftCardId, ids)
                    .eq(TzGiftCardDO::getPutonStatus, -1)
                );
            }
        }

        if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 2) {
            // 积分卡有密码
            String fileName = "积分卡二维码" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
            try (ExcelExport ee = new ExcelExport("积分卡二维码数据", 2, TzGiftCardDO.class)) {
                ee.setDataList(giftCards).write(response, fileName);
            }
        } else if (null != giftCard.getGiftCardType() && giftCard.getGiftCardType() == 3) {
            // 会员卡
            String fileName = "会员卡二维码" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
            try (ExcelExport ee = new ExcelExport("会员卡二维码数据", 1, TzGiftCardDO.class)) {
                ee.setDataList(giftCards).write(response, fileName);
            }
        } else {
            String fileName = "礼品卡二维码" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
            try (ExcelExport ee = new ExcelExport("礼品卡二维码数据", 1, TzGiftCardDO.class)) {
                ee.setDataList(giftCards).write(response, fileName);
            }
        }

    }

    @RequestMapping("/qrCodeCreate")
    @ApiOperation(value = "礼品卡二维码", notes = "礼品卡二维码cardNo")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:qrdownload')")
    public ResponseEntity<FileSystemResource> qrCodeCreate(TzGiftCardPageReqVO giftCard) throws IOException {
        if (null == giftCard) {
            giftCard = new TzGiftCardPageReqVO();
        }
        giftCard.setUrlPrefix(baseUrl);
        File file = tzGiftCardService.qrCodeCreateBatch(giftCard);

        return ResponseEntity
            .ok()
            .contentLength(file.length())
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .header("Content-Disposition", "attachment; filename=" + file.getName())
            .body(new FileSystemResource(file));
    }

    /**
     * 设置真实姓名
     *
     * @param giftCard 礼品卡
     * @return 是否成功
     */
    @ApiOperation("设置会员卡真实姓名")
    @PostMapping("setRealName")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:save')")
    public ResponseEntity<String> setRealName(@RequestBody TzGiftCardDO giftCard) {
        if (null == giftCard.getGiftCardId() || StrUtil.isBlank(giftCard.getRealName()) || StrUtil.isBlank(giftCard.getIdCard())) {
            return ResponseEntity.badRequest().body("参数错误");
        }

        Long sysUserId = TokenUtil.getLoginUserId();
        giftCard.setCreateBy(sysUserId + "");
        giftCard.setUpdateBy(sysUserId + "");
        giftCard.setCreateDate(new Date());
        giftCard.setUpdateDate(giftCard.getCreateDate());

        tzGiftCardService.update(new LambdaUpdateWrapper<TzGiftCardDO>()
            .eq(TzGiftCardDO::getGiftCardId, giftCard.getGiftCardId())
            .set(TzGiftCardDO::getRealName, giftCard.getRealName())
            .set(StringUtil.isNotBlank(giftCard.getBindMobile()), TzGiftCardDO::getBindMobile, giftCard.getBindMobile())
            .set(TzGiftCardDO::getIdCard, giftCard.getIdCard())
        );
        return ResponseEntity.ok("设置成功");
    }

    @ApiOperation("设置库管")
    @PostMapping("doSetStoreManager")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:enable')")
    public ResponseEntity<String> doSetStoreManager(@RequestBody GiftCardQueryParams giftCardQueryParams) {
        if (null == giftCardQueryParams.getParams() || giftCardQueryParams.getStoreManagerId() == null || giftCardQueryParams.getStoreManagerId() <= 0) {
            return ResponseEntity.badRequest().body("参数错误");
        }

        Long sysUserId = TokenUtil.getLoginUserId();

        boolean isGiftCardManager = sysUserService.isGiftCardManager(sysUserId);
        if (!isGiftCardManager) {
            return ResponseEntity.badRequest().body("当前用户无权限");
        }

        TAccount sysUser = sysUserService.getById(giftCardQueryParams.getStoreManagerId());
        if (null == sysUser) {
            return ResponseEntity.badRequest().body("当前库管不存在");
        }
        if (sysUser.getAccountStatus() != 1) {
            return ResponseEntity.badRequest().body("当前库管已经禁用");
        }
        boolean isStoreManager = sysUserService.isStoreManager(giftCardQueryParams.getStoreManagerId());
        if (!isStoreManager) {
            return ResponseEntity.badRequest().body("当前用户不是库管");
        }

        tzGiftCardService.doSetStoreManager(giftCardQueryParams.getParams(), sysUser, sysUserService.getById(sysUserId));
        return ResponseEntity.ok("设置成功");
    }

    @ApiOperation("设置销售")
    @PostMapping("doSetSellManager")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:enable')")
    public ResponseEntity<String> doSetSellManager(@RequestBody GiftCardQueryParams giftCardQueryParams) {
        if (null == giftCardQueryParams.getParams() || giftCardQueryParams.getSellManagerId() == null || giftCardQueryParams.getSellManagerId() <= 0) {
            return ResponseEntity.badRequest().body("参数错误");
        }

        Long sysUserId = TokenUtil.getLoginUserId();

        boolean isGiftCardManager = sysUserService.isStoreManager(sysUserId);
        if (!isGiftCardManager) {
            return ResponseEntity.badRequest().body("当前用户无权限");
        }

        TAccount sysUser = sysUserService.getById(giftCardQueryParams.getSellManagerId());
        if (null == sysUser) {
            return ResponseEntity.badRequest().body("当前销售不存在");
        }
        if (sysUser.getAccountStatus() != 1) {
            return ResponseEntity.badRequest().body("当前销售已经禁用");
        }
        boolean isSellManager = sysUserService.isSellManager(giftCardQueryParams.getSellManagerId());
        if (!isSellManager) {
            return ResponseEntity.badRequest().body("当前用户不是销售");
        }

        tzGiftCardService.doSetSellManager(giftCardQueryParams.getParams(), sysUser, sysUserService.getById(sysUserId));
        return ResponseEntity.ok("设置成功");
    }

    @ApiOperation("设置专用非专用")
    @PostMapping("doSetZhuanyongFlag")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:setzhuanyong')")
    public ResponseEntity<String> doSetZhuanyongFlag(@RequestBody GiftCardQueryParams giftCardQueryParams) {

        Long sysUserId = TokenUtil.getLoginUserId();

//        boolean isGiftCardManager = sysUserService.isStoreManager(sysUserId);
//        if (!isGiftCardManager) {
//            return ResponseEntity.badRequest().body("当前用户无权限");
//        }

        tzGiftCardService.doSetZhuanyongFlag(giftCardQueryParams.getParams(), giftCardQueryParams.getZhuanyongFlag(), sysUserService.getById(sysUserId));
        return ResponseEntity.ok("设置成功");
    }

    @ApiOperation("设置已开卡")
    @PostMapping("doSellManagerSetOpened")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:enable')")
    public ResponseEntity<String> doSellManagerSetOpened(@RequestBody GiftCardQueryParams giftCardQueryParams) {
        if (null == giftCardQueryParams.getParams()) {
            return ResponseEntity.badRequest().body("参数错误");
        }

        Long sysUserId = TokenUtil.getLoginUserId();

        boolean isSellManager = sysUserService.isSellManager(sysUserId);
        if (!isSellManager) {
            return ResponseEntity.badRequest().body("当前用户无权限");
        }

        tzGiftCardService.doSellManagerSetOpened(giftCardQueryParams.getParams(), sysUserService.getById(sysUserId));
        return ResponseEntity.ok("设置成功");
    }

    @PutMapping("/recycling")
    @ApiOperation(value = "回收礼品卡信息", notes = "回收礼品卡信息")
    public ResponseEntity<Object> recycling(@RequestBody TzGiftCardDO giftCard) {
        AccountInfo userId = TokenUtil.getLoginUser();
        if (null == userId || null == giftCard || null == giftCard.getGiftCardId()) {
            return ResponseEntity.badRequest().body("用户登录失效或参数错误");
        }
        TzGiftCardDO giftCardQuery = tzGiftCardService.getGiftCard(giftCard.getGiftCardId());
        if (null == giftCardQuery) {
            return ResponseEntity.badRequest().body("卡号不存在，无法回收");
        }
        BigDecimal useAmount = giftCardQuery.getUseAmount();
        if (useAmount != null && useAmount.compareTo(BigDecimal.ZERO) > 0) {
            return ResponseEntity.badRequest().body("已消费，无法回收");
        }

        tzGiftCardService.update(new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getOverdueStatus, 1)
            .set(TzGiftCardDO::getPutonStatus, 0)
            .set(TzGiftCardDO::getStoreManager, 0L)
            .set(TzGiftCardDO::getSellManager, 0L)
            .set(TzGiftCardDO::getGroupId, 0L)
            .set(TzGiftCardDO::getRealName, "")
            .set(TzGiftCardDO::getIdCard, "")
            .set(TzGiftCardDO::getBindMobile, "")
            .set(TzGiftCardDO::getBindMobile, "")
            .set(TzGiftCardDO::getUseStatus, 0)
            .set(TzGiftCardDO::getStoreManagerGetTime, null)
            .set(TzGiftCardDO::getSellManagerGetTime, null)
            .set(TzGiftCardDO::getEnableTime, null)
            .set(TzGiftCardDO::getZhuanyongFlag, 0)
            .set(TzGiftCardDO::getHuishouDate, DateTime.now())
            .eq(TzGiftCardDO::getGiftCardId, giftCard.getGiftCardId()
            ));
        return ResponseEntity.ok(true);
    }

    @PutMapping("/recyclingBatch")
    @ApiOperation(value = "批量回收礼品卡信息", notes = "批量回收礼品卡信息")
    public ResponseEntity<Object> recyclingBatch(@RequestBody TzGiftCardPageReqVO giftCard) {
        AccountInfo loginUser = TokenUtil.getLoginUser();
        if (null == loginUser) {
            return ResponseEntity.badRequest().body("用户登录失效或参数错误");
        }
        List<TzGiftCardDO> giftCardList = tzGiftCardService.list(new LambdaQueryWrapper<TzGiftCardDO>()
            .eq(null != giftCard.getCardNo(), TzGiftCardDO::getCardNo, giftCard.getCardNo())
            .eq(null != giftCard.getPutonStatusUpdate(), TzGiftCardDO::getPutonStatus, giftCard.getPutonStatusUpdate())
            .ge(null != giftCard.getCardNoStart(), TzGiftCardDO::getCardNo, giftCard.getCardNoStart())
            .le(null != giftCard.getCardNoEnd(), TzGiftCardDO::getCardNo, giftCard.getCardNoEnd())
            .eq(null != giftCard.getSellChannel(), TzGiftCardDO::getSellChannel, giftCard.getSellChannel())
            .eq(null != giftCard.getTotalAmount(), TzGiftCardDO::getTotalAmount, giftCard.getTotalAmount())
            .eq(null != giftCard.getGroupId(), TzGiftCardDO::getGroupId, giftCard.getGroupId())
            .eq(null != giftCard.getZhuanyongFlag(), TzGiftCardDO::getZhuanyongFlag, giftCard.getZhuanyongFlag())
            .like(StrUtil.isNotBlank(giftCard.getRealNameLike()), TzGiftCardDO::getRealName, giftCard.getRealNameLike())
            .like(StrUtil.isNotBlank(giftCard.getIdCardLike()), TzGiftCardDO::getIdCard, giftCard.getIdCardLike())
            .like(StrUtil.isNotBlank(giftCard.getBindMobileLike()), TzGiftCardDO::getBindMobile, giftCard.getBindMobileLike())
            .eq(StrUtil.isNotBlank(giftCard.getUserId()), TzGiftCardDO::getUserId, giftCard.getUserId())
        );
        if (CollUtil.isEmpty(giftCardList)) {
            return ResponseEntity.badRequest().body("无数据，无法四收");
        }
        for (TzGiftCardDO card : giftCardList) {
            if (card.getUseAmount().compareTo(BigDecimal.ZERO) > 0 ) {
                return ResponseEntity.badRequest().body("已消费，无法回收");
            }
        }

        String shopBatchNumLimit = settingService.getConfigString((long) loginUser.getStoreId(), "shop_batch_num_limit", "50");
        int shopBatchNumLimitInt = NumberUtil.parseInt(shopBatchNumLimit);
        if (giftCardList.size() > shopBatchNumLimitInt) {
            return ResponseEntity.badRequest().body("批量操作单次操作卡数量不能超过" + shopBatchNumLimitInt + "个");
        }

        List<Long> giftCardIds = giftCardList.stream().map(TzGiftCardDO::getGiftCardId).collect(Collectors.toList());

        tzGiftCardService.update(new LambdaUpdateWrapper<TzGiftCardDO>()
            .set(TzGiftCardDO::getOverdueStatus, 1)
            .set(TzGiftCardDO::getPutonStatus, 0)
            .set(TzGiftCardDO::getStoreManager, 0L)
            .set(TzGiftCardDO::getSellManager, 0L)
            .set(TzGiftCardDO::getGroupId, 0L)
            .set(TzGiftCardDO::getRealName, "")
            .set(TzGiftCardDO::getIdCard, "")
            .set(TzGiftCardDO::getBindMobile, "")
            .set(TzGiftCardDO::getBindMobile, "")
            .set(TzGiftCardDO::getUseStatus, 0)
            .set(TzGiftCardDO::getStoreManagerGetTime, null)
            .set(TzGiftCardDO::getSellManagerGetTime, null)
            .set(TzGiftCardDO::getEnableTime, null)
            .set(TzGiftCardDO::getZhuanyongFlag, 0)
            .set(TzGiftCardDO::getHuishouDate, DateTime.now())

            .le(TzGiftCardDO::getUseAmount, 0)
            .in(TzGiftCardDO::getGiftCardId, giftCardIds)
        );
        return ResponseEntity.ok(true);
    }

}
