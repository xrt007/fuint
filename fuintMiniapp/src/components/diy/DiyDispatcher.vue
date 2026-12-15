<template>
  <view class="diy-block-wrap" :style="wrapStyle">
    <!-- 1. 门店定位条 -->
    <StoreBar v-if="block.type === 'DiyStoreBar'" :store-info="storeStore.storeInfo" />

    <!-- 2. 胶囊搜索栏 -->
    <view v-else-if="block.type === 'DiySearchBar'" class="diy-search-wrap">
      <view class="diy-search-pill" @click="goUrl('/subPackages/shop/search')">
        <wd-icon name="search" size="16px" color="#94A3B8" />
        <text class="diy-search-ph">{{ block.props?.placeholder || '搜索商品名称、优惠好物...' }}</text>
        <text class="diy-search-btn">搜索</text>
      </view>
    </view>

    <!-- 3. 轮播焦点图 -->
    <view v-else-if="block.type === 'DiyBanner'" class="diy-banner-box card">
      <swiper
        v-if="bannerList.length"
        class="diy-banner-swiper"
        :style="{ height: (block.props?.heightRpx || 320) + 'rpx' }"
        circular
        :autoplay="block.props?.autoplay !== false"
        :interval="block.props?.interval || 3500"
        indicator-dots
        indicator-color="rgba(255,255,255,0.45)"
        :indicator-active-color="themeStore.tokens['--brand-primary'] || '#FFFFFF'"
      >
        <swiper-item v-for="(item, idx) in bannerList" :key="item.id || idx" @click="onLink(item.link || item.url)">
          <image class="diy-banner-img" :src="resolveImageUrl(item.image, '/static/empty.png')" mode="aspectFill" />
        </swiper-item>
      </swiper>
      <view v-else class="diy-banner-fallback" @click="goUrl('/subPackages/member/coupon-center')">
        <text class="fb-tag">兴创会员专享</text>
        <text class="fb-title">双端多套皮肤自由切换 · 线上下礼品卡互通</text>
        <text class="fb-sub">储值满赠 · 领券立减 · 门店通用</text>
      </view>
    </view>

    <!-- 4. 金刚区导航 -->
    <view v-else-if="block.type === 'DiyNavGrid'" class="diy-nav-grid card" :style="{ gridTemplateColumns: `repeat(${block.props?.columns || 4}, 1fr)` }">
      <view
        v-for="(nav, idx) in block.props?.items || []"
        :key="nav.title || idx"
        class="diy-nav-item"
        @click="onLink(nav.link || nav.url)"
      >
        <view class="diy-nav-icon" :style="{ background: block.style?.followSkin ? themeStore.tokens['--brand-gradient'] : (nav.bg || '#0F766E') }">
          <wd-icon :name="resolveNavIcon(nav.icon)" size="20px" color="#FFFFFF" />
        </view>
        <text class="diy-nav-title">{{ nav.title }}</text>
        <text v-if="nav.tip" class="diy-nav-tip">{{ nav.tip }}</text>
      </view>
    </view>

    <!-- 5. 滚动公告条 -->
    <view v-else-if="block.type === 'DiyNoticeBar'" class="diy-notice card">
      <wd-icon name="notification" size="16px" :color="themeStore.tokens['--brand-primary']" />
      <swiper class="diy-notice-swiper" vertical circular autoplay :interval="3200">
        <swiper-item v-for="(msg, idx) in block.props?.notices || []" :key="idx">
          <text class="diy-notice-text ellipsis-1">{{ msg }}</text>
        </swiper-item>
      </swiper>
    </view>

    <!-- 6. 辅助空白与分割线 -->
    <view
      v-else-if="block.type === 'DiySpacer'"
      class="diy-spacer"
      :style="{ height: (block.props?.heightPx || 12) + 'px' }"
    >
      <view v-if="block.props?.showLine" class="diy-spacer-line" />
    </view>

    <!-- 7. 魔方图片组合 -->
    <view v-else-if="block.type === 'DiyMagicCube'" class="diy-magic-cube" :style="{ gap: (block.props?.gap || 8) + 'px' }">
      <view
        v-for="(item, idx) in block.props?.items || []"
        :key="idx"
        class="diy-magic-item card"
        @click="onLink(item.link || item.url)"
      >
        <image class="diy-magic-img" :src="resolveImageUrl(item.image, '/static/empty.png')" mode="aspectFill" />
      </view>
    </view>

    <!-- 8. 自由热区海报 -->
    <view v-else-if="block.type === 'DiyHotArea'" class="diy-hot-area card">
      <image class="diy-hot-img" :src="resolveImageUrl(block.props?.image, '/static/empty.png')" mode="widthFix" />
      <view
        v-for="(area, idx) in block.props?.areas || []"
        :key="idx"
        class="diy-hot-zone"
        :style="{ left: area.x + '%', top: area.y + '%', width: area.w + '%', height: area.h + '%' }"
        @click="onLink(area.link)"
      />
    </view>

    <!-- 9. 区块标题栏 -->
    <view v-else-if="block.type === 'DiyTitleBar'" class="diy-title-bar">
      <view class="diy-title-left">
        <view class="diy-title-accent" />
        <text class="diy-title-text">{{ block.props?.title || '精选推荐' }}</text>
        <text v-if="block.props?.subTitle" class="diy-title-sub">{{ block.props.subTitle }}</text>
      </view>
      <view v-if="block.props?.moreText" class="diy-title-more" @click="onLink(block.props?.moreLink)">
        <text>{{ block.props.moreText }}</text>
        <wd-icon name="arrow-right" size="13px" color="#64748B" />
      </view>
    </view>

    <!-- 10. 倒计时秒杀专区 -->
    <view v-else-if="block.type === 'DiySeckill'" class="diy-seckill card">
      <view class="diy-sec-head">
        <text class="diy-sec-title">⚡ {{ block.props?.title || '限时秒杀' }}</text>
        <text class="diy-sec-badge">火热抢购中</text>
      </view>
      <scroll-view scroll-x class="diy-scroll-x">
        <view class="diy-scroll-row">
          <view v-for="g in goodsList" :key="g.id" class="diy-mini-goods" @click="goGoods(g)">
            <image class="diy-mini-img" :src="resolveImageUrl(g.logo, '/static/empty.png')" mode="aspectFill" />
            <text class="diy-mini-name ellipsis-1">{{ g.name }}</text>
            <text class="price-text">¥{{ formatPrice(g.price) }}</text>
          </view>
        </view>
      </scroll-view>
    </view>

    <!-- 11. 短视频展示块 -->
    <view v-else-if="block.type === 'DiyVideo'" class="diy-video card">
      <view v-if="block.props?.title" class="diy-video-title">{{ block.props.title }}</view>
      <video
        v-if="block.props?.videoUrl"
        class="diy-video-el"
        :src="block.props.videoUrl"
        :poster="block.props?.poster"
        controls
      />
      <view v-else class="diy-video-placeholder">请在后台 DIY 装修器配置视频地址</view>
    </view>

    <!-- 12. 自定义富文本 -->
    <view v-else-if="block.type === 'DiyRichText'" class="diy-richtext card" :style="{ padding: (block.props?.paddingPx || 14) + 'px' }">
      <rich-text :nodes="block.props?.html || ''" />
    </view>

    <!-- 13. 会员资产快捷卡 -->
    <view v-else-if="block.type === 'DiyMemberCard'" class="diy-member-card card" @click="goTab('/pages/user/index')">
      <view class="mc-left">
        <view class="mc-badge">VIP</view>
        <view>
          <text class="mc-title">
            {{ authStore.isLogin ? (authStore.gradeInfo?.name || '尊享会员') : '登录解锁会员权益' }}
          </text>
          <text class="mc-sub">
            {{
              authStore.isLogin
                ? `余额 ¥${formatPrice(authStore.userInfo?.balance)} · 积分 ${authStore.userInfo?.point || 0}`
                : '领专属优惠券 · 消费攒积分 · 储值满赠'
            }}
          </text>
        </view>
      </view>
      <view class="mc-actions">
        <view v-if="themeStore.activeSkin.allowUserSwitch" class="mc-skin-btn" @click.stop="goUrl('/subPackages/member/skin-center')">
          换肤
        </view>
        <view v-if="block.props?.showMemberCode !== false" class="mc-cta" @click.stop="goUrl('/subPackages/member/member-code')">
          会员码
        </view>
      </view>
    </view>

    <!-- 14. 精选商品流 -->
    <view v-else-if="block.type === 'DiyGoodsList'" class="diy-goods-wrap">
      <view v-if="goodsList.length" class="diy-goods-grid">
        <GoodsCard v-for="item in goodsList" :key="item.id" :goods="item" @click="goGoods(item)" />
      </view>
      <EmptyState v-else tips="当前门店暂无上架商品" action-text="切换门店" @action="goUrl('/subPackages/shop/location')" />
    </view>

    <!-- 15. 领券中心专区 -->
    <view v-else-if="block.type === 'DiyCouponZone'" class="diy-coupon-zone card">
      <view class="diy-sec-head">
        <text class="diy-sec-title">🎫 {{ block.props?.title || '会员领券专区' }}</text>
        <text class="diy-more-link" @click="goUrl('/subPackages/member/coupon-center')">全部好券 &gt;</text>
      </view>
      <scroll-view v-if="couponList.length" scroll-x class="diy-scroll-x">
        <view class="diy-scroll-row">
          <view v-for="c in couponList" :key="c.id" class="diy-coupon-pill" @click="goUrl('/subPackages/member/coupon-center')">
            <text class="cp-amt">¥{{ c.amount || 0 }}</text>
            <text class="cp-name ellipsis-1">{{ c.name }}</text>
            <text class="cp-tag">{{ c.received ? '已领取' : '立即领' }}</text>
          </view>
        </view>
      </scroll-view>
      <text v-else class="diy-empty-tip">暂无可领取优惠券</text>
    </view>

    <!-- 16. 兴创礼品卡专区（特色业务组件） -->
    <view v-else-if="block.type === 'DiyGiftCardZone'" class="diy-giftcard-zone card">
      <view class="gc-hero">
        <view>
          <text class="gc-title">🎁 {{ block.props?.title || '兴创尊享礼品卡' }}</text>
          <text class="gc-sub">{{ block.props?.subTitle || '实体礼卡 · 线上互通 · 扫码激活' }}</text>
        </view>
        <view class="gc-enter" @click="goUrl('/subPackages/merchant/giftcard-center')">礼品卡中心</view>
      </view>
      <view class="gc-quick-row">
        <view class="gc-quick-btn" @click="goUrl('/subPackages/marketing/coupon-redeem')">卡券/礼卡兑换</view>
        <view class="gc-quick-btn" @click="goUrl('/subPackages/merchant/giftcard-orders')">礼卡流水</view>
        <view class="gc-quick-btn" @click="goUrl('/subPackages/member/my-coupon')">我的卡包</view>
      </view>
      <scroll-view v-if="giftCardGroups.length" scroll-x class="diy-scroll-x" style="margin-top: 14rpx">
        <view class="diy-scroll-row">
          <view v-for="grp in giftCardGroups" :key="grp.id" class="gc-group-card" @click="goUrl('/subPackages/merchant/giftcard-center')">
            <text class="gc-group-name ellipsis-1">{{ grp.name }}</text>
            <text class="gc-group-corp ellipsis-1">{{ grp.companyName || '兴创官方发行' }}</text>
          </view>
        </view>
      </scroll-view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { DiyActionLink, DiyBlock } from '@/api/diy'
