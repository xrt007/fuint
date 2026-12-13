<template>
  <view class="detail-page">
    <EmptyState v-if="loading" loading loading-text="加载商品详情中..." />

    <template v-else-if="goods">
      <!-- 轮播主图 -->
      <swiper class="hero-swiper" circular indicator-dots indicator-active-color="#00ACAC">
        <swiper-item v-for="(img, idx) in imageList" :key="idx">
          <image class="hero-img" :src="resolveImageUrl(img, '/static/empty.png')" mode="aspectFill" />
        </swiper-item>
      </swiper>

      <!-- 价格与标题卡片 -->
      <view class="section">
        <view class="info-card card">
          <view class="price-row">
            <view class="price-text">
              <text class="price-symbol">¥</text>
              <text class="price-lg">{{ formatPrice(goods.price) }}</text>
            </view>
            <text
              v-if="goods.linePrice && Number(goods.linePrice) > Number(goods.price)"
              class="line-price"
            >
              ¥{{ formatPrice(goods.linePrice) }}
            </text>
            <text class="sales-pill">已售 {{ goods.initSale || 0 }}</text>
          </view>

          <text class="goods-name">{{ goods.name }}</text>
          <text v-if="goods.salePoint || goods.sellingPoint" class="goods-sub">
            {{ goods.salePoint || goods.sellingPoint }}
          </text>
        </view>
      </view>

      <!-- 规格与服务栏 -->
      <view class="section">
        <view class="meta-card card">
          <view class="meta-row" @click="openSku('all')">
            <text class="meta-label">选择规格</text>
            <text class="meta-val ellipsis-1">
              {{ goods.isSingleSpec === 'N' ? '多规格可选，点击选择' : '标准规格' }}
            </text>
            <wd-icon name="arrow-right" size="14px" color="#94A3B8" />
          </view>
          <view class="meta-row">
            <text class="meta-label">库存配送</text>
            <text class="meta-val">当前库存 {{ goods.stock || 0 }} 件 · 支持自提/快递</text>
          </view>
        </view>
      </view>

      <!-- 图文详情 -->
      <view class="section">
        <view class="desc-card card">
          <view class="desc-head">商品详情</view>
          <rich-text v-if="formattedDescription" :nodes="formattedDescription" class="rich-content" />
          <text v-else class="no-desc">暂无更多图文介绍</text>
        </view>
      </view>

      <!-- 底部操作栏 -->
      <view class="bottom-bar safe-bottom">
        <view class="icon-actions">
          <view class="icon-btn" @click="goHome">
            <wd-icon name="home" size="20px" color="#334155" />
            <text>首页</text>
          </view>
          <view class="icon-btn" @click="goCart">
            <view class="cart-ico">
              <wd-icon name="cart" size="20px" color="#334155" />
              <text v-if="cartStore.totalNum > 0" class="badge">{{ cartStore.totalNum }}</text>
            </view>
            <text>购物车</text>
          </view>
        </view>
        <view class="cta-group">
          <button class="cta-btn light" @click="openSku('cart')">加入购物车</button>
          <button class="cta-btn btn-primary-gradient" @click="openSku('buy')">立即购买</button>
        </view>
      </view>

      <SkuSheet v-model="skuVisible" :goods="goods" :mode="skuMode" @confirm="onSkuConfirm" />
    </template>
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import SkuSheet from '@/components/SkuSheet.vue'
import * as GoodsApi from '@/api/goods'
import { useCartStore } from '@/stores/cart'
import type { GoodsItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const cartStore = useCartStore()
const loading = ref(true)
const goods = ref<GoodsItem | null>(null)
const skuVisible = ref(false)
const skuMode = ref<'all' | 'cart' | 'buy'>('all')

const imageList = computed(() => {
  if (!goods.value) return []
  if (goods.value.images?.length) return goods.value.images
  return goods.value.logo ? [goods.value.logo] : ['/static/empty.png']
})

const formattedDescription = computed(() => {
  const html = goods.value?.description || ''
  if (!html) return ''
  return html.replace(/<img([^>]*)>/gi, (_m, attrs: string) => {
    const cleaned = attrs
      .replace(/\s(width|height)=["'][^"']*["']/gi, '')
      .replace(/\sstyle=["'][^"']*["']/gi, '')
    return `<img${cleaned} style="max-width:100%;height:auto;display:block;border-radius:8px;margin:8px 0;" />`
  })
})

onLoad(async (options) => {
  const goodsId = Number(options?.goodsId || 0)
  if (!goodsId) {
    loading.value = false
    return
  }
  try {
    const res = await GoodsApi.getGoodsDetail(goodsId)
    goods.value = res.data || null
    cartStore.refreshCart()
  } finally {
    loading.value = false
  }
})

function openSku(mode: 'all' | 'cart' | 'buy') {
  skuMode.value = mode
  skuVisible.value = true
}

async function onSkuConfirm(payload: { action: 'cart' | 'buy'; skuId: number; buyNum: number }) {
  if (!goods.value) return
  if (payload.action === 'cart') {
    await cartStore.updateCart(goods.value.id, '+', payload.skuId, payload.buyNum)
    uni.showToast({ title: '已加入购物车', icon: 'success' })
  } else {
    uni.navigateTo({
      url: `/subPackages/shop/settlement?goodsId=${goods.value.id}&skuId=${payload.skuId}&buyNum=${payload.buyNum}`
    })
  }
}

function goHome() {
  uni.switchTab({ url: '/pages/index/index' })
}

function goCart() {
  uni.navigateTo({ url: '/subPackages/shop/cart' })
}
</script>

<style lang="scss" scoped>
.detail-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding-bottom: 140rpx;
}

