package com.fuint.module.skin.controller;

import com.fuint.common.dto.UserInfo;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.skin.service.SkinThemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 小程序 / H5 端 - 动态皮肤热更新与个人换肤接口（3 个 API）
 */
@Tag(name = "小程序端-动态皮肤引擎")
@RestController
@RequestMapping("/clientApi/skin")
public class ClientSkinController extends BaseController {

    @Resource
    private SkinThemeService skinThemeService;

    @Operation(summary = "获取当前上下文仲裁生效皮肤（支持 ETag / 304 协商）")
    @GetMapping("/active")
    public ResponseEntity<ResponseObject> getActiveSkin(HttpServletRequest request,
                                                        @RequestParam(required = false) Integer merchantId,
                                                        @RequestParam(required = false) Integer storeId) {
        Integer mId = resolveMerchantId(request, merchantId);
        Integer sId = resolveStoreId(request, storeId);
        UserInfo user = resolveClientUser(request);
        Integer userId = user != null ? user.getId() : 0;

        Map<String, Object> active = skinThemeService.resolveActiveSkin(mId, sId, userId);
        String etag = active.get("etag") != null ? "\"" + active.get("etag") + "\"" : null;
        String ifNoneMatch = request.getHeader(HttpHeaders.IF_NONE_MATCH);
        if (etag != null && etag.equals(ifNoneMatch)) {
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED).header(HttpHeaders.ETAG, etag).build();
        }
        ResponseEntity.BodyBuilder builder = ResponseEntity.ok();
        if (etag != null) {
            builder.header(HttpHeaders.ETAG, etag);
        }
        return builder.body(getSuccessResult(active));
    }

    @Operation(summary = "获取允许 C 端用户自主切换的可选皮肤画廊")
    @GetMapping("/available")
    public ResponseObject listAvailable(HttpServletRequest request,
                                        @RequestParam(required = false) Integer merchantId) {
        Integer mId = resolveMerchantId(request, merchantId);
        return getSuccessResult(skinThemeService.listAvailableForClient(mId));
    }

    @Operation(summary = "保存当前登录会员的个人皮肤偏好")
    @PostMapping("/user-pref")
    public ResponseObject saveUserPref(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        UserInfo user = resolveClientUser(request);
        if (user == null || user.getId() == null) {
            return getFailureResult(1001, "请先登录后再切换个人皮肤");
        }
        Integer mId = resolveMerchantId(request, null);
        Long skinId = body.get("skinId") != null ? Long.valueOf(body.get("skinId").toString()) : 0L;
        return getSuccessResult(skinThemeService.saveUserPreference(mId, user.getId(), skinId));
    }

    private UserInfo resolveClientUser(HttpServletRequest request) {
        String token = request.getHeader("Access-Token");
        if (token != null && !token.isEmpty()) {
            return TokenUtil.getClientUserInfoByToken(token);
        }
        return null;
    }

    private Integer resolveMerchantId(HttpServletRequest request, Integer param) {
        if (param != null) {
            return param;
        }
        String h = request.getHeader("merchantId");
        try {
            return h != null && !h.isEmpty() ? Integer.parseInt(h) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private Integer resolveStoreId(HttpServletRequest request, Integer param) {
        if (param != null) {
            return param;
        }
        String h = request.getHeader("storeId");
        try {
            return h != null && !h.isEmpty() ? Integer.parseInt(h) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
