-- ============================================================================
-- V20261216_02: Online Coupon <-> Offline Gift Card Bidirectional Exchange
--               + RoleGiftCardManager (duty_id = 21) 4 Level-2 Menus
-- ============================================================================
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `tz_card_coupon_exchange_rule` (
  `id`                   BIGINT        NOT NULL AUTO_INCREMENT COMMENT '规则ID',
  `merchant_id`          INT           NOT NULL DEFAULT 0 COMMENT '商户ID',
  `store_id`             INT           NOT NULL DEFAULT 0 COMMENT '适用门店ID（0=全门店）',
  `rule_code`            VARCHAR(64)   NOT NULL COMMENT '规则编码',
  `rule_name`            VARCHAR(120)  NOT NULL COMMENT '规则名称',
  `direction`            VARCHAR(32)   NOT NULL COMMENT '方向：ONLINE_TO_OFFLINE/OFFLINE_TO_ONLINE/BIDIRECTIONAL',
  `coupon_id`            INT           NOT NULL COMMENT '关联线上卡券模板ID（mt_coupon.ID）',
  `coupon_type`          VARCHAR(8)    NOT NULL DEFAULT 'C' COMMENT '线上券类型：C/P/T',
  `coupon_qty`           INT           NOT NULL DEFAULT 1 COMMENT '配比：线上券张数',
  `gift_card_group_id`   BIGINT        NOT NULL COMMENT '关联线下礼品卡分组ID（tz_gift_card_group.id）',
  `gift_card_face_amt`   DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT '要求的礼品卡面额',
  `gift_card_qty`        INT           NOT NULL DEFAULT 1 COMMENT '配比：线下礼品卡张数',
  `amount_check_mode`    VARCHAR(32)   NOT NULL DEFAULT 'STRICT_EQUAL' COMMENT '金额校验：STRICT_EQUAL/MIN_THRESHOLD',
  `require_card_pass`    TINYINT(1)    NOT NULL DEFAULT 0 COMMENT '线下转线上是否强制核验卡密',
  `audit_amount_limit`   DECIMAL(12,2) NOT NULL DEFAULT 5000.00 COMMENT '触发二级审批的金额阈值',
  `audit_count_limit`    INT           NOT NULL DEFAULT 10 COMMENT '触发二级审批的张数阈值',
  `reverse_hours_limit`  INT           NOT NULL DEFAULT 24 COMMENT '允许一键冲正的小时窗口',
  `valid_start_time`     DATETIME      DEFAULT NULL COMMENT '规则生效开始时间',
  `valid_end_time`       DATETIME      DEFAULT NULL COMMENT '规则生效结束时间',
  `status`               TINYINT       NOT NULL DEFAULT 1 COMMENT '状态：1启用 0停用',
  `create_by`            VARCHAR(64)   DEFAULT 'system',
  `create_time`          DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`          DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`              TINYINT(1)    NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_rule_code` (`merchant_id`, `rule_code`, `deleted`),
  KEY `idx_coupon_group` (`merchant_id`, `coupon_id`, `gift_card_group_id`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='卡券与礼品卡双向兑换映射规则表';

CREATE TABLE IF NOT EXISTS `tz_card_coupon_exchange_order` (
  `id`                BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `exchange_no`       VARCHAR(40)   NOT NULL COMMENT '全局唯一兑换单号',
  `idempotent_key`    VARCHAR(64)   NOT NULL COMMENT '前端防重幂等键',
  `merchant_id`       INT           NOT NULL DEFAULT 0 COMMENT '商户ID',
  `store_id`          INT           NOT NULL DEFAULT 0 COMMENT '操作门店ID',
  `rule_id`           BIGINT        NOT NULL COMMENT '命中的兑换规则ID',
  `direction`         VARCHAR(32)   NOT NULL COMMENT 'ONLINE_TO_OFFLINE / OFFLINE_TO_ONLINE',
  `exec_mode`         VARCHAR(16)   NOT NULL DEFAULT 'SINGLE' COMMENT '执行模式：SINGLE单笔 / BATCH批量',
  `member_user_id`    INT           NOT NULL COMMENT '关联会员ID（mt_user.ID）',
  `member_mobile`     VARCHAR(32)   DEFAULT NULL COMMENT '会员手机号',
  `source_count`      INT           NOT NULL DEFAULT 1 COMMENT '核销源权益总张数',
  `source_total_amt`  DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT '核销源权益总面额',
  `target_count`      INT           NOT NULL DEFAULT 1 COMMENT '发放目标权益总张数',
  `target_total_amt`  DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT '发放目标权益总面额',
  `order_status`      VARCHAR(24)   NOT NULL COMMENT 'PENDING_AUDIT/APPROVED/REJECTED/SUCCESS/REVERSED/FAILED',
  `operator_id`       BIGINT        NOT NULL COMMENT '操作礼品卡管理员ID',
  `operator_name`     VARCHAR(64)   NOT NULL COMMENT '操作员账号名',
  `auditor_id`        BIGINT        DEFAULT NULL COMMENT '二级审批人ID',
  `audit_time`        DATETIME      DEFAULT NULL COMMENT '审批时间',
  `reverse_deadline`  DATETIME      DEFAULT NULL COMMENT '允许冲正截止时间',
  `reversed_time`     DATETIME      DEFAULT NULL COMMENT '实际冲正时间',
  `reversed_by`       VARCHAR(64)   DEFAULT NULL COMMENT '冲正操作人',
  `reverse_reason`    VARCHAR(255)  DEFAULT NULL COMMENT '冲正原因',
  `remark`            VARCHAR(255)  DEFAULT NULL COMMENT '业务备注',
  `create_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_exchange_no` (`exchange_no`),
  UNIQUE KEY `uk_idempotent_key` (`idempotent_key`),
  KEY `idx_ledger_query` (`merchant_id`, `store_id`, `direction`, `order_status`, `create_time`),
  KEY `idx_member_user` (`member_user_id`, `create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='卡券与礼品卡双向兑换主单表';

CREATE TABLE IF NOT EXISTS `tz_card_coupon_exchange_item` (
  `id`                   BIGINT        NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `order_id`             BIGINT        NOT NULL COMMENT '兑换主单ID',
  `exchange_no`          VARCHAR(40)   NOT NULL COMMENT '兑换单号',
  `user_coupon_id`       INT           DEFAULT NULL COMMENT '关联线上会员券ID',
  `user_coupon_code`     VARCHAR(64)   DEFAULT NULL COMMENT '线上券核销码',
  `coupon_amount`        DECIMAL(12,2) DEFAULT 0.00 COMMENT '线上券面额',
  `gift_card_id`         BIGINT        DEFAULT NULL COMMENT '关联线下礼品卡ID',
  `gift_card_no`         BIGINT        DEFAULT NULL COMMENT '线下礼品卡号',
  `gift_card_amount`     DECIMAL(12,2) DEFAULT 0.00 COMMENT '线下礼品卡面额',
  `before_snapshot_json` JSON          NOT NULL COMMENT '兑换前双方完整字段快照',
  `after_snapshot_json`  JSON          NOT NULL COMMENT '兑换后双方字段快照',
  `item_status`          VARCHAR(24)   NOT NULL DEFAULT 'SUCCESS' COMMENT '明细状态：FROZEN/SUCCESS/REVERSED/FAILED',
  `create_time`          DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`),
  KEY `idx_coupon_code` (`user_coupon_code`),
  KEY `idx_gift_card_no` (`gift_card_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='卡券与礼品卡双向兑换明细及快照表';

CREATE TABLE IF NOT EXISTS `tz_card_coupon_exchange_audit` (
  `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '轨迹ID',
  `order_id`      BIGINT       NOT NULL COMMENT '关联兑换主单ID',
  `exchange_no`   VARCHAR(40)  NOT NULL COMMENT '兑换单号',
  `action_type`   VARCHAR(32)  NOT NULL COMMENT 'SUBMIT/APPROVE/REJECT/EXECUTE/REVERSE',
  `actor_id`      BIGINT       NOT NULL COMMENT '操作人ID',
  `actor_name`    VARCHAR(64)  NOT NULL COMMENT '操作人姓名',
  `comment`       VARCHAR(500) DEFAULT NULL COMMENT '审批意见或冲正说明',
  `client_ip`     VARCHAR(64)  DEFAULT NULL COMMENT '操作来源IP',
  `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_order_action` (`order_id`, `create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='双向兑换审批与红冲全链路审计表';

-- Extend dict for puton_status = 15 (已转线上卡券)
INSERT IGNORE INTO `system_dict_data`
(`tree_sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES
(15, '已转线上卡券', '15', 'tz_gift_card_puton_status', 0, 'warning', '线下礼品卡兑换转为线上卡券', 'system', NOW(), 'system', NOW(), b'0');

-- Register 4 Level-2 Menus under 礼品卡管理 (parent_id = 300, IDs 420~423 avoid 320/321 collision)
INSERT INTO `t_source` (`source_id`, `merchant_id`, `source_name`, `source_code`, `path`, `ename`, `new_icon`, `status`, `source_level`, `source_style`, `is_menu`, `description`, `parent_id`, `is_log`, `icon`)
VALUES
(420, 0, '卡券兑换工作台', 'tz/giftCard/exchange/exec', 'tz/tzGiftCard/ExchangeWorkbench', 'TzExchangeWorkbench', 'guide', 'A', 2, '18', 1, '线上卡券与线下礼品卡双向扫码/批量兑换', 300, 1, 'guide'),
(421, 0, '兑换映射规则', 'tz/giftCard/exchangeRule/manage', 'tz/tzGiftCard/ExchangeRuleIndex', 'TzExchangeRuleIndex', 'tree', 'A', 2, '19', 1, '配置线上下卡券礼品卡可兑换白名单与阈值', 300, 1, 'tree'),
(422, 0, '批量兑换审批', 'tz/giftCard/exchange/audit', 'tz/tzGiftCard/ExchangeAuditIndex', 'TzExchangeAuditIndex', 'checkbox', 'A', 2, '20', 1, '大额及批量兑换申请二级审批', 300, 1, 'checkbox'),
(423, 0, '兑换流水与对账', 'tz/giftCard/exchange/ledger', 'tz/tzGiftCard/ExchangeLedgerIndex', 'TzExchangeLedgerIndex', 'money', 'A', 2, '21', 1, '兑换流水查询、24h一键冲正及财务对账', 300, 1, 'money')
ON DUPLICATE KEY UPDATE
  `source_name` = VALUES(`source_name`),
  `is_menu` = 1,
  `status` = 'A',
  `parent_id` = 300,
  `path` = VALUES(`path`);

-- Grant to Super Admin (duty_id = 2) and Gift Card Manager (duty_id = 21)
INSERT IGNORE INTO `t_duty_source` (`duty_id`, `source_id`) VALUES
(2, 420), (2, 421), (2, 422), (2, 423),
(21, 420), (21, 421), (21, 422), (21, 423);