.hero-swiper,
.hero-img {
  width: 100%;
  height: 680rpx;
  background: #ffffff;
}

.section {
  padding: 20rpx 24rpx 0;
}

.info-card {
  padding: 28rpx;
}

.price-row {
  display: flex;
  align-items: baseline;
}

.price-lg {
  font-size: 46rpx;
}

.sales-pill {
  margin-left: auto;
  font-size: 22rpx;
  color: #64748b;
  background: #f1f5f9;
  padding: 6rpx 16rpx;
  border-radius: 999rpx;
}

.goods-name {
  display: block;
  margin-top: 18rpx;
  font-size: 32rpx;
  font-weight: 700;
  color: #0f172a;
  line-height: 1.45;
}

.goods-sub {
  display: block;
  margin-top: 10rpx;
  font-size: 24rpx;
  color: #008b8b;
}

.meta-card {
  padding: 8rpx 28rpx;
}

.meta-row {
  display: flex;
  align-items: center;
  padding: 24rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.meta-label {
  width: 140rpx;
  font-size: 26rpx;
  color: #94a3b8;
  flex-shrink: 0;
}

.meta-val {
  flex: 1;
  font-size: 26rpx;
  color: #0f172a;
}

.desc-card {
  padding: 28rpx;
}

.desc-head {
  font-size: 28rpx;
  font-weight: 700;
  color: #0f172a;
  margin-bottom: 20rpx;
}

.no-desc {
  font-size: 24rpx;
  color: #94a3b8;
}

.bottom-bar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  background: #ffffff;
  border-top: 1rpx solid #e2e8f0;
  padding: 14rpx 24rpx;
  display: flex;
  align-items: center;
  gap: 20rpx;
  z-index: 30;
}

.icon-actions {
  display: flex;
  gap: 28rpx;
}

.icon-btn {
  display: flex;
  flex-direction: column;
  align-items: center;
  font-size: 20rpx;
  color: #475569;
  gap: 4rpx;
}

.cart-ico {
  position: relative;

  .badge {
    position: absolute;
    top: -10rpx;
    right: -16rpx;
    min-width: 28rpx;
    height: 28rpx;
    line-height: 28rpx;
    text-align: center;
    border-radius: 999rpx;
    background: #ff4d4f;
    color: #ffffff;
    font-size: 18rpx;
    padding: 0 6rpx;
  }
}

.cta-group {
  flex: 1;
  display: flex;
  gap: 14rpx;
}

.cta-btn {
  flex: 1;
  height: 78rpx;
  line-height: 78rpx;
  border-radius: 999rpx;
  font-size: 26rpx;
  font-weight: 600;

  &.light {
    background: #e6f7f7;
    color: #008b8b;
    border: none;
  }
}
</style>
