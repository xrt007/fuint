<template>
  <view class="page-container search-page">
    <view class="search-top">
      <view class="search-input-box">
        <wd-icon name="search" size="16px" color="#94A3B8" />
        <input
          v-model="keyword"
          class="input"
          confirm-type="search"
          focus
          placeholder="搜索商品名称、关键词"
          @confirm="doSearch()"
        />
        <wd-icon v-if="keyword" name="close-fill" size="15px" color="#CBD5E1" @click="keyword = ''" />
      </view>
      <text class="search-action" @click="doSearch()">搜索</text>
    </view>

    <view v-if="history.length" class="block">
      <view class="block-head">
        <text class="block-title">最近搜索</text>
        <text class="clear-btn" @click="clearHistory">清空</text>
      </view>
      <view class="tag-list">
        <view v-for="item in history" :key="item" class="tag" @click="doSearch(item)">
          {{ item }}
        </view>
      </view>
    </view>

    <view class="block">
      <view class="block-head">
        <text class="block-title">热门推荐</text>
      </view>
      <view class="tag-list">
        <view v-for="hot in hotKeywords" :key="hot" class="tag hot" @click="doSearch(hot)">
          {{ hot }}
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { storage } from '@/utils/storage'

const HISTORY_KEY = 'fuint_search_history'
const keyword = ref('')
const history = ref<string[]>(storage.get<string[]>(HISTORY_KEY, []))
const hotKeywords = ['热销套餐', '储值卡', '会员专享', '精选饮品', '礼品券']

function doSearch(word?: string) {
  const q = (word ?? keyword.value).trim()
  if (!q) {
    uni.showToast({ title: '请输入搜索关键词', icon: 'none' })
    return
  }
  const next = [q, ...history.value.filter((x) => x !== q)].slice(0, 10)
  history.value = next
  storage.set(HISTORY_KEY, next)
  uni.navigateTo({ url: `/subPackages/shop/goods-list?search=${encodeURIComponent(q)}` })
}

function clearHistory() {
  history.value = []
  storage.remove(HISTORY_KEY)
}
</script>

<style lang="scss" scoped>
.search-page {
  background: #ffffff;
}

.search-top {
  display: flex;
  align-items: center;
  gap: 18rpx;
  padding: 20rpx 28rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.search-input-box {
  flex: 1;
  height: 76rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  padding: 0 24rpx;
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.input {
  flex: 1;
  font-size: 28rpx;
}

.search-action {
  font-size: 28rpx;
  font-weight: 700;
  color: #00acac;
}

.block {
  padding: 32rpx 28rpx 0;
}

.block-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20rpx;
}

.block-title {
  font-size: 28rpx;
  font-weight: 700;
  color: #0f172a;
}

.clear-btn {
  font-size: 24rpx;
  color: #94a3b8;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16rpx;
}

.tag {
  padding: 12rpx 26rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  color: #334155;
  font-size: 24rpx;

  &.hot {
    background: #e6f7f7;
    color: #008b8b;
  }
}
</style>
