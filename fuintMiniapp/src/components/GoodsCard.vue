<template>
  <view class="goods-card card" :class="{ horizontal }" @click="emit('click', goods)">
    <image
      class="goods-img"
      :src="resolveImageUrl(goods.logo, '/static/empty.png')"
      mode="aspectFill"
      lazy-load
    />
    <view class="goods-body">
      <text class="goods-title ellipsis-2">{{ goods.name }}</text>
      <text v-if="goods.salePoint || goods.sellingPoint" class="goods-point ellipsis-1">
        {{ goods.salePoint || goods.sellingPoint }}
      </text>
      <view class="goods-footer">
        <view class="price-wrap">
          <text class="price-text">
            <text class="price-symbol">¥</text>
            <text class="price-num">{{ formatPrice(goods.price) }}</text>
          </text>
          <text v-if="goods.linePrice && Number(goods.linePrice) > Number(goods.price)" class="line-price">
            ¥{{ formatPrice(goods.linePrice) }}
          </text>
        </view>
        <text class="sales-text">已售 {{ goods.initSale || 0 }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import type { GoodsItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

defineProps<{
  goods: GoodsItem
  horizontal?: boolean
}>()

const emit = defineEmits<{
  (e: 'click', goods: GoodsItem): void
}>()
</script>

<style lang="scss" scoped>
.goods-card {
  overflow: hidden;
  display: flex;
  flex-direction: column;
  transition: transform 0.15s ease;

  &:active {
    transform: scale(0.985);
  }

  &.horizontal {
    flex-direction: row;
    padding: 20rpx;

    .goods-img {
      width: 196rpx;
      height: 196rpx;
      border-radius: 16rpx;
      flex-shrink: 0;
    }

    .goods-body {
      flex: 1;
      padding: 4rpx 0 4rpx 20rpx;
      justify-content: space-between;
    }
  }
}

.goods-img {
  width: 100%;
  height: 332rpx;
  background-color: #f1f5f9;
}

.goods-body {
  padding: 18rpx 20rpx 20rpx;
  display: flex;
  flex-direction: column;
  flex: 1;
}

.goods-title {
  font-size: 28rpx;
  font-weight: 600;
  color: #0f172a;
  line-height: 1.4;
  min-height: 78rpx;
}

.goods-point {
  font-size: 22rpx;
  color: #008b8b;
  background: #e6f7f7;
  padding: 4rpx 12rpx;
  border-radius: 8rpx;
  align-self: flex-start;
  margin-top: 8rpx;
  max-width: 100%;
}

.goods-footer {
  margin-top: 16rpx;
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  gap: 8rpx;
}

.price-wrap {
  display: flex;
  align-items: baseline;
  flex-wrap: nowrap;
  min-width: 0;
  overflow: hidden;
}

.price-num {
  font-size: 30rpx;
}

.sales-text {
  font-size: 20rpx;
  color: #94a3b8;
  white-space: nowrap;
  flex-shrink: 0;
}
</style>
