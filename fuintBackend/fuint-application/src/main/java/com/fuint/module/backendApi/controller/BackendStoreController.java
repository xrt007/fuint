package com.fuint.module.backendApi.controller;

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
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fuint.common.Constants;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.dto.StoreDto;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.enums.YesOrNoEnum;
import com.fuint.common.service.MerchantService;
import com.fuint.common.service.SettingService;
import com.fuint.common.service.StoreService;
import com.fuint.common.util.CommonUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.mt.controller.admin.store.vo.MtStorePageReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreRespVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreSaveReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreUpdateStatusReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
import com.fuint.module.tz.service.giftcard.TzGiftCardCacheService;
import com.fuint.module.tz.service.giftcarduserecord.TzGiftCardUseRecordService;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.mapper.shoppropbind.TzShopPropBindMapper;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.fuint.utils.StringUtil;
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
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "店铺管理-管理后台")
@RestController
@AllArgsConstructor
@RequestMapping({"/backendApi/store", "/mt/store"})
@Validated
@Slf4j
public class BackendStoreController extends BaseController {

    @Resource
    private StoreService storeService;

    /**
     * 商户接口
     */
    private MerchantService merchantService;

    /**
     * 系统设置服务接口
     */
    private SettingService settingService;

    private TzShopPropBindMapper shopPropBindMapper;

    private TzGiftCardUseRecordService tzGiftCardUseRecordService;
    private TzGiftCardCacheService tzGiftCardCacheService;

    /**
     * 获取店铺列表
     *
     * @param request HttpServletRequest对象
     * @return 店铺列表
     */
    @ApiOperation(value = "获取店铺列表")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('store:list')")
    public ResponseObject list(HttpServletRequest request) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        Integer page = request.getParameter("page") == null ? Constants.PAGE_NUMBER : Integer.parseInt(request.getParameter("page"));
        Integer pageSize = request.getParameter("pageSize") == null ? Constants.PAGE_SIZE : Integer.parseInt(request.getParameter("pageSize"));

        String storeName = request.getParameter("name");
        String storeStatus = request.getParameter("status");

        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        PaginationRequest paginationRequest = new PaginationRequest();
        paginationRequest.setCurrentPage(page);
        paginationRequest.setPageSize(pageSize);

