<template>
  <view class="page-container">
    <view class="tab-bar">
      <view
        v-for="tab in tabs"
        :key="tab.key"
        class="tab-item"
        :class="{ active: activeTab === tab.key }"
        @click="switchTab(tab.key)"
      >
        {{ tab.label }}
      </view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载订单中..." />
    <EmptyState v-else-if="!list.length" tips="暂无相关订单" action-text="去逛微店" @action="goShop" />

    <view v-else class="order-list">
      <view v-for="order in list" :key="order.id" class="order-card card" @click="goDetail(order.id)">
        <view class="card-head">
          <text class="sn">订单号：{{ order.orderSn }}</text>
          <text class="status">{{ order.statusText || ORDER_STATUS_LABEL[order.status] || order.status }}</text>
        </view>

        <view v-for="(g, idx) in order.goods || []" :key="idx" class="goods-row">
          <image class="thumb" :src="resolveImageUrl(g.image, '/static/empty.png')" mode="aspectFill" />
          <view class="g-meta">
            <text class="g-name ellipsis-2">{{ g.name }}</text>
            <view class="g-bottom">
              <text class="price-text">¥{{ formatPrice(g.price) }}</text>
              <text class="qty">x {{ g.num }}</text>
            </view>
          </view>
        </view>

        <view class="card-foot">
          <text class="time">{{ order.createTime }}</text>
          <view class="total">
            <text class="label">实付 </text>
            <text class="price-text">¥{{ formatPrice(order.payAmount) }}</text>
          </view>
        </view>

        <view class="actions" @click.stop>
          <button v-if="order.status === 'A'" class="btn ghost" @click="onCancel(order.id)">取消订单</button>
          <button v-if="order.status === 'A'" class="btn primary" @click="onPay(order.id)">去支付</button>
          <button v-if="order.status === 'E'" class="btn primary" @click="onReceipt(order.id)">确认收货</button>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad, onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as OrderApi from '@/api/order'
import * as SettlementApi from '@/api/settlement'
import type { OrderItem } from '@/types/api'
import { ORDER_STATUS_LABEL } from '@/types/enums'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const tabs = [
  { key: 'all', label: '全部' },
  { key: 'toPay', label: '待支付' },
  { key: 'paid', label: '已支付' },
  { key: 'delivered', label: '待收货' },
  { key: 'received', label: '已完成' }
]

const activeTab = ref('all')
const loading = ref(true)
const list = ref<OrderItem[]>([])

async function fetchOrders() {
  loading.value = true
  try {
    const res = await OrderApi.getOrderList({ dataType: activeTab.value, page: 1, pageSize: 30 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.dataType) activeTab.value = options.dataType
})

onShow(() => {
  fetchOrders()
})

onPullDownRefresh(async () => {
  await fetchOrders()
  uni.stopPullDownRefresh()
})

function switchTab(key: string) {
  activeTab.value = key
  fetchOrders()
}

function goDetail(orderId: number) {
  uni.navigateTo({ url: `/subPackages/order/detail?orderId=${orderId}` })
}

function goShop() {
  uni.switchTab({ url: '/pages/category/index' })
}

function onCancel(orderId: number) {
  uni.showModal({
    title: '取消订单',
    content: '确认取消该订单吗？',
    success: async (res) => {
      if (!res.confirm) return
      await OrderApi.cancelOrder(orderId)
      uni.showToast({ title: '已取消', icon: 'success' })
      fetchOrders()
    }
  })
}

async function onPay(orderId: number) {
  await SettlementApi.doPayOrder({ orderId, payType: 'BALANCE' })
  uni.showToast({ title: '支付成功', icon: 'success' })
  fetchOrders()
}

function onReceipt(orderId: number) {
  uni.showModal({
    title: '确认收货',
    content: '确认已收到全部商品吗？',
    success: async (res) => {
      if (!res.confirm) return
      await OrderApi.receiptOrder(orderId)
      uni.showToast({ title: '已确认收货', icon: 'success' })
      fetchOrders()
    }
  })
}
</script>

<style lang="scss" scoped>
.tab-bar {
  position: sticky;
  top: 0;
  z-index: 10;
  display: flex;
  background: #ffffff;
  border-bottom: 1rpx solid #f1f5f9;
}

.tab-item {
  flex: 1;
  text-align: center;
  height: 84rpx;
  line-height: 84rpx;
  font-size: 26rpx;
  color: #64748b;
  position: relative;

  &.active {
    color: #00acac;
    font-weight: 700;

    &::after {
      content: '';
      position: absolute;
      left: 30%;
      right: 30%;
      bottom: 0;
      height: 6rpx;
      border-radius: 6rpx;
      background: #00acac;
    }
  }
}

.order-list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.order-card {
  padding: 24rpx;
}

.card-head {
  display: flex;
  justify-content: space-between;
  padding-bottom: 16rpx;
  border-bottom: 1rpx solid #f1f5f9;
  font-size: 24rpx;
}

.sn {
  color: #64748b;
}

.status {
  color: #00acac;
  font-weight: 700;
}

.goods-row {
  display: flex;
  padding: 18rpx 0;
  border-bottom: 1rpx solid #f8fafc;
}

.thumb {
  width: 128rpx;
  height: 128rpx;
  border-radius: 14rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.g-meta {
  flex: 1;
  padding-left: 18rpx;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.g-name {
  font-size: 26rpx;
  font-weight: 600;
}

.g-bottom {
  display: flex;
  justify-content: space-between;
}

.qty {
  font-size: 23rpx;
  color: #94a3b8;
}

.card-foot {
  margin-top: 16rpx;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.time {
  font-size: 22rpx;
  color: #94a3b8;
}

.label {
  font-size: 24rpx;
  color: #64748b;
}

.actions {
  margin-top: 18rpx;
  display: flex;
  justify-content: flex-end;
  gap: 16rpx;
}

.btn {
  height: 60rpx;
  line-height: 60rpx;
  padding: 0 28rpx;
  border-radius: 999rpx;
  font-size: 24rpx;
  margin: 0;

  &.ghost {
    background: #f1f5f9;
    color: #475569;
    border: none;
  }

  &.primary {
    background: #00acac;
    color: #ffffff;
    border: none;
  }
}
</style>