import { useThemeStore } from '@/stores/theme'
import { useAuthStore } from '@/stores/auth'
import { useStoreStore } from '@/stores/store'
import { formatPrice, resolveImageUrl } from '@/utils/format'
import StoreBar from '@/components/StoreBar.vue'
import GoodsCard from '@/components/GoodsCard.vue'
import EmptyState from '@/components/EmptyState.vue'

const props = defineProps<{
  block: DiyBlock
  hydrated?: any
}>()

const themeStore = useThemeStore()
const authStore = useAuthStore()
const storeStore = useStoreStore()

const wrapStyle = computed(() => {
  const s = props.block.style || {}
  return {
    paddingLeft: s.paddingX ? `${s.paddingX * 2}rpx` : '0',
    paddingRight: s.paddingX ? `${s.paddingX * 2}rpx` : '0',
    marginTop: s.marginTop ? `${s.marginTop * 2}rpx` : '0',
    marginBottom: s.marginBottom ? `${s.marginBottom * 2}rpx` : '0'
  }
})

const bannerList = computed<any[]>(() => {
  if (Array.isArray(props.hydrated) && props.hydrated.length) return props.hydrated
  return Array.isArray(props.block.props?.items) ? props.block.props.items : []
})

const goodsList = computed<any[]>(() => (Array.isArray(props.hydrated) ? props.hydrated : []))
const couponList = computed<any[]>(() => (Array.isArray(props.hydrated) ? props.hydrated : []))
const giftCardGroups = computed<any[]>(() => (Array.isArray(props.hydrated) ? props.hydrated : []))

