<template>
  <view class="page-container">
    <view class="tabs">
      <view class="tab" :class="{ active: type === 'give' }" @click="switchType('give')">我转赠的</view>
      <view class="tab" :class="{ active: type === 'gived' }" @click="switchType('gived')">我收到的</view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载转赠记录..." />
    <EmptyState v-else-if="!list.length" tips="暂无卡券转赠记录" />

    <view v-else class="list">
      <view v-for="item in list" :key="item.id" class="give-card card">
        <view class="head">
          <text class="title">{{ item.couponNames || '卡券转赠' }}</text>
          <text class="num">x {{ item.num || 1 }}</text>
        </view>
        <text class="meta">对方手机：{{ item.mobile || item.userMobile || '-' }}</text>
        <text v-if="item.note" class="meta">留言：{{ item.note }}</text>
        <text class="time">{{ item.createTime }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as MarketingApi from '@/api/marketing'
import type { GiveLogItem } from '@/api/marketing'

const type = ref('give')
const loading = ref(true)
const list = ref<GiveLogItem[]>([])

async function fetchLogs() {
  loading.value = true
  try {
    const res = await MarketingApi.getGiveLogList({ type: type.value, page: 1, pageSize: 30 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onShow(() => {
  fetchLogs()
})

function switchType(t: string) {
  type.value = t
  fetchLogs()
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

.give-card {
  padding: 24rpx;
}

.head {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10rpx;
}

.title {
  font-size: 29rpx;
  font-weight: 700;
}

.num {
  font-size: 26rpx;
  font-weight: 700;
  color: #00acac;
}

.meta {
  display: block;
  font-size: 24rpx;
  color: #475569;
  margin-top: 6rpx;
}

.time {
  display: block;
  margin-top: 12rpx;
  font-size: 22rpx;
  color: #94a3b8;
}
</style>
