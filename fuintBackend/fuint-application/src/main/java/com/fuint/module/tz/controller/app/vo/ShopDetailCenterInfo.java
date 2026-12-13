package com.fuint.module.tz.controller.app.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ShopDetailCenterInfo {


    /**
     * giftCardOrderData : {"finishedTotal":"ea","unFinishedTotal":"in","accountCoupunTotal":"enim incididunt amet aliqua","accountGiftCard":"magna"}
     * cashierId : qui voluptate
     * giftCardData : {"allCountToday":-9.42934667139367E7,"payedToday":-3.6261744098979734E7,"payedMoneyToday":-6.0042966419362955E7,"refunedMoneyToday":2.8162085323967114E7}
     */

    private String cashierId;
    private String shopName;
    private String shopLogoUrl;
    private ShopGiftCardDataVo giftCardData;
    private ShopDataVo shopData;

}