function goUrl(url: string) {
  if (!url) return
  uni.navigateTo({ url })
}

function resolveNavIcon(icon?: string): string {
  if (!icon) return 'app'
  if (icon === 'coupon') return 'discount'
  return icon
}

function goTab(url: string) {
  uni.switchTab({ url })
}

function goGoods(goods: any) {
  if (!goods?.id) return
  uni.navigateTo({ url: `/subPackages/shop/goods-detail?goodsId=${goods.id}` })
}

function onLink(link?: DiyActionLink | string) {
  if (!link) return
  if (typeof link === 'string') {
    goUrl(link)
    return
  }
  if (link.linkType === 'TAB' && link.url) {
    goTab(link.url)
  } else if (link.linkType === 'DIY_PAGE') {
    goUrl(link.url || `/subPackages/diy/page?code=${link.targetId}`)
  } else if (link.linkType === 'PHONE' && link.targetId) {
    uni.makePhoneCall({ phoneNumber: String(link.targetId) })
  } else if (link.url) {
    goUrl(link.url)
  }
}
</script>

<style lang="scss" scoped>
.diy-search-wrap {
  background: var(--brand-gradient, linear-gradient(135deg, #0f766e, #14b8a6));
  padding: 12rpx 24rpx 24rpx;
}
.diy-search-pill {
  background: var(--bg-card, #fff);
  border-radius: 999rpx;
  padding: 12rpx 16rpx 12rpx 24rpx;
  display: flex;
  align-items: center;
  gap: 12rpx;
}
.diy-search-ph {
  flex: 1;
  font-size: 26rpx;
  color: var(--text-secondary, #64748b);
}
.diy-search-btn {
  background: var(--brand-primary, #0f766e);
  color: var(--text-inverse, #fff);
  font-size: 24rpx;
  padding: 8rpx 24rpx;
  border-radius: 999rpx;
  font-weight: 600;
}
.diy-banner-box {
  overflow: hidden;
  border-radius: var(--radius-md, 12px);
}
.diy-banner-img {
  width: 100%;
  height: 100%;
}
.diy-banner-fallback {
  background: var(--brand-gradient, linear-gradient(135deg, #0f766e, #14b8a6));
  padding: 40rpx 28rpx;
  display: flex;
  flex-direction: column;
  gap: 10rpx;
  color: #fff;
}
.fb-tag {
  font-size: 22rpx;
  background: rgba(255, 255, 255, 0.22);
  align-self: flex-start;
  padding: 4rpx 16rpx;
  border-radius: 999rpx;
}
.fb-title {
  font-size: 32rpx;
  font-weight: 700;
}
.fb-sub {
  font-size: 24rpx;
  opacity: 0.9;
}
.diy-nav-grid {
  display: grid;
  gap: 16rpx;
  padding: 24rpx 16rpx;
}
.diy-nav-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8rpx;
}
.diy-nav-icon {
  width: 84rpx;
  height: 84rpx;
  border-radius: 24rpx;
  display: flex;
  align-items: center;
  justify-content: center;
}
.diy-nav-title {
  font-size: 24rpx;
  font-weight: 600;
  color: var(--text-primary, #0f172a);
}
.diy-nav-tip {
  font-size: 20rpx;
  color: var(--text-secondary, #64748b);
}
.diy-notice {
  display: flex;
  align-items: center;
  gap: 12rpx;
  padding: 14rpx 20rpx;
}
.diy-notice-swiper {
  flex: 1;
  height: 36rpx;
}
.diy-notice-text {
  font-size: 24rpx;
  color: var(--text-primary, #0f172a);
  line-height: 36rpx;
}
.diy-spacer {
  display: flex;
  align-items: center;
}
.diy-spacer-line {
  width: 100%;
  height: 1rpx;
  background: var(--border-color, #e2e8f0);
}
.diy-magic-cube {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
}
.diy-magic-item {
  overflow: hidden;
  height: 200rpx;
}
.diy-magic-img,
.diy-hot-img {
  width: 100%;
  height: 100%;
}
.diy-hot-area {
  position: relative;
  overflow: hidden;
}
.diy-hot-zone {
  position: absolute;
}
.diy-title-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.diy-title-left {
  display: flex;
  align-items: center;
  gap: 10rpx;
}
.diy-title-accent {
  width: 8rpx;
  height: 30rpx;
  border-radius: 6rpx;
  background: var(--brand-primary, #0f766e);
}
.diy-title-text {
  font-size: 30rpx;
  font-weight: 700;
  color: var(--text-primary, #0f172a);
}
.diy-title-sub {
  font-size: 22rpx;
  color: var(--text-secondary, #64748b);
}
.diy-title-more {
  display: flex;
  align-items: center;
  font-size: 24rpx;
  color: var(--text-secondary, #64748b);
}
.diy-member-card {
  padding: 22rpx 24rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.mc-left {
  display: flex;
  align-items: center;
  gap: 16rpx;
}
.mc-badge {
  background: var(--brand-gradient, linear-gradient(135deg, #0f766e, #14b8a6));
  color: #fff;
  font-size: 22rpx;
  font-weight: 800;
  padding: 10rpx 16rpx;
  border-radius: 14rpx;
}
.mc-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  color: var(--text-primary, #0f172a);
}
.mc-sub {
  display: block;
  font-size: 22rpx;
  color: var(--text-secondary, #64748b);
  margin-top: 4rpx;
}
.mc-actions {
  display: flex;
  gap: 10rpx;
}
.mc-skin-btn {
  border: 1px solid var(--brand-primary, #0f766e);
  color: var(--brand-primary, #0f766e);
  font-size: 22rpx;
  padding: 8rpx 18rpx;
  border-radius: 999rpx;
  font-weight: 600;
}
.mc-cta {
  background: var(--brand-primary, #0f766e);
  color: #fff;
  font-size: 22rpx;
  padding: 8rpx 20rpx;
  border-radius: 999rpx;
  font-weight: 600;
}
.diy-goods-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 18rpx;
}
.diy-seckill,
.diy-coupon-zone,
.diy-giftcard-zone,
.diy-video {
  padding: 22rpx;
}
.diy-sec-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16rpx;
}
.diy-sec-title {
  font-size: 28rpx;
  font-weight: 700;
  color: var(--text-primary, #0f172a);
}
.diy-sec-badge {
  font-size: 20rpx;
  background: var(--brand-primary-light, #ccfbf1);
  color: var(--brand-primary, #0f766e);
  padding: 4rpx 14rpx;
  border-radius: 999rpx;
  font-weight: 600;
}
.diy-more-link {
  font-size: 22rpx;
  color: var(--brand-primary, #0f766e);
}
.diy-scroll-x {
  width: 100%;
  white-space: nowrap;
}
.diy-scroll-row {
  display: inline-flex;
  gap: 16rpx;
}
.diy-mini-goods {
  width: 210rpx;
  display: inline-flex;
  flex-direction: column;
  gap: 6rpx;
}
.diy-mini-img {
  width: 210rpx;
  height: 170rpx;
  border-radius: 12rpx;
}
.diy-mini-name {
  font-size: 24rpx;
  color: var(--text-primary, #0f172a);
}
.diy-coupon-pill {
  min-width: 200rpx;
  padding: 16rpx;
  border-radius: 14rpx;
  background: var(--brand-primary-light, #ccfbf1);
  border: 1px dashed var(--brand-primary, #0f766e);
  display: inline-flex;
  flex-direction: column;
  gap: 4rpx;
}
.cp-amt {
  font-size: 32rpx;
  font-weight: 800;
  color: var(--brand-primary, #0f766e);
}
.cp-name {
  font-size: 22rpx;
  color: var(--text-primary, #0f172a);
}
.cp-tag {
  font-size: 20rpx;
  color: var(--brand-primary-dark, #115e59);
  font-weight: 600;
}
.gc-hero {
  background: var(--brand-gradient, linear-gradient(135deg, #0f766e, #14b8a6));
  color: #fff;
  padding: 24rpx;
  border-radius: 16rpx;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.gc-title {
  display: block;
  font-size: 30rpx;
  font-weight: 700;
}
.gc-sub {
  display: block;
  font-size: 22rpx;
  opacity: 0.9;
  margin-top: 6rpx;
}
.gc-enter {
  background: rgba(255, 255, 255, 0.22);
  padding: 10rpx 20rpx;
  border-radius: 999rpx;
  font-size: 22rpx;
  font-weight: 600;
}
.gc-quick-row {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12rpx;
  margin-top: 16rpx;
}
.gc-quick-btn {
  text-align: center;
  padding: 14rpx 8rpx;
  border-radius: 12rpx;
  background: var(--bg-elevated, #f1f5f9);
  color: var(--text-primary, #0f172a);
  font-size: 23rpx;
  font-weight: 600;
}
.gc-group-card {
  min-width: 240rpx;
  padding: 16rpx 20rpx;
  border-radius: 14rpx;
  border: 1px solid var(--border-color, #e2e8f0);
  background: var(--bg-card, #fff);
  display: inline-flex;
  flex-direction: column;
  gap: 6rpx;
}
.gc-group-name {
  font-size: 26rpx;
  font-weight: 700;
  color: var(--brand-primary, #0f766e);
}
.gc-group-corp {
  font-size: 21rpx;
  color: var(--text-secondary, #64748b);
}
.diy-video-title {
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 12rpx;
}
.diy-video-el {
  width: 100%;
  height: 360rpx;
  border-radius: 12rpx;
}
.diy-video-placeholder,
.diy-empty-tip {
  font-size: 24rpx;
  color: var(--text-secondary, #64748b);
}
</style>
