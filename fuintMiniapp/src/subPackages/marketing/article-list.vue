<template>
  <view class="page-container">
    <EmptyState v-if="loading && !list.length" loading loading-text="加载文章与帮助..." />
    <EmptyState v-else-if="!list.length" tips="暂无资讯文章" />

    <view v-else class="article-list">
      <view v-for="item in list" :key="item.id" class="article-card card" @click="goDetail(item.id)">
        <image
          v-if="item.image"
          class="thumb"
          :src="resolveImageUrl(item.image, '/static/empty.png')"
          mode="aspectFill"
        />
        <view class="body">
          <text class="title ellipsis-2">{{ item.title }}</text>
          <text v-if="item.brief" class="brief ellipsis-2">{{ item.brief }}</text>
          <view class="meta">
            <text>{{ item.createTime || '' }}</text>
            <text>阅读 {{ item.clickNum || 0 }}</text>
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
import * as MarketingApi from '@/api/marketing'
import type { ArticleItem } from '@/api/marketing'
import { resolveImageUrl } from '@/utils/format'

const loading = ref(true)
const list = ref<ArticleItem[]>([])

async function loadData() {
  loading.value = true
  try {
    const res = await MarketingApi.getArticleList({ page: 1, pageSize: 30 })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadData()
})

onPullDownRefresh(async () => {
  await loadData()
  uni.stopPullDownRefresh()
})

function goDetail(id: number) {
  uni.navigateTo({ url: `/subPackages/marketing/article-detail?articleId=${id}` })
}
</script>

<style lang="scss" scoped>
.article-list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.article-card {
  display: flex;
  padding: 22rpx;
  gap: 20rpx;
}

.thumb {
  width: 196rpx;
  height: 150rpx;
  border-radius: 16rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.body {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.title {
  font-size: 29rpx;
  font-weight: 700;
  color: #0f172a;
}

.brief {
  font-size: 23rpx;
  color: #64748b;
  margin-top: 8rpx;
}

.meta {
  margin-top: 12rpx;
  display: flex;
  justify-content: space-between;
  font-size: 21rpx;
  color: #94a3b8;
}
</style>