        Map<String, Object> params = new HashMap<>();
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            params.put("merchantId", accountInfo.getMerchantId());
        }
        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            params.put("storeId", accountInfo.getStoreId());
        }
        if (StringUtil.isNotEmpty(storeName)) {
            params.put("name", storeName);
        }
        if (StringUtil.isNotEmpty(storeStatus)) {
            params.put("status", storeStatus);
        }
        paginationRequest.setSearchParams(params);
        PaginationResponse<StoreDto> paginationResponse = storeService.queryStoreListByPagination(paginationRequest);

        Map<String, Object> param = new HashMap<>();
        param.put("status", StatusEnum.ENABLED.getKey());
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            param.put("merchantId", accountInfo.getMerchantId());
        }
        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            param.put("storeId", accountInfo.getStoreId());
        }
        List<MtMerchant> merchantList = merchantService.queryMerchantByParams(param);
        String imagePath = settingService.getUploadBasePath();

        Map<String, Object> result = new HashMap<>();
        result.put("paginationResponse", paginationResponse);
        result.put("merchantList", merchantList);
        result.put("imagePath", imagePath);

        return getSuccessResult(result);
    }

    /**
     * 搜索店铺
     */
    @ApiOperation(value = "搜索店铺")
    @RequestMapping(value = "/searchStore", method = RequestMethod.GET)
    @CrossOrigin
    public ResponseObject search(HttpServletRequest request) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        String merchantId = request.getParameter("merchantId") == null ? "" : request.getParameter("merchantId");
        String storeId = request.getParameter("id") == null ? "" : request.getParameter("id");
        String storeName = request.getParameter("name") == null ? "" : request.getParameter("name");

        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            storeId = accountInfo.getStoreId().toString();
        }

        Map<String, Object> paramsStore = new HashMap<>();
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            merchantId = accountInfo.getMerchantId().toString();
        }
        if (StringUtil.isNotEmpty(merchantId)) {
            paramsStore.put("merchantId", merchantId);
        }
        if (StringUtil.isNotEmpty(storeId)) {
            paramsStore.put("storeId", storeId);
        }
        if (StringUtil.isNotEmpty(storeName)) {
            paramsStore.put("name", storeName);
        }

        paramsStore.put("status", StatusEnum.ENABLED.getKey());
        List<MtStore> storeList = storeService.queryStoresByParams(paramsStore);
        Map<String, Object> result = new HashMap<>();
        result.put("storeList", storeList);

        return getSuccessResult(result);
    }

    /**
     * 更新店铺状态
     *
     * @param request
     * @return
     */
    @ApiOperation(value = "更新店铺状态")
    @RequestMapping(value = "/updateStatus", method = RequestMethod.POST)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('store:add')")
    public ResponseObject updateStatus(HttpServletRequest request, @RequestBody Map<String, Object> params) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        String status = params.get("status") != null ? params.get("status").toString() : StatusEnum.ENABLED.getKey();
        Integer storeId = params.get("storeId") == null ? 0 : Integer.parseInt(params.get("storeId").toString());

        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        String operator = accountInfo.getAccountName();
        storeService.updateStatus(storeId, operator, status);

        return getSuccessResult(true);
    }

    /**
     * 保存店铺
     *
     * @param request HttpServletRequest对象
     * @return
     */
    @ApiOperation(value = "保存店铺")
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('store:add')")
    public ResponseObject saveHandler(HttpServletRequest request, @RequestBody Map<String, Object> params) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        StoreDto storeInfo = new StoreDto();
        String storeId = params.get("id").toString();
        String storeName = CommonUtil.replaceXSS(params.get("name").toString());
        String contact = CommonUtil.replaceXSS(params.get("contact").toString());
        String phone = CommonUtil.replaceXSS(params.get("phone").toString());
        String description = params.get("description") == null ? "" : CommonUtil.replaceXSS(params.get("description").toString());
        String isDefault = params.get("isDefault") == null ? YesOrNoEnum.NO.getKey() : CommonUtil.replaceXSS(params.get("isDefault").toString());
        String address = params.get("address") == null ? "" : CommonUtil.replaceXSS(params.get("address").toString());
        String hours = params.get("hours") == null ? "" : CommonUtil.replaceXSS(params.get("hours").toString());
        String latitude = params.get("latitude") == null ? "" : CommonUtil.replaceXSS(params.get("latitude").toString());
        String longitude = params.get("longitude") == null ? "" : CommonUtil.replaceXSS(params.get("longitude").toString());
        String wxMchId = params.get("wxMchId") == null ? null : CommonUtil.replaceXSS(params.get("wxMchId").toString());
        String wxApiV2 = params.get("wxApiV2") == null ? null : CommonUtil.replaceXSS(params.get("wxApiV2").toString());
        String wxCertPath = params.get("wxCertPath") == null ? null : CommonUtil.replaceXSS(params.get("wxCertPath").toString());
        String alipayAppId = params.get("alipayAppId") == null ? null : CommonUtil.replaceXSS(params.get("alipayAppId").toString());
        String alipayPrivateKey = params.get("alipayPrivateKey") == null ? null : CommonUtil.replaceXSS(params.get("alipayPrivateKey").toString());
        String alipayPublicKey = params.get("alipayPublicKey") == null ? null : CommonUtil.replaceXSS(params.get("alipayPublicKey").toString());
        String logo = params.get("logo") == null ? "" : CommonUtil.replaceXSS(params.get("logo").toString());
        String license = params.get("license") == null ? "" : CommonUtil.replaceXSS(params.get("license").toString());
        String creditCode = params.get("creditCode") == null ? "" : CommonUtil.replaceXSS(params.get("creditCode").toString());
        String bankName = params.get("bankName") == null ? "" : CommonUtil.replaceXSS(params.get("bankName").toString());
        String bankCardName = params.get("bankCardName") == null ? "" : CommonUtil.replaceXSS(params.get("bankCardName").toString());
        String bankCardNo = params.get("bankCardNo") == null ? "" : CommonUtil.replaceXSS(params.get("bankCardNo").toString());
        String status = params.get("status") != null ? params.get("status").toString() : StatusEnum.ENABLED.getKey();
        String merchantId = params.get("merchantId").toString();

        if ((StringUtil.isEmpty(latitude) || StringUtil.isEmpty(longitude)) && StringUtil.isNotEmpty(address)) {
            Map<String, Object> latAndLng = CommonUtil.getLatAndLngByAddress(address);
            latitude = latAndLng.get("lat").toString();
            longitude = latAndLng.get("lng").toString();
        }

        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            if (StringUtil.isEmpty(storeId)) {
                return getFailureResult(201, "店铺帐号不能新增店铺，请使用商户帐号添加！");
            }
            storeId = accountInfo.getStoreId().toString();
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            merchantId = accountInfo.getMerchantId().toString();
        }

        storeInfo.setName(storeName);
        storeInfo.setLogo(logo);
        storeInfo.setContact(contact);
        storeInfo.setPhone(phone);
        storeInfo.setDescription(description);
        storeInfo.setIsDefault(isDefault);
        storeInfo.setAddress(address);
        storeInfo.setHours(hours);
        storeInfo.setLatitude(latitude);
        storeInfo.setLongitude(longitude);
        storeInfo.setStatus(status);
        storeInfo.setWxMchId(wxMchId);
        storeInfo.setWxApiV2(wxApiV2);
        storeInfo.setWxCertPath(wxCertPath);
        storeInfo.setLicense(license);
        storeInfo.setCreditCode(creditCode);
        storeInfo.setBankName(bankName);
        storeInfo.setBankCardName(bankCardName);
        storeInfo.setBankCardNo(bankCardNo);
        storeInfo.setAlipayAppId(alipayAppId);
        storeInfo.setAlipayPrivateKey(alipayPrivateKey);
        storeInfo.setAlipayPublicKey(alipayPublicKey);
        if (StringUtil.isNotEmpty(merchantId)) {
            storeInfo.setMerchantId(Integer.parseInt(merchantId));
        }
        if (StringUtil.isEmpty(storeName)) {
            return getFailureResult(201, "店铺名称不能为空");
        } else {
            if (!StringUtil.isNotEmpty(storeName)) {
                StoreDto storeDto = storeService.queryStoreByName(storeName);
                if (storeDto != null && storeDto.getName().equals(storeName) && !storeDto.getId().equals(storeId)) {
                    return getFailureResult(201, "该店铺名称已经存在");
                }
            }
        }

        // 修改店铺
        if (StringUtil.isNotEmpty(storeId)) {
            storeInfo.setId(Integer.parseInt(storeId));
        }

        String operator = accountInfo.getAccountName();
        storeInfo.setOperator(operator);
        storeService.saveStore(storeInfo);

        return getSuccessResult(true);
    }

    /**
     * 获取店铺详情
     *
     * @param id
     * @return
     */
    @ApiOperation(value = "获取店铺详情")
    @RequestMapping(value = "/info/{id}", method = RequestMethod.GET)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('store:list')")
    public ResponseObject getStoreInfo(HttpServletRequest request, @PathVariable("id") Integer id) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        StoreDto storeInfo = storeService.queryStoreDtoById(id);

        Map<String, Object> result = new HashMap<>();
        result.put("storeInfo", storeInfo);

        return getSuccessResult(result);
    }

    @PostMapping("/create")
    @ApiOperation(value = "创建-店铺")
