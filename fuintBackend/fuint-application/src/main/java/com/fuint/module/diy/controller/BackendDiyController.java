package com.fuint.module.diy.controller;

import com.fuint.common.dto.AccountInfo;
import com.fuint.common.util.AuthUserUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.diy.service.DiyPageService;
import com.fuint.repository.model.upgrade.DiyPageBinding;
import com.fuint.repository.model.upgrade.DiyPageTemplate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 管理后台 - 小程序首页 DIY 可视化拖拽装修器接口（11 个 API）
 */
@Tag(name = "管理端-小程序DIY可视化装修中心")
@RestController
@RequestMapping("/backendApi/diy")
public class BackendDiyController extends BaseController {

    @Resource
    private DiyPageService diyPageService;

    @Operation(summary = "1. 获取 16+ 组件物料库元数据与属性 Schema")
    @GetMapping("/component/meta-list")
    public ResponseObject listComponentMetas() {
        return getSuccessResult(diyPageService.listComponentMetas());
    }

    @Operation(summary = "2. 分页查询 DIY 页面模板列表")
    @GetMapping("/page/list")
    public ResponseObject listPages(HttpServletRequest request,
                                    @RequestParam(required = false) String pageType,
                                    @RequestParam(required = false) String keyword,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "20") int pageSize) {
        AccountInfo acc = resolveAccount(request);
        return getSuccessResult(diyPageService.listPages(acc != null ? acc.getMerchantId() : 0, pageType, keyword, page, pageSize));
    }

    @Operation(summary = "3. 新建 DIY 页面模板")
    @PostMapping("/page/create")
    public ResponseObject createPage(HttpServletRequest request, @RequestBody DiyPageTemplate req) {
        AccountInfo acc = resolveAccount(request);
        if (req.getMerchantId() == null && acc != null && acc.getMerchantId() != null) {
            req.setMerchantId(acc.getMerchantId());
        }
        return getSuccessResult(diyPageService.createPage(req, acc != null ? acc.getAccountName() : "admin"));
    }

    @Operation(summary = "4. 读取 DIY 页面草稿详情")
    @GetMapping("/page/detail/{id}")
    public ResponseObject getDetail(@PathVariable Long id) {
        return getSuccessResult(diyPageService.getPageDetail(id));
    }

    @Operation(summary = "5. 保存拖拽草稿 Schema")
    @PutMapping("/page/save-draft")
    public ResponseObject saveDraft(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        Long id = Long.valueOf(body.get("id").toString());
        String pageName = body.get("pageName") != null ? body.get("pageName").toString() : null;
        String draftSchemaJson = body.get("draftSchemaJson").toString();
        String coverPreviewUrl = body.get("coverPreviewUrl") != null ? body.get("coverPreviewUrl").toString() : null;
        return getSuccessResult(diyPageService.saveDraft(id, pageName, draftSchemaJson, coverPreviewUrl,
            acc != null ? acc.getAccountName() : "admin"));
    }

    @Operation(summary = "6. 发布页面并生成不可变版本快照")
    @PostMapping("/page/publish/{id}")
    public ResponseObject publishPage(HttpServletRequest request,
                                      @PathVariable Long id,
                                      @RequestBody(required = false) Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        String changeLog = body != null && body.get("changeLog") != null ? body.get("changeLog").toString() : "";
        return getSuccessResult(diyPageService.publishPage(id, changeLog, acc != null ? acc.getAccountName() : "admin"));
    }

    @Operation(summary = "7. 查看页面发布历史版本列表")
    @GetMapping("/page/versions/{id}")
    public ResponseObject listVersions(@PathVariable Long id) {
        return getSuccessResult(diyPageService.listVersions(id));
    }

    @Operation(summary = "8. 一键回滚至指定历史版本")
    @PostMapping("/page/rollback")
    public ResponseObject rollback(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        Long pageId = Long.valueOf(body.get("pageId").toString());
        Long versionId = Long.valueOf(body.get("versionId").toString());
        return getSuccessResult(diyPageService.rollbackVersion(pageId, versionId, acc != null ? acc.getAccountName() : "admin"));
    }

    @Operation(summary = "9. 一键复制页面模板")
    @PostMapping("/page/clone/{id}")
    public ResponseObject clonePage(HttpServletRequest request,
                                    @PathVariable Long id,
                                    @RequestBody(required = false) Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        String newName = body != null && body.get("pageName") != null ? body.get("pageName").toString() : null;
        return getSuccessResult(diyPageService.clonePage(id, newName,
            acc != null ? acc.getMerchantId() : 0, acc != null ? acc.getAccountName() : "admin"));
    }

    @Operation(summary = "10. 配置门店 / 皮肤 / 定时投放绑定规则")
    @PostMapping("/binding/save")
    public ResponseObject saveBinding(HttpServletRequest request, @RequestBody DiyPageBinding binding) {
        AccountInfo acc = resolveAccount(request);
        if (binding.getMerchantId() == null && acc != null && acc.getMerchantId() != null) {
            binding.setMerchantId(acc.getMerchantId());
        }
        return getSuccessResult(diyPageService.saveBinding(binding));
    }

    @Operation(summary = "10B. 查询页面投放绑定规则")
    @GetMapping("/binding/list")
    public ResponseObject listBindings(HttpServletRequest request, @RequestParam(required = false) Long pageId) {
        AccountInfo acc = resolveAccount(request);
        return getSuccessResult(diyPageService.listBindings(acc != null ? acc.getMerchantId() : 0, pageId));
    }

    @Operation(summary = "11. 生成真机扫码预览临时 Token")
    @PostMapping("/page/preview-qrcode/{id}")
    public ResponseObject createPreviewQrcode(@PathVariable Long id) {
        return getSuccessResult(diyPageService.createPreviewToken(id));
    }

    private AccountInfo resolveAccount(HttpServletRequest request) {
        AccountInfo info = AuthUserUtil.get();
        if (info == null) {
            String token = request.getHeader("Access-Token");
            if (token != null && !token.isEmpty()) {
                info = TokenUtil.getAccountInfoByToken(token);
            }
        }
        return info;
    }
}
