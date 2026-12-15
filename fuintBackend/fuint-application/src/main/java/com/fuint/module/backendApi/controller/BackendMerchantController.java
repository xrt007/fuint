package com.fuint.module.backendApi.controller;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.lang.DateUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelExport;
import com.fuint.common.Constants;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.dto.ParamDto;
import com.fuint.common.enums.MerchantTypeEnum;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.service.MerchantService;
import com.fuint.common.service.SettingService;
import com.fuint.common.util.CommonUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantPageReqVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantRespVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantSaveReqVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantUpdateStatusReqVO;
import com.fuint.repository.model.MtMerchant;
import com.fuint.utils.StringUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "商户管理-管理后台")
@RestController
@RequestMapping({"/backendApi/merchant", "/mt/merchant"})
@Validated
@Slf4j
@AllArgsConstructor
public class BackendMerchantController extends BaseController {

    @Resource
    private MerchantService merchantService;

    /**
     * 系统设置服务接口
     */
    private SettingService settingService;

    /**
     * 分页查询商户列表
     *
     * @param request HttpServletRequest对象
     * @return 商户列表
     */
    @ApiOperation(value = "分页查询商户列表")
    @RequestMapping(value = "/list")
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('merchant:index')")
    public ResponseObject list(HttpServletRequest request) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        Integer page = request.getParameter("page") == null ? Constants.PAGE_NUMBER : Integer.parseInt(request.getParameter("page"));
        Integer pageSize = request.getParameter("pageSize") == null ? Constants.PAGE_SIZE : Integer.parseInt(request.getParameter("pageSize"));

