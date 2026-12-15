-- ============================================================================
-- V20261216_03: Miniapp DIY Visual Component Model Tables + 16 Component Metas
--               + Default Homepage Template
-- ============================================================================
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `diy_page_template` (
  `id`                BIGINT       NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `merchant_id`       INT          NOT NULL DEFAULT 0 COMMENT '商户ID',
  `page_code`         VARCHAR(64)  NOT NULL COMMENT '页面唯一编码',
  `page_name`         VARCHAR(120) NOT NULL COMMENT '页面名称',
  `page_type`         VARCHAR(32)  NOT NULL COMMENT 'HOME首页 / TOPIC专题页 / GIFTCARD礼品卡专页',
  `published_ver_id`  BIGINT       DEFAULT NULL COMMENT '当前线上已发布版本ID',
  `draft_schema_json` JSON         DEFAULT NULL COMMENT '当前编辑中的草稿JSON Schema',
  `cover_preview_url` VARCHAR(500) DEFAULT NULL COMMENT '画布预览快照图',
  `is_default`        TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '是否商户默认首页',
  `status`            TINYINT      NOT NULL DEFAULT 1 COMMENT '0草稿 1已发布 2已下线',
  `create_by`         VARCHAR(64)  DEFAULT 'system',
  `create_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_by`         VARCHAR(64)  DEFAULT 'system',
  `update_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`           TINYINT(1)   NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_merchant_page_code` (`merchant_id`, `page_code`, `deleted`),
  KEY `idx_page_type` (`merchant_id`, `page_type`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='小程序DIY页面模板主表';

CREATE TABLE IF NOT EXISTS `diy_page_version` (
  `id`           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '版本ID',
  `page_id`      BIGINT       NOT NULL COMMENT '关联页面模板ID',
  `version_no`   INT          NOT NULL COMMENT '递增版本号',
  `schema_json`  JSON         NOT NULL COMMENT '发布态不可变PageSchema JSON',
  `schema_hash`  VARCHAR(64)  NOT NULL COMMENT 'Schema摘要哈希',
  `change_log`   VARCHAR(255) DEFAULT NULL COMMENT '本次发布变更说明',
  `publish_by`   VARCHAR(64)  DEFAULT 'system',
  `publish_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_page_ver` (`page_id`, `version_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='DIY页面发布版本快照表';

CREATE TABLE IF NOT EXISTS `diy_page_binding` (
  `id`          BIGINT      NOT NULL AUTO_INCREMENT COMMENT '绑定ID',
  `merchant_id` INT         NOT NULL DEFAULT 0 COMMENT '商户ID',
  `page_id`     BIGINT      NOT NULL COMMENT '绑定DIY页面模板ID',
  `bind_type`   VARCHAR(32) NOT NULL COMMENT 'MERCHANT/STORE/SKIN/SCHEDULE',
  `store_id`    INT         NOT NULL DEFAULT 0 COMMENT '门店ID',
  `skin_id`     BIGINT      NOT NULL DEFAULT 0 COMMENT '皮肤ID',
  `start_time`  DATETIME    DEFAULT NULL COMMENT '定时投放开始时间',
  `end_time`    DATETIME    DEFAULT NULL COMMENT '定时投放结束时间',
  `priority`    INT         NOT NULL DEFAULT 100 COMMENT '仲裁优先级',
  `status`      TINYINT     NOT NULL DEFAULT 1 COMMENT '1启用 0停用',
  `create_time` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_diy_bind_lookup` (`merchant_id`, `bind_type`, `store_id`, `skin_id`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='DIY页面多门店/皮肤/定时投放规则表';

CREATE TABLE IF NOT EXISTS `diy_component_meta` (
  `id`                  BIGINT       NOT NULL AUTO_INCREMENT COMMENT '组件ID',
  `component_type`      VARCHAR(64)  NOT NULL COMMENT '组件编码',
  `component_name`      VARCHAR(64)  NOT NULL COMMENT '组件中文名称',
  `category`            VARCHAR(32)  NOT NULL COMMENT 'BASIC/MARKETING/BUSINESS',
  `icon_name`           VARCHAR(64)  DEFAULT NULL COMMENT '图标标识',
  `default_props_json`  JSON         NOT NULL COMMENT '默认Props配置',
  `prop_schema_json`    JSON         NOT NULL COMMENT '右侧动态属性表单Schema',
  `max_count_per_page`  INT          NOT NULL DEFAULT 20,
  `min_client_version`  VARCHAR(32)  NOT NULL DEFAULT '2.0.0',
  `status`              TINYINT      NOT NULL DEFAULT 1,
  `sort_order`          INT          NOT NULL DEFAULT 100,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_component_type` (`component_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='DIY组件物料库元数据表';

-- Seed 16 Core Component Metas
INSERT IGNORE INTO `diy_component_meta`
(`component_type`, `component_name`, `category`, `icon_name`, `default_props_json`, `prop_schema_json`, `max_count_per_page`, `sort_order`)
VALUES
('DiyStoreBar', '门店定位条', 'BASIC', 'Location', '{"showDistance":true,"allowSwitchStore":true}', '{"fields":[{"key":"showDistance","label":"显示距离","type":"switch"},{"key":"allowSwitchStore","label":"允许切门店","type":"switch"}]}', 1, 10),
('DiySearchBar', '胶囊搜索栏', 'BASIC', 'Search', '{"placeholder":"搜索商品名称、优惠好物...","showScan":true}', '{"fields":[{"key":"placeholder","label":"搜索占位词","type":"input"},{"key":"showScan","label":"显示扫码入口","type":"switch"}]}', 1, 20),
('DiyBanner', '轮播焦点图', 'BASIC', 'Picture', '{"heightRpx":320,"autoplay":true,"interval":3500,"items":[]}', '{"fields":[{"key":"heightRpx","label":"轮播高度(rpx)","type":"number"},{"key":"autoplay","label":"自动轮播","type":"switch"},{"key":"items","label":"轮播项","type":"bannerList"}]}', 5, 30),
('DiyNavGrid', '金刚区导航', 'BASIC', 'Grid', '{"columns":4,"items":[{"title":"领券中心","tip":"满减好券","icon":"coupon","bg":"#0F766E","link":{"linkType":"PAGE","url":"/subPackages/member/coupon-center"}},{"title":"会员充值","tip":"储值满赠","icon":"wallet","bg":"#2563EB","link":{"linkType":"PAGE","url":"/subPackages/member/pay"}},{"title":"积分商城","tip":"好礼兑不停","icon":"star","bg":"#D97706","link":{"linkType":"PAGE","url":"/subPackages/marketing/point-mall"}},{"title":"兴创礼卡","tip":"激活与兑换","icon":"gift","bg":"#DC2626","link":{"linkType":"PAGE","url":"/subPackages/giftcard/home"}}]}', '{"fields":[{"key":"columns","label":"每行列数","type":"select","options":[4,5]},{"key":"items","label":"导航项列表","type":"navList"}]}', 3, 40),
('DiyNoticeBar', '滚动公告条', 'BASIC', 'Bell', '{"notices":["欢迎光临兴创会员商城，新会员领专属好礼！","线下实体礼品卡现已支持与线上卡券双向互换！"]}', '{"fields":[{"key":"notices","label":"公告文案列表","type":"stringList"}]}', 2, 50),
('DiySpacer', '辅助空白与分割线', 'BASIC', 'Minus', '{"heightPx":12,"showLine":false,"lineStyle":"solid"}', '{"fields":[{"key":"heightPx","label":"高度(px)","type":"number"},{"key":"showLine","label":"显示分割线","type":"switch"}]}', 10, 60),
('DiyMagicCube', '魔方图片组合', 'MARKETING', 'Menu', '{"layout":"1x2","gap":8,"items":[]}', '{"fields":[{"key":"layout","label":"魔方版式","type":"select","options":["1x2","1x3","1+2","2x2"]},{"key":"gap","label":"间距(px)","type":"number"},{"key":"items","label":"魔方图项","type":"bannerList"}]}', 5, 70),
('DiyHotArea', '自由热区海报', 'MARKETING', 'Crop', '{"image":"","areas":[]}', '{"fields":[{"key":"image","label":"海报图片URL","type":"image"},{"key":"areas","label":"热区坐标配置","type":"hotAreas"}]}', 5, 80),
('DiyTitleBar', '区块标题栏', 'MARKETING', 'CollectionTag', '{"title":"精选好物","subTitle":"每日严选推荐","moreText":"查看全部","moreLink":{"linkType":"PAGE","url":"/subPackages/shop/goods-list"}}', '{"fields":[{"key":"title","label":"主标题","type":"input"},{"key":"subTitle","label":"副标题","type":"input"},{"key":"moreText","label":"右侧文案","type":"input"}]}', 10, 90),
('DiySeckill', '倒计时秒杀专区', 'MARKETING', 'Timer', '{"title":"限时秒杀","endTime":"","limit":6,"layout":"scroll-x"}', '{"fields":[{"key":"title","label":"活动标题","type":"input"},{"key":"endTime","label":"结束时间","type":"datetime"},{"key":"limit","label":"展示商品数","type":"number"}]}', 3, 100),
('DiyVideo', '短视频展示块', 'MARKETING', 'VideoPlay', '{"title":"品牌故事","poster":"","videoUrl":"","autoplay":false}', '{"fields":[{"key":"title","label":"视频标题","type":"input"},{"key":"poster","label":"封面图URL","type":"image"},{"key":"videoUrl","label":"视频URL","type":"input"}]}', 3, 110),
('DiyRichText', '自定义富文本', 'MARKETING', 'Document', '{"html":"<p>兴创会员尊享礼遇说明</p>","paddingPx":14}', '{"fields":[{"key":"html","label":"富文本内容","type":"richtext"},{"key":"paddingPx","label":"内边距(px)","type":"number"}]}', 5, 120),
('DiyMemberCard', '会员资产快捷卡', 'BUSINESS', 'Postcard', '{"showMemberCode":true,"showBalance":true,"showPoint":true}', '{"fields":[{"key":"showMemberCode","label":"展示会员码按钮","type":"switch"},{"key":"showBalance","label":"展示余额","type":"switch"},{"key":"showPoint","label":"展示积分","type":"switch"}]}', 1, 130),
('DiyGoodsList', '精选商品流', 'BUSINESS', 'Goods', '{"layout":"grid-2","dataSource":"BY_CATEGORY","categoryId":0,"goodsIds":[],"sortBy":"SALES_DESC","limit":10,"showCartBtn":true}', '{"fields":[{"key":"layout","label":"列表样式","type":"select","options":["grid-2","list-1","scroll-x"]},{"key":"limit","label":"展示条数","type":"number"},{"key":"showCartBtn","label":"显示加购按钮","type":"switch"}]}', 6, 140),
('DiyCouponZone', '领券中心专区', 'BUSINESS', 'Ticket', '{"title":"专属好券免费领","dataSource":"AUTO","couponIds":[],"limit":6}', '{"fields":[{"key":"title","label":"区块标题","type":"input"},{"key":"limit","label":"展示数量","type":"number"}]}', 3, 150),
('DiyGiftCardZone', '兴创礼品卡专区', 'BUSINESS', 'Present', '{"title":"兴创尊享礼品卡","subTitle":"实体礼卡 · 线上互通 · 扫码激活","layout":"scroll-x","limit":6,"showQuickActions":["ACTIVATE","MY_CARDS","EXCHANGE_GUIDE"]}', '{"fields":[{"key":"title","label":"专区标题","type":"input"},{"key":"subTitle","label":"副标题","type":"input"},{"key":"limit","label":"展示卡组数","type":"number"}]}', 3, 160);

-- Seed Default Standard Homepage Template (id = 1) + Version 1
INSERT IGNORE INTO `diy_page_template`
(`id`, `merchant_id`, `page_code`, `page_name`, `page_type`, `published_ver_id`, `draft_schema_json`, `is_default`, `status`)
VALUES
(1, 0, 'home_default', '兴创标准默认首页', 'HOME', 1,
 '{"schemaVersion":"1.0.0","pageType":"HOME","pageConfig":{"title":"兴创会员商城","navBarStyle":"custom","followSkin":true,"bgColor":"","enablePullDownRefresh":true},"components":[{"id":"blk_store_01","type":"DiyStoreBar","visible":true,"style":{"marginBottom":0,"followSkin":true},"props":{"showDistance":true,"allowSwitchStore":true}},{"id":"blk_search_02","type":"DiySearchBar","visible":true,"style":{"marginBottom":0,"followSkin":true},"props":{"placeholder":"搜索商品名称、优惠好物...","showScan":true}},{"id":"blk_banner_03","type":"DiyBanner","visible":true,"style":{"paddingX":12,"marginTop":10,"followSkin":true},"props":{"heightRpx":320,"autoplay":true,"interval":3500,"items":[]}},{"id":"blk_notice_04","type":"DiyNoticeBar","visible":true,"style":{"paddingX":12,"marginTop":10,"followSkin":true},"props":{"notices":["欢迎光临兴创会员商城，支持多套皮肤自由切换！","线下实体礼品卡已支持与线上卡券双向互换！"]}},{"id":"blk_nav_05","type":"DiyNavGrid","visible":true,"style":{"paddingX":12,"marginTop":10,"followSkin":true},"props":{"columns":4,"items":[{"title":"领券中心","tip":"满减好券","icon":"coupon","bg":"#0F766E","link":{"linkType":"PAGE","url":"/subPackages/member/coupon-center"}},{"title":"会员充值","tip":"储值满赠","icon":"wallet","bg":"#2563EB","link":{"linkType":"PAGE","url":"/subPackages/member/pay"}},{"title":"积分商城","tip":"好礼兑不停","icon":"star","bg":"#D97706","link":{"linkType":"PAGE","url":"/subPackages/marketing/point-mall"}},{"title":"兴创礼卡","tip":"激活与兑换","icon":"gift","bg":"#DC2626","link":{"linkType":"PAGE","url":"/subPackages/giftcard/home"}}]}},{"id":"blk_member_06","type":"DiyMemberCard","visible":true,"style":{"paddingX":12,"marginTop":10,"followSkin":true},"props":{"showMemberCode":true,"showBalance":true,"showPoint":true}},{"id":"blk_giftcard_07","type":"DiyGiftCardZone","visible":true,"style":{"paddingX":12,"marginTop":12,"followSkin":true},"props":{"title":"兴创尊享礼品卡","subTitle":"实体礼卡 · 线上互通 · 扫码激活","layout":"scroll-x","limit":6,"showQuickActions":["ACTIVATE","MY_CARDS","EXCHANGE_GUIDE"]}},{"id":"blk_coupon_08","type":"DiyCouponZone","visible":true,"style":{"paddingX":12,"marginTop":12,"followSkin":true},"props":{"title":"会员领券专区","dataSource":"AUTO","limit":6}},{"id":"blk_title_09","type":"DiyTitleBar","visible":true,"style":{"paddingX":12,"marginTop":14,"followSkin":true},"props":{"title":"精选好物","subTitle":"门店热销直供","moreText":"查看全部","moreLink":{"linkType":"PAGE","url":"/subPackages/shop/goods-list"}}},{"id":"blk_goods_10","type":"DiyGoodsList","visible":true,"style":{"paddingX":12,"marginTop":8,"followSkin":true},"props":{"layout":"grid-2","dataSource":"BY_CATEGORY","categoryId":0,"sortBy":"SALES_DESC","limit":10,"showCartBtn":true}}]}',
 1, 1);

INSERT IGNORE INTO `diy_page_version`
(`id`, `page_id`, `version_no`, `schema_json`, `schema_hash`, `change_log`, `publish_by`)
SELECT 1, 1, 1, `draft_schema_json`, SHA2('home_default_v1', 256), '初始化兴创标准默认首页模板', 'system'
FROM `diy_page_template` WHERE `id` = 1;

INSERT IGNORE INTO `diy_page_binding`
(`id`, `merchant_id`, `page_id`, `bind_type`, `store_id`, `skin_id`, `priority`, `status`)
VALUES
(1, 0, 1, 'MERCHANT', 0, 0, 10, 1);
