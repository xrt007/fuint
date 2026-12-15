package com.fuint.module.exchange.controller;

import cn.hutool.extra.servlet.JakartaServletUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.util.AuthUserUtil;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.exchange.service.CardCouponExchangeService;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeOrder;
import com.fuint.repository.model.upgrade.TzCardCouponExchangeRule;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 礼品卡管理员专属 - 线上卡券与线下礼品卡双向兑换接口（12 个 API）
 */
@Tag(name = "礼品卡管理员-线上下卡券礼品卡双向兑换")
@RestController
@RequestMapping("/tz/giftCard")
public class TzCardCouponExchangeController {

    @Resource
    private CardCouponExchangeService exchangeService;

    @Operation(summary = "1. 分页查询兑换映射规则白名单")
    @GetMapping("/exchangeRule/page")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public CommonResult<Page<TzCardCouponExchangeRule>> pageRules(HttpServletRequest request,
                                                                  @RequestParam(required = false) String direction,
                                                                  @RequestParam(required = false) Integer status,
                                                                  @RequestParam(required = false) String keyword,
                                                                  @RequestParam(defaultValue = "1") int pageNo,
                                                                  @RequestParam(defaultValue = "20") int pageSize) {
        AccountInfo acc = resolveAccount(request);
        return CommonResult.success(exchangeService.pageRules(acc != null ? acc.getMerchantId() : 0, direction, status, keyword, pageNo, pageSize));
    }

    @Operation(summary = "2. 新增/更新兑换映射规则")
    @PostMapping("/exchangeRule/save")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<TzCardCouponExchangeRule> saveRule(HttpServletRequest request, @RequestBody TzCardCouponExchangeRule rule) {
        AccountInfo acc = resolveAccount(request);
        if (rule.getMerchantId() == null && acc != null && acc.getMerchantId() != null) {
            rule.setMerchantId(acc.getMerchantId());
        }
        return CommonResult.success(exchangeService.saveRule(rule, acc != null ? acc.getAccountName() : "giftcard_admin"));
    }

    @Operation(summary = "3. 单笔扫码双向兑换预检")
    @PostMapping("/exchange/precheck")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public CommonResult<Map<String, Object>> precheckSingle(@RequestBody Map<String, Object> req) {
        return CommonResult.success(exchangeService.precheckSingle(req));
    }

    @Operation(summary = "4. 执行单笔双向兑换（幂等防重 + 原子落库）")
    @PostMapping("/exchange/execute")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<TzCardCouponExchangeOrder> executeSingle(HttpServletRequest request, @RequestBody Map<String, Object> req) {
        AccountInfo acc = resolveAccount(request);
        String ip = JakartaServletUtil.getClientIP(request);
        return CommonResult.success(exchangeService.executeSingle(req, acc, ip));
    }

