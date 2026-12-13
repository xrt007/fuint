<template>
  <view class="detail-page">
    <EmptyState v-if="loading" loading loading-text="加载预约项目详情..." />

    <template v-else-if="book">
      <image class="hero-img" :src="resolveImageUrl(book.logo, '/static/empty.png')" mode="aspectFill" />

      <view class="section">
        <view class="card info-card">
          <text class="title">{{ book.name }}</text>
          <view class="meta-list">
            <view class="meta-row">
              <text class="lbl">服务门店</text>
              <text class="val">{{ book.storeName || storeStore.storeInfo?.name || '当前门店' }}</text>
            </view>
            <view v-if="book.serviceStaff" class="meta-row">
              <text class="lbl">服务人员</text>
              <text class="val">{{ book.serviceStaff }}</text>
            </view>
            <view v-if="book.phone" class="meta-row">
              <text class="lbl">咨询电话</text>
              <text class="val">{{ book.phone }}</text>
            </view>
            <view v-if="book.serviceTimes" class="meta-row">
              <text class="lbl">营业时段</text>
              <text class="val">{{ book.serviceTimes }}</text>
            </view>
          </view>
        </view>
      </view>

      <view class="section">
        <view class="card desc-card">
          <text class="sec-title">项目介绍</text>
          <rich-text v-if="formattedDesc" :nodes="formattedDesc" />
          <text v-else class="empty-desc">预约成功后请按时到店出示手机号或会员码享服务。</text>
        </view>
      </view>

      <view class="bottom-bar safe-bottom">
        <button class="submit-btn btn-primary-gradient" @click="goSubmit">选择日期与时段预约</button>
      </view>
    </template>
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as BookApi from '@/api/book'
import type { BookItemInfo } from '@/api/book'
import { useStoreStore } from '@/stores/store'
import { resolveImageUrl } from '@/utils/format'

const storeStore = useStoreStore()
const loading = ref(true)
const book = ref<BookItemInfo | null>(null)

const formattedDesc = computed(() => {
  const html = book.value?.description || ''
  return html.replace(/<img([^>]*)>/gi, (_m, a: string) => {
    const cleaned = a.replace(/\s(width|height|style)=["'][^"']*["']/gi, '')
    return `<img${cleaned} style="max-width:100%;height:auto;display:block;border-radius:8px;margin:8px 0;" />`
  })
})

onLoad(async (options) => {
  const bookId = Number(options?.bookId || 0)
  if (!bookId) {
    loading.value = false
    return
  }
  try {
    const res = await BookApi.getBookDetail(bookId)
    book.value = res.data?.bookInfo || null
  } finally {
    loading.value = false
  }
})

function goSubmit() {
  if (!book.value) return
  uni.navigateTo({ url: `/subPackages/book/submit?bookId=${book.value.id}` })
}
</script>

<style lang="scss" scoped>
.detail-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding-bottom: 140rpx;
}

.hero-img {
  width: 100%;
  height: 460rpx;
  background: #e2e8f0;
}

.section {
  padding: 20rpx 24rpx 0;
}

.info-card,
.desc-card {
  padding: 28rpx;
}

.title {
  display: block;
  font-size: 34rpx;
  font-weight: 800;
  color: #0f172a;
  margin-bottom: 20rpx;
}

.meta-row {
  display: flex;
  justify-content: space-between;
  padding: 14rpx 0;
  border-bottom: 1rpx solid #f1f5f9;
  font-size: 26rpx;

  &:last-child {
    border-bottom: none;
  }
}

.lbl {
  color: #94a3b8;
}

.val {
  color: #0f172a;
  font-weight: 500;
}

.sec-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 16rpx;
}

.empty-desc {
  font-size: 25rpx;
  color: #64748b;
  line-height: 1.7;
}

.bottom-bar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  background: #ffffff;
  border-top: 1rpx solid #e2e8f0;
  padding: 16rpx 28rpx;
}

.submit-btn {
  height: 84rpx;
  line-height: 84rpx;
  font-size: 29rpx;
}
</style>
