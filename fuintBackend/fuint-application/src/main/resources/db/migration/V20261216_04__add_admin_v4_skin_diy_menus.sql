-- ============================================================================
-- V20261216_04: Admin Visual Decoration Center (Skin + DIY) Menus & Permissions
-- ============================================================================
SET NAMES utf8mb4;

INSERT INTO `t_source` (`source_id`, `merchant_id`, `source_name`, `source_code`, `path`, `ename`, `new_icon`, `status`, `source_level`, `source_style`, `is_menu`, `description`, `parent_id`, `is_log`, `icon`)
VALUES
(430, 0, '视觉装修中心', 'decoration', 'decoration', 'DecorationCenter', 'theme', 'A', 1, '45', 1, '皮肤工坊与小程序首页DIY装修中心', NULL, 1, 'theme'),
(431, 0, '皮肤主题工坊', 'decoration/skin/studio', 'decoration/skin/studio', 'SkinStudio', 'color', 'A', 2, '1', 1, '双端皮肤管理、可视化调色与.skin.json导入导出', 430, 1, 'color'),
(432, 0, '皮肤投放与排期', 'decoration/skin/rules', 'decoration/skin/rules', 'SkinRules', 'date', 'A', 2, '2', 1, '商户/门店默认皮肤与节日定时换肤排期', 430, 1, 'date'),
(433, 0, '小程序首页DIY装修', 'decoration/diy/builder', 'decoration/diy/builder', 'DiyBuilder', 'build', 'A', 2, '3', 1, '三栏可视化拖拽装修器与版本回滚', 430, 1, 'build'),
(434, 0, '专题与礼品卡微页面', 'decoration/diy/pages', 'decoration/diy/pages', 'DiyPages', 'list', 'A', 2, '4', 1, '多页面模板管理、门店/皮肤绑定与预览', 430, 1, 'list')
ON DUPLICATE KEY UPDATE
  `source_name` = VALUES(`source_name`),
  `is_menu` = 1,
  `status` = 'A',
  `path` = VALUES(`path`);

-- Grant to Super Admin (duty_id = 2) and Merchant Admin (duty_id = 7)
INSERT IGNORE INTO `t_duty_source` (`duty_id`, `source_id`) VALUES
(2, 430), (2, 431), (2, 432), (2, 433), (2, 434),
(7, 430), (7, 431), (7, 432), (7, 433), (7, 434);
