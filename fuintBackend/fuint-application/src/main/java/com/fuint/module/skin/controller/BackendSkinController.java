package com.fuint.module.skin.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.util.AuthUserUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.skin.service.SkinThemeService;
import com.fuint.repository.model.upgrade.SysSkinBindingRule;
import com.fuint.repository.model.upgrade.SysSkinTheme;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * 管理后台 - 双端皮肤主题工坊与排期接口（9 个 API）
 */
@Tag(name = "管理端-双端皮肤主题中心")
@RestController
@RequestMapping("/backendApi/skin")
public class BackendSkinController extends BaseController {

    @Resource
    private SkinThemeService skinThemeService;

    @Operation(summary = "分页查询皮肤主题列表")
    @GetMapping("/theme/page")
    public ResponseObject pageThemes(HttpServletRequest request,
                                     @RequestParam(required = false) String category,
                                     @RequestParam(required = false) Integer status,
                                     @RequestParam(required = false) String keyword,
                                     @RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "20") int pageSize) {
        AccountInfo account = resolveAccount(request);
        Integer merchantId = account != null ? account.getMerchantId() : 0;
        Page<SysSkinTheme> data = skinThemeService.pageThemes(merchantId, category, status, keyword, page, pageSize);
        return getSuccessResult(data);
    }

    @Operation(summary = "新建自定义皮肤草稿")
    @PostMapping("/theme/create")
    public ResponseObject createTheme(HttpServletRequest request, @RequestBody SysSkinTheme body) {
        AccountInfo account = resolveAccount(request);
        if (body.getMerchantId() == null && account != null && account.getMerchantId() != null) {
            body.setMerchantId(account.getMerchantId());
        }
        String operator = account != null ? account.getAccountName() : "admin";
        return getSuccessResult(skinThemeService.createTheme(body, operator));
    }

    @Operation(summary = "更新皮肤配置")
    @PutMapping("/theme/update")
    public ResponseObject updateTheme(HttpServletRequest request, @RequestBody SysSkinTheme body) {
        AccountInfo account = resolveAccount(request);
        String operator = account != null ? account.getAccountName() : "admin";
        return getSuccessResult(skinThemeService.updateTheme(body, operator));
    }

    @Operation(summary = "发布皮肤并刷新全站热更新缓存")
    @PostMapping("/theme/publish/{id}")
    public ResponseObject publishTheme(HttpServletRequest request, @PathVariable Long id) {
        AccountInfo account = resolveAccount(request);
        String operator = account != null ? account.getAccountName() : "admin";
        return getSuccessResult(skinThemeService.publishTheme(id, operator));
    }

    @Operation(summary = "克隆基准皮肤派生新皮肤")
    @PostMapping("/theme/clone/{id}")
    public ResponseObject cloneTheme(HttpServletRequest request,
                                     @PathVariable Long id,
                                     @RequestBody(required = false) Map<String, Object> params) {
        AccountInfo account = resolveAccount(request);
        String newName = params != null && params.get("skinName") != null ? params.get("skinName").toString() : null;
        Integer merchantId = account != null ? account.getMerchantId() : 0;
        String operator = account != null ? account.getAccountName() : "admin";
        return getSuccessResult(skinThemeService.cloneTheme(id, newName, merchantId, operator));
    }

    @Operation(summary = "导入标准 .skin.json 皮肤包")
    @PostMapping("/theme/import")
    public ResponseObject importSkin(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        AccountInfo account = resolveAccount(request);
        Object raw = body.get("skinConfigJson");
        if (raw == null) {
            return getFailureResult(201, "缺少 skinConfigJson 字段");
        }
        Integer merchantId = account != null ? account.getMerchantId() : 0;
        String operator = account != null ? account.getAccountName() : "admin";
        return getSuccessResult(skinThemeService.importSkinPack(raw.toString(), merchantId, operator));
    }

    @Operation(summary = "导出标准 .skin.json 皮肤包")
    @GetMapping("/theme/export/{id}")
    public ResponseEntity<byte[]> exportSkin(@PathVariable Long id) {
        SysSkinTheme theme = skinThemeService.getThemeById(id);
        if (theme == null) {
            return ResponseEntity.notFound().build();
        }
        String fileName = theme.getSkinCode() + ".skin.json";
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
            .contentType(MediaType.APPLICATION_JSON)
            .body(theme.getSkinConfigJson().getBytes(StandardCharsets.UTF_8));
    }

    @Operation(summary = "保存皮肤投放与节日定时换肤规则")
    @PostMapping("/rule/save")
    public ResponseObject saveRule(HttpServletRequest request, @RequestBody SysSkinBindingRule rule) {
        AccountInfo account = resolveAccount(request);
        if (rule.getMerchantId() == null && account != null && account.getMerchantId() != null) {
            rule.setMerchantId(account.getMerchantId());
        }
        return getSuccessResult(skinThemeService.saveBindingRule(rule));
    }

    @Operation(summary = "查询皮肤绑定与定时排期列表")
    @GetMapping("/rule/list")
    public ResponseObject listRules(HttpServletRequest request) {
        AccountInfo account = resolveAccount(request);
        Integer merchantId = account != null ? account.getMerchantId() : 0;
        List<SysSkinBindingRule> list = skinThemeService.listBindingRules(merchantId);
        return getSuccessResult(list);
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