        String merchantId = request.getParameter("id");
        String merchantName = request.getParameter("name");
        String status = request.getParameter("status");

        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            merchantId = accountInfo.getMerchantId().toString();
        }

        PaginationRequest paginationRequest = new PaginationRequest();
        paginationRequest.setCurrentPage(page);
        paginationRequest.setPageSize(pageSize);

        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmpty(merchantId)) {
            params.put("id", merchantId);
        }
        if (StringUtil.isNotEmpty(merchantName)) {
            params.put("name", merchantName);
        }
        if (StringUtil.isNotEmpty(status)) {
            params.put("status", status);
        }
        paginationRequest.setSearchParams(params);
        PaginationResponse<MtMerchant> paginationResponse = merchantService.queryMerchantListByPagination(paginationRequest);

        String imagePath = settingService.getUploadBasePath();

        // 商户类型列表
        MerchantTypeEnum[] typeListEnum = MerchantTypeEnum.values();
        List<ParamDto> typeList = new ArrayList<>();
        for (MerchantTypeEnum enumItem : typeListEnum) {
            ParamDto paramDto = new ParamDto();
            paramDto.setKey(enumItem.getKey());
            paramDto.setName(enumItem.getValue());
            paramDto.setValue(enumItem.getKey());
            typeList.add(paramDto);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("dataList", paginationResponse);
        result.put("imagePath", imagePath);
        result.put("typeList", typeList);

        return getSuccessResult(result);
    }

    /**
     * 查询商户列表
     */
    @ApiOperation(value = "查询商户列表")
    @RequestMapping(value = "/searchMerchant", method = RequestMethod.GET)
    @CrossOrigin
    public ResponseObject searchMerchant(HttpServletRequest request) throws BusinessCheckException {
        String merchantId = request.getParameter("id") == null ? "" : request.getParameter("id");
        String name = request.getParameter("name") == null ? "" : request.getParameter("name");

        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmpty(merchantId)) {
            params.put("merchantId", merchantId);
        }
        if (StringUtil.isNotEmpty(name)) {
            params.put("name", name);
        }

        params.put("status", StatusEnum.ENABLED.getKey());
        List<MtMerchant> merchantList = merchantService.queryMerchantByParams(params);
        Map<String, Object> result = new HashMap<>();
        result.put("merchantList", merchantList);

        return getSuccessResult(result);
    }

    /**
     * 更新商户状态
     *
     * @param request
     * @return
     */
    @ApiOperation(value = "更新商户状态")
    @RequestMapping(value = "/updateStatus")
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('merchant:index')")
    public ResponseObject updateStatus(HttpServletRequest request, @RequestBody Map<String, Object> params) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        String status = params.get("status") != null ? params.get("status").toString() : StatusEnum.ENABLED.getKey();
        Integer merchantId = params.get("merchantId") == null ? 0 : Integer.parseInt(params.get("merchantId").toString());

        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            merchantId = accountInfo.getMerchantId();
        }

        String operator = accountInfo.getAccountName();
        merchantService.updateStatus(merchantId, operator, status);

        return getSuccessResult(true);
    }

    /**
     * 保存商户信息
     *
     * @param request HttpServletRequest对象
     * @return
     */
    @ApiOperation(value = "保存商户信息")
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('merchant:index')")
    public ResponseObject saveHandler(HttpServletRequest request, @RequestBody Map<String, Object> params) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }

        Integer merchantId = StringUtil.isEmpty(params.get("id").toString()) ? Integer.parseInt("0") : Integer.parseInt(params.get("id").toString());
        String name = CommonUtil.replaceXSS(params.get("name").toString());
        String merchantNo = CommonUtil.replaceXSS(params.get("no").toString());
        String contact = params.get("contact") == null ? "" : CommonUtil.replaceXSS(params.get("contact").toString());
        String phone = params.get("phone") == null ? "" : CommonUtil.replaceXSS(params.get("phone").toString());
        String description = params.get("description") == null ? "" : CommonUtil.replaceXSS(params.get("description").toString());
        String address = params.get("address") == null ? "" : CommonUtil.replaceXSS(params.get("address").toString());
        String status = params.get("status") == null ? "" : CommonUtil.replaceXSS(params.get("status").toString());
        String logo = params.get("logo") == null ? "" : CommonUtil.replaceXSS(params.get("logo").toString());
        String type = params.get("type") == null ? MerchantTypeEnum.RETAIL.getKey() : CommonUtil.replaceXSS(params.get("type").toString());
        String wxAppId = params.get("wxAppId") == null ? "" : CommonUtil.replaceXSS(params.get("wxAppId").toString());
        String wxAppSecret = params.get("wxAppSecret") == null ? "" : CommonUtil.replaceXSS(params.get("wxAppSecret").toString());
        String wxOfficialAppId = params.get("wxOfficialAppId") == null ? "" : CommonUtil.replaceXSS(params.get("wxOfficialAppId").toString());
        String wxOfficialAppSecret = params.get("wxOfficialAppSecret") == null ? "" : CommonUtil.replaceXSS(params.get("wxOfficialAppSecret").toString());

        MtMerchant merchantInfo = new MtMerchant();
        merchantInfo.setType(type);
        merchantInfo.setName(name);
        merchantInfo.setNo(merchantNo);
        merchantInfo.setContact(contact);
        merchantInfo.setPhone(phone);
        merchantInfo.setDescription(description);
        merchantInfo.setAddress(address);
        merchantInfo.setLogo(logo);
        merchantInfo.setWxAppId(wxAppId);
        merchantInfo.setWxAppSecret(wxAppSecret);
        merchantInfo.setWxOfficialAppId(wxOfficialAppId);
        merchantInfo.setWxOfficialAppSecret(wxOfficialAppSecret);
        merchantInfo.setStatus(status);
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            merchantInfo.setId(accountInfo.getMerchantId());
        }

        if (StringUtil.isEmpty(name)) {
            return getFailureResult(201, "商户名称不能为空");
        } else {
            MtMerchant merchant = merchantService.queryMerchantByName(name);
            if (null != merchant && !merchant.getId().equals(merchantId)) {
                return getFailureResult(201, "该商户名称已经存在");
            }
        }
        if (merchantId <= 0 && accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            return getFailureResult(201, "抱歉，您没有添加商户的权限");
        }

        // 修改商户信息
        if (merchantId > 0) {
            merchantInfo.setId(merchantId);
        }

        String operator = accountInfo.getAccountName();
        merchantInfo.setOperator(operator);

        merchantService.saveMerchant(merchantInfo);
        return getSuccessResult(true);
    }

    /**
     * 获取商户详情
     *
     * @param id
     * @return
     */
    @ApiOperation(value = "获取商户详情")
    @RequestMapping(value = "/info/{id}", method = RequestMethod.GET)
    @CrossOrigin
    @PreAuthorize("@pms.hasPermission('merchant:index')")
    public ResponseObject getMerchantInfo(HttpServletRequest request, @PathVariable("id") Integer id) throws BusinessCheckException {
        String token = request.getHeader("Access-Token");
        AccountInfo accountInfo = TokenUtil.getAccountInfoByToken(token);
        if (accountInfo == null) {
            return getFailureResult(1001, "请先登录");
        }
        if (accountInfo.getMerchantId() != null && accountInfo.getMerchantId() > 0) {
            id = accountInfo.getMerchantId();
        }

        MtMerchant merchantInfo = merchantService.queryMerchantById(id);
        ;

        Map<String, Object> result = new HashMap<>();
        result.put("merchantInfo", merchantInfo);

        return getSuccessResult(result);
    }

    @PostMapping("/create")
    @ApiOperation(value = "创建-商户")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:create')")
    public CommonResult<Integer> createMerchant(@Valid @RequestBody MtMerchantSaveReqVO createReqVO) {
        Integer id = createReqVO.getId();
    if (id != null && id > 0) {
        merchantService.updateMerchant(createReqVO);
        return success(id);
    } else {
    return success(merchantService.createMerchant(createReqVO));
    }

    }

    @PutMapping("/update")
    @ApiOperation(value = "更新-商户")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:update')")
    public CommonResult<Boolean> updateMerchant(@Valid @RequestBody MtMerchantSaveReqVO updateReqVO) {
    Integer id = updateReqVO.getId();
        if (id != null && id > 0) {
            merchantService.updateMerchant(updateReqVO);
        } else {
            merchantService.createMerchant(updateReqVO);
        }

        return success(true);
    }

    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-商户")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:update')")
    public CommonResult<Boolean> updateMerchantStatus(@Valid @RequestBody MtMerchantUpdateStatusReqVO updateReqVO) {
        merchantService.updateMerchantStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @ApiOperation(value = "删除-商户")
    @ApiParam(name = "ids", value = "编号列表", required = true)
//    @PreAuthorize("@ss.hasPermission('mt:merchant:delete')")
    public CommonResult<Boolean> deleteMerchant(@RequestBody List<Integer> ids) {
        merchantService.deleteMerchant(ids);
        return success(true);
    }

    @GetMapping("/get")
    @ApiOperation(value = "获得详情-商户")
    //@PreAuthorize("@ss.hasPermission('mt:merchant:query')")
    public CommonResult<MtMerchantRespVO> getMerchant(MtMerchantPageReqVO reqVO) {
        MtMerchant merchant = merchantService.getMerchant(reqVO);
        return success(BeanUtils.toBean(merchant, MtMerchantRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-商户")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:query')")
    public CommonResult<PageResult<MtMerchantRespVO>> getMerchantPage(@Valid MtMerchantPageReqVO reqVO) {
        PageResult<MtMerchant> pageResult = merchantService.getMerchantPage(reqVO);
        return success(BeanUtils.toBean(pageResult, MtMerchantRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-商户", hidden = true)
    public CommonResult<PageResult<MtMerchantRespVO>> getMerchantPageSimple(@Valid MtMerchantPageReqVO reqVO) {
        return getMerchantPage(reqVO);
    }

//    @GetMapping("/list")
//        @ApiOperation(value = "查询-不分页-适合下拉筛选-商户")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:query')")
    public CommonResult<List<MtMerchantRespVO>> getMerchantList(@Valid MtMerchantPageReqVO reqVO) {
        List<MtMerchant> list = merchantService.getMerchantList(reqVO);
        return success(BeanUtils.toBean(list, MtMerchantRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-商户", hidden = true)
    @PermitAll
    public CommonResult<List<MtMerchantRespVO>> getMerchantListSimple(@Valid MtMerchantPageReqVO reqVO) {
        return getMerchantList(reqVO);
    }

    /**
     * 导出数据
     */
    @ApiOperation(value = "导出excel-商户", hidden = true)
    @GetMapping(value = "exportData")
//    @PreAuthorize("@ss.hasPermission('mt:merchant:export')")
    public void exportData(MtMerchantPageReqVO reqVO, Boolean isAll, String ctrlPermi, HttpServletResponse response) {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MtMerchant> list = merchantService.getMerchantList(reqVO);
        // 导出 Excel
        List<MtMerchantRespVO> datas = BeanUtils.toBean(list, MtMerchantRespVO.class);
        String fileName = "商户" + DateUtils.getDate("yyyyMMddHHmmss") + ".xlsx";
        try (ExcelExport ee = new ExcelExport("商户", MtMerchantRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 下载导入数据模板
     */
    @ApiOperation(value = "下载导出excel模板-商户", hidden = true)
    @GetMapping(value = "importTemplate")
    public void importTemplate(HttpServletResponse response) {
        // 导出 Excel
        List<MtMerchantRespVO> datas = new ArrayList<>();
        String fileName = "商户模板.xlsx";
        try (ExcelExport ee = new ExcelExport("商户", MtMerchantRespVO.class)) {
            ee.setDataList(datas).write(response, fileName);
        }
    }

    /**
     * 导入数据
     */
    @ApiOperation(value = "导入excel数据-商户", hidden = true)
//    @PreAuthorize("@ss.hasPermission('mt:merchant:import')")
    @PostMapping(value = "importData")

    public CommonResult<String> importData(MultipartFile file, Boolean updateSupport) {
        try {
            boolean isUpdateSupport = updateSupport != null && updateSupport;
            String message = merchantService.importData(file, isUpdateSupport);
            return success(message, null);
        } catch (Exception ex) {
            return CommonResult.error(ex.getMessage());
        }
    }

}
