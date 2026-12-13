<template>
  <view class="page-container">
    <EmptyState v-if="loading && !list.length" loading loading-text="加载我的预约..." />
    <EmptyState
      v-else-if="!list.length"
      tips="暂无预约记录"
      action-text="去挑选预约服务"
      @action="goBookList"
    />

    <view v-else class="list">
      <view v-for="item in list" :key="item.id" class="book-card card">
        <view class="head">
          <text class="name">{{ item.bookName || `预约单 #${item.id}` }}</text>
          <text class="status">{{ item.statusText || BOOK_STATUS_LABEL[item.status] || item.status }}</text>
        </view>
        <text class="meta">预约时间：{{ item.serviceDate }} {{ item.serviceTime }}</text>
        <text v-if="item.storeName" class="meta">服务门店：{{ item.storeName }}</text>
        <text v-if="item.contact" class="meta">预约人：{{ item.contact }} {{ item.mobile || '' }}</text>
        <text v-if="item.remark" class="meta">备注：{{ item.remark }}</text>

        <view v-if="item.status === 'A' || item.status === 'B'" class="actions">
          <button class="cancel-btn" @click="handleCancel(item.id)">取消预约</button>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as BookApi from '@/api/book'
import type { MyBookRecord } from '@/api/book'
import { BOOK_STATUS_LABEL } from '@/types/enums'

const loading = ref(true)
const list = ref<MyBookRecord[]>([])

async function loadData() {
  loading.value = true
  try {
    const res = await BookApi.getMyBookList({ page: 1, pageSize: 30 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onShow(() => {
  loadData()
})

onPullDownRefresh(async () => {
  await loadData()
  uni.stopPullDownRefresh()
})

function handleCancel(id: number) {
  uni.showModal({
    title: '取消预约',
    content: '确认取消该预约订单吗？',
    success: async (res) => {
      if (!res.confirm) return
      await BookApi.cancelMyBook(id)
      uni.showToast({ title: '已取消预约', icon: 'success' })
      loadData()
    }
  })
}

function goBookList() {
  uni.navigateTo({ url: '/subPackages/book/index' })
}
</script>

<style lang="scss" scoped>
.list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.book-card {
  padding: 26rpx;
}

.head {
  display: flex;
  justify-content: space-between;
  padding-bottom: 16rpx;
  border-bottom: 1rpx solid #f1f5f9;
  margin-bottom: 12rpx;
}

.name {
  font-size: 30rpx;
  font-weight: 700;
}

.status {
  font-size: 24rpx;
  font-weight: 700;
  color: #00acac;
}

.meta {
  display: block;
  font-size: 25rpx;
  color: #475569;
  margin-top: 8rpx;
}

.actions {
  margin-top: 20rpx;
  display: flex;
  justify-content: flex-end;
}

.cancel-btn {
  height: 60rpx;
  line-height: 60rpx;
  padding: 0 28rpx;
  border-radius: 999rpx;
  background: #f1f5f9;
  color: #475569;
  font-size: 24rpx;
  margin: 0;
  border: none;
}
</style>
