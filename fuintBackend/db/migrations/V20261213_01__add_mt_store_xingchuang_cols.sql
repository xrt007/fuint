-- 兴创会员系统扩展字段补齐脚本（对齐 MtStore.java 实体）
-- 适用库：fuint-db-xingchuang

ALTER TABLE `mt_store`
  ADD COLUMN `wx_sp_mch_id` varchar(64) DEFAULT NULL COMMENT '微信特约商户号',
  ADD COLUMN `wx_sp_app_id` varchar(64) DEFAULT NULL COMMENT '微信服务商AppId',
  ADD COLUMN `bank_no` varchar(64) DEFAULT NULL COMMENT '结算银行账号',
  ADD COLUMN `gift_card_group_id` bigint DEFAULT NULL COMMENT '关联礼品卡分组ID',
  ADD COLUMN `gift_card_open_flag` int DEFAULT 0 COMMENT '是否开启礼品卡核销(0否 1是)',
  ADD COLUMN `shop_props` varchar(500) DEFAULT NULL COMMENT '店铺扩展属性';

-- 为默认测试商户 10001 设置默认营业门店
UPDATE `mt_store` SET `is_default` = 'Y' WHERE `id` = 2 AND `merchant_id` = 1;
