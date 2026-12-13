<template>
  <view class="page-container">
    <EmptyState v-if="loading && !list.length" loading loading-text="加载商户订单..." />
    <EmptyState v-else-if="!list.length" tips="暂无商户订单记录" />

    <view v-else class="list">
      <view v-for="o in list" :key="o.id" class="order-card card" @click="goDetail(o.id)">
        <view class="head">
          <text class="sn">{{ o.orderSn }}</text>
          <text class="st">{{ o.statusText || ORDER_STATUS_LABEL[o.status] || o.status }}</text>
        </view>
        <view class="mid">
          <text class="meta">类型：{{ o.typeName || o.type }}</text>
          <text class="price-text">¥{{ formatPrice(o.payAmount) }}</text>
        </view>
        <text class="time">{{ o.createTime }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import EmptyState from '@/components/EmptyState.vue'
import * as MerchantApi from '@/api/merchant'
import { ORDER_STATUS_LABEL } from '@/types/enums'
import { formatPrice } from '@/utils/format'

const loading = ref(true)
const list = ref<any[]>([])

onMounted(async () => {
  try {
    const res = await MerchantApi.getMerchantOrderList({ page: 1, pageSize: 30 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
})

function goDetail(orderId: number) {
  uni.navigateTo({ url: `/subPackages/order/detail?orderId=${orderId}` })
}
</script>

<style lang="scss" scoped>
.list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 18rpx;
}

.order-card {
  padding: 24rpx;
}

.head,
.mid {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.head {
  padding-bottom: 14rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.sn {
  font-size: 25rpx;
  color: #64748b;
}

.st {
  font-size: 25rpx;
  font-weight: 700;
  color: #00acac;
}

.mid {
  margin-top: 14rpx;
}

.meta {
  font-size: 25rpx;
  color: #334155;
}

.time {
  display: block;
  margin-top: 10rpx;
  font-size: 22rpx;
  color: #94a3b8;
}
</style>
