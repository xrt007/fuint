-- ============================================================================
-- Keep 2-Level Gift Card Sidebar Menu (15 Core Modules)
-- + Isolate giftcard_admin (duty_id = 21) to Gift Card modules only
-- ============================================================================
SET NAMES utf8mb4;

-- 1. Hide the single-page workspace entry (317) and non-core prod link (315)
UPDATE `t_source`
SET `is_menu` = 0
WHERE `source_id` IN (315, 317);

-- 2. Restore the 15 core Gift Card level-2 sidebar menus under 礼品卡管理 (parent_id = 300)
UPDATE `t_source`
SET `is_menu` = 1, `status` = 'A'
WHERE `source_id` IN (300, 301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 316);

-- 3. Remove 317 binding from roles so it is not rendered
DELETE FROM `t_duty_source` WHERE `source_id` = 317;

-- 4. Isolate duty_id = 21 (礼品卡管理员) to core Gift Card 2-level menu + all Gift Card permissions only
DELETE FROM `t_duty_source`
WHERE `duty_id` = 21
  AND `source_id` NOT IN (
    300,
    301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 316,
    330, 331, 332, 333, 334, 335, 336, 337, 338, 339, 340, 341, 342, 343, 344,
    345, 346, 347, 348, 349,
    350, 351, 352, 353,
    354, 355, 356, 357, 358,
    359, 360, 361, 362, 363,
    364, 365, 366, 367, 368, 369, 370, 371, 372, 373, 374,
    375, 376, 377, 378,
    379, 380, 381, 382,
    407
  );
