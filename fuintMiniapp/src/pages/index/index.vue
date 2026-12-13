<template>
  <view class="page-container">
    <!-- 顶部门店定位条 -->
    <StoreBar :store-info="storeStore.storeInfo" />

    <!-- 搜索胶囊区（平滑衔接品牌青绿头） -->
    <view class="hero-search-wrap">
      <view class="search-pill" @click="goPage('/subPackages/shop/search')">
        <wd-icon name="search" size="16px" color="#94A3B8" />
        <text class="search-placeholder">搜索商品名称、优惠好物...</text>
        <text class="search-btn">搜索</text>
      </view>
    </view>

    <!-- 轮播焦点图 -->
    <view class="section-pad">
      <view class="banner-box card">
        <swiper
          v-if="banners.length"
          class="banner-swiper"
          circular
          autoplay
          :interval="3500"
          indicator-dots
          indicator-color="rgba(255,255,255,0.45)"
          indicator-active-color="#FFFFFF"
        >
          <swiper-item v-for="item in banners" :key="item.id" @click="onBannerTap(item)">
            <image class="banner-img" :src="resolveImageUrl(item.image, '/static/empty.png')" mode="aspectFill" />
          </swiper-item>
        </swiper>
        <view v-else class="banner-fallback" @click="goPage('/subPackages/member/coupon-center')">
          <view class="fallback-content">
            <text class="fallback-tag">兴创会员专享</text>
            <text class="fallback-title">储值满赠 · 领券立减 · 门店通用</text>
            <text class="fallback-sub">新零售积分商城，会员下单享专属折扣</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 四宫格快捷金刚区 -->
    <view class="section-pad">
      <view class="quick-grid card">
        <view v-for="nav in quickNavs" :key="nav.title" class="quick-item" @click="onNavTap(nav)">
          <view class="quick-icon" :style="{ background: nav.bg }">
            <wd-icon :name="nav.icon" size="22px" color="#FFFFFF" />
          </view>
          <text class="quick-title">{{ nav.title }}</text>
          <text class="quick-tip">{{ nav.tip }}</text>
        </view>
      </view>
    </view>

    <!-- 会员资产快捷条 -->
    <view class="section-pad">
      <view class="member-strip card" @click="goTab('/pages/user/index')">
        <view class="strip-left">
          <view class="strip-badge">VIP</view>
          <view>
            <text class="strip-title">
              {{ authStore.isLogin ? (authStore.gradeInfo?.name || '尊享会员') : '登录解锁会员权益' }}
            </text>
            <text class="strip-sub">
              {{
                authStore.isLogin
                  ? `余额 ¥${formatPrice(authStore.userInfo?.balance)} · 积分 ${authStore.userInfo?.point || 0}`
                  : '领专属优惠券 · 消费攒积分 · 储值满赠'
              }}
            </text>
          </view>
        </view>
        <view class="strip-cta" @click.stop="goPage('/subPackages/member/member-code')">
          会员码
        </view>
      </view>
    </view>

    <!-- 精选热销商品 -->
    <view class="section-pad">
      <view class="section-header">
        <view class="title-wrap">
          <view class="title-accent" />
          <text class="section-title">精选好物</text>
        </view>
        <view class="more-link" @click="goPage('/subPackages/shop/goods-list')">
          <text>查看全部</text>
          <wd-icon name="arrow-right" size="13px" color="#64748B" />
        </view>
      </view>

      <EmptyState
        v-if="loading && !goodsList.length"
        loading
        loading-text="正在加载精选商品..."
      />
      <EmptyState
        v-else-if="!goodsList.length"
        tips="当前门店暂无上架商品"
        action-text="切换其他门店"
        @action="goPage('/subPackages/shop/location')"
      />
      <view v-else class="goods-grid">
        <GoodsCard
          v-for="item in goodsList"
          :key="item.id"
          :goods="item"
          @click="goGoodsDetail(item)"
        />
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad, onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import StoreBar from '@/components/StoreBar.vue'
import GoodsCard from '@/components/GoodsCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import { useStoreStore } from '@/stores/store'
import { useAuthStore } from '@/stores/auth'
import { useCartStore } from '@/stores/cart'
import * as PageApi from '@/api/page'
import * as GoodsApi from '@/api/goods'
import type { BannerItem, GoodsItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const storeStore = useStoreStore()
const authStore = useAuthStore()
const cartStore = useCartStore()

const loading = ref(true)
const banners = ref<BannerItem[]>([])
const goodsList = ref<GoodsItem[]>([])

const quickNavs = [
  {
    title: '买单支付',
    tip: '到店立减',
    icon: 'scan',
    bg: 'linear-gradient(135deg, #00ACAC, #008B8B)',
    url: '/subPackages/shop/quick-pay',
    isTab: false
  },
  {
    title: '领券中心',
    tip: '好券免费领',
    icon: 'discount',
    bg: 'linear-gradient(135deg, #FF7A45, #FA541C)',
    url: '/subPackages/member/coupon-center?type=C',
    isTab: false
  },
  {
    title: '储值满赠',
    tip: '充得多送得多',
    icon: 'wallet',
    bg: 'linear-gradient(135deg, #F59E0B, #D97706)',
    url: '/subPackages/member/recharge',
    isTab: false
  },
  {
    title: '微店点单',
    tip: '自提/配送',
    icon: 'goods',
    bg: 'linear-gradient(135deg, #3B82F6, #2563EB)',
    url: '/pages/category/index',
    isTab: true
  }
]

async function loadData() {
  loading.value = true
  try {
    await storeStore.fetchStoreInfo()
    const [homeRes, goodsRes] = await Promise.all([
      PageApi.getHomePage().catch(() => null),
      GoodsApi.getGoodsList({ page: 1, pageSize: 20 }).catch(() => null)
    ])
    banners.value = homeRes?.data?.banner || []
    const rawGoods = goodsRes?.data
    if (Array.isArray(rawGoods)) {
      goodsList.value = rawGoods
    } else if (rawGoods && 'content' in rawGoods) {
      goodsList.value = rawGoods.content || []
    } else {
      goodsList.value = []
    }
    storeStore.needRefreshHome = false
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.storeId) {
    uni.setStorageSync('storeId', Number(options.storeId))
  }
  if (options?.q) {
    uni.navigateTo({ url: `/subPackages/merchant/giftcard-pay?q=${encodeURIComponent(options.q)}` })
    return
  }
  loadData()
})

