<template>
  <view class="page-container">
    <EmptyState v-if="loading" loading loading-text="加载订单详情..." />

    <template v-else-if="order">
      <view class="status-hero">
        <text class="status-title">{{ order.statusText || ORDER_STATUS_LABEL[order.status] || order.status }}</text>
        <text class="status-sub">订单编号：{{ order.orderSn }}</text>
      </view>

      <!-- 自提核销码 -->
      <view v-if="order.verifyCode" class="section">
        <view class="verify-card card">
          <text class="v-label">到店核销码</text>
          <text class="v-code">{{ order.verifyCode }}</text>
          <text class="v-tip">请向门店店员出示此核销码完成取货/核销</text>
        </view>
      </view>

      <!-- 门店/收货信息 -->
      <view v-if="order.address || order.storeInfo" class="section">
        <view class="card info-card">
          <template v-if="order.address">
            <text class="card-title">收货信息</text>
            <text class="line">{{ order.address.name }} {{ order.address.mobile }}</text>
            <text class="line muted">
              {{ order.address.provinceName }}{{ order.address.cityName }}{{ order.address.regionName }}{{ order.address.detail }}
            </text>
          </template>
          <template v-else-if="order.storeInfo">
            <text class="card-title">服务门店</text>
            <text class="line">{{ order.storeInfo.name }}</text>
            <text class="line muted">{{ order.storeInfo.address }}</text>
          </template>
        </view>
      </view>

      <!-- 商品明细 -->
      <view v-if="order.goods?.length" class="section">
        <view class="card info-card">
          <text class="card-title">商品清单</text>
          <view v-for="(g, idx) in order.goods" :key="idx" class="g-row">
            <image class="g-img" :src="resolveImageUrl(g.image, '/static/empty.png')" mode="aspectFill" />
            <view class="g-info">
              <text class="g-name ellipsis-2">{{ g.name }}</text>
              <view class="g-bottom">
                <text class="price-text">¥{{ formatPrice(g.price) }}</text>
                <text class="muted">x {{ g.num }}</text>
              </view>
            </view>
          </view>
        </view>
      </view>

      <!-- 金额明细 -->
      <view class="section">
        <view class="card info-card">
          <text class="card-title">费用信息</text>
          <view class="kv-row">
            <text class="muted">订单金额</text>
            <text>¥{{ formatPrice(order.amount) }}</text>
          </view>
          <view v-if="(order.discount || 0) > 0" class="kv-row">
            <text class="muted">优惠减免</text>
            <text class="red">-¥{{ formatPrice(order.discount) }}</text>
          </view>
          <view v-if="(order.pointAmount || 0) > 0" class="kv-row">
            <text class="muted">积分抵扣</text>
            <text class="red">-¥{{ formatPrice(order.pointAmount) }}</text>
          </view>
          <view class="kv-row strong">
            <text>实付金额</text>
            <text class="price-text">¥{{ formatPrice(order.payAmount) }}</text>
          </view>
          <view class="kv-row">
            <text class="muted">下单时间</text>
            <text class="muted">{{ order.createTime }}</text>
          </view>
          <view v-if="order.remark" class="kv-row">
            <text class="muted">订单备注</text>
            <text>{{ order.remark }}</text>
          </view>
        </view>
      </view>

      <!-- 售后申请入口 -->
      <view v-if="['B', 'D', 'E', 'F'].includes(order.status)" class="section">
        <button class="refund-btn" @click="goApplyRefund">申请退换 / 售后</button>
      </view>
    </template>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as OrderApi from '@/api/order'
import type { OrderItem } from '@/types/api'
import { ORDER_STATUS_LABEL } from '@/types/enums'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const loading = ref(true)
const order = ref<OrderItem | null>(null)

onLoad(async (options) => {
  const orderId = Number(options?.orderId || 0)
  if (!orderId) {
    loading.value = false
    return
  }
  try {
    const res = await OrderApi.getOrderDetail(orderId)
    order.value = res.data || null
  } finally {
    loading.value = false
  }
})

function goApplyRefund() {
  if (!order.value) return
  uni.navigateTo({ url: `/subPackages/refund/apply?orderId=${order.value.id}` })
}
</script>

<style lang="scss" scoped>
.status-hero {
  background: linear-gradient(135deg, #00acac, #008585);
  color: #ffffff;
  padding: 36rpx 32rpx 48rpx;
}

.status-title {
  display: block;
  font-size: 38rpx;
  font-weight: 800;
}

.status-sub {
  display: block;
  margin-top: 10rpx;
  font-size: 24rpx;
  opacity: 0.88;
}

.section {
  padding: 20rpx 24rpx 0;
}

.verify-card {
  padding: 32rpx;
  text-align: center;
}

.v-label {
  display: block;
  font-size: 24rpx;
  color: #64748b;
}

.v-code {
  display: block;
  margin: 14rpx 0;
  font-size: 48rpx;
  font-weight: 800;
  letter-spacing: 6rpx;
  color: #00acac;
}

.v-tip {
  font-size: 22rpx;
  color: #94a3b8;
}

.info-card {
  padding: 26rpx;
}

.card-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 16rpx;
}

.line {
  display: block;
  font-size: 26rpx;
  margin-top: 6rpx;
}

.muted {
  color: #64748b;
  font-size: 24rpx;
}

.g-row {
  display: flex;
  padding: 14rpx 0;
  border-bottom: 1rpx solid #f1f5f9;
}

.g-img {
  width: 120rpx;
  height: 120rpx;
  border-radius: 14rpx;
  flex-shrink: 0;
}

.g-info {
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

.kv-row {
  display: flex;
  justify-content: space-between;
  padding: 12rpx 0;
  font-size: 26rpx;

  &.strong {
    font-weight: 700;
    border-top: 1rpx solid #f1f5f9;
    margin-top: 8rpx;
    padding-top: 18rpx;
  }

  .red {
    color: #ff4d4f;
  }
}

.refund-btn {
  height: 82rpx;
  line-height: 82rpx;
  border-radius: 999rpx;
  background: #ffffff;
  color: #475569;
  font-size: 27rpx;
  font-weight: 600;
  border: 2rpx solid #e2e8f0;
}
</style>
