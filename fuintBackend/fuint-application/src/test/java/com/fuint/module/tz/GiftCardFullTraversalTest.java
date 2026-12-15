package com.fuint.module.tz;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.service.AccountService;
import com.fuint.common.util.TokenUtil;
import com.fuint.fuintApplication;
import com.fuint.repository.model.TAccount;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = fuintApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
public class GiftCardFullTraversalTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private AccountService accountService;

    private String token;
    private final List<String> failures = new ArrayList<>();
    private final List<String> warnings = new ArrayList<>();
    private final List<String> passes = new ArrayList<>();

    @BeforeEach
    public void setUp() {
        TAccount admin = accountService.getAccountInfoById(2);
        AccountInfo info = new AccountInfo();
        info.setId(admin.getAcctId());
        info.setAccountName(admin.getAccountName());
        info.setRealName(admin.getRealName());
        info.setMerchantId(admin.getMerchantId() == null ? 0 : admin.getMerchantId());
        info.setStoreId(admin.getStoreId() == null ? 0 : admin.getStoreId());
        info.setRoleGiftCardManager(true);
        info.setRoleStoreManager(true);
        info.setRoleSellManager(true);
        this.token = TokenUtil.generateToken("Mozilla/5.0", info);
    }

    @AfterEach
    public void tearDown() {
        if (this.token != null) {
            TokenUtil.removeToken(this.token);
        }
    }

    private ResponseEntity<String> call(String label, HttpMethod method, String url, String bodyJson) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Access-Token", token);
            headers.set("platform", "PC");
            if (method != HttpMethod.GET) {
                headers.setContentType(MediaType.APPLICATION_JSON);
            }
            HttpEntity<String> entity = new HttpEntity<>(bodyJson, headers);
            ResponseEntity<String> res = restTemplate.exchange(url, method, entity, String.class);
            int status = res.getStatusCodeValue();
            String resp = res.getBody() == null ? "" : res.getBody();
            String snippet = resp.length() > 350 ? resp.substring(0, 350) + "..." : resp;
            if (status != 200) {
                failures.add(String.format("[FAIL HTTP %d] %s (%s %s) -> %s", status, label, method, url, snippet));
            } else if (resp.trim().isEmpty()) {
                warnings.add(String.format("[WARN EMPTY 200] %s (%s %s)", label, method, url));
            } else if (resp.trim().startsWith("{")) {
                JSONObject obj = JSON.parseObject(resp);
                if (obj.containsKey("code")) {
                    int code = obj.getIntValue("code");
                    if (code != 200 && code != 0) {
                        failures.add(String.format("[FAIL CODE %d] %s (%s %s) -> %s", code, label, method, url, snippet));
                        return res;
                    }
                }
                passes.add(String.format("[OK] %s (%s %s)", label, method, url));
            } else {
                passes.add(String.format("[OK] %s (%s %s) len=%d", label, method, url, resp.length()));
            }
            return res;
        } catch (Exception e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            failures.add(String.format("[EX] %s (%s %s) -> %s: %s", label, method, url, root.getClass().getSimpleName(), root.getMessage()));
            return null;
        }
    }

    private Long extractLongData(ResponseEntity<String> res) {
        if (res == null || res.getBody() == null) return null;
        try {
            JSONObject obj = JSON.parseObject(res.getBody());
            return obj.getLong("data");
        } catch (Exception e) {
            return null;
        }
    }

    @Test
    public void testAllGiftCardMenusAndWorkflows() {
        // 0. Login info & routers
        call("00-getInfo", HttpMethod.GET, "/backendApi/login/getInfo", null);
        call("00-getRouters", HttpMethod.GET, "/backendApi/login/getRouters", null);

        // 1. 礼品卡统计 (giftCardStaticIndex)
        call("01-staticData", HttpMethod.POST, "/tz/giftCard/staticData", "{}");
        call("01-staticDataPutonStatus", HttpMethod.POST, "/tz/giftCard/staticDataPutonStatus", "{}");
        call("01-staticDataGroups", HttpMethod.POST, "/tz/giftCard/staticDataGroups", "{}");
        call("01-gcStaticDateType-1", HttpMethod.POST, "/tz/giftCard/getStaticDataDateType?dateType=1", "{}");
        call("01-gcStaticDateType-2", HttpMethod.POST, "/tz/giftCard/getStaticDataDateType?dateType=2", "{}");
        call("01-urStaticDateType-1", HttpMethod.POST, "/tz/giftCardUseRecord/getStaticDataDateType?dateType=1", "{}");
        call("01-urStaticDateType-2", HttpMethod.POST, "/tz/giftCardUseRecord/getStaticDataDateType?dateType=2", "{}");

        // 2. 礼品卡分组 CRUD (tzGiftCardGroup)
        call("02-group-page", HttpMethod.GET, "/tz/giftCardGroup/page?pageNo=1&pageSize=10", null);
        call("02-group-pageSimple", HttpMethod.GET, "/tz/giftCardGroup/page-simple?status=0&pageNo=1&pageSize=20", null);
        String groupJson = "{\"name\":\"自动化测试分组\",\"companyName\":\"测试公司\",\"concatName\":\"张三\",\"concatMobile\":\"13800138000\",\"status\":0}";
        Long groupId = extractLongData(call("02-group-create", HttpMethod.POST, "/tz/giftCardGroup/create", groupJson));
        if (groupId != null) {
            call("02-group-get", HttpMethod.GET, "/tz/giftCardGroup/get?id=" + groupId, null);
            call("02-group-update", HttpMethod.PUT, "/tz/giftCardGroup/update",
                    "{\"id\":" + groupId + ",\"name\":\"自动化测试分组-改\",\"companyName\":\"测试公司\",\"concatName\":\"张三\",\"concatMobile\":\"13800138000\",\"status\":0}");
        }

        // 3. 制卡申请 + 审核 (tzGiftCardCreateSupply)
        call("03-supply-page", HttpMethod.GET, "/tz/giftCardCreateSupply/page?pageNo=1&pageSize=10", null);
        String supplyJson = "{\"merchantId\":1,\"startNo\":99000001,\"totalAmount\":100,\"num\":2,\"validYear\":1,\"remarks\":\"自动化测试制卡\"}";
        Long supplyId = extractLongData(call("03-supply-create", HttpMethod.POST, "/tz/giftCardCreateSupply/create", supplyJson));
        if (supplyId != null) {
            call("03-supply-get", HttpMethod.GET, "/tz/giftCardCreateSupply/get?id=" + supplyId, null);
            call("03-supply-shenhe", HttpMethod.POST, "/tz/giftCardCreateSupply/submitShenhe",
                    "{\"id\":" + supplyId + ",\"status\":1,\"shenheRemarks\":\"测试审核通过\"}");
        }

        // 4. 礼品卡列表 + 制卡/库管/销售流转 (tzGiftCard)
        call("04-gc-settingGiftCard", HttpMethod.GET, "/tz/giftCard/settingGiftCard?type=giftcard&name=GIFG_CARD_SETTING", null);
        ResponseEntity<String> gcPageRes = call("04-gc-page", HttpMethod.GET, "/tz/giftCard/page?pageNo=1&pageSize=10&giftCardType=1", null);
        call("04-gc-listSimple", HttpMethod.GET, "/tz/giftCard/list-simple?pageNo=1&pageSize=20", null);

        List<Long> createdCardIds = new ArrayList<>();
        Long firstCardNo = null;
        Long lastCardNo = null;
        if (gcPageRes != null && gcPageRes.getBody() != null) {
            try {
                JSONObject obj = JSON.parseObject(gcPageRes.getBody());
                JSONArray list = obj.getJSONObject("data").getJSONArray("list");
                for (int i = 0; i < list.size(); i++) {
                    JSONObject item = list.getJSONObject(i);
                    Long cid = item.getLong("giftCardId");
                    Long cno = item.getLong("cardNo");
                    if (cid != null) createdCardIds.add(cid);
                    if (cno != null) {
                        if (firstCardNo == null || cno < firstCardNo) firstCardNo = cno;
                        if (lastCardNo == null || cno > lastCardNo) lastCardNo = cno;
                    }
                }
            } catch (Exception ignored) {}
        }
        if (createdCardIds.isEmpty()) {
            String cardJson = "{\"giftCardName\":\"测试卡\",\"cardSn\":\"SN99000001\",\"cardNo\":99000001,\"cardPass\":\"123456\","
                    + "\"giftCardCreateType\":\"1\",\"sellChannel\":1,\"giftCardType\":1,\"totalAmount\":100,\"useAmount\":0,\"buyAmount\":100,"
                    + "\"validTimeType\":1,\"suitableProdType\":0,\"overdueStatus\":1,\"putonStatus\":0,\"storeManagerId\":0,\"sellManagerId\":0,"
                    + "\"realName\":\"测试人\",\"idCard\":\"110101199001011234\",\"bindMobile\":\"13800138000\",\"useStatus\":0,\"merchantId\":1}";
            Long cid = extractLongData(call("04-gc-create", HttpMethod.POST, "/tz/giftCard/create", cardJson));
            if (cid != null) {
                createdCardIds.add(cid);
                firstCardNo = 99000001L;
                lastCardNo = 99000001L;
            }
        }

        if (!createdCardIds.isEmpty() && firstCardNo != null) {
            Long cardId = createdCardIds.get(0);
            call("04-gc-get", HttpMethod.GET, "/tz/giftCard/get?giftCardId=" + cardId, null);
            // Step 2: 工厂制卡下载二维码表格 (将 puton_status 从 -1 未制卡 -> 0 已制卡)
            call("04-gc-qrCodeCreateExcel", HttpMethod.POST, "/tz/giftCard/qrCodeCreateExcel?cardNoStart=" + firstCardNo + "&cardNoEnd=" + lastCardNo + "&putonStatus=-1", "{}");
            call("04-gc-importTemplate", HttpMethod.GET, "/tz/giftCard/importTemplate?giftCardType=1", null);
            call("04-gc-exportData", HttpMethod.POST, "/tz/giftCard/exportData?cardNoStart=" + firstCardNo + "&cardNoEnd=" + lastCardNo, "{}");
            String rangeParams = "{\"cardNoStart\":" + firstCardNo + ",\"cardNoEnd\":" + lastCardNo + "}";
            call("05-gc-doSetStoreManager", HttpMethod.POST, "/tz/giftCard/doSetStoreManager",
                    "{\"params\":" + rangeParams + ",\"storeManagerId\":2}");
            call("06-gc-doSetSellManager", HttpMethod.POST, "/tz/giftCard/doSetSellManager",
                    "{\"params\":" + rangeParams + ",\"sellManagerId\":2}");
            call("06-gc-doSellManagerSetOpened", HttpMethod.POST, "/tz/giftCard/doSellManagerSetOpened",
                    "{\"params\":" + rangeParams + "}");
            if (groupId != null) {
                call("04-gc-batchSetGroup", HttpMethod.PUT, "/tz/giftCard/batchSetGroup",
                        "{\"cardNoStart\":" + firstCardNo + ",\"cardNoEnd\":" + lastCardNo + ",\"groupIdNew\":" + groupId + "}");
            }
            call("04-gc-batchSetUserInfo", HttpMethod.PUT, "/tz/giftCard/batchSetUserInfo",
                    "{\"cardNoStart\":" + firstCardNo + ",\"cardNoEnd\":" + firstCardNo + ",\"realNameNew\":\"测试人\",\"bindMobileNew\":\"13800138000\",\"idCardNew\":\"110101199001011234\"}");
            call("04-gc-disable", HttpMethod.PUT, "/tz/giftCard/enable", "{\"giftCardId\":" + cardId + ",\"putonStatus\":2}");
            call("04-gc-enable", HttpMethod.PUT, "/tz/giftCard/enable", "{\"giftCardId\":" + cardId + ",\"putonStatus\":1}");

            // 8 & 9. 专用卡申请 & 审核
            call("08-workflow-page", HttpMethod.GET, "/tz/giftCardWorkFlow/page?pageNo=1&pageSize=10", null);
            String wfJson = "{\"name\":\"测试专用卡\",\"shopIdList\":[1],\"params\":" + rangeParams + ",\"type\":0,\"status\":0,\"merchantId\":1}";
            call("08-workflow-submit", HttpMethod.POST, "/tz/giftCardWorkFlow/submit", wfJson);
            ResponseEntity<String> wfPageRes = call("09-workflow-page-after", HttpMethod.GET, "/tz/giftCardWorkFlow/page?pageNo=1&pageSize=10", null);
            Long wfId = null;
            if (wfPageRes != null && wfPageRes.getBody() != null) {
                try {
                    JSONArray arr = JSON.parseObject(wfPageRes.getBody()).getJSONObject("data").getJSONArray("list");
                    if (!arr.isEmpty()) wfId = arr.getJSONObject(0).getLong("id");
                } catch (Exception ignored) {}
            }
            if (wfId != null) {
                call("09-workflow-shenhe", HttpMethod.POST, "/tz/giftCardWorkFlow/submitShenhe",
                        "{\"id\":" + wfId + ",\"status\":1,\"shenheRemarks\":\"通过\"}");
                call("09-workflow-delete", HttpMethod.DELETE, "/tz/giftCardWorkFlow/delete", "[" + wfId + "]");
            }

            // 10 & 11. 退换卡申请 & 审核
            call("10-recycling-page", HttpMethod.GET, "/tz/giftCardRecycling/page?pageNo=1&pageSize=10", null);
            String rcJson = "{\"params\":" + rangeParams + ",\"type\":0,\"status\":0,\"merchantId\":1,\"remarks\":\"测试退卡\"}";
            call("10-recycling-submit", HttpMethod.POST, "/tz/giftCardRecycling/submit", rcJson);
            ResponseEntity<String> rcPageRes = call("11-recycling-page-after", HttpMethod.GET, "/tz/giftCardRecycling/page?pageNo=1&pageSize=10", null);
            Long rcId = null;
            if (rcPageRes != null && rcPageRes.getBody() != null) {
                try {
                    JSONArray arr = JSON.parseObject(rcPageRes.getBody()).getJSONObject("data").getJSONArray("list");
                    if (!arr.isEmpty()) rcId = arr.getJSONObject(0).getLong("id");
                } catch (Exception ignored) {}
            }
            if (rcId != null) {
                call("11-recycling-shenhe", HttpMethod.POST, "/tz/giftCardRecycling/submitShenhe",
                        "{\"id\":" + rcId + ",\"status\":2,\"shenheRemarks\":\"测试拒绝以保留卡\"}");
                call("11-recycling-delete", HttpMethod.DELETE, "/tz/giftCardRecycling/delete", "[" + rcId + "]");
            }

            // 12. 消费结算记录
            call("12-userecord-page", HttpMethod.GET, "/tz/giftCardUseRecord/page?pageNo=1&pageSize=10", null);
            String urJson = "{\"giftCardId\":" + cardId + ",\"storeId\":1,\"orderNumber\":\"TEST_ORD_001\",\"amount\":50,\"totalAmount\":50,\"beforeAmount\":100,\"afterAmount\":50,"
                    + "\"useTime\":\"2026-12-13 12:00:00\",\"type\":2,\"status\":2,\"settlementStatus\":0,\"remark\":\"测试消费\",\"settlementPointDeduction\":0,\"settlementDeductionMoney\":0,\"settlementTotalAmountLeft\":50,\"merchantId\":1,\"cardMerchantId\":1}";
            Long urId = extractLongData(call("12-userecord-create", HttpMethod.POST, "/tz/giftCardUseRecord/create", urJson));
            if (urId != null) {
                call("12-userecord-get", HttpMethod.GET, "/tz/giftCardUseRecord/get?giftCardUseRecordId=" + urId, null);
                call("12-userecord-settle-1", HttpMethod.PUT, "/tz/giftCardUseRecord/changeSettlementStatusBatch",
                        "{\"ids\":[" + urId + "],\"settlementStatus\":1}");
                call("12-userecord-delete", HttpMethod.DELETE, "/tz/giftCardUseRecord/delete", "[" + urId + "]");
            }

            // 13. 结算付款记录
            call("13-pay-page", HttpMethod.GET, "/tz/giftCardUseRecordPay/page?pageNo=1&pageSize=10", null);
            call("13-pay-staticData", HttpMethod.POST, "/tz/giftCardUseRecordPay/staticData", "{}");
            String payJson = "{\"storeId\":1,\"shopName\":\"测试店\",\"accountName\":\"张三\",\"accountCode\":\"622202123456\",\"bankName\":\"工商银行\","
                    + "\"amount\":50,\"settlementPointDeduction\":0,\"settlementDeductionMoney\":0,\"settlementTotalAmountLeft\":50,\"status\":0,\"remark\":\"测试付款\",\"settlementNotPay\":0,\"settlementNotPayHistory\":\"0\",\"merchantId\":1}";
            Long payId = extractLongData(call("13-pay-create", HttpMethod.POST, "/tz/giftCardUseRecordPay/create", payJson));
            if (payId != null) {
                call("13-pay-submit", HttpMethod.POST, "/tz/giftCardUseRecordPay/useRecordPaySubmit", "{\"ids\":[" + payId + "]}");
                call("13-pay-notSubmit", HttpMethod.POST, "/tz/giftCardUseRecordPay/useRecordPayNotSubmit", "{\"ids\":[" + payId + "]}");
                call("13-pay-delete", HttpMethod.DELETE, "/tz/giftCardUseRecordPay/delete", "[" + payId + "]");
            }

            // 14. 礼品卡充值记录
            call("14-recharge-page", HttpMethod.GET, "/tz/giftCardRecharge/page?pageNo=1&pageSize=10", null);
            String rchJson = "{\"giftCardId\":" + cardId + ",\"amount\":100,\"beforeAmount\":100,\"afterAmount\":200,\"remark\":\"测试充值\"}";
            Long rchId = extractLongData(call("14-recharge-create", HttpMethod.POST, "/tz/giftCardRecharge/create", rchJson));
            if (rchId != null) {
                call("14-recharge-delete", HttpMethod.DELETE, "/tz/giftCardRecharge/delete", "[" + rchId + "]");
            }

            // 15. 礼品卡商品关联
            call("15-prod-page", HttpMethod.GET, "/tz/giftCardProd/page?pageNo=1&pageSize=10", null);
            String prodJson = "{\"giftCardId\":" + cardId + ",\"prodId\":1}";
            Long prodId = extractLongData(call("15-prod-create", HttpMethod.POST, "/tz/giftCardProd/create", prodJson));
            if (prodId != null) {
                call("15-prod-delete", HttpMethod.DELETE, "/tz/giftCardProd/delete", "[" + prodId + "]");
            }

            call("04-gc-deleteBatch", HttpMethod.DELETE, "/tz/giftCard/deleteBatch", JSON.toJSONString(createdCardIds));
        }

        if (supplyId != null) {
            call("03-supply-delete", HttpMethod.DELETE, "/tz/giftCardCreateSupply/delete", "[" + supplyId + "]");
        }
        if (groupId != null) {
            call("02-group-delete", HttpMethod.DELETE, "/tz/giftCardGroup/delete", "[" + groupId + "]");
        }

        // 16. 礼品卡设置 (TzGiftCardSetting -> /mt/setting)
        call("16-setting-get", HttpMethod.GET, "/mt/setting/get?storeId=0&type=gift_card", null);
        String settingSaveJson = "{\"storeId\":0,\"type\":\"gift_card\",\"name\":\"gift_card\",\"value\":\"{\\\"useLimit\\\":[\\\"2\\\"],\\\"oneLimit\\\":1000}\",\"description\":\"礼品卡全局配置\"}";
        Long settingId = extractLongData(call("16-setting-create", HttpMethod.POST, "/mt/setting/create", settingSaveJson));
        if (settingId != null) {
            call("16-setting-get-after", HttpMethod.GET, "/mt/setting/get?storeId=0&type=gift_card", null);
            call("16-setting-delete", HttpMethod.DELETE, "/mt/setting/delete", "[" + settingId + "]");
        }

        // 17, 18, 19. 店铺属性
        call("17-propType-page", HttpMethod.GET, "/tz/shopPropType/page?pageNo=1&pageSize=10", null);
        call("17-propType-listByPropType", HttpMethod.GET, "/tz/shopPropType/listByPropType", null);
        Long ptId = extractLongData(call("17-propType-create", HttpMethod.POST, "/tz/shopPropType/create",
                "{\"propName\":\"测试属性类型\",\"propType\":\"test_prop_type\",\"isSys\":\"0\",\"status\":\"0\",\"treeSort\":1}"));
        if (ptId != null) {
            call("17-propType-delete", HttpMethod.DELETE, "/tz/shopPropType/delete", "[" + ptId + "]");
        }

        call("18-propData-page", HttpMethod.GET, "/tz/shopPropData/page?pageNo=1&pageSize=10", null);
        Long pdId = extractLongData(call("18-propData-create", HttpMethod.POST, "/tz/shopPropData/create",
                "{\"treeSort\":1,\"propLabel\":\"测试标签\",\"propValue\":\"test_val\",\"propType\":\"test_prop_type\",\"isSys\":\"0\",\"adFlag\":0,\"indexShow\":1,\"status\":\"0\"}"));
        if (pdId != null) {
            call("18-propData-delete", HttpMethod.DELETE, "/tz/shopPropData/delete", "[" + pdId + "]");
        }

        call("19-propBind-page", HttpMethod.GET, "/tz/shopPropBind/page?pageNo=1&pageSize=10", null);
        Long pbId = extractLongData(call("19-propBind-create", HttpMethod.POST, "/tz/shopPropBind/create",
                "{\"propType\":\"test_prop_type\",\"propName\":\"test_val\",\"storeId\":1}"));
        if (pbId != null) {
            call("19-propBind-delete", HttpMethod.DELETE, "/tz/shopPropBind/delete", "[" + pbId + "]");
        }

        // 20 & 21. 数据字典
        call("20-dictType-page", HttpMethod.GET, "/system/dictType/page?pageNo=1&pageSize=10", null);
        call("20-dictType-listSimple", HttpMethod.GET, "/system/dictType/list-simple", null);
        call("21-dictData-page", HttpMethod.GET, "/system/dictData/page?pageNo=1&pageSize=10", null);
        call("21-dictData-listSimple", HttpMethod.GET, "/system/dictData/list-simple?dictType=tz_gift_card_puton_status", null);

        System.out.println("\n================ TRAVERSAL TEST REPORT ================");
        System.out.println("PASSES (" + passes.size() + "):");
        passes.forEach(System.out::println);
        System.out.println("\nWARNINGS (" + warnings.size() + "):");
        warnings.forEach(System.out::println);
        System.out.println("\nFAILURES (" + failures.size() + "):");
        failures.forEach(System.out::println);
        System.out.println("=======================================================\n");

        Assertions.assertTrue(failures.isEmpty(), "Traversal test failures: " + failures);
        Assertions.assertTrue(warnings.isEmpty(), "Traversal test warnings: " + warnings);
    }
}
