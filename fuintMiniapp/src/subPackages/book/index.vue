<template>
  <view class="page-container">
    <view class="top-bar">
      <scroll-view scroll-x class="cate-scroll">
        <view class="cate-row">
          <view class="cate-pill" :class="{ active: activeCate === 0 }" @click="switchCate(0)">全部项目</view>
          <view
            v-for="c in cates"
            :key="c.id"
            class="cate-pill"
            :class="{ active: activeCate === c.id }"
            @click="switchCate(c.id)"
          >
            {{ c.name }}
          </view>
        </view>
      </scroll-view>
      <view class="my-btn" @click="goMyBook">我的预约</view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载预约项目..." />
    <EmptyState v-else-if="!list.length" tips="当前门店暂无可预约服务项目" />

    <view v-else class="book-list">
      <view v-for="item in list" :key="item.id" class="book-card card" @click="goDetail(item.id)">
        <image class="cover" :src="resolveImageUrl(item.logo, '/static/empty.png')" mode="aspectFill" />
        <view class="info">
          <text class="title ellipsis-1">{{ item.name }}</text>
          <text v-if="item.serviceStaff" class="meta">服务人员：{{ item.serviceStaff }}</text>
          <text v-if="item.serviceTimes" class="meta ellipsis-1">可约时段：{{ item.serviceTimes }}</text>
          <view class="foot">
            <text class="store ellipsis-1">{{ item.storeName || storeStore.storeInfo?.name || '门店服务' }}</text>
            <view class="book-cta">立即预约</view>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { onPullDownRefresh } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as BookApi from '@/api/book'
import type { BookCateItem, BookItemInfo } from '@/api/book'
import { useStoreStore } from '@/stores/store'
import { resolveImageUrl } from '@/utils/format'

const storeStore = useStoreStore()
const loading = ref(true)
const cates = ref<BookCateItem[]>([])
const activeCate = ref(0)
const list = ref<BookItemInfo[]>([])

async function fetchData() {
  loading.value = true
  try {
    const [cateRes, listRes] = await Promise.all([
      BookApi.getBookCateList().catch(() => null),
      BookApi.getBookList({ cateId: activeCate.value || undefined, page: 1, pageSize: 30 })
    ])
    cates.value = cateRes?.data || []
    list.value = listRes.data?.content || []
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchData()
})

onPullDownRefresh(async () => {
  await fetchData()
  uni.stopPullDownRefresh()
})

function switchCate(id: number) {
  activeCate.value = id
  fetchData()
}

function goDetail(bookId: number) {
  uni.navigateTo({ url: `/subPackages/book/detail?bookId=${bookId}` })
}

function goMyBook() {
  uni.navigateTo({ url: '/subPackages/book/my' })
}
</script>

<style lang="scss" scoped>
.top-bar {
  display: flex;
  align-items: center;
  background: #ffffff;
  padding: 16rpx 24rpx;
  border-bottom: 1rpx solid #f1f5f9;
  gap: 16rpx;
}

.cate-scroll {
  flex: 1;
  white-space: nowrap;
}

.cate-row {
  display: inline-flex;
  gap: 14rpx;
}

.cate-pill {
  padding: 10rpx 24rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  color: #475569;
  font-size: 24rpx;

  &.active {
    background: #00acac;
    color: #ffffff;
    font-weight: 600;
  }
}

.my-btn {
  flex-shrink: 0;
  padding: 10rpx 22rpx;
  border-radius: 999rpx;
  background: #e6f7f7;
  color: #008b8b;
  font-size: 23rpx;
  font-weight: 600;
}

.book-list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.book-card {
  display: flex;
  padding: 22rpx;
  gap: 20rpx;
}

.cover {
  width: 184rpx;
  height: 184rpx;
  border-radius: 18rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.info {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.title {
  font-size: 30rpx;
  font-weight: 700;
  color: #0f172a;
}

.meta {
  font-size: 23rpx;
  color: #64748b;
  margin-top: 6rpx;
}

.foot {
  margin-top: 14rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12rpx;
}

.store {
  font-size: 22rpx;
  color: #94a3b8;
  flex: 1;
}

.book-cta {
  padding: 10rpx 26rpx;
  border-radius: 999rpx;
  background: linear-gradient(135deg, #00acac, #008b8b);
  color: #ffffff;
  font-size: 23rpx;
  font-weight: 600;
  flex-shrink: 0;
}
</style>
