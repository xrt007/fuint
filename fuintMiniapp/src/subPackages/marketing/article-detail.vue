<template>
  <view class="page-container article-detail">
    <EmptyState v-if="loading" loading loading-text="加载文章内容..." />
    <view v-else-if="article" class="card box">
      <text class="title">{{ article.title }}</text>
      <view class="meta">
        <text>{{ article.createTime || '' }}</text>
        <text>阅读 {{ article.clickNum || 0 }}</text>
      </view>
      <rich-text v-if="formattedHtml" :nodes="formattedHtml" />
      <text v-else class="empty">暂无正文内容</text>
    </view>
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as MarketingApi from '@/api/marketing'
import type { ArticleItem } from '@/api/marketing'

const loading = ref(true)
const article = ref<ArticleItem | null>(null)

const formattedHtml = computed(() => {
  const html = article.value?.description || ''
  return html.replace(/<img([^>]*)>/gi, (_m, a: string) => {
    const cleaned = a.replace(/\s(width|height|style)=["'][^"']*["']/gi, '')
    return `<img${cleaned} style="max-width:100%;height:auto;display:block;border-radius:8px;margin:10px 0;" />`
  })
})

onLoad(async (options) => {
  const articleId = Number(options?.articleId || 0)
  if (!articleId) {
    loading.value = false
    return
  }
  try {
    const res = await MarketingApi.getArticleDetail(articleId)
    article.value = (res.data?.articleInfo || res.data || null) as ArticleItem | null
  } finally {
    loading.value = false
  }
})
</script>

<style lang="scss" scoped>
.article-detail {
  padding: 24rpx;
}

.box {
  padding: 32rpx;
}

.title {
  display: block;
  font-size: 36rpx;
  font-weight: 800;
  color: #0f172a;
  line-height: 1.4;
}

.meta {
  display: flex;
  justify-content: space-between;
  font-size: 23rpx;
  color: #94a3b8;
  padding: 18rpx 0 24rpx;
  margin-bottom: 24rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.empty {
  font-size: 26rpx;
  color: #94a3b8;
}
</style>
