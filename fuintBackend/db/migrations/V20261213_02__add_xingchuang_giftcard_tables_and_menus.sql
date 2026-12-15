-- ============================================================================
-- Xingchuang Gift Card & System Dictionary Schema + Seed Dicts + Admin Menus
-- Target DB: fuint-db-xingchuang (MySQL 8.0+)
-- Safe & Idempotent (CREATE TABLE IF NOT EXISTS / INSERT IGNORE / ON DUPLICATE)
-- ============================================================================
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------------------------------------------------------
-- PART 1: 14 Custom Tables (2 system_dict_* + 12 tz_*)
-- ----------------------------------------------------------------------------

CREATE TABLE IF NOT EXISTS `system_dict_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `name` varchar(100) NOT NULL DEFAULT '' COMMENT '字典名称',
  `type` varchar(100) NOT NULL DEFAULT '' COMMENT '字典类型',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态:0=正常, 1=停用',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dict_type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='字典类型表';

CREATE TABLE IF NOT EXISTS `system_dict_data` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `parent_code` bigint DEFAULT '0' COMMENT '父级编号',
  `parent_codes` varchar(500) DEFAULT NULL COMMENT '所有父级编号',
  `tree_sort` int DEFAULT '0' COMMENT '排序号（升序）',
  `tree_sorts` varchar(500) DEFAULT NULL COMMENT '所有排序号',
  `tree_leaf` char(1) DEFAULT '1' COMMENT '是否最末级',
  `tree_level` decimal(4,0) DEFAULT '0' COMMENT '层次级别',
  `tree_names` varchar(500) DEFAULT NULL COMMENT '全节点名',
  `label` varchar(100) NOT NULL DEFAULT '' COMMENT '字典标签',
  `value` varchar(100) NOT NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) NOT NULL DEFAULT '' COMMENT '字典类型',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态:0=正常, 1=停用',
  `color_type` varchar(100) DEFAULT '' COMMENT '颜色类型',
  `css_class` varchar(100) DEFAULT '' COMMENT 'css 样式',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_dict_type` (`dict_type`),
  UNIQUE KEY `uk_dict_type_value` (`dict_type`, `value`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='字典数据表';

CREATE TABLE IF NOT EXISTS `tz_gift_card_group` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) NOT NULL DEFAULT '' COMMENT '名称',
  `company_name` varchar(200) DEFAULT NULL COMMENT '公司名称',
  `business_license_pic` varchar(500) DEFAULT NULL COMMENT '营业执照',
  `concat_name` varchar(64) DEFAULT NULL COMMENT '联络人',
  `concat_mobile` varchar(32) DEFAULT NULL COMMENT '联络电话',
  `status` int DEFAULT '0' COMMENT '状态：0=正常，1=删除，2=停用',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡分组';

