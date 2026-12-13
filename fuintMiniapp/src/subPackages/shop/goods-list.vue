<template>
  <view class="page-container">
    <!-- 顶部搜索 + 排序栏 -->
    <view class="sticky-header">
      <view class="search-bar" @click="goSearch">
        <wd-icon name="search" size="15px" color="#94A3B8" />
        <text class="kw">{{ searchName || '搜索商品关键词...' }}</text>
      </view>
      <view class="sort-bar">
        <view
          v-for="tab in sortTabs"
          :key="tab.key"
          class="sort-item"
          :class="{ active: sortType === tab.key }"
          @click="changeSort(tab.key)"
        >
          <text>{{ tab.label }}</text>
          <text v-if="tab.key === 'price' && sortType === 'price'" class="arrow">
            {{ sortPrice === 0 ? '↑' : '↓' }}
          </text>
        </view>
        <view class="sort-item" @click="isGrid = !isGrid">
          <wd-icon :name="isGrid ? 'list' : 'app'" size="16px" color="#475569" />
        </view>
      </view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载商品列表中..." />
    <EmptyState v-else-if="!list.length" tips="未找到符合条件的商品" />

    <view v-else class="list-wrap" :class="{ grid: isGrid }">
      <GoodsCard
        v-for="item in list"
        :key="item.id"
        :goods="item"
        :horizontal="!isGrid"
        @click="goDetail(item.id)"
      />
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad, onPullDownRefresh } from '@dcloudio/uni-app'
import GoodsCard from '@/components/GoodsCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import * as GoodsApi from '@/api/goods'
import type { GoodsItem } from '@/types/api'

const searchName = ref('')
const cateId = ref<number | undefined>(undefined)
const sortType = ref('all')
const sortPrice = ref(0)
const isGrid = ref(true)
const loading = ref(true)
const list = ref<GoodsItem[]>([])

const sortTabs = [
  { key: 'all', label: '综合' },
  { key: 'sales', label: '销量' },
  { key: 'price', label: '价格' }
]

async function fetchGoods() {
  loading.value = true
  try {
    const res = await GoodsApi.searchGoods({
      name: searchName.value,
      cateId: cateId.value,
      page: 1,
      pageSize: 40,
      sortType: sortType.value,
      sortPrice: sortPrice.value
    })
    const raw = res.data
    if (Array.isArray(raw)) {
      list.value = raw
    } else if (raw && 'content' in raw) {
      list.value = raw.content || []
    } else {
      list.value = []
    }
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.search) searchName.value = decodeURIComponent(options.search)
  if (options?.cateId) cateId.value = Number(options.cateId)
  fetchGoods()
})

onPullDownRefresh(async () => {
  await fetchGoods()
  uni.stopPullDownRefresh()
})

function changeSort(key: string) {
  if (key === 'price' && sortType.value === 'price') {
    sortPrice.value = sortPrice.value === 0 ? 1 : 0
  } else {
    sortType.value = key
  }
  fetchGoods()
}

function goSearch() {
  uni.navigateTo({ url: '/subPackages/shop/search' })
}

function goDetail(goodsId: number) {
  uni.navigateTo({ url: `/subPackages/shop/goods-detail?goodsId=${goodsId}` })
}
</script>

<style lang="scss" scoped>
.sticky-header {
  position: sticky;
  top: 0;
  z-index: 10;
  background: #ffffff;
  padding: 16rpx 28rpx 0;
  border-bottom: 1rpx solid #f1f5f9;
}

.search-bar {
  height: 70rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  padding: 0 24rpx;
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.kw {
  font-size: 26rpx;
  color: #475569;
}

.sort-bar {
  display: flex;
  align-items: center;
  height: 80rpx;
}

.sort-item {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 26rpx;
  color: #475569;

  &.active {
    color: #00acac;
    font-weight: 700;
  }

  .arrow {
    margin-left: 6rpx;
  }
}

.list-wrap {
  padding: 24rpx 28rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;

  &.grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
