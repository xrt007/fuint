<template>
  <view class="page-container">
    <view class="tabs">
      <view class="tab" :class="{ active: status === '' }" @click="switchStatus('')">全部售后</view>
      <view class="tab" :class="{ active: status === '1' }" @click="switchStatus('1')">待审核</view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载售后记录..." />
    <EmptyState v-else-if="!list.length" tips="暂无退换/售后记录" />

    <view v-else class="list">
      <view v-for="item in list" :key="item.id" class="refund-card card" @click="goDetail(item.id)">
        <view class="head">
          <text class="sn">售后单 #{{ item.id }}</text>
          <text class="status">{{ item.statusText || REFUND_STATUS_LABEL[item.status] || item.status }}</text>
        </view>
        <text class="meta">售后类型：{{ REFUND_TYPE_LABEL[item.type] || item.type }}</text>
        <text class="meta">退款金额：¥{{ formatPrice(item.amount) }}</text>
        <text v-if="item.remark" class="meta ellipsis-2">申请原因：{{ item.remark }}</text>
        <text class="time">{{ item.createTime }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as RefundApi from '@/api/refund'
import type { RefundRecord } from '@/api/refund'
import { REFUND_STATUS_LABEL, REFUND_TYPE_LABEL } from '@/types/enums'
import { formatPrice } from '@/utils/format'

const status = ref('')
const loading = ref(true)
const list = ref<RefundRecord[]>([])

async function fetchList() {
  loading.value = true
  try {
    const res = await RefundApi.getRefundList({ status: status.value, page: 1 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onShow(() => {
  fetchList()
})

onPullDownRefresh(async () => {
  await fetchList()
  uni.stopPullDownRefresh()
})

function switchStatus(s: string) {
  status.value = s
  fetchList()
}

function goDetail(id: number) {
  uni.navigateTo({ url: `/subPackages/refund/detail?refundId=${id}` })
}
</script>

<style lang="scss" scoped>
.tabs {
  display: flex;
  background: #ffffff;
  border-bottom: 1rpx solid #f1f5f9;
}

.tab {
  flex: 1;
  text-align: center;
  height: 82rpx;
  line-height: 82rpx;
  font-size: 27rpx;
  color: #64748b;

  &.active {
    color: #00acac;
    font-weight: 700;
    border-bottom: 6rpx solid #00acac;
  }
}

.list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.refund-card {
  padding: 26rpx;
}

.head {
  display: flex;
  justify-content: space-between;
  padding-bottom: 14rpx;
  border-bottom: 1rpx solid #f1f5f9;
  margin-bottom: 12rpx;
}

.sn {
  font-size: 26rpx;
  font-weight: 700;
}

.status {
  font-size: 25rpx;
  color: #00acac;
  font-weight: 700;
}

.meta {
  display: block;
  font-size: 25rpx;
  color: #475569;
  margin-top: 8rpx;
}

.time {
  display: block;
  margin-top: 12rpx;
  font-size: 22rpx;
  color: #94a3b8;
}
</style>
