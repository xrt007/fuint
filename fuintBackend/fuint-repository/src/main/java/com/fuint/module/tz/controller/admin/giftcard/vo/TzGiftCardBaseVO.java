package com.fuint.module.tz.controller.admin.giftcard.vo;

import lombok.Data;

/**
 * 礼品卡 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TzGiftCardBaseVO {
    public interface Fields {
        String giftCardId = "gift_card_id";
        String storeId = "store_id";
        String giftCardName = "gift_card_name";
        String subTitle = "sub_title";
        String cardSn = "card_sn";
        String cardNo = "card_no";
        String cardPass = "card_pass";
        String salt = "salt";
        String giftCardCreateType = "gift_card_create_type";
        String sellChannel = "sell_channel";
        String giftCardType = "gift_card_type";
        String cashCondition = "cash_condition";
        String totalAmount = "total_amount";
        String useAmount = "use_amount";
        String buyAmount = "buy_amount";
        String validTimeType = "valid_time_type";
        String startTime = "start_time";
        String endTime = "end_time";
        String afterReceiveDays = "after_receive_days";
        String validDays = "valid_days";
        String stocks = "stocks";
        String suitableProdType = "suitable_prod_type";
        String limitNum = "limit_num";
        String version = "version";
        String overdueStatus = "overdue_status";
        String putonStatus = "puton_status";
        String storeManagerId = "store_manager_id";
        String sellManagerId = "sell_manager_id";
        String userId = "user_id";
        String groupId = "group_id";
        String realName = "real_name";
        String idCard = "id_card";
        String bindMobile = "bind_mobile";
        String useStatus = "use_status";
        String storeManagerGetTime = "store_manager_get_time";
        String sellManagerGetTime = "sell_manager_get_time";
        String genTime = "gen_time";
        String enableTime = "enable_time";
        String receiveTime = "receive_time";
        String createBy = "create_by";
        String createDate = "create_date";
        String updateBy = "update_by";
        String updateDate = "update_date";
        String zhuanyongFlag = "zhuanyong_flag";
        String huishouDate = "huishou_date";
        String huankaDate = "huanka_date";
        String merchantId = "merchant_id";
        String merchantNo = "merchant_no";
    }

    /**
     * ---------------额外数据---------------
     */

}