onShow(() => {
  cartStore.refreshCart()
  if (authStore.isLogin) {
    authStore.refreshProfile()
  }
  if (storeStore.needRefreshHome) {
    loadData()
  }
})

onPullDownRefresh(async () => {
  await loadData()
  uni.stopPullDownRefresh()
})

function goPage(url: string) {
  uni.navigateTo({ url })
}

function goTab(url: string) {
  uni.switchTab({ url })
}

function onNavTap(nav: (typeof quickNavs)[number]) {
  if (nav.isTab) {
    uni.switchTab({ url: nav.url })
  } else {
    uni.navigateTo({ url: nav.url })
  }
}

function onBannerTap(item: BannerItem) {
  if (!item.url) return
  if (item.url.startsWith('/pages/')) {
    uni.navigateTo({ url: item.url })
  }
}

function goGoodsDetail(goods: GoodsItem) {
  uni.navigateTo({ url: `/subPackages/shop/goods-detail?goodsId=${goods.id}` })
}
</script>

<style lang="scss" scoped>
.hero-search-wrap {
  background: linear-gradient(180deg, #009c9c 0%, #00acac 65%, #f5f7fa 65%);
  padding: 6rpx 28rpx 20rpx;
}

.search-pill {
  height: 76rpx;
  background: #ffffff;
  border-radius: 999rpx;
  padding: 0 12rpx 0 28rpx;
  display: flex;
  align-items: center;
  box-shadow: 0 8rpx 24rpx rgba(0, 128, 128, 0.14);
}

.search-placeholder {
  flex: 1;
  font-size: 26rpx;
  color: #94a3b8;
  margin-left: 14rpx;
}

.search-btn {
  padding: 10rpx 28rpx;
  border-radius: 999rpx;
  background: linear-gradient(135deg, #00acac, #008b8b);
  color: #ffffff;
  font-size: 24rpx;
  font-weight: 600;
}

.section-pad {
  padding: 0 28rpx 24rpx;
}

.banner-box {
  overflow: hidden;
  border-radius: 26rpx;
}

.banner-swiper,
.banner-img {
  width: 100%;
  height: 310rpx;
}

.banner-fallback {
  height: 280rpx;
  background: linear-gradient(135deg, #0f172a 0%, #134e4a 55%, #00acac 100%);
  padding: 40rpx 36rpx;
  display: flex;
  align-items: center;
}

.fallback-content {
  display: flex;
  flex-direction: column;
  gap: 12rpx;
}

.fallback-tag {
  align-self: flex-start;
  font-size: 20rpx;
  color: #fde68a;
  background: rgba(253, 230, 138, 0.16);
  padding: 6rpx 18rpx;
  border-radius: 999rpx;
  font-weight: 600;
}

.fallback-title {
  font-size: 36rpx;
  font-weight: 800;
  color: #ffffff;
}

.fallback-sub {
  font-size: 24rpx;
  color: rgba(255, 255, 255, 0.8);
}

.quick-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  padding: 28rpx 12rpx;
}

.quick-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.quick-icon {
  width: 88rpx;
  height: 88rpx;
  border-radius: 26rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 8rpx 18rpx rgba(15, 23, 42, 0.1);
}

.quick-title {
  margin-top: 14rpx;
  font-size: 26rpx;
  font-weight: 600;
  color: #0f172a;
}

.quick-tip {
  margin-top: 4rpx;
  font-size: 20rpx;
  color: #94a3b8;
}

.member-strip {
  padding: 24rpx 28rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(135deg, #ffffff 0%, #f0fdfa 100%);
  border: 1rpx solid #ccfbf1;
}

.strip-left {
  display: flex;
  align-items: center;
  gap: 18rpx;
  flex: 1;
  min-width: 0;
}

.strip-badge {
  width: 68rpx;
  height: 68rpx;
  border-radius: 20rpx;
  background: linear-gradient(135deg, #1e293b, #0f172a);
  color: #fbbf24;
  font-weight: 800;
  font-size: 24rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.strip-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  color: #0f172a;
}

.strip-sub {
  display: block;
  font-size: 22rpx;
  color: #64748b;
  margin-top: 4rpx;
}

.strip-cta {
  padding: 12rpx 26rpx;
  border-radius: 999rpx;
  background: #0f172a;
  color: #fbbf24;
  font-size: 24rpx;
  font-weight: 600;
  flex-shrink: 0;
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20rpx;
}

.title-wrap {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.title-accent {
  width: 8rpx;
  height: 32rpx;
  border-radius: 4rpx;
  background: #00acac;
}

.section-title {
  font-size: 32rpx;
  font-weight: 800;
  color: #0f172a;
}

.more-link {
  display: flex;
  align-items: center;
  font-size: 24rpx;
  color: #64748b;
}

.goods-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20rpx;
}
</style>