    @Operation(summary = "5. 下载企业批量兑换 Excel 模板")
    @GetMapping("/exchange/batch/template")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public ResponseEntity<byte[]> downloadBatchTemplate() throws IOException {
        byte[] bytes = exchangeService.exportBatchTemplateExcel();
        String filename = URLEncoder.encode("兴创卡券礼品卡批量兑换模板.xlsx", StandardCharsets.UTF_8);
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + filename)
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(bytes);
    }

    @Operation(summary = "6. 批量兑换预检（支持卡号段或行列表）")
    @PostMapping("/exchange/batch/precheck")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public CommonResult<Map<String, Object>> batchPrecheck(@RequestBody Map<String, Object> req) {
        return CommonResult.success(exchangeService.batchPrecheck(req));
    }

    @Operation(summary = "7. 提交批量兑换任务（达阈值进入二级审批）")
    @PostMapping("/exchange/batch/submit")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<Map<String, Object>> batchSubmit(HttpServletRequest request, @RequestBody Map<String, Object> req) {
        AccountInfo acc = resolveAccount(request);
        String ip = JakartaServletUtil.getClientIP(request);
        return CommonResult.success(exchangeService.batchSubmit(req, acc, ip));
    }

    @Operation(summary = "8. 查询待审批/历史审批兑换单")
    @GetMapping("/exchange/audit/page")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public CommonResult<Page<TzCardCouponExchangeOrder>> pageAudit(HttpServletRequest request,
                                                                   @RequestParam(required = false) String orderStatus,
                                                                   @RequestParam(defaultValue = "1") int pageNo,
                                                                   @RequestParam(defaultValue = "20") int pageSize) {
        AccountInfo acc = resolveAccount(request);
        return CommonResult.success(exchangeService.pageAuditOrders(acc != null ? acc.getMerchantId() : 0, orderStatus, pageNo, pageSize));
    }

    @Operation(summary = "9. 二级审批通过并自动执行兑换")
    @PostMapping("/exchange/audit/approve")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<TzCardCouponExchangeOrder> approveAudit(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        String exchangeNo = String.valueOf(body.get("exchangeNo"));
        String comment = body.get("comment") != null ? body.get("comment").toString() : "";
        return CommonResult.success(exchangeService.approveAudit(exchangeNo, comment, acc, JakartaServletUtil.getClientIP(request)));
    }

    @Operation(summary = "10. 二级审批驳回并释放冻结权益")
    @PostMapping("/exchange/audit/reject")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<TzCardCouponExchangeOrder> rejectAudit(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        String exchangeNo = String.valueOf(body.get("exchangeNo"));
        String comment = body.get("comment") != null ? body.get("comment").toString() : "";
        return CommonResult.success(exchangeService.rejectAudit(exchangeNo, comment, acc, JakartaServletUtil.getClientIP(request)));
    }

    @Operation(summary = "11. 24h 可控一键冲正回退")
    @PostMapping("/exchange/reverse/{exchangeNo}")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:update')")
    public CommonResult<TzCardCouponExchangeOrder> reverseOrder(HttpServletRequest request,
                                                                @PathVariable String exchangeNo,
                                                                @RequestBody(required = false) Map<String, Object> body) {
        AccountInfo acc = resolveAccount(request);
        String reason = body != null && body.get("reason") != null ? body.get("reason").toString() : "";
        return CommonResult.success(exchangeService.reverseOrder(exchangeNo, reason, acc, JakartaServletUtil.getClientIP(request)));
    }

    @Operation(summary = "12A. 查询兑换流水与财务对账汇总")
    @GetMapping("/exchange/ledger/page")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public CommonResult<Map<String, Object>> queryLedger(HttpServletRequest request,
                                                         @RequestParam(required = false) String direction,
                                                         @RequestParam(required = false) String orderStatus,
                                                         @RequestParam(required = false) String keyword,
                                                         @RequestParam(defaultValue = "1") int pageNo,
                                                         @RequestParam(defaultValue = "20") int pageSize) {
        AccountInfo acc = resolveAccount(request);
        return CommonResult.success(exchangeService.queryLedger(acc != null ? acc.getMerchantId() : 0, direction, orderStatus, keyword, pageNo, pageSize));
    }

    @Operation(summary = "12B. 导出财务对账 Excel 台账")
    @GetMapping("/exchange/ledger/export")
    @PreAuthorize("@pms.hasPermission('tz:giftCard:query')")
    public ResponseEntity<byte[]> exportLedger(HttpServletRequest request,
                                               @RequestParam(required = false) String direction,
                                               @RequestParam(required = false) String orderStatus) throws IOException {
        AccountInfo acc = resolveAccount(request);
        byte[] bytes = exchangeService.exportLedgerExcel(acc != null ? acc.getMerchantId() : 0, direction, orderStatus);
        String filename = URLEncoder.encode("兴创卡券礼品卡双向兑换对账台账.xlsx", StandardCharsets.UTF_8);
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + filename)
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(bytes);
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
