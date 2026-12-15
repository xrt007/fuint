-- ============================================================================
-- V20261216_01: Dual-End Hot-Swappable Skin Engine Tables + 6 Built-in Presets
-- ============================================================================
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `sys_skin_theme` (
  `id`                BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `merchant_id`       INT          NOT NULL DEFAULT 0 COMMENT '商户ID（0=平台公共皮肤）',
  `skin_code`         VARCHAR(64)  NOT NULL COMMENT '皮肤唯一编码',
  `skin_name`         VARCHAR(100) NOT NULL COMMENT '皮肤展示名称',
  `category`          VARCHAR(32)  NOT NULL DEFAULT 'BRAND' COMMENT '分类：BUILTIN/BRAND/FESTIVAL/DARK',
  `mode`              VARCHAR(16)  NOT NULL DEFAULT 'light' COMMENT '明暗模式：light/dark',
  `preview_cover`     VARCHAR(500) DEFAULT NULL COMMENT '皮肤预览缩略图URL',
  `skin_config_json`  JSON         NOT NULL COMMENT '完整 .skin.json 皮肤配置体',
  `config_sha256`     VARCHAR(64)  NOT NULL COMMENT '配置体SHA256摘要（用于ETag协商）',
  `version`           VARCHAR(32)  NOT NULL DEFAULT '1.0.0' COMMENT '语义版本号',
  `allow_user_select` TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '是否开放给C端用户自主选用：1是 0否',
  `is_builtin`        TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '是否官方内置（不可删除）',
  `status`            TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：0草稿 1已发布 2已停用',
  `sort_order`        INT          NOT NULL DEFAULT 100 COMMENT '排序号',
  `create_by`         VARCHAR(64)  DEFAULT 'system' COMMENT '创建人',
  `create_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_by`         VARCHAR(64)  DEFAULT 'system' COMMENT '更新人',
  `update_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`           TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_merchant_skin_code` (`merchant_id`, `skin_code`, `deleted`),
  KEY `idx_status_sort` (`status`, `sort_order`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统双端皮肤主题主表';

CREATE TABLE IF NOT EXISTS `sys_skin_binding_rule` (
  `id`                BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `merchant_id`       INT          NOT NULL DEFAULT 0 COMMENT '所属商户ID',
  `store_id`          INT          NOT NULL DEFAULT 0 COMMENT '适用门店ID（0=全门店）',
  `scope_type`        VARCHAR(32)  NOT NULL COMMENT '作用层级：PLATFORM/MERCHANT/STORE/SCHEDULE',
  `skin_id`           BIGINT       NOT NULL COMMENT '绑定皮肤ID（关联sys_skin_theme.id）',
  `bind_diy_page_id`  BIGINT       DEFAULT NULL COMMENT '可选联动首页模板ID',
  `allow_user_switch` TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '当前策略下是否允许C端用户覆盖换肤',
  `start_time`        DATETIME     DEFAULT NULL COMMENT '定时生效开始时间',
  `end_time`          DATETIME     DEFAULT NULL COMMENT '定时生效结束时间',
  `priority`          INT          NOT NULL DEFAULT 100 COMMENT '同层级优先级',
  `status`            TINYINT      NOT NULL DEFAULT 1 COMMENT '启用状态：1启用 0停用',
  `remark`            VARCHAR(255) DEFAULT NULL COMMENT '规则备注',
  `create_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_route_lookup` (`merchant_id`, `store_id`, `scope_type`, `status`),
  KEY `idx_schedule_window` (`scope_type`, `status`, `start_time`, `end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='皮肤多维投放与定时切换规则表';

CREATE TABLE IF NOT EXISTS `sys_user_skin_pref` (
  `id`          BIGINT   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `merchant_id` INT      NOT NULL DEFAULT 0 COMMENT '商户ID',
  `user_id`     INT      NOT NULL COMMENT '会员ID（关联mt_user.ID）',
  `skin_id`     BIGINT   NOT NULL COMMENT '用户选中的皮肤ID',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_merchant_user` (`merchant_id`, `user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='C端用户个人皮肤偏好记录表';

-- Seed 6 Official Built-in Skins
INSERT IGNORE INTO `sys_skin_theme`
(`id`, `merchant_id`, `skin_code`, `skin_name`, `category`, `mode`, `skin_config_json`, `config_sha256`, `version`, `allow_user_select`, `is_builtin`, `status`, `sort_order`)
VALUES
(1, 0, 'xingchuang-teal', '兴创青绿（默认）', 'BUILTIN', 'light',
 '{"schemaVersion":"1.0.0","skinCode":"xingchuang-teal","skinName":"兴创青绿（默认）","mode":"light","version":"2.0.0","tokens":{"--brand-primary":"#0F766E","--brand-primary-light":"#CCFBF1","--brand-primary-dark":"#115E59","--brand-accent":"#14B8A6","--brand-gradient":"linear-gradient(135deg, #0F766E 0%, #14B8A6 100%)","--bg-page":"#F8FAFC","--bg-card":"#FFFFFF","--bg-elevated":"#F1F5F9","--text-primary":"#0F172A","--text-secondary":"#64748B","--text-inverse":"#FFFFFF","--border-color":"#E2E8F0","--radius-sm":"8px","--radius-md":"12px","--radius-lg":"18px","--shadow-card":"0 6px 20px rgba(15,118,110,0.08)","--wot-color-theme":"#0F766E"},"navigationBar":{"frontColor":"#ffffff","backgroundColor":"#0F766E"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#FFFFFF","borderColor":"#E2E8F0","textColor":"#64748B","selectedColor":"#0F766E","floatingCenter":false,"items":[{"pagePath":"/pages/index/index","text":"首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"分类","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"礼品卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"pill-bar"},"adminTheme":{"primaryColor":"#0F766E","sidebarTheme":"dark","darkMode":false}}',
 SHA2('xingchuang-teal-2.0.0', 256), '2.0.0', 1, 1, 1, 10),
(2, 0, 'obsidian-gold', '黑金尊享', 'BUILTIN', 'dark',
 '{"schemaVersion":"1.0.0","skinCode":"obsidian-gold","skinName":"黑金尊享","mode":"dark","version":"2.0.0","tokens":{"--brand-primary":"#C5A059","--brand-primary-light":"#3B2F18","--brand-primary-dark":"#9E7B34","--brand-accent":"#E5C57F","--brand-gradient":"linear-gradient(135deg, #1E293B 0%, #334155 55%, #C5A059 100%)","--bg-page":"#0B0F19","--bg-card":"#161E2E","--bg-elevated":"#1F2937","--text-primary":"#F8FAFC","--text-secondary":"#94A3B8","--text-inverse":"#0F172A","--border-color":"#2A3548","--radius-sm":"6px","--radius-md":"10px","--radius-lg":"16px","--shadow-card":"0 8px 24px rgba(0,0,0,0.35)","--wot-color-theme":"#C5A059"},"navigationBar":{"frontColor":"#ffffff","backgroundColor":"#161E2E"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#161E2E","borderColor":"#2A3548","textColor":"#94A3B8","selectedColor":"#C5A059","floatingCenter":true,"items":[{"pagePath":"/pages/index/index","text":"首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"甄选","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"尊享卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"gold-line"},"adminTheme":{"primaryColor":"#C5A059","sidebarTheme":"dark","darkMode":true}}',
 SHA2('obsidian-gold-2.0.0', 256), '2.0.0', 1, 1, 1, 20),
(3, 0, 'spring-fest', '春节喜庆红', 'FESTIVAL', 'light',
 '{"schemaVersion":"1.0.0","skinCode":"spring-fest","skinName":"春节喜庆红","mode":"light","version":"2.0.0","tokens":{"--brand-primary":"#DC2626","--brand-primary-light":"#FEE2E2","--brand-primary-dark":"#991B1B","--brand-accent":"#F59E0B","--brand-gradient":"linear-gradient(135deg, #DC2626 0%, #EA580C 100%)","--bg-page":"#FFF5F5","--bg-card":"#FFFFFF","--bg-elevated":"#FEF2F2","--text-primary":"#1F2937","--text-secondary":"#6B7280","--text-inverse":"#FFFFFF","--border-color":"#FECACA","--radius-sm":"8px","--radius-md":"14px","--radius-lg":"20px","--shadow-card":"0 6px 20px rgba(220,38,38,0.10)","--wot-color-theme":"#DC2626"},"navigationBar":{"frontColor":"#ffffff","backgroundColor":"#DC2626"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#FFFFFF","borderColor":"#FEE2E2","textColor":"#6B7280","selectedColor":"#DC2626","floatingCenter":true,"items":[{"pagePath":"/pages/index/index","text":"年货首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"礼盒分类","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"贺岁礼卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"lantern-badge"},"adminTheme":{"primaryColor":"#DC2626","sidebarTheme":"dark","darkMode":false}}',
 SHA2('spring-fest-2.0.0', 256), '2.0.0', 1, 1, 1, 30),
(4, 0, 'midautumn-jade', '中秋雅金', 'FESTIVAL', 'light',
 '{"schemaVersion":"1.0.0","skinCode":"midautumn-jade","skinName":"中秋雅金","mode":"light","version":"2.0.0","tokens":{"--brand-primary":"#B45309","--brand-primary-light":"#FEF3C7","--brand-primary-dark":"#78350F","--brand-accent":"#1E3A8A","--brand-gradient":"linear-gradient(135deg, #1E3A8A 0%, #B45309 100%)","--bg-page":"#FEFCE8","--bg-card":"#FFFFFF","--bg-elevated":"#FEF9C3","--text-primary":"#1C1917","--text-secondary":"#78716C","--text-inverse":"#FFFFFF","--border-color":"#FDE68A","--radius-sm":"8px","--radius-md":"12px","--radius-lg":"18px","--shadow-card":"0 6px 20px rgba(180,83,9,0.10)","--wot-color-theme":"#B45309"},"navigationBar":{"frontColor":"#ffffff","backgroundColor":"#B45309"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#FFFFFF","borderColor":"#FDE68A","textColor":"#78716C","selectedColor":"#B45309","floatingCenter":false,"items":[{"pagePath":"/pages/index/index","text":"首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"分类","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"团圆礼卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"jade-dot"},"adminTheme":{"primaryColor":"#B45309","sidebarTheme":"dark","darkMode":false}}',
 SHA2('midautumn-jade-2.0.0', 256), '2.0.0', 1, 1, 1, 40),
(5, 0, 'minimal-white', '极简纯净白', 'BUILTIN', 'light',
 '{"schemaVersion":"1.0.0","skinCode":"minimal-white","skinName":"极简纯净白","mode":"light","version":"2.0.0","tokens":{"--brand-primary":"#18181B","--brand-primary-light":"#F4F4F5","--brand-primary-dark":"#09090B","--brand-accent":"#52525B","--brand-gradient":"linear-gradient(135deg, #27272A 0%, #52525B 100%)","--bg-page":"#FAFAFA","--bg-card":"#FFFFFF","--bg-elevated":"#F4F4F5","--text-primary":"#09090B","--text-secondary":"#71717A","--text-inverse":"#FFFFFF","--border-color":"#E4E4E7","--radius-sm":"4px","--radius-md":"8px","--radius-lg":"12px","--shadow-card":"0 2px 12px rgba(0,0,0,0.04)","--wot-color-theme":"#18181B"},"navigationBar":{"frontColor":"#000000","backgroundColor":"#FFFFFF"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#FFFFFF","borderColor":"#E4E4E7","textColor":"#71717A","selectedColor":"#18181B","floatingCenter":false,"items":[{"pagePath":"/pages/index/index","text":"首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"分类","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"礼品卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"minimal"},"adminTheme":{"primaryColor":"#18181B","sidebarTheme":"light","darkMode":false}}',
 SHA2('minimal-white-2.0.0', 256), '2.0.0', 1, 1, 1, 50),
(6, 0, 'midnight-dark', '暗夜护眼模式', 'DARK', 'dark',
 '{"schemaVersion":"1.0.0","skinCode":"midnight-dark","skinName":"暗夜护眼模式","mode":"dark","version":"2.0.0","tokens":{"--brand-primary":"#2DD4BF","--brand-primary-light":"#134E4A","--brand-primary-dark":"#14B8A6","--brand-accent":"#38BDF8","--brand-gradient":"linear-gradient(135deg, #0F172A 0%, #134E4A 100%)","--bg-page":"#09090B","--bg-card":"#18181B","--bg-elevated":"#27272A","--text-primary":"#FAFAFA","--text-secondary":"#A1A1AA","--text-inverse":"#09090B","--border-color":"#27272A","--radius-sm":"8px","--radius-md":"12px","--radius-lg":"16px","--shadow-card":"0 6px 20px rgba(0,0,0,0.45)","--wot-color-theme":"#2DD4BF"},"navigationBar":{"frontColor":"#ffffff","backgroundColor":"#18181B"},"assets":{"homeHeaderBg":"","memberCardBg":"","giftCardBannerBg":"","emptyStateImg":""},"tabBar":{"bgColor":"#18181B","borderColor":"#27272A","textColor":"#A1A1AA","selectedColor":"#2DD4BF","floatingCenter":false,"items":[{"pagePath":"/pages/index/index","text":"首页","icon":"home","selectedIcon":"home"},{"pagePath":"/pages/category/index","text":"分类","icon":"app","selectedIcon":"app"},{"pagePath":"/subPackages/giftcard/home","text":"礼品卡","icon":"gift","selectedIcon":"gift"},{"pagePath":"/pages/user/index","text":"我的","icon":"user","selectedIcon":"user"}]},"diyOverride":{"sectionTitleStyle":"neon-bar"},"adminTheme":{"primaryColor":"#2DD4BF","sidebarTheme":"dark","darkMode":true}}',
 SHA2('midnight-dark-2.0.0', 256), '2.0.0', 1, 1, 1, 60);

-- Platform Default Binding Rule
INSERT IGNORE INTO `sys_skin_binding_rule`
(`id`, `merchant_id`, `store_id`, `scope_type`, `skin_id`, `allow_user_switch`, `priority`, `status`, `remark`)
VALUES
(1, 0, 0, 'PLATFORM', 1, 1, 10, 1, '平台默认基准皮肤（兴创青绿）');
