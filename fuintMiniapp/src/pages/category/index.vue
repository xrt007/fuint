<template>
  <view class="category-page">
    <StoreBar :store-info="storeStore.storeInfo" />

    <view class="search-bar-wrap">
      <view class="search-box" @click="goSearch">
        <wd-icon name="search" size="15px" color="#94A3B8" />
        <text class="placeholder">搜索本店在售商品...</text>
      </view>
    </view>

    <EmptyState v-if="loading && !cateList.length" loading loading-text="加载分类商品中..." />
    <EmptyState
      v-else-if="!cateList.length"
      tips="暂无在售分类商品"
      action-text="切换门店看看"
      @action="goSwitchStore"
    />

    <view v-else class="main-split">
      <!-- 左侧分类栏 -->
      <scroll-view scroll-y class="left-nav">
        <view
          v-for="(cate, idx) in cateList"
          :key="cate.cateId"
          class="nav-item"
          :class="{ active: activeIndex === idx }"
          @click="activeIndex = idx"
        >
          <view v-if="activeIndex === idx" class="active-bar" />
          <text class="nav-name ellipsis-2">{{ cate.name }}</text>
          <text v-if="getCateCount(cate) > 0" class="cate-badge">{{ getCateCount(cate) }}</text>
        </view>
      </scroll-view>

      <!-- 右侧商品列表 -->
      <scroll-view scroll-y class="right-list">
        <view v-if="currentCate" class="right-inner">
          <view class="cate-header">
            <text class="cate-title">{{ currentCate.name }}</text>
            <text class="cate-sub">{{ currentCate.goodsList?.length || 0 }} 款商品</text>
          </view>

          <EmptyState v-if="!currentCate.goodsList?.length" tips="该分类下暂无商品" />

          <view
            v-for="item in currentCate.goodsList || []"
            :key="item.id"
            class="item-row"
          >
            <image
              class="item-img"
              :src="resolveImageUrl(item.logo, '/static/empty.png')"
              mode="aspectFill"
              @click="goDetail(item.id)"
            />
            <view class="item-info">
              <text class="item-name ellipsis-2" @click="goDetail(item.id)">{{ item.name }}</text>
              <text class="item-meta">库存 {{ item.stock || 0 }} · 已售 {{ item.initSale || 0 }}</text>
              <view class="item-bottom">
                <view class="price-text">
                  <text class="price-symbol">¥</text>
                  <text class="item-price">{{ formatPrice(item.price) }}</text>
                </view>

                <!-- 单规格直接加减 -->
                <view v-if="item.isSingleSpec !== 'N'" class="stepper">
                  <view
                    v-if="getGoodsCartNum(item.id) > 0"
                    class="step-btn minus"
                    @click="changeSingleCart(item.id, '-')"
                  >
                    -
                  </view>
                  <text v-if="getGoodsCartNum(item.id) > 0" class="step-num">
                    {{ getGoodsCartNum(item.id) }}
                  </text>
                  <view
                    v-if="item.stock > 0"
                    class="step-btn plus"
                    @click="changeSingleCart(item.id, '+')"
                  >
                    +
                  </view>
                  <text v-else class="sold-out">已售罄</text>
                </view>

                <!-- 多规格弹 SKU 抽屉 -->
                <view v-else class="spec-btn" @click="openSku(item)">
                  <text>选规格</text>
                  <text v-if="getGoodsCartNum(item.id) > 0" class="spec-badge">
                    {{ getGoodsCartNum(item.id) }}
                  </text>
                </view>
              </view>
            </view>
          </view>
        </view>
      </scroll-view>
    </view>

    <!-- 底部悬浮购物车结算胶囊 -->
    <view class="float-cart-wrap">
      <view class="float-cart">
        <view class="cart-left" @click="goCart">
          <view class="bag-icon">
            <wd-icon name="cart" size="22px" color="#FFFFFF" />
            <text v-if="cartStore.totalNum > 0" class="bag-badge">{{ cartStore.totalNum }}</text>
          </view>
          <view class="amount-wrap">
            <text class="total-amount">¥{{ formatPrice(cartStore.totalPrice) }}</text>
            <text class="total-tip">共 {{ cartStore.totalNum }} 件商品</text>
          </view>
        </view>
        <view class="checkout-btn" :class="{ disabled: cartStore.totalNum === 0 }" @click="goCheckout">
          去结算
        </view>
      </view>
    </view>

    <SkuSheet v-model="skuVisible" :goods="activeGoods" mode="cart" @confirm="onSkuConfirm" />
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import StoreBar from '@/components/StoreBar.vue'
import EmptyState from '@/components/EmptyState.vue'
import SkuSheet from '@/components/SkuSheet.vue'
import { useStoreStore } from '@/stores/store'
import { useCartStore } from '@/stores/cart'
import * as GoodsApi from '@/api/goods'
import type { GoodsCate, GoodsItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const storeStore = useStoreStore()
const cartStore = useCartStore()

const loading = ref(true)
const cateList = ref<GoodsCate[]>([])
const activeIndex = ref(0)
const skuVisible = ref(false)
const activeGoods = ref<GoodsItem | null>(null)

const currentCate = computed(() => cateList.value[activeIndex.value] || null)

async function loadCateList() {
  loading.value = true
  try {
    await storeStore.fetchStoreInfo()
    const [cateRes] = await Promise.all([
      GoodsApi.getGoodsCateList(),
      cartStore.refreshCart()
    ])
    cateList.value = cateRes.data || []
    if (activeIndex.value >= cateList.value.length) {
      activeIndex.value = 0
    }
  } finally {
    loading.value = false
  }
}

onShow(() => {
  loadCateList()
})

function getGoodsCartNum(goodsId: number): number {
  return cartStore.list
    .filter((c) => c.goodsId === goodsId)
    .reduce((sum, item) => sum + Number(item.num || 0), 0)
}

function getCateCount(cate: GoodsCate): number {
  const ids = new Set((cate.goodsList || []).map((g) => g.id))
  return cartStore.list
    .filter((c) => ids.has(c.goodsId))
    .reduce((sum, item) => sum + Number(item.num || 0), 0)
}

async function changeSingleCart(goodsId: number, action: '+' | '-') {
  try {
    await cartStore.updateCart(goodsId, action, 0, 1)
  } catch {
    // 错误由 request 统一提示
  }
}

async function openSku(item: GoodsItem) {
  try {
    const res = await GoodsApi.getGoodsDetail(item.id)
    activeGoods.value = res.data || item
    skuVisible.value = true
  } catch {
    activeGoods.value = item
    skuVisible.value = true
  }
}

async function onSkuConfirm(payload: { skuId: number; buyNum: number }) {
  if (!activeGoods.value) return
  await cartStore.updateCart(activeGoods.value.id, '+', payload.skuId, payload.buyNum)
  uni.showToast({ title: '已加入购物车', icon: 'success' })
}

function goSearch() {
  uni.navigateTo({ url: '/subPackages/shop/search' })
}

function goSwitchStore() {
  uni.navigateTo({ url: '/subPackages/shop/location' })
}

function goDetail(goodsId: number) {
  uni.navigateTo({ url: `/subPackages/shop/goods-detail?goodsId=${goodsId}` })
}

function goCart() {
  uni.navigateTo({ url: '/subPackages/shop/cart' })
}

function goCheckout() {
  if (cartStore.totalNum === 0) {
    uni.showToast({ title: '请先选择商品', icon: 'none' })
    return
  }
  const cartIds = cartStore.list.map((c) => c.id).join(',')
  uni.navigateTo({ url: `/subPackages/shop/settlement?cartIds=${cartIds}` })
}
</script>

<style lang="scss" scoped>
.category-page {
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: #ffffff;
}

.search-bar-wrap {
  padding: 12rpx 24rpx 16rpx;
  background: #ffffff;
  border-bottom: 1rpx solid #f1f5f9;
}

.search-box {
  height: 68rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  padding: 0 24rpx;
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.placeholder {
  font-size: 25rpx;
  color: #94a3b8;
}

.main-split {
  flex: 1;
  display: flex;
  overflow: hidden;
}

.left-nav {
  width: 184rpx;
  background: #f5f7fa;
  height: 100%;
  padding-bottom: 160rpx;
}

.nav-item {
  position: relative;
  padding: 30rpx 18rpx;
  text-align: center;
  color: #475569;
  font-size: 25rpx;

  &.active {
    background: #ffffff;
    color: #00acac;
    font-weight: 700;
  }
}

.active-bar {
  position: absolute;
  left: 0;
  top: 24rpx;
  bottom: 24rpx;
  width: 8rpx;
  border-radius: 0 6rpx 6rpx 0;
  background: #00acac;
}

.cate-badge {
  position: absolute;
  top: 12rpx;
  right: 12rpx;
  min-width: 30rpx;
  height: 30rpx;
  line-height: 30rpx;
  border-radius: 999rpx;
  background: #ff4d4f;
  color: #ffffff;
  font-size: 18rpx;
  padding: 0 8rpx;
}

.right-list {
  flex: 1;
  height: 100%;
  background: #ffffff;
}

.right-inner {
  padding: 20rpx 24rpx 180rpx;
}

.cate-header {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  margin-bottom: 18rpx;
}

.cate-title {
  font-size: 28rpx;
  font-weight: 700;
  color: #0f172a;
}

.cate-sub {
  font-size: 22rpx;
  color: #94a3b8;
}

.item-row {
  display: flex;
  padding: 18rpx 0;
  border-bottom: 1rpx solid #f1f5f9;
}

.item-img {
  width: 164rpx;
  height: 164rpx;
  border-radius: 18rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.item-info {
  flex: 1;
  min-width: 0;
  padding-left: 20rpx;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.item-name {
  font-size: 28rpx;
  font-weight: 600;
  color: #0f172a;
}

.item-meta {
  font-size: 22rpx;
  color: #94a3b8;
  margin-top: 6rpx;
}

.item-bottom {
  margin-top: 14rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.item-price {
  font-size: 32rpx;
}

.stepper {
  display: flex;
  align-items: center;
  gap: 14rpx;
}

.step-btn {
  width: 46rpx;
  height: 46rpx;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 30rpx;
  font-weight: 700;

  &.minus {
    border: 2rpx solid #00acac;
    color: #00acac;
    background: #ffffff;
  }

  &.plus {
    background: #00acac;
    color: #ffffff;
  }
}

.step-num {
  min-width: 32rpx;
  text-align: center;
  font-size: 26rpx;
  font-weight: 600;
}

.sold-out {
  font-size: 22rpx;
  color: #94a3b8;
}

.spec-btn {
  position: relative;
  padding: 8rpx 22rpx;
  border-radius: 999rpx;
  background: #00acac;
  color: #ffffff;
  font-size: 22rpx;
  font-weight: 600;
}

.spec-badge {
  position: absolute;
  top: -12rpx;
  right: -8rpx;
  min-width: 30rpx;
  height: 30rpx;
  line-height: 30rpx;
  text-align: center;
  border-radius: 999rpx;
  background: #ff4d4f;
  color: #ffffff;
  font-size: 18rpx;
  padding: 0 6rpx;
}

.float-cart-wrap {
  position: fixed;
  left: 24rpx;
  right: 24rpx;
  bottom: calc(20rpx + var(--window-bottom, 0px));
  z-index: 20;
}

.float-cart {
  height: 96rpx;
  border-radius: 999rpx;
  background: #0f172a;
  color: #ffffff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 10rpx 0 24rpx;
  box-shadow: 0 12rpx 32rpx rgba(15, 23, 42, 0.25);
}

.cart-left {
  display: flex;
  align-items: center;
  gap: 20rpx;
}

.bag-icon {
  position: relative;
  width: 68rpx;
  height: 68rpx;
  border-radius: 50%;
  background: #00acac;
  display: flex;
  align-items: center;
  justify-content: center;
}

.bag-badge {
  position: absolute;
  top: -6rpx;
  right: -6rpx;
  min-width: 32rpx;
  height: 32rpx;
  line-height: 32rpx;
  text-align: center;
  border-radius: 999rpx;
  background: #ff4d4f;
  color: #ffffff;
  font-size: 18rpx;
  font-weight: 700;
  padding: 0 6rpx;
}

.amount-wrap {
  display: flex;
  flex-direction: column;
}

.total-amount {
  font-size: 32rpx;
  font-weight: 800;
  color: #ffffff;
  font-variant-numeric: tabular-nums;
}

.total-tip {
  font-size: 20rpx;
  color: rgba(255, 255, 255, 0.7);
}

.checkout-btn {
  height: 76rpx;
  line-height: 76rpx;
  padding: 0 42rpx;
  border-radius: 999rpx;
  background: linear-gradient(135deg, #00acac, #008b8b);
  color: #ffffff;
  font-size: 28rpx;
  font-weight: 700;

  &.disabled {
    background: #334155;
    color: #94a3b8;
  }
}
</style>
