package com.fuint.module.diy.controller;

import com.fuint.common.dto.UserInfo;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.web.BaseController;
import com.fuint.framework.web.ResponseObject;
import com.fuint.module.diy.service.DiyPageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 小程序 / H5 端 - DIY 页面渲染与 BFF 水合接口（3 个 API）
 */
@Tag(name = "小程序端-DIY页面渲染引擎")
@RestController
@RequestMapping("/clientApi/diy")
public class ClientDiyController extends BaseController {

    @Resource
    private DiyPageService diyPageService;

    @Operation(summary = "1. 获取仲裁生效并完成 BFF 并行数据水合的首页/微页面")
    @GetMapping("/page/render")
    public ResponseObject renderPage(HttpServletRequest request,
                                     @RequestParam(required = false) Integer merchantId,
                                     @RequestParam(required = false) Integer storeId,
                                     @RequestParam(required = false) Long skinId,
                                     @RequestParam(defaultValue = "HOME") String pageType,
                                     @RequestParam(required = false) String pageCode) {
        Integer mId = resolveIntHeaderOrParam(request, merchantId, "merchantId");
        Integer sId = resolveIntHeaderOrParam(request, storeId, "storeId");
        UserInfo user = resolveClientUser(request);
        return getSuccessResult(diyPageService.renderPage(mId, sId, skinId, pageType, pageCode, user != null ? user.getId() : 0));
    }

    @Operation(summary = "2. 凭临时 previewToken 真机预览草稿页")
    @GetMapping("/page/preview")
    public ResponseObject previewPage(HttpServletRequest request, @RequestParam String previewToken) {
        Integer mId = resolveIntHeaderOrParam(request, null, "merchantId");
        Integer sId = resolveIntHeaderOrParam(request, null, "storeId");
        UserInfo user = resolveClientUser(request);
        return getSuccessResult(diyPageService.previewByToken(previewToken, mId, sId, user != null ? user.getId() : 0));
    }

    @Operation(summary = "3. 单组件增量懒水合接口")
    @PostMapping("/block/hydrate")
    public ResponseObject hydrateBlock(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        Integer sId = resolveIntHeaderOrParam(request, null, "storeId");
        UserInfo user = resolveClientUser(request);
        String blockType = String.valueOf(body.get("blockType"));
        @SuppressWarnings("unchecked")
        Map<String, Object> props = body.get("props") instanceof Map<?, ?> m ? (Map<String, Object>) m : null;
        return getSuccessResult(diyPageService.hydrateSingleBlock(blockType, props, sId, user != null ? user.getId() : 0));
    }

    private UserInfo resolveClientUser(HttpServletRequest request) {
        String token = request.getHeader("Access-Token");
        if (token != null && !token.isEmpty()) {
            return TokenUtil.getClientUserInfoByToken(token);
        }
        return null;
    }

    private Integer resolveIntHeaderOrParam(HttpServletRequest request, Integer param, String headerName) {
        if (param != null) return param;
        String h = request.getHeader(headerName);
        try {
            return h != null && !h.isEmpty() ? Integer.parseInt(h) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
