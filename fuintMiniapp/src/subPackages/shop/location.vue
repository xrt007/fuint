<template>
  <view class="page-container">
    <view class="search-wrap">
      <view class="search-box">
        <wd-icon name="search" size="16px" color="#94A3B8" />
        <input
          v-model="keyword"
          class="input"
          placeholder="搜索门店名称或地址"
          confirm-type="search"
          @confirm="loadStores"
        />
        <text class="btn" @click="loadStores">搜索</text>
      </view>
    </view>

    <EmptyState v-if="loading" loading loading-text="正在查找附近门店..." />
    <EmptyState v-else-if="!stores.length" tips="未找到可用门店" />

    <view v-else class="store-list">
      <view
        v-for="item in stores"
        :key="item.id"
        class="store-card card"
        :class="{ active: item.id === storeStore.storeId }"
        @click="selectStore(item)"
      >
        <view class="card-top">
          <view class="title-row">
            <text class="name">{{ item.name }}</text>
            <text v-if="item.id === storeStore.storeId" class="current-tag">当前门店</text>
          </view>
          <text v-if="item.distance" class="distance">{{ formatDistance(item.distance) }}</text>
        </view>
        <text v-if="item.address" class="meta">地址：{{ item.address }}</text>
        <text v-if="item.hours" class="meta">营业时间：{{ item.hours }}</text>
        <text v-if="item.phone" class="meta">联系电话：{{ item.phone }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import EmptyState from '@/components/EmptyState.vue'
import { useStoreStore } from '@/stores/store'
import * as SystemApi from '@/api/system'
import type { StoreInfo } from '@/types/api'
import { formatDistance } from '@/utils/format'

const storeStore = useStoreStore()
const keyword = ref('')
const loading = ref(true)
const stores = ref<StoreInfo[]>([])

async function loadStores() {
  loading.value = true
  try {
    const res = await SystemApi.getStoreList(keyword.value.trim())
    stores.value = Array.isArray(res.data) ? res.data : (res.data as any)?.data || []
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadStores()
})

async function selectStore(item: StoreInfo) {
  await storeStore.switchStore(item)
  uni.showToast({ title: `已切换至 ${item.name}`, icon: 'success' })
  setTimeout(() => {
    uni.navigateBack({
      fail: () => uni.switchTab({ url: '/pages/index/index' })
    })
  }, 400)
}
</script>

<style lang="scss" scoped>
.search-wrap {
  padding: 20rpx 28rpx;
  background: #ffffff;
}

.search-box {
  height: 76rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  padding: 0 16rpx 0 24rpx;
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.input {
  flex: 1;
  font-size: 26rpx;
}

.btn {
  padding: 10rpx 26rpx;
  border-radius: 999rpx;
  background: #00acac;
  color: #ffffff;
  font-size: 24rpx;
  font-weight: 600;
}

.store-list {
  padding: 24rpx 28rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.store-card {
  padding: 26rpx 28rpx;
  border: 2rpx solid transparent;

  &.active {
    border-color: #00acac;
    background: #f0fdfa;
  }
}

.card-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12rpx;
}

.title-row {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.name {
  font-size: 30rpx;
  font-weight: 700;
  color: #0f172a;
}

.current-tag {
  font-size: 20rpx;
  padding: 4rpx 14rpx;
  border-radius: 999rpx;
  background: #00acac;
  color: #ffffff;
}

.distance {
  font-size: 24rpx;
  color: #008b8b;
  font-weight: 600;
}

.meta {
  display: block;
  font-size: 24rpx;
  color: #64748b;
  margin-top: 6rpx;
}
</style>