CREATE TABLE IF NOT EXISTS `tz_gift_card` (
  `gift_card_id` bigint NOT NULL AUTO_INCREMENT COMMENT '礼品卡ID',
  `store_id` bigint DEFAULT '0' COMMENT '店铺ID',
  `gift_card_name` varchar(100) DEFAULT NULL COMMENT '礼品卡名称',
  `sub_title` varchar(100) DEFAULT NULL COMMENT '副标题',
  `card_sn` varchar(64) DEFAULT NULL COMMENT '编号',
  `card_no` bigint DEFAULT NULL COMMENT '卡号',
  `card_pass` varchar(128) DEFAULT NULL COMMENT '密码',
  `salt` varchar(64) DEFAULT NULL COMMENT '盐值',
  `gift_card_create_type` varchar(32) DEFAULT '1' COMMENT '发售类型：1=晟达·心悦',
  `sell_channel` int DEFAULT '1' COMMENT '发售渠道',
  `gift_card_type` int DEFAULT '1' COMMENT '类型: 1=不记名不挂失，2=积分卡有密码，3=会员卡实名',
  `cash_condition` decimal(15,2) DEFAULT '0.00' COMMENT '使用条件',
  `total_amount` decimal(15,2) DEFAULT '0.00' COMMENT '卡面金额',
  `use_amount` decimal(15,2) DEFAULT '0.00' COMMENT '已使用金额',
  `buy_amount` decimal(15,2) DEFAULT '0.00' COMMENT '购买金额',
  `valid_time_type` int DEFAULT '1' COMMENT '生效类型: 1=固定时间',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `after_receive_days` int DEFAULT '0' COMMENT '领券后X天起生效',
  `valid_days` int DEFAULT '0' COMMENT '有效天数',
  `stocks` int DEFAULT '0' COMMENT '库存',
  `suitable_prod_type` int DEFAULT '0' COMMENT '适用商品类型: 0=全部商品, 1=指定参与, 2=指定不参与',
  `limit_num` int DEFAULT '1' COMMENT '每个用户领券上限',
  `version` int DEFAULT '0' COMMENT '版本号',
  `overdue_status` int DEFAULT '1' COMMENT '礼品卡过期状态: 0=过期, 1=未过期',
  `puton_status` int DEFAULT '-1' COMMENT '投放状态: -1=未制卡,0=已制卡,1=已投放,2=已下架,3=等待审核,6=入库,9=出库,12=换卡',
  `store_manager_id` bigint DEFAULT '0' COMMENT '库管账号ID',
  `sell_manager_id` bigint DEFAULT '0' COMMENT '销售账号ID',
  `user_id` varchar(64) DEFAULT NULL COMMENT '用户ID',
  `group_id` bigint DEFAULT NULL COMMENT '分组ID',
  `real_name` varchar(64) DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(64) DEFAULT NULL COMMENT '身份证号码',
  `bind_mobile` varchar(32) DEFAULT NULL COMMENT '绑定手机号',
  `use_status` int DEFAULT '0' COMMENT '使用状态：0=未使用，1=使用中',
  `store_manager_get_time` datetime DEFAULT NULL COMMENT '库管接管时间',
  `sell_manager_get_time` datetime DEFAULT NULL COMMENT '销售接管时间',
  `gen_time` datetime DEFAULT NULL COMMENT '制卡时间',
  `enable_time` datetime DEFAULT NULL COMMENT '启用时间',
  `receive_time` datetime DEFAULT NULL COMMENT '绑定时间',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `zhuanyong_flag` int DEFAULT '0' COMMENT '是否专用：0=否，1=是',
  `huishou_date` datetime DEFAULT NULL COMMENT '回收时间',
  `huanka_date` datetime DEFAULT NULL COMMENT '换卡时间',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `merchant_no` varchar(64) DEFAULT NULL COMMENT '商户号',
  PRIMARY KEY (`gift_card_id`),
  KEY `idx_card_no` (`card_no`),
  KEY `idx_card_sn` (`card_sn`),
  KEY `idx_puton_status` (`puton_status`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_store_id` (`store_id`),
  KEY `idx_group_id` (`group_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡';

CREATE TABLE IF NOT EXISTS `tz_gift_card_create_supply` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `start_no` bigint DEFAULT NULL COMMENT '卡起始编号',
  `total_amount` decimal(15,2) DEFAULT '0.00' COMMENT '卡面金额',
  `num` int DEFAULT '0' COMMENT '卡数量',
  `valid_year` int DEFAULT '1' COMMENT '有效年数',
  `status` int DEFAULT '0' COMMENT '状态：0=待审核，1=审核通过，2=审核拒绝',
  `shenhe_remarks` varchar(500) DEFAULT NULL COMMENT '审核意见',
  `gift_card_ids` text COMMENT '礼品卡列表',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`id`),
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='制卡申请';

CREATE TABLE IF NOT EXISTS `tz_gift_card_prod` (
  `gift_card_prod_id` bigint NOT NULL AUTO_INCREMENT COMMENT '礼品卡商品ID',
  `gift_card_id` bigint DEFAULT NULL COMMENT '礼品卡ID',
  `prod_id` bigint DEFAULT NULL COMMENT '商品ID',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `store_id` bigint DEFAULT '0' COMMENT '所属店铺ID',
  PRIMARY KEY (`gift_card_prod_id`),
  KEY `idx_gift_card_id` (`gift_card_id`),
  KEY `idx_prod_id` (`prod_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡商品关联信息';

CREATE TABLE IF NOT EXISTS `tz_gift_card_recharge` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '礼品卡充值记录id',
  `gift_card_id` bigint DEFAULT NULL COMMENT '礼品卡ID',
  `amount` decimal(15,2) DEFAULT '0.00' COMMENT '充值金额',
  `before_amount` decimal(15,2) DEFAULT '0.00' COMMENT '充值前金额',
  `after_amount` decimal(15,2) DEFAULT '0.00' COMMENT '充值后金额',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_gift_card_id` (`gift_card_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡充值记录';

CREATE TABLE IF NOT EXISTS `tz_gift_card_recycling` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `gift_card_ids` text COMMENT '礼品卡列表',
  `type` int DEFAULT '0' COMMENT '类型：0=回收卡（退卡），1=换卡',
  `status` int DEFAULT '0' COMMENT '状态：0=待审核，1=审核通过，2=审核拒绝',
  `shenhe_remarks` varchar(500) DEFAULT NULL COMMENT '审核意见',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `merchant_no` varchar(64) DEFAULT NULL COMMENT '商户号',
  PRIMARY KEY (`id`),
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡回收';

CREATE TABLE IF NOT EXISTS `tz_gift_card_use_record` (
  `gift_card_use_record_id` bigint NOT NULL AUTO_INCREMENT COMMENT '礼品卡使用记录id',
  `gift_card_id` bigint DEFAULT NULL COMMENT '礼品卡ID',
  `user_id` varchar(64) DEFAULT NULL COMMENT '用户ID',
  `store_id` bigint DEFAULT '0' COMMENT '商家店铺ID',
  `cashier_id` varchar(64) DEFAULT NULL COMMENT '收银员ID',
  `order_number` varchar(64) DEFAULT NULL COMMENT '订单流水号',
  `amount` decimal(15,2) DEFAULT '0.00' COMMENT '消费金额',
  `total_amount` decimal(15,2) DEFAULT '0.00' COMMENT '订单总金额',
  `before_amount` decimal(15,2) DEFAULT '0.00' COMMENT '消费前金额',
  `after_amount` decimal(15,2) DEFAULT '0.00' COMMENT '消费后金额',
  `use_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '使用时间',
  `type` int DEFAULT '0' COMMENT '类型：0=线上订单，1=小程序收银，2=后台收银，3=用户扫码',
  `status` int DEFAULT '0' COMMENT '使用状态: 0=未使用, 1=冻结, 2=已使用',
  `settlement_status` int DEFAULT '0' COMMENT '结算状态：0=未入账, 1=已入帐，2=已结算',
  `cacl_date` datetime DEFAULT NULL COMMENT '入账时间',
  `settlement_date` datetime DEFAULT NULL COMMENT '结算时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` int DEFAULT '0' COMMENT '是否删除：0=未删除，1=已删除',
  `settlement_point_deduction` decimal(10,4) DEFAULT '0.0000' COMMENT '结算扣点',
  `settlement_deduction_money` decimal(15,2) DEFAULT '0.00' COMMENT '结算扣点金额',
  `settlement_total_amount_left` decimal(15,2) DEFAULT '0.00' COMMENT '结算后最终金额',
  `user_type` int DEFAULT '0' COMMENT '用户类型：0=心悦，1=心悦汇',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `card_merchant_id` int DEFAULT '0' COMMENT '卡所属商户ID',
  `merchant_no` varchar(64) DEFAULT NULL COMMENT '商户号',
  `card_merchant_no` varchar(64) DEFAULT NULL COMMENT '礼品卡商户号',
  PRIMARY KEY (`gift_card_use_record_id`),
  KEY `idx_gift_card_id` (`gift_card_id`),
  KEY `idx_store_id` (`store_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_use_time` (`use_time`),
  KEY `idx_settlement_status` (`settlement_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡使用记录';

CREATE TABLE IF NOT EXISTS `tz_gift_card_use_record_pay` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '结算ID',
  `store_id` bigint DEFAULT '0' COMMENT '商家店铺ID',
  `shop_name` varchar(100) DEFAULT NULL COMMENT '店铺名称',
  `mobile` varchar(32) DEFAULT NULL COMMENT '店铺手机',
  `account_name` varchar(100) DEFAULT NULL COMMENT '开户人',
  `account_code` varchar(64) DEFAULT NULL COMMENT '银行卡',
  `bank_name` varchar(100) DEFAULT NULL COMMENT '收款方开户行',
  `bank_no` varchar(64) DEFAULT NULL COMMENT '开户行联行号',
  `amount` decimal(15,2) DEFAULT '0.00' COMMENT '金额',
  `settlement_point_deduction` decimal(10,4) DEFAULT '0.0000' COMMENT '结算扣点',
  `settlement_deduction_money` decimal(15,2) DEFAULT '0.00' COMMENT '结算扣点金额',
  `settlement_total_amount_left` decimal(15,2) DEFAULT '0.00' COMMENT '结算后最终金额',
  `cacl_date_start` datetime DEFAULT NULL COMMENT '入账最小时间',
  `cacl_date_end` datetime DEFAULT NULL COMMENT '入账最大时间',
  `settlement_date` datetime DEFAULT NULL COMMENT '结算时间',
  `pay_date` datetime DEFAULT NULL COMMENT '支付时间',
  `status` int DEFAULT '0' COMMENT '状态: 0=未支付, 1=已支付',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `gift_card_group_id` bigint DEFAULT NULL COMMENT '分组ID',
  `gift_card_group_name` varchar(100) DEFAULT NULL COMMENT '分组名称',
  `settlement_not_pay` decimal(15,2) DEFAULT '0.00' COMMENT '未支付金额',
  `settlement_not_pay_history` text COMMENT '未支付金额历史',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `merchant_no` varchar(64) DEFAULT NULL COMMENT '商户号',
  PRIMARY KEY (`id`),
  KEY `idx_store_id` (`store_id`),
  KEY `idx_merchant_id` (`merchant_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='礼品卡付款记录';

CREATE TABLE IF NOT EXISTS `tz_gift_card_work_flow` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) DEFAULT NULL COMMENT '名称',
  `shop_ids` text COMMENT '店铺列表',
  `gift_card_ids` text COMMENT '礼品卡列表',
  `company_name` varchar(200) DEFAULT NULL COMMENT '公司名称',
  `business_license_pic` varchar(500) DEFAULT NULL COMMENT '营业执照',
  `concat_name` varchar(64) DEFAULT NULL COMMENT '联络人',
  `concat_mobile` varchar(32) DEFAULT NULL COMMENT '联络电话',
  `type` int DEFAULT '0' COMMENT '类型：0=设置专用，1=设置非专用',
  `status` int DEFAULT '0' COMMENT '状态：0=待审核，1=审核通过，2=审核拒绝',
  `shenhe_remarks` varchar(500) DEFAULT NULL COMMENT '审核意见',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  `group_id` bigint DEFAULT NULL COMMENT '分组ID',
  `merchant_id` bigint DEFAULT '0' COMMENT '所属商户ID',
  `merchant_no` varchar(64) DEFAULT NULL COMMENT '商户号',
  PRIMARY KEY (`id`),
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='专用卡管理';

CREATE TABLE IF NOT EXISTS `tz_shop_prop_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `prop_name` varchar(100) NOT NULL DEFAULT '' COMMENT '属性名称',
  `prop_type` varchar(100) NOT NULL DEFAULT '' COMMENT '属性类型',
  `is_sys` char(1) DEFAULT '0' COMMENT '是否系统内置：1=是，0=否',
  `status` char(1) DEFAULT '0' COMMENT '状态：0=正常，1=删除，2=停用',
  `tree_sort` int DEFAULT '0' COMMENT '排序',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`id`),
  KEY `idx_prop_type` (`prop_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='店铺属性类型';

CREATE TABLE IF NOT EXISTS `tz_shop_prop_data` (
  `prop_id` bigint NOT NULL AUTO_INCREMENT COMMENT '属性编码',
  `tree_sort` decimal(10,0) DEFAULT '0' COMMENT '本级排序号（升序）',
  `prop_label` varchar(100) NOT NULL DEFAULT '' COMMENT '属性标签',
  `prop_value` varchar(100) NOT NULL DEFAULT '' COMMENT '属性键值',
  `prop_type` varchar(100) NOT NULL DEFAULT '' COMMENT '属性类型',
  `is_sys` char(1) DEFAULT '0' COMMENT '系统内置：1=是，0=否',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `icon_url` varchar(500) DEFAULT NULL COMMENT '图标',
  `ad_flag` int DEFAULT '0' COMMENT '是否开启广告：0=不启用，1=启用',
  `index_show` int DEFAULT '0' COMMENT '首页显示：0=不显示，1=显示',
  `status` char(1) DEFAULT '0' COMMENT '状态：0=正常，1=删除，2=停用',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建者',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新者',
  `update_date` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`prop_id`),
  KEY `idx_prop_type` (`prop_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='店铺属性内容';

CREATE TABLE IF NOT EXISTS `tz_shop_prop_bind` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `prop_type` varchar(100) DEFAULT NULL COMMENT '属性类型',
  `prop_name` varchar(100) DEFAULT NULL COMMENT '属性名称',
  `store_id` bigint DEFAULT '0' COMMENT '店铺ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '绑定时间',
  PRIMARY KEY (`id`),
  KEY `idx_store_id` (`store_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商家属性绑定';


-- ----------------------------------------------------------------------------
-- PART 2: Seed Dictionaries (system_dict_type & system_dict_data)
-- ----------------------------------------------------------------------------

INSERT IGNORE INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`) VALUES
('是否(数字)', 'infra_boolean_int', 0, '是否枚举(数字)', 'admin', 'admin', b'0'),
('是否(字符)', 'infra_boolean_string', 0, '是否枚举(字符)', 'admin', 'admin', b'0'),
('字典数据状态', 'system_dict_data_status', 0, '字典数据状态', 'admin', 'admin', b'0'),
('字典类型状态', 'system_dict_type_status', 0, '字典类型状态', 'admin', 'admin', b'0'),
('礼品卡发售类型', 'tz_gift_card_gift_card_create_type', 0, '礼品卡发售类型', 'admin', 'admin', b'0'),
('礼品卡发售渠道', 'tz_gift_card_sell_channel', 0, '礼品卡发售渠道', 'admin', 'admin', b'0'),
('礼品卡类型', 'tz_gift_card_gift_card_type', 0, '礼品卡类型', 'admin', 'admin', b'0'),
('礼品卡面额', 'tz_gift_card_total_amount', 0, '礼品卡卡面金额', 'admin', 'admin', b'0'),
('礼品卡生效类型', 'tz_gift_card_valid_time_type', 0, '礼品卡生效类型', 'admin', 'admin', b'0'),
('礼品卡适用商品类型', 'tz_gift_card_suitable_prod_type', 0, '礼品卡适用商品类型', 'admin', 'admin', b'0'),
('礼品卡过期状态', 'tz_gift_card_overdue_status', 0, '礼品卡过期状态', 'admin', 'admin', b'0'),
('礼品卡投放状态', 'tz_gift_card_puton_status', 0, '礼品卡投放状态', 'admin', 'admin', b'0'),
('礼品卡使用状态', 'tz_gift_card_use_status', 0, '礼品卡使用状态', 'admin', 'admin', b'0'),
('礼品卡是否专用', 'tz_gift_card_zhuanyong_flag', 0, '礼品卡是否专用', 'admin', 'admin', b'0'),
('制卡申请面额', 'tz_gift_card_create_supply_total_amount', 0, '制卡申请面额', 'admin', 'admin', b'0'),
('制卡申请状态', 'tz_gift_card_create_supply_status', 0, '制卡申请审核状态', 'admin', 'admin', b'0'),
('礼品卡分组状态', 'tz_gift_card_group_status', 0, '礼品卡分组状态', 'admin', 'admin', b'0'),
('礼品卡回收类型', 'tz_gift_card_recycling_type', 0, '礼品卡回收类型', 'admin', 'admin', b'0'),
('礼品卡回收状态', 'tz_gift_card_recycling_status', 0, '礼品卡回收审核状态', 'admin', 'admin', b'0'),
('礼品卡消费类型', 'tz_gift_card_use_record_type', 0, '礼品卡使用记录类型', 'admin', 'admin', b'0'),
('礼品卡消费状态', 'tz_gift_card_use_record_status', 0, '礼品卡使用记录状态', 'admin', 'admin', b'0'),
('礼品卡结算状态', 'tz_gift_card_use_record_settlement_status', 0, '礼品卡使用记录结算状态', 'admin', 'admin', b'0'),
('礼品卡使用记录删除标记', 'tz_gift_card_use_record_del_flag', 0, '删除标记', 'admin', 'admin', b'0'),
('礼品卡用户类型', 'tz_gift_card_use_record_user_type', 0, '用户类型', 'admin', 'admin', b'0'),
('礼品卡付款状态', 'tz_gift_card_use_record_pay_status', 0, '付款记录状态', 'admin', 'admin', b'0'),
('专用卡流程类型', 'tz_gift_card_work_flow_type', 0, '专用卡流程类型', 'admin', 'admin', b'0'),
('专用卡流程状态', 'tz_gift_card_work_flow_status', 0, '专用卡流程状态', 'admin', 'admin', b'0'),
('店铺属性是否内置', 'tz_shop_prop_data_is_sys', 0, '系统内置标记', 'admin', 'admin', b'0'),
('店铺属性是否开启广告', 'tz_shop_prop_data_ad_flag', 0, '广告开关', 'admin', 'admin', b'0'),
('店铺属性首页显示', 'tz_shop_prop_data_index_show', 0, '首页显示开关', 'admin', 'admin', b'0'),
('店铺属性内容状态', 'tz_shop_prop_data_status', 0, '店铺属性内容状态', 'admin', 'admin', b'0'),
('店铺属性类型状态', 'tz_shop_prop_type_status', 0, '店铺属性类型状态', 'admin', 'admin', b'0');

INSERT IGNORE INTO `system_dict_data` (`tree_sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `creator`, `updater`, `deleted`) VALUES
(1, '否', '0', 'infra_boolean_int', 0, 'info', 'admin', 'admin', b'0'),
(2, '是', '1', 'infra_boolean_int', 0, 'success', 'admin', 'admin', b'0'),
(1, '否', '0', 'infra_boolean_string', 0, 'info', 'admin', 'admin', b'0'),
(2, '是', '1', 'infra_boolean_string', 0, 'success', 'admin', 'admin', b'0'),
(1, '正常', '0', 'system_dict_data_status', 0, 'success', 'admin', 'admin', b'0'),
(2, '停用', '1', 'system_dict_data_status', 0, 'danger', 'admin', 'admin', b'0'),
(1, '正常', '0', 'system_dict_type_status', 0, 'success', 'admin', 'admin', b'0'),
(2, '停用', '1', 'system_dict_type_status', 0, 'danger', 'admin', 'admin', b'0'),
(1, '晟达·心悦', '1', 'tz_gift_card_gift_card_create_type', 0, 'primary', 'admin', 'admin', b'0'),
(0, '渠道0', '0', 'tz_gift_card_sell_channel', 0, 'info', 'admin', 'admin', b'0'),
(1, '渠道1', '1', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(2, '渠道2', '2', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(3, '渠道3', '3', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(4, '渠道4', '4', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(5, '渠道5', '5', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(6, '渠道6', '6', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(7, '渠道7', '7', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(8, '渠道8', '8', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(9, '渠道9', '9', 'tz_gift_card_sell_channel', 0, 'primary', 'admin', 'admin', b'0'),
(1, '不记名不挂失', '1', 'tz_gift_card_gift_card_type', 0, 'primary', 'admin', 'admin', b'0'),
(2, '积分卡有密码', '2', 'tz_gift_card_gift_card_type', 0, 'warning', 'admin', 'admin', b'0'),
(3, '会员卡实名', '3', 'tz_gift_card_gift_card_type', 0, 'success', 'admin', 'admin', b'0'),
(1, '100', '100', 'tz_gift_card_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(2, '500', '500', 'tz_gift_card_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(3, '1000', '1000', 'tz_gift_card_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(4, '5000', '5000', 'tz_gift_card_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(5, '10000', '10000', 'tz_gift_card_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(1, '固定时间', '1', 'tz_gift_card_valid_time_type', 0, 'primary', 'admin', 'admin', b'0'),
(1, '全部商品参与', '0', 'tz_gift_card_suitable_prod_type', 0, 'success', 'admin', 'admin', b'0'),
(2, '指定商品参与', '1', 'tz_gift_card_suitable_prod_type', 0, 'primary', 'admin', 'admin', b'0'),
(3, '指定商品不参与', '2', 'tz_gift_card_suitable_prod_type', 0, 'warning', 'admin', 'admin', b'0'),
(1, '过期', '0', 'tz_gift_card_overdue_status', 0, 'danger', 'admin', 'admin', b'0'),
(2, '未过期', '1', 'tz_gift_card_overdue_status', 0, 'success', 'admin', 'admin', b'0'),
(1, '未制卡', '-1', 'tz_gift_card_puton_status', 0, 'info', 'admin', 'admin', b'0'),
(2, '已制卡', '0', 'tz_gift_card_puton_status', 0, 'primary', 'admin', 'admin', b'0'),
(3, '已投放', '1', 'tz_gift_card_puton_status', 0, 'success', 'admin', 'admin', b'0'),
(4, '已下架', '2', 'tz_gift_card_puton_status', 0, 'danger', 'admin', 'admin', b'0'),
(5, '等待审核', '3', 'tz_gift_card_puton_status', 0, 'warning', 'admin', 'admin', b'0'),
(6, '入库', '6', 'tz_gift_card_puton_status', 0, 'primary', 'admin', 'admin', b'0'),
(7, '出库', '9', 'tz_gift_card_puton_status', 0, 'warning', 'admin', 'admin', b'0'),
(8, '换卡', '12', 'tz_gift_card_puton_status', 0, 'info', 'admin', 'admin', b'0'),
(1, '未使用', '0', 'tz_gift_card_use_status', 0, 'info', 'admin', 'admin', b'0'),
(2, '使用中', '1', 'tz_gift_card_use_status', 0, 'success', 'admin', 'admin', b'0'),
(1, '否', '0', 'tz_gift_card_zhuanyong_flag', 0, 'info', 'admin', 'admin', b'0'),
(2, '是', '1', 'tz_gift_card_zhuanyong_flag', 0, 'warning', 'admin', 'admin', b'0'),
(1, '100', '100', 'tz_gift_card_create_supply_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(2, '500', '500', 'tz_gift_card_create_supply_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(3, '1000', '1000', 'tz_gift_card_create_supply_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(4, '5000', '5000', 'tz_gift_card_create_supply_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(5, '10000', '10000', 'tz_gift_card_create_supply_total_amount', 0, 'primary', 'admin', 'admin', b'0'),
(1, '待审核', '0', 'tz_gift_card_create_supply_status', 0, 'warning', 'admin', 'admin', b'0'),
(2, '审核通过', '1', 'tz_gift_card_create_supply_status', 0, 'success', 'admin', 'admin', b'0'),
(3, '审核拒绝', '2', 'tz_gift_card_create_supply_status', 0, 'danger', 'admin', 'admin', b'0'),
(1, '正常', '0', 'tz_gift_card_group_status', 0, 'success', 'admin', 'admin', b'0'),
(2, '删除', '1', 'tz_gift_card_group_status', 0, 'danger', 'admin', 'admin', b'0'),
(3, '停用', '2', 'tz_gift_card_group_status', 0, 'info', 'admin', 'admin', b'0'),
(1, '回收卡（退卡）', '0', 'tz_gift_card_recycling_type', 0, 'warning', 'admin', 'admin', b'0'),
(2, '换卡', '1', 'tz_gift_card_recycling_type', 0, 'primary', 'admin', 'admin', b'0'),
(1, '待审核', '0', 'tz_gift_card_recycling_status', 0, 'warning', 'admin', 'admin', b'0'),
(2, '审核通过', '1', 'tz_gift_card_recycling_status', 0, 'success', 'admin', 'admin', b'0'),
(3, '审核拒绝', '2', 'tz_gift_card_recycling_status', 0, 'danger', 'admin', 'admin', b'0'),
(1, '线上订单', '0', 'tz_gift_card_use_record_type', 0, 'primary', 'admin', 'admin', b'0'),
(2, '小程序收银', '1', 'tz_gift_card_use_record_type', 0, 'success', 'admin', 'admin', b'0'),
(3, '后台收银', '2', 'tz_gift_card_use_record_type', 0, 'warning', 'admin', 'admin', b'0'),
(4, '用户扫码', '3', 'tz_gift_card_use_record_type', 0, 'info', 'admin', 'admin', b'0'),
(1, '未使用', '0', 'tz_gift_card_use_record_status', 0, 'info', 'admin', 'admin', b'0'),
(2, '冻结', '1', 'tz_gift_card_use_record_status', 0, 'warning', 'admin', 'admin', b'0'),
(3, '已使用', '2', 'tz_gift_card_use_record_status', 0, 'success', 'admin', 'admin', b'0'),
(1, '未入账', '0', 'tz_gift_card_use_record_settlement_status', 0, 'info', 'admin', 'admin', b'0'),
(2, '已入账', '1', 'tz_gift_card_use_record_settlement_status', 0, 'warning', 'admin', 'admin', b'0'),
(3, '已结算', '2', 'tz_gift_card_use_record_settlement_status', 0, 'success', 'admin', 'admin', b'0'),
(1, '未删除', '0', 'tz_gift_card_use_record_del_flag', 0, 'success', 'admin', 'admin', b'0'),
(2, '已删除', '1', 'tz_gift_card_use_record_del_flag', 0, 'danger', 'admin', 'admin', b'0'),
(1, '心悦', '0', 'tz_gift_card_use_record_user_type', 0, 'primary', 'admin', 'admin', b'0'),
(2, '心悦汇', '1', 'tz_gift_card_use_record_user_type', 0, 'success', 'admin', 'admin', b'0'),
(1, '未支付', '0', 'tz_gift_card_use_record_pay_status', 0, 'warning', 'admin', 'admin', b'0'),
(2, '已支付', '1', 'tz_gift_card_use_record_pay_status', 0, 'success', 'admin', 'admin', b'0'),
(1, '设置专用', '0', 'tz_gift_card_work_flow_type', 0, 'primary', 'admin', 'admin', b'0'),
(2, '设置非专用', '1', 'tz_gift_card_work_flow_type', 0, 'info', 'admin', 'admin', b'0'),
(1, '待审核', '0', 'tz_gift_card_work_flow_status', 0, 'warning', 'admin', 'admin', b'0'),
(2, '审核通过', '1', 'tz_gift_card_work_flow_status', 0, 'success', 'admin', 'admin', b'0'),
(3, '审核拒绝', '2', 'tz_gift_card_work_flow_status', 0, 'danger', 'admin', 'admin', b'0'),
(1, '否', '0', 'tz_shop_prop_data_is_sys', 0, 'info', 'admin', 'admin', b'0'),
(2, '是', '1', 'tz_shop_prop_data_is_sys', 0, 'success', 'admin', 'admin', b'0'),
(1, '不启用', '0', 'tz_shop_prop_data_ad_flag', 0, 'info', 'admin', 'admin', b'0'),
(2, '启用', '1', 'tz_shop_prop_data_ad_flag', 0, 'success', 'admin', 'admin', b'0'),
(1, '不显示', '0', 'tz_shop_prop_data_index_show', 0, 'info', 'admin', 'admin', b'0'),
(2, '显示', '1', 'tz_shop_prop_data_index_show', 0, 'success', 'admin', 'admin', b'0'),
(1, '正常', '0', 'tz_shop_prop_data_status', 0, 'success', 'admin', 'admin', b'0'),
(2, '删除', '1', 'tz_shop_prop_data_status', 0, 'danger', 'admin', 'admin', b'0'),
(3, '停用', '2', 'tz_shop_prop_data_status', 0, 'info', 'admin', 'admin', b'0'),
(1, '正常', '0', 'tz_shop_prop_type_status', 0, 'success', 'admin', 'admin', b'0'),
(2, '删除', '1', 'tz_shop_prop_type_status', 0, 'danger', 'admin', 'admin', b'0'),
(3, '停用', '2', 'tz_shop_prop_type_status', 0, 'info', 'admin', 'admin', b'0');


-- ----------------------------------------------------------------------------
-- PART 3: Roles (21, 22, 23), Menus (t_source 300-399), Role Bindings (t_duty_source)
-- ----------------------------------------------------------------------------

INSERT INTO `t_duty` (`merchant_id`, `duty_id`, `duty_name`, `status`, `description`, `duty_type`) VALUES
(0, 21, '礼品卡管理员', 'A', '礼品卡管理员(roleGiftCardManager)', '1'),
(0, 22, '礼品卡库管', 'A', '礼品卡库管(roleStoreManager)', '1'),
(0, 23, '礼品卡销售', 'A', '礼品卡销售(roleSellManager)', '1')
ON DUPLICATE KEY UPDATE
  `duty_name` = VALUES(`duty_name`),
  `status` = 'A',
  `description` = VALUES(`description`),
  `duty_type` = VALUES(`duty_type`);

-- Level 1 Directory: 礼品卡管理 (source_id = 300)
INSERT INTO `t_source` (`source_id`, `merchant_id`, `source_name`, `source_code`, `path`, `ename`, `new_icon`, `status`, `source_level`, `source_style`, `is_menu`, `description`, `parent_id`, `is_log`, `icon`) VALUES
(300, 0, '礼品卡管理', 'giftcard', 'giftcard', 'GiftCard', 'money', 'A', 1, '0', 1, '兴创礼品卡全生命周期管理', NULL, 1, 'money'),

-- Level 2 Pages under 礼品卡管理 (parent_id = 300)
(301, 0, '礼品卡统计', 'tz/tzGiftCard/giftCardStaticIndex', 'tz/tzGiftCard/giftCardStaticIndex', 'GiftCardStaticIndex', 'chart', 'A', 2, '1', 1, '礼品卡数据统计看板', 300, 1, NULL),
(302, 0, '礼品卡列表', 'tz/tzGiftCard/index', 'tz/tzGiftCard/index', 'TzGiftCardIndex', 'list', 'A', 2, '2', 1, '礼品卡主档管理', 300, 1, NULL),
(303, 0, '制卡管理', 'tz/tzGiftCard/TzGiftCardCreateIndex', 'tz/tzGiftCard/TzGiftCardCreateIndex', 'TzGiftCardCreateIndex', 'build', 'A', 2, '3', 1, '礼品卡制卡与二维码导出', 300, 1, NULL),
(304, 0, '制卡申请', 'tz/tzGiftCardCreateSupply/index', 'tz/tzGiftCardCreateSupply/index', 'TzGiftCardCreateSupplyIndex', 'form', 'A', 2, '4', 1, '制卡申请与审核', 300, 1, NULL),
(305, 0, '库管管理', 'tz/tzGiftCard/TzGiftCardStoreManageIndex', 'tz/tzGiftCard/TzGiftCardStoreManageIndex', 'TzGiftCardStoreManageIndex', 'shopping', 'A', 2, '5', 1, '礼品卡入库与库管流转', 300, 1, NULL),
(306, 0, '销售管理', 'tz/tzGiftCard/TzGiftCardSellManageIndex', 'tz/tzGiftCard/TzGiftCardSellManageIndex', 'TzGiftCardSellManageIndex', 'peoples', 'A', 2, '6', 1, '礼品卡出库销售管理', 300, 1, NULL),
(307, 0, '礼品卡分组', 'tz/tzGiftCardGroup/index', 'tz/tzGiftCardGroup/index', 'TzGiftCardGroupIndex', 'tree', 'A', 2, '7', 1, '企业/客户礼品卡分组', 300, 1, NULL),
(308, 0, '专用卡申请', 'tz/tzGiftCard/TzGiftCardWorkFlowCreate', 'tz/tzGiftCard/TzGiftCardWorkFlowCreate', 'TzGiftCardWorkFlowCreate', 'edit', 'A', 2, '8', 1, '发起专用卡绑定申请', 300, 1, NULL),
(309, 0, '专用卡审核', 'tz/tzGiftCardWorkFlow/index', 'tz/tzGiftCardWorkFlow/index', 'TzGiftCardWorkFlowIndex', 'checkbox', 'A', 2, '9', 1, '专用卡申请审批流', 300, 1, NULL),
(310, 0, '退换卡申请', 'tz/tzGiftCard/TzGiftCardRecyclingCreate', 'tz/tzGiftCard/TzGiftCardRecyclingCreate', 'TzGiftCardRecyclingCreate', 'switch', 'A', 2, '10', 1, '发起礼品卡回收或换卡', 300, 1, NULL),
(311, 0, '退换卡审核', 'tz/tzGiftCardRecycling/index', 'tz/tzGiftCardRecycling/index', 'TzGiftCardRecyclingIndex', 'clipboard', 'A', 2, '11', 1, '回收/换卡审批记录', 300, 1, NULL),
(312, 0, '消费结算记录', 'tz/tzGiftCardUseRecord/index', 'tz/tzGiftCardUseRecord/index', 'TzGiftCardUseRecordIndex', 'table', 'A', 2, '12', 1, '礼品卡消费核销与结算入账', 300, 1, NULL),
(313, 0, '结算付款记录', 'tz/tzGiftCardUseRecordPay/index', 'tz/tzGiftCardUseRecordPay/index', 'TzGiftCardUseRecordPayIndex', 'excel', 'A', 2, '13', 1, '商家结算打款记录', 300, 1, NULL),
(314, 0, '礼品卡充值记录', 'tz/tzGiftCardRecharge/index', 'tz/tzGiftCardRecharge/index', 'TzGiftCardRechargeIndex', 'log', 'A', 2, '14', 1, '礼品卡充值明细', 300, 1, NULL),
(315, 0, '礼品卡商品关联', 'tz/tzGiftCardProd/index', 'tz/tzGiftCardProd/index', 'TzGiftCardProdIndex', 'link', 'A', 2, '15', 1, '适用商品绑定管理', 300, 1, NULL),
(316, 0, '礼品卡设置', 'tz/tzGiftCard/TzGiftCardSetting', 'tz/tzGiftCard/TzGiftCardSetting', 'TzGiftCardSetting', 'system', 'A', 2, '16', 1, '礼品卡使用规则与限额设置', 300, 1, NULL),

-- Level 2 Pages under 店铺管理 (parent_id = 84)
(320, 0, '店铺属性类型', 'tz/tzShopPropType/index', 'tz/tzShopPropType/index', 'TzShopPropTypeIndex', 'select', 'A', 2, '10', 1, '店铺属性类型管理', 84, 1, NULL),
(321, 0, '店铺属性内容', 'tz/tzShopPropData/index', 'tz/tzShopPropData/index', 'TzShopPropDataIndex', 'select', 'A', 2, '11', 1, '店铺属性字典内容', 84, 1, NULL),
(322, 0, '商家属性绑定', 'tz/tzShopPropBind/index', 'tz/tzShopPropBind/index', 'TzShopPropBindIndex', 'select', 'A', 2, '12', 1, '商家属性绑定关系', 84, 1, NULL),

-- Level 2 Pages under 系统管理 (parent_id = 15)
(325, 0, '数据字典管理', 'system/systemDictType/index', 'system/systemDictType/index', 'SystemDictTypeIndex', 'dict', 'A', 2, '8', 1, '数据字典类型与键值管理', 15, 1, NULL),
(326, 0, '字典数据明细', 'system/systemDictData/index', 'system/systemDictData/index', 'SystemDictDataIndex', 'dict', 'A', 2, '9', 1, '数据字典明细列表', 15, 1, NULL),

-- Level 3 Button & API Permissions (is_menu = 0; path '/' -> ':' matches @pms.hasPermission & checkPermission)
(330, 0, '礼品卡查询', 'tz/giftCard/query', 'tz/giftCard/query', 'TzGiftCardQuery', 'select', 'A', 3, '1', 0, NULL, 302, 1, NULL),
(331, 0, '礼品卡新增', 'tz/giftCard/create', 'tz/giftCard/create', 'TzGiftCardCreate', 'select', 'A', 3, '2', 0, NULL, 302, 1, NULL),
(332, 0, '礼品卡修改', 'tz/giftCard/update', 'tz/giftCard/update', 'TzGiftCardUpdate', 'select', 'A', 3, '3', 0, NULL, 302, 1, NULL),
(333, 0, '礼品卡删除', 'tz/giftCard/delete', 'tz/giftCard/delete', 'TzGiftCardDelete', 'select', 'A', 3, '4', 0, NULL, 302, 1, NULL),
(334, 0, '礼品卡导入', 'platform/giftCard/import', 'platform/giftCard/import', 'PlatformGiftCardImport', 'select', 'A', 3, '5', 0, NULL, 302, 1, NULL),
(335, 0, '礼品卡绑定', 'platform/giftCard/bind', 'platform/giftCard/bind', 'PlatformGiftCardBind', 'select', 'A', 3, '6', 0, NULL, 302, 1, NULL),
(336, 0, '礼品卡启用流转', 'platform/giftCard/enable', 'platform/giftCard/enable', 'PlatformGiftCardEnable', 'select', 'A', 3, '7', 0, NULL, 302, 1, NULL),
(337, 0, '礼品卡平台删除', 'platform/giftCard/delete', 'platform/giftCard/delete', 'PlatformGiftCardDelete', 'select', 'A', 3, '8', 0, NULL, 302, 1, NULL),
(338, 0, '礼品卡导出', 'platform/giftCard/export', 'platform/giftCard/export', 'PlatformGiftCardExport', 'select', 'A', 3, '9', 0, NULL, 302, 1, NULL),
(339, 0, '礼品卡设置分组', 'platform/giftCard/setgroup', 'platform/giftCard/setgroup', 'PlatformGiftCardSetGroup', 'select', 'A', 3, '10', 0, NULL, 302, 1, NULL),
(340, 0, '礼品卡设置实名', 'platform/giftCard/setuserinfo', 'platform/giftCard/setuserinfo', 'PlatformGiftCardSetUserInfo', 'select', 'A', 3, '11', 0, NULL, 302, 1, NULL),
(341, 0, '礼品卡二维码下载', 'platform/giftCard/qrdownload', 'platform/giftCard/qrdownload', 'PlatformGiftCardQrDownload', 'select', 'A', 3, '12', 0, NULL, 302, 1, NULL),
(342, 0, '礼品卡保存', 'platform/giftCard/save', 'platform/giftCard/save', 'PlatformGiftCardSave', 'select', 'A', 3, '13', 0, NULL, 302, 1, NULL),
(343, 0, '礼品卡设置专用', 'platform/giftCard/setzhuanyong', 'platform/giftCard/setzhuanyong', 'PlatformGiftCardSetZhuanyong', 'select', 'A', 3, '14', 0, NULL, 302, 1, NULL),
(344, 0, '礼品卡统计导出', 'platform/giftCard/staticDownload', 'platform/giftCard/staticDownload', 'PlatformGiftCardStaticDownload', 'select', 'A', 3, '15', 0, NULL, 301, 1, NULL),

(345, 0, '制卡申请查询', 'tz/giftCardCreateSupply/query', 'tz/giftCardCreateSupply/query', 'TzSupplyQuery', 'select', 'A', 3, '1', 0, NULL, 304, 1, NULL),
(346, 0, '制卡申请新增', 'tz/giftCardCreateSupply/create', 'tz/giftCardCreateSupply/create', 'TzSupplyCreate', 'select', 'A', 3, '2', 0, NULL, 304, 1, NULL),
(347, 0, '制卡申请修改', 'tz/giftCardCreateSupply/update', 'tz/giftCardCreateSupply/update', 'TzSupplyUpdate', 'select', 'A', 3, '3', 0, NULL, 304, 1, NULL),
(348, 0, '制卡申请删除', 'tz/giftCardCreateSupply/delete', 'tz/giftCardCreateSupply/delete', 'TzSupplyDelete', 'select', 'A', 3, '4', 0, NULL, 304, 1, NULL),
(349, 0, '制卡申请审核', 'giftcard/tz-gift-card-create-supply/shenhe', 'giftcard/tz-gift-card-create-supply/shenhe', 'TzSupplyShenhe', 'select', 'A', 3, '5', 0, NULL, 304, 1, NULL),

(350, 0, '分组查询', 'tz/giftCardGroup/query', 'tz/giftCardGroup/query', 'TzGroupQuery', 'select', 'A', 3, '1', 0, NULL, 307, 1, NULL),
(351, 0, '分组新增', 'tz/giftCardGroup/create', 'tz/giftCardGroup/create', 'TzGroupCreate', 'select', 'A', 3, '2', 0, NULL, 307, 1, NULL),
(352, 0, '分组修改', 'tz/giftCardGroup/update', 'tz/giftCardGroup/update', 'TzGroupUpdate', 'select', 'A', 3, '3', 0, NULL, 307, 1, NULL),
(353, 0, '分组删除', 'tz/giftCardGroup/delete', 'tz/giftCardGroup/delete', 'TzGroupDelete', 'select', 'A', 3, '4', 0, NULL, 307, 1, NULL),

(354, 0, '专用卡查询', 'tz/giftCardWorkFlow/query', 'tz/giftCardWorkFlow/query', 'TzWorkFlowQuery', 'select', 'A', 3, '1', 0, NULL, 309, 1, NULL),
(355, 0, '专用卡新增', 'tz/giftCardWorkFlow/create', 'tz/giftCardWorkFlow/create', 'TzWorkFlowCreate', 'select', 'A', 3, '2', 0, NULL, 309, 1, NULL),
(356, 0, '专用卡修改', 'tz/giftCardWorkFlow/update', 'tz/giftCardWorkFlow/update', 'TzWorkFlowUpdate', 'select', 'A', 3, '3', 0, NULL, 309, 1, NULL),
(357, 0, '专用卡删除', 'tz/giftCardWorkFlow/delete', 'tz/giftCardWorkFlow/delete', 'TzWorkFlowDelete', 'select', 'A', 3, '4', 0, NULL, 309, 1, NULL),
(358, 0, '专用卡审核', 'giftcard/giftCardWorkFlow/shenhe', 'giftcard/giftCardWorkFlow/shenhe', 'TzWorkFlowShenhe', 'select', 'A', 3, '5', 0, NULL, 309, 1, NULL),

(359, 0, '退换卡查询', 'tz/giftCardRecycling/query', 'tz/giftCardRecycling/query', 'TzRecyclingQuery', 'select', 'A', 3, '1', 0, NULL, 311, 1, NULL),
(360, 0, '退换卡新增', 'tz/giftCardRecycling/create', 'tz/giftCardRecycling/create', 'TzRecyclingCreate', 'select', 'A', 3, '2', 0, NULL, 311, 1, NULL),
(361, 0, '退换卡修改', 'tz/giftCardRecycling/update', 'tz/giftCardRecycling/update', 'TzRecyclingUpdate', 'select', 'A', 3, '3', 0, NULL, 311, 1, NULL),
(362, 0, '退换卡删除', 'tz/giftCardRecycling/delete', 'tz/giftCardRecycling/delete', 'TzRecyclingDelete', 'select', 'A', 3, '4', 0, NULL, 311, 1, NULL),
(363, 0, '退换卡审核', 'giftcard/giftCardRecycling/shenhe', 'giftcard/giftCardRecycling/shenhe', 'TzRecyclingShenhe', 'select', 'A', 3, '5', 0, NULL, 311, 1, NULL),

(364, 0, '消费记录查询', 'tz/giftCardUseRecord/query', 'tz/giftCardUseRecord/query', 'TzUseRecordQuery', 'select', 'A', 3, '1', 0, NULL, 312, 1, NULL),
(365, 0, '消费记录新增', 'tz/giftCardUseRecord/create', 'tz/giftCardUseRecord/create', 'TzUseRecordCreate', 'select', 'A', 3, '2', 0, NULL, 312, 1, NULL),
(366, 0, '消费记录修改', 'tz/giftCardUseRecord/update', 'tz/giftCardUseRecord/update', 'TzUseRecordUpdate', 'select', 'A', 3, '3', 0, NULL, 312, 1, NULL),
(367, 0, '消费记录删除', 'tz/giftCardUseRecord/delete', 'tz/giftCardUseRecord/delete', 'TzUseRecordDelete', 'select', 'A', 3, '4', 0, NULL, 312, 1, NULL),
(368, 0, '消费记录平台更新', 'platform/giftCardUseRecord/update', 'platform/giftCardUseRecord/update', 'PlatformUseRecordUpdate', 'select', 'A', 3, '5', 0, NULL, 312, 1, NULL),
(369, 0, '消费记录汇总导出', 'platform/giftCardUseRecord/exportData', 'platform/giftCardUseRecord/exportData', 'PlatformUseRecordExport', 'select', 'A', 3, '6', 0, NULL, 312, 1, NULL),
(370, 0, '消费记录明细导出', 'platform/giftCardUseRecord/exportDataDetail', 'platform/giftCardUseRecord/exportDataDetail', 'PlatformUseRecordExportDetail', 'select', 'A', 3, '7', 0, NULL, 312, 1, NULL),
(371, 0, '未入账操作', 'platform/giftCard/settlementStatus0', 'platform/giftCard/settlementStatus0', 'PlatformSettle0', 'select', 'A', 3, '8', 0, NULL, 312, 1, NULL),
(372, 0, '已入账操作', 'platform/giftCard/settlementStatus1', 'platform/giftCard/settlementStatus1', 'PlatformSettle1', 'select', 'A', 3, '9', 0, NULL, 312, 1, NULL),
(373, 0, '已入账导出', 'platform/giftCard/settlementStatus1Export', 'platform/giftCard/settlementStatus1Export', 'PlatformSettle1Export', 'select', 'A', 3, '10', 0, NULL, 312, 1, NULL),
(374, 0, '已结算导出', 'platform/giftCard/settlementStatus2Export', 'platform/giftCard/settlementStatus2Export', 'PlatformSettle2Export', 'select', 'A', 3, '11', 0, NULL, 312, 1, NULL),

(375, 0, '付款记录查询', 'tz/giftCardUseRecordPay/query', 'tz/giftCardUseRecordPay/query', 'TzUseRecordPayQuery', 'select', 'A', 3, '1', 0, NULL, 313, 1, NULL),
(376, 0, '付款记录新增', 'tz/giftCardUseRecordPay/create', 'tz/giftCardUseRecordPay/create', 'TzUseRecordPayCreate', 'select', 'A', 3, '2', 0, NULL, 313, 1, NULL),
(377, 0, '付款记录修改', 'tz/giftCardUseRecordPay/update', 'tz/giftCardUseRecordPay/update', 'TzUseRecordPayUpdate', 'select', 'A', 3, '3', 0, NULL, 313, 1, NULL),
(378, 0, '付款记录删除', 'tz/giftCardUseRecordPay/delete', 'tz/giftCardUseRecordPay/delete', 'TzUseRecordPayDelete', 'select', 'A', 3, '4', 0, NULL, 313, 1, NULL),

(379, 0, '充值记录查询', 'tz/giftCardRecharge/query', 'tz/giftCardRecharge/query', 'TzRechargeQuery', 'select', 'A', 3, '1', 0, NULL, 314, 1, NULL),
(380, 0, '充值记录新增', 'tz/giftCardRecharge/create', 'tz/giftCardRecharge/create', 'TzRechargeCreate', 'select', 'A', 3, '2', 0, NULL, 314, 1, NULL),
(381, 0, '充值记录修改', 'tz/giftCardRecharge/update', 'tz/giftCardRecharge/update', 'TzRechargeUpdate', 'select', 'A', 3, '3', 0, NULL, 314, 1, NULL),
(382, 0, '充值记录删除', 'tz/giftCardRecharge/delete', 'tz/giftCardRecharge/delete', 'TzRechargeDelete', 'select', 'A', 3, '4', 0, NULL, 314, 1, NULL),

(383, 0, '关联商品查询', 'tz/giftCardProd/query', 'tz/giftCardProd/query', 'TzProdQuery', 'select', 'A', 3, '1', 0, NULL, 315, 1, NULL),
(384, 0, '关联商品新增', 'tz/giftCardProd/create', 'tz/giftCardProd/create', 'TzProdCreate', 'select', 'A', 3, '2', 0, NULL, 315, 1, NULL),
(385, 0, '关联商品修改', 'tz/giftCardProd/update', 'tz/giftCardProd/update', 'TzProdUpdate', 'select', 'A', 3, '3', 0, NULL, 315, 1, NULL),
(386, 0, '关联商品删除', 'tz/giftCardProd/delete', 'tz/giftCardProd/delete', 'TzProdDelete', 'select', 'A', 3, '4', 0, NULL, 315, 1, NULL),

(387, 0, '店铺属性类型操作', 'tz/shopPropType/query', 'tz/shopPropType/query', 'TzShopPropTypeQuery', 'select', 'A', 3, '1', 0, NULL, 320, 1, NULL),
(388, 0, '店铺属性类型新增', 'tz/shopPropType/create', 'tz/shopPropType/create', 'TzShopPropTypeCreate', 'select', 'A', 3, '2', 0, NULL, 320, 1, NULL),
(389, 0, '店铺属性类型修改', 'tz/shopPropType/update', 'tz/shopPropType/update', 'TzShopPropTypeUpdate', 'select', 'A', 3, '3', 0, NULL, 320, 1, NULL),
(390, 0, '店铺属性类型删除', 'tz/shopPropType/delete', 'tz/shopPropType/delete', 'TzShopPropTypeDelete', 'select', 'A', 3, '4', 0, NULL, 320, 1, NULL),

(391, 0, '店铺属性内容查询', 'tz/shopPropData/query', 'tz/shopPropData/query', 'TzShopPropDataQuery', 'select', 'A', 3, '1', 0, NULL, 321, 1, NULL),
(392, 0, '店铺属性内容新增', 'tz/shopPropData/create', 'tz/shopPropData/create', 'TzShopPropDataCreate', 'select', 'A', 3, '2', 0, NULL, 321, 1, NULL),
(393, 0, '店铺属性内容修改', 'tz/shopPropData/update', 'tz/shopPropData/update', 'TzShopPropDataUpdate', 'select', 'A', 3, '3', 0, NULL, 321, 1, NULL),
(394, 0, '店铺属性内容删除', 'tz/shopPropData/delete', 'tz/shopPropData/delete', 'TzShopPropDataDelete', 'select', 'A', 3, '4', 0, NULL, 321, 1, NULL),

(395, 0, '商家属性绑定查询', 'tz/shopPropBind/query', 'tz/shopPropBind/query', 'TzShopPropBindQuery', 'select', 'A', 3, '1', 0, NULL, 322, 1, NULL),
(396, 0, '商家属性绑定新增', 'tz/shopPropBind/create', 'tz/shopPropBind/create', 'TzShopPropBindCreate', 'select', 'A', 3, '2', 0, NULL, 322, 1, NULL),
(397, 0, '商家属性绑定修改', 'tz/shopPropBind/update', 'tz/shopPropBind/update', 'TzShopPropBindUpdate', 'select', 'A', 3, '3', 0, NULL, 322, 1, NULL),
(398, 0, '商家属性绑定删除', 'tz/shopPropBind/delete', 'tz/shopPropBind/delete', 'TzShopPropBindDelete', 'select', 'A', 3, '4', 0, NULL, 322, 1, NULL),

(399, 0, '字典类型查询', 'system/dictType/query', 'system/dictType/query', 'SysDictTypeQuery', 'select', 'A', 3, '1', 0, NULL, 325, 1, NULL),
(400, 0, '字典类型新增', 'system/dictType/create', 'system/dictType/create', 'SysDictTypeCreate', 'select', 'A', 3, '2', 0, NULL, 325, 1, NULL),
(401, 0, '字典类型修改', 'system/dictType/update', 'system/dictType/update', 'SysDictTypeUpdate', 'select', 'A', 3, '3', 0, NULL, 325, 1, NULL),
(402, 0, '字典类型删除', 'system/dictType/delete', 'system/dictType/delete', 'SysDictTypeDelete', 'select', 'A', 3, '4', 0, NULL, 325, 1, NULL),

(403, 0, '字典数据查询', 'system/dictData/query', 'system/dictData/query', 'SysDictDataQuery', 'select', 'A', 3, '1', 0, NULL, 326, 1, NULL),
(404, 0, '字典数据新增', 'system/dictData/create', 'system/dictData/create', 'SysDictDataCreate', 'select', 'A', 3, '2', 0, NULL, 326, 1, NULL),
(405, 0, '字典数据修改', 'system/dictData/update', 'system/dictData/update', 'SysDictDataUpdate', 'select', 'A', 3, '3', 0, NULL, 326, 1, NULL),
(406, 0, '字典数据删除', 'system/dictData/delete', 'system/dictData/delete', 'SysDictDataDelete', 'select', 'A', 3, '4', 0, NULL, 326, 1, NULL),
(407, 0, '礼品卡批量入库', 'platform/giftCard/ruku', 'platform/giftCard/ruku', 'PlatformGiftCardRuku', 'select', 'A', 3, '16', 0, NULL, 303, 1, NULL),
(408, 0, '字典类型查询(连字符)', 'system/dict-type/query', 'system/dict-type/query', 'SysDictTypeDashQuery', 'select', 'A', 3, '5', 0, NULL, 325, 1, NULL),
(409, 0, '字典类型新增(连字符)', 'system/dict-type/create', 'system/dict-type/create', 'SysDictTypeDashCreate', 'select', 'A', 3, '6', 0, NULL, 325, 1, NULL),
(410, 0, '字典类型修改(连字符)', 'system/dict-type/update', 'system/dict-type/update', 'SysDictTypeDashUpdate', 'select', 'A', 3, '7', 0, NULL, 325, 1, NULL),
(411, 0, '字典类型删除(连字符)', 'system/dict-type/delete', 'system/dict-type/delete', 'SysDictTypeDashDelete', 'select', 'A', 3, '8', 0, NULL, 325, 1, NULL),
(412, 0, '字典数据查询(连字符)', 'system/dict-data/query', 'system/dict-data/query', 'SysDictDataDashQuery', 'select', 'A', 3, '5', 0, NULL, 326, 1, NULL),
(413, 0, '字典数据新增(连字符)', 'system/dict-data/create', 'system/dict-data/create', 'SysDictDataDashCreate', 'select', 'A', 3, '6', 0, NULL, 326, 1, NULL),
(414, 0, '字典数据修改(连字符)', 'system/dict-data/update', 'system/dict-data/update', 'SysDictDataDashUpdate', 'select', 'A', 3, '7', 0, NULL, 326, 1, NULL),
(415, 0, '字典数据删除(连字符)', 'system/dict-data/delete', 'system/dict-data/delete', 'SysDictDataDashDelete', 'select', 'A', 3, '8', 0, NULL, 326, 1, NULL)
ON DUPLICATE KEY UPDATE
  `source_name` = VALUES(`source_name`),
  `source_code` = VALUES(`source_code`),
  `path` = VALUES(`path`),
  `ename` = VALUES(`ename`),
  `new_icon` = VALUES(`new_icon`),
  `status` = 'A',
  `source_level` = VALUES(`source_level`),
  `source_style` = VALUES(`source_style`),
  `is_menu` = VALUES(`is_menu`),
  `parent_id` = VALUES(`parent_id`);

-- Grant ALL new sources (300..415) to both duty_id = 21 (礼品卡管理员) and duty_id = 2 (系统管理员)
INSERT INTO `t_duty_source` (`duty_id`, `source_id`)
SELECT 21, s.`source_id`
FROM `t_source` s
WHERE s.`source_id` BETWEEN 300 AND 415
  AND NOT EXISTS (
    SELECT 1 FROM `t_duty_source` ds WHERE ds.`duty_id` = 21 AND ds.`source_id` = s.`source_id`
  );

INSERT INTO `t_duty_source` (`duty_id`, `source_id`)
SELECT 2, s.`source_id`
FROM `t_source` s
WHERE s.`source_id` BETWEEN 300 AND 415
  AND NOT EXISTS (
    SELECT 1 FROM `t_duty_source` ds WHERE ds.`duty_id` = 2 AND ds.`source_id` = s.`source_id`
  );

-- Seed default gift card setting row in mt_setting so /tz/giftCard/settingGiftCard never returns empty 200
INSERT INTO `mt_setting` (`MERCHANT_ID`, `STORE_ID`, `TYPE`, `NAME`, `VALUE`, `DESCRIPTION`, `CREATE_TIME`, `UPDATE_TIME`, `OPERATOR`, `STATUS`)
SELECT 1, 0, 'giftcard', 'GIFG_CARD_SETTING', '{"cardDescList":[]}', '礼品卡制卡说明配置', NOW(), NOW(), 'admin', 'A'
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM `mt_setting` WHERE `TYPE` = 'giftcard' AND `NAME` = 'GIFG_CARD_SETTING' AND `MERCHANT_ID` = 1
);

SET FOREIGN_KEY_CHECKS = 1;
