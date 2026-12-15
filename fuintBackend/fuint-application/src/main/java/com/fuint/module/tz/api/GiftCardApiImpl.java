package com.fuint.module.tz.api;

import com.fuint.common.service.AccountService;
import com.fuint.module.tz.controller.admin.giftcard.vo.TzGiftCardPageReqVO;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

@Service
public class GiftCardApiImpl implements GiftCardApi {

    @Resource
    private AccountService sysUserService;

    @Override
    public void setDataScopeCondition(TzGiftCardPageReqVO giftCard, Long userId)  {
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
}
