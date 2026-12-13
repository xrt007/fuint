<template>
  <view class="cart-page">
    <view v-if="cartStore.list.length" class="top-bar">
      <text class="count-text">共 {{ cartStore.totalNum }} 件商品</text>
      <text class="edit-btn" @click="isEdit = !isEdit">{{ isEdit ? '完成' : '管理' }}</text>
    </view>

    <EmptyState
      v-if="!cartStore.list.length"
      tips="购物车还是空的，去挑点好物吧"
      action-text="去逛微店"
      @action="goShop"
    />

    <view v-else class="cart-list">
      <view v-for="item in cartStore.list" :key="item.id" class="cart-item card">
        <view class="check-btn" :class="{ checked: item.checked }" @click="item.checked = !item.checked">
          <wd-icon v-if="item.checked" name="check" size="12px" color="#FFFFFF" />
        </view>
        <image
          class="thumb"
          :src="resolveImageUrl(item.goodsInfo?.logo, '/static/empty.png')"
          mode="aspectFill"
          @click="goDetail(item.goodsId)"
        />
        <view class="info">
          <text class="title ellipsis-2" @click="goDetail(item.goodsId)">{{ item.goodsInfo?.name }}</text>
          <text v-if="item.specList?.length" class="specs ellipsis-1">
            {{ item.specList.map((s) => `${s.specName}:${s.specValue}`).join(' ') }}
          </text>
          <view class="bottom-row">
            <text class="price-text">
              <text class="price-symbol">¥</text>{{ formatPrice(item.goodsInfo?.price) }}
            </text>
            <view class="stepper">
              <view class="s-btn" @click="changeQty(item, '-')">-</view>
              <text class="s-num">{{ item.num }}</text>
              <view class="s-btn plus" @click="changeQty(item, '+')">+</view>
            </view>
          </view>
        </view>
      </view>
    </view>

    <view v-if="cartStore.list.length" class="footer-bar safe-bottom">
      <view class="select-all" @click="toggleAll">
        <view class="check-btn" :class="{ checked: isAllChecked }">
          <wd-icon v-if="isAllChecked" name="check" size="12px" color="#FFFFFF" />
        </view>
        <text>全选</text>
      </view>
      <view v-if="!isEdit" class="summary">
        <text class="sum-label">合计：</text>
        <text class="price-text sum-val">¥{{ formatPrice(selectedPrice) }}</text>
      </view>
      <button v-if="isEdit" class="del-btn" @click="deleteSelected">删除所选</button>
      <button v-else class="go-btn btn-primary-gradient" @click="goCheckout">
        结算 ({{ selectedCount }})
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import { useCartStore } from '@/stores/cart'
import type { CartItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const cartStore = useCartStore()
const isEdit = ref(false)

onShow(() => {
  cartStore.refreshCart()
})

const selectedItems = computed(() => cartStore.list.filter((i) => i.checked))
const isAllChecked = computed(
  () => cartStore.list.length > 0 && selectedItems.value.length === cartStore.list.length
)
const selectedCount = computed(() => selectedItems.value.reduce((s, i) => s + Number(i.num || 0), 0))
const selectedPrice = computed(() =>
  selectedItems.value.reduce((s, i) => s + Number(i.num || 0) * Number(i.goodsInfo?.price || 0), 0)
)

function toggleAll() {
  const next = !isAllChecked.value
  cartStore.list.forEach((i) => {
    i.checked = next
  })
}

async function changeQty(item: CartItem, action: '+' | '-') {
  await cartStore.updateCart(item.goodsId, action, item.skuId || 0, 1)
}

async function deleteSelected() {
  const ids = selectedItems.value.map((i) => i.id)
  if (!ids.length) {
    uni.showToast({ title: '请先选择商品', icon: 'none' })
    return
  }
  await cartStore.removeCartItems(ids)
  uni.showToast({ title: '已删除', icon: 'success' })
}

function goCheckout() {
  const ids = selectedItems.value.map((i) => i.id)
  if (!ids.length) {
    uni.showToast({ title: '请选择要结算的商品', icon: 'none' })
    return
  }
  uni.navigateTo({ url: `/subPackages/shop/settlement?cartIds=${ids.join(',')}` })
}

function goDetail(goodsId: number) {
  uni.navigateTo({ url: `/subPackages/shop/goods-detail?goodsId=${goodsId}` })
}

function goShop() {
  uni.switchTab({ url: '/pages/category/index' })
}
</script>

<style lang="scss" scoped>
.cart-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding-bottom: 140rpx;
}

.top-bar {
  display: flex;
  justify-content: space-between;
  padding: 20rpx 28rpx;
  font-size: 26rpx;
}

.count-text {
  color: #64748b;
}

.edit-btn {
  color: #00acac;
  font-weight: 600;
}

.cart-list {
  padding: 0 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.cart-item {
  display: flex;
  align-items: center;
  padding: 22rpx;
  gap: 18rpx;
}

.check-btn {
  width: 40rpx;
  height: 40rpx;
  border-radius: 50%;
  border: 2rpx solid #cbd5e1;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;

  &.checked {
    background: #00acac;
    border-color: #00acac;
  }
}

.thumb {
  width: 160rpx;
  height: 160rpx;
  border-radius: 16rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.info {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  min-height: 160rpx;
}

.title {
  font-size: 27rpx;
  font-weight: 600;
  color: #0f172a;
}

.specs {
  font-size: 22rpx;
  color: #94a3b8;
  margin-top: 6rpx;
}

.bottom-row {
  margin-top: 14rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.stepper {
  display: flex;
  align-items: center;
  gap: 14rpx;
}

.s-btn {
  width: 44rpx;
  height: 44rpx;
  border-radius: 50%;
  border: 2rpx solid #e2e8f0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;

  &.plus {
    background: #00acac;
    border-color: #00acac;
    color: #ffffff;
  }
}

.s-num {
  min-width: 30rpx;
  text-align: center;
  font-size: 26rpx;
}

.footer-bar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  background: #ffffff;
  border-top: 1rpx solid #e2e8f0;
  padding: 16rpx 28rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.select-all {
  display: flex;
  align-items: center;
  gap: 12rpx;
  font-size: 26rpx;
}

.summary {
  margin-left: auto;
  margin-right: 20rpx;

  .sum-label {
    font-size: 24rpx;
    color: #64748b;
  }

  .sum-val {
    font-size: 34rpx;
  }
}

.go-btn,
.del-btn {
  height: 76rpx;
  line-height: 76rpx;
  padding: 0 38rpx;
  border-radius: 999rpx;
  font-size: 26rpx;
  font-weight: 600;
}

.del-btn {
  background: #fee2e2;
  color: #ef4444;
  border: none;
}
</style>