//    @PreAuthorize("@ss.hasPermission('mt:store:create')")
    public CommonResult<Integer> createStore(@Valid @RequestBody MtStoreSaveReqVO createReqVO) {
        Integer id = createReqVO.getId();

        AccountInfo accountInfo = TokenUtil.getLoginUser();
        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            if (null != createReqVO.getId()) {
                return CommonResult.error( "店铺帐号不能新增店铺，请使用商户帐号添加！");
            }
            createReqVO.setId(accountInfo.getStoreId());
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            createReqVO.setMerchantId(accountInfo.getMerchantId());
        }

        if (id != null && id > 0) {
            storeService.updateStore(createReqVO);
            return success(id);
        } else {
            return success(storeService.createStore(createReqVO));
        }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-店铺")
//    @PreAuthorize("@ss.hasPermission('mt:store:update')")
    public CommonResult<Boolean> updateStore(@Valid @RequestBody MtStoreSaveReqVO updateReqVO) {
        Integer id = updateReqVO.getId();

        AccountInfo accountInfo = TokenUtil.getLoginUser();
        if (accountInfo.getStoreId() != null && accountInfo.getStoreId() > 0) {
            if (null != updateReqVO.getId()) {
                return CommonResult.error( "店铺帐号不能新增店铺，请使用商户帐号添加！");
            }
            updateReqVO.setId(accountInfo.getStoreId());
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            updateReqVO.setMerchantId(accountInfo.getMerchantId());
        }

        if (id != null && id > 0) {
            storeService.updateStore(updateReqVO);
        } else {
            storeService.createStore(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-店铺")
//    @PreAuthorize("@ss.hasPermission('mt:store:update')")
    public CommonResult<Boolean> updateStoreStatus(@Valid @RequestBody MtStoreUpdateStatusReqVO updateReqVO) {
        storeService.updateStoreStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-店铺")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('mt:store:delete')")
    public CommonResult<Boolean> deleteStore(@RequestBody List<Integer> ids) {
        storeService.deleteStore(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-店铺")
    //@PreAuthorize("@ss.hasPermission('mt:store:query')")
    public CommonResult<MtStoreRespVO> getStore(MtStorePageReqVO reqVO) {
        MtStore store = storeService.getStore(reqVO);
        return success(BeanUtils.toBean(store, MtStoreRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-店铺")
//    @PreAuthorize("@ss.hasPermission('mt:store:query')")
    public CommonResult<PageResult<MtStoreRespVO>> getStorePage(@Valid MtStorePageReqVO reqVO) {
        PageResult<MtStore> pageResult = storeService.getStorePage(reqVO);
        return success(BeanUtils.toBean(pageResult, MtStoreRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-店铺", hidden = true)
    public CommonResult<PageResult<MtStoreRespVO>> getStorePageSimple(@Valid MtStorePageReqVO reqVO) {
        return getStorePage(reqVO);
    }

//    @GetMapping("/list")
//        @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺")
//    @PreAuthorize("@ss.hasPermission('mt:store:query')")
    public CommonResult<List<MtStoreRespVO>> getStoreList(@Valid MtStorePageReqVO reqVO) {
        List<MtStore> list = storeService.getStoreList(reqVO);
        return success(BeanUtils.toBean(list, MtStoreRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-店铺", hidden = true)
    @PermitAll
    public CommonResult<List<MtStoreRespVO>> getStoreListSimple(@Valid MtStorePageReqVO reqVO) {
        return getStoreList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-店铺", hidden = true)
    @PostMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('mt:store:export')")
    public void exportData(MtStorePageReqVO reqVO, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MtStore> list = storeService.getStoreList(reqVO);
        // 导出 Excel
        List<MtStoreRespVO> datas = BeanUtils.toBean(list, MtStoreRespVO.class);
        String fileName = "店铺" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("店铺", MtStoreRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-店铺", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<MtStoreRespVO> datas = new ArrayList<>();
        String fileName = "店铺模板.xlsx";
        try (ExcelExport ee = new ExcelExport("店铺", MtStoreRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     *
     *
     * @param shopDetail 卡券
     * @return 是否修改成功
     */
    @ApiOperation("卡券批量设置店铺分组")
    @PutMapping("/batchSetGroup")
    @PreAuthorize("@pms.hasPermission('platform:giftCard:setgroup')")
    public ResponseEntity<Object> batchSetGroup(@RequestBody MtStorePageReqVO shopDetail) {

        if (null == shopDetail.getGiftCardGroupIdNew() || shopDetail.getGiftCardGroupIdNew() <= 0) {
            return ResponseEntity.badRequest().body("请选择一个分组");
        }
        storeService.update(new MtStore(), new LambdaUpdateWrapper<MtStore>()
                .set(MtStore::getGiftCardGroupId, shopDetail.getGiftCardGroupIdNew())
                .like(StrUtil.isNotBlank(shopDetail.getName()), MtStore::getName, shopDetail.getName())
                .like(StrUtil.isNotBlank(shopDetail.getQuery()), MtStore::getName, shopDetail.getQuery())
                .like(StrUtil.isNotBlank(shopDetail.getPhone()), MtStore::getPhone, shopDetail.getPhone())
                .like(StrUtil.isNotBlank(shopDetail.getBankName()), MtStore::getBankName, shopDetail.getBankName())
                .like(StrUtil.isNotBlank(shopDetail.getBankCardNo()), MtStore::getBankCardNo, shopDetail.getBankCardNo())
                .in(CollUtil.isNotEmpty(shopDetail.getIds()), MtStore::getId, shopDetail.getIds())
                .eq(shopDetail.getStatus() != null, MtStore::getStatus, shopDetail.getStatus())
                .eq(shopDetail.getGiftCardGroupId() != null, MtStore::getGiftCardGroupId, shopDetail.getGiftCardGroupId())
                .eq(shopDetail.getGiftCardOpenFlag() != null, MtStore::getGiftCardOpenFlag, shopDetail.getGiftCardOpenFlag())
        );
        return ResponseEntity.ok(true);
    }

    @ApiOperation("卡券批量设置店铺属性")
    @PutMapping("/batchSetShopProps")
    @PreAuthorize("@pms.hasPermission('shop:shopAuditing:update')")
    public ResponseEntity<Object> batchSetShopProps(@RequestBody MtStorePageReqVO shopDetail) {

        if (null == shopDetail.getShopPropListNew() || CollUtil.isEmpty(shopDetail.getShopPropListNew())) {
            return ResponseEntity.badRequest().body("请选择一个属性");
        }
        List<MtStore> list = storeService.list(new LambdaQueryWrapper<MtStore>()
                .select(MtStore::getId)
                .like(StrUtil.isNotBlank(shopDetail.getName()), MtStore::getName, shopDetail.getName())
                .like(StrUtil.isNotBlank(shopDetail.getQuery()), MtStore::getName, shopDetail.getQuery())
                .like(StrUtil.isNotBlank(shopDetail.getPhone()), MtStore::getPhone, shopDetail.getPhone())
                .like(StrUtil.isNotBlank(shopDetail.getBankName()), MtStore::getBankName, shopDetail.getBankName())
                .like(StrUtil.isNotBlank(shopDetail.getBankCardNo()), MtStore::getBankCardNo, shopDetail.getBankCardNo())
                .in(CollUtil.isNotEmpty(shopDetail.getIds()), MtStore::getId, shopDetail.getIds())
                .eq(shopDetail.getStatus() != null, MtStore::getStatus, shopDetail.getStatus())
                .eq(shopDetail.getGiftCardGroupId() != null, MtStore::getGiftCardGroupId, shopDetail.getGiftCardGroupId())
                .eq(shopDetail.getGiftCardOpenFlag() != null, MtStore::getGiftCardOpenFlag, shopDetail.getGiftCardOpenFlag())
        );

        if (CollUtil.isNotEmpty(list) && CollUtil.isNotEmpty(shopDetail.getShopPropListNew())) {
            Set<Integer> shopIds = list.stream().map(MtStore::getId).collect(Collectors.toSet());
            // 新增属性
            Date tmp = new Date();
            shopPropBindMapper.delete(new LambdaUpdateWrapper<TzShopPropBindDO>().in(TzShopPropBindDO::getStoreId, shopIds));
            for (Integer storeId : shopIds) {
                for (TzShopPropBindSaveReqVO shopPropBind : shopDetail.getShopPropListNew()) {
                    shopPropBind.setStoreId(Long.valueOf(storeId));
                    shopPropBindMapper.insert(BeanUtils.toBean(shopPropBind, TzShopPropBindDO.class));
                }
            }
        }

        return ResponseEntity.ok(true);
    }

    @RequestMapping(value = "configExport")
    @ApiOperation("卡券商家店铺配置导出")
    @PreAuthorize("@pms.hasPermission('shop:shopAuditing:exportConfig')")
    public void configExport(MtStorePageReqVO shopDetail, HttpServletResponse response) {
        log.warn("卡券商家店铺配置导出 {}", JSON.toJSONString(shopDetail));
        LambdaQueryWrapper<MtStore> queryWrapper = new LambdaQueryWrapper<MtStore>()
                .like(StrUtil.isNotBlank(shopDetail.getName()), MtStore::getName, shopDetail.getName())
                .like(StrUtil.isNotBlank(shopDetail.getQuery()), MtStore::getName, shopDetail.getQuery())
                .like(StrUtil.isNotBlank(shopDetail.getPhone()), MtStore::getPhone, shopDetail.getPhone())
                .like(StrUtil.isNotBlank(shopDetail.getBankName()), MtStore::getBankName, shopDetail.getBankName())
                .like(StrUtil.isNotBlank(shopDetail.getBankCardNo()), MtStore::getBankCardNo, shopDetail.getBankCardNo())
                .in(CollUtil.isNotEmpty(shopDetail.getIds()), MtStore::getId, shopDetail.getIds())
                .eq(shopDetail.getStatus() != null, MtStore::getStatus, shopDetail.getStatus())
                .eq(shopDetail.getGiftCardGroupId() != null, MtStore::getGiftCardGroupId, shopDetail.getGiftCardGroupId())
                .eq(shopDetail.getGiftCardOpenFlag() != null, MtStore::getGiftCardOpenFlag, shopDetail.getGiftCardOpenFlag())
                .select(MtStore::getName, MtStore::getId, MtStore::getMerchantId, MtStore::getGiftCardOpenFlag);
        List<MtStore> shopDetails = storeService.list(queryWrapper);
        if (CollUtil.isNotEmpty(shopDetails)) {
            for (MtStore detail : shopDetails) {
                ConfigCardSetting configCardSetting = tzGiftCardCacheService.getGiftCardSetting((long)detail.getMerchantId(), (long)detail.getId());
                if (null != configCardSetting) {
                    detail.setOneLimit(configCardSetting.getOneLimit());
                    detail.setOneDayLimit(configCardSetting.getOneDayLimit());
                    detail.setPointDeduction(configCardSetting.getPointDeduction());
                }
            }
        } else {
            shopDetails = new ArrayList<>();
        }

        String fileName = "卡券商家配置" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("卡券商家配置", 1, MtStoreRespVO.class)) {
            ee.setDataList(BeanUtils.toBean(shopDetails, MtStoreRespVO.class)).write(response, fileName);
        }
    }

    @RequestMapping(value = "configImportTemplate")
    @ApiOperation("卡券商家店铺配置导入模板")
    public void configImportTemplate(MtStore shopDetail, HttpServletResponse response) {
        log.warn("卡券商家店铺配置导入模板 {}", JSON.toJSONString(shopDetail));
        List<MtStore> shopDetails = new ArrayList<>();
        String fileName = "卡券商家配置导入" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("卡券商家配置导入", 1, MtStoreRespVO.class)) {
            ee.setDataList(BeanUtils.toBean(shopDetails, MtStoreRespVO.class)).write(response, fileName);
        }
    }

    @RequestMapping(value = "configImport")
    @ApiOperation("卡券商家店铺配置导入")
    @PreAuthorize("@pms.hasPermission('shop:shopAuditing:importConfig')")
    public ResponseEntity<String> configImport(MultipartFile file, HttpServletResponse response) {
        try {
            return storeService.importConfigData(file, true);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("posfull:" + ex.getMessage());
        }
    }

    @RequestMapping(value = "shopImportTemplate")
    @ApiOperation("卡券商家店铺导入模板")
    public void shopImportTemplate(MtStore shopDetail, HttpServletResponse response) {
        log.warn("卡券商家店铺导入模板 {}", JSON.toJSONString(shopDetail));
        List<MtStore> shopDetails = new ArrayList<>();
        String fileName = "卡券商家导入" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("卡券商家导入", 10, MtStoreRespVO.class)) {
            ee.setDataList(BeanUtils.toBean(shopDetails, MtStoreRespVO.class)).write(response, fileName);
        }
    }

    @RequestMapping(value = "shopImport")
    @ApiOperation("卡券商家店铺导入")
//    @PreAuthorize("@pms.hasPermission('shop:shopAuditing:importConfig')")
    public ResponseEntity<String> shopImport(MultipartFile file, HttpServletResponse response) {
        try {
            Integer userId = TokenUtil.getLoginUser().getId();
            String res = storeService.importData(file, userId);
            return ResponseEntity.ok(res);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("posfull:" + ex.getMessage());
        }
    }

}
