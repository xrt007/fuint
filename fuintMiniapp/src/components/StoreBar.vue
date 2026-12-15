<template>
  <view class="store-bar" @click="goSwitchStore">
    <view class="store-left">
      <view class="pin-badge">
        <wd-icon name="location" size="14px" color="#ffffff" />
      </view>
      <view class="store-meta">
        <view class="store-name-row">
          <text class="store-name ellipsis-1">{{ storeInfo?.name || '正在定位附近门店...' }}</text>
          <wd-icon name="arrow-right" size="14px" color="#ffffff" />
        </view>
        <text v-if="storeInfo?.address" class="store-addr ellipsis-1">
          {{ storeInfo.address }}
        </text>
      </view>
    </view>
    <view class="switch-pill">切换门店</view>
  </view>
</template>

<script setup lang="ts">
import type { StoreInfo } from '@/types/api'

defineProps<{
  storeInfo: StoreInfo | null
}>()

function goSwitchStore() {
  uni.navigateTo({ url: '/subPackages/shop/location' })
}
</script>

<style lang="scss" scoped>
.store-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16rpx 28rpx 20rpx;
  background: var(--brand-gradient, linear-gradient(180deg, #00acac 0%, #009c9c 100%));
  color: #ffffff;
}

.store-left {
  display: flex;
  align-items: center;
  flex: 1;
  min-width: 0;
}

.pin-badge {
  width: 52rpx;
  height: 52rpx;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.22);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16rpx;
  flex-shrink: 0;
}

.store-meta {
  flex: 1;
  min-width: 0;
}

.store-name-row {
  display: flex;
  align-items: center;
  gap: 6rpx;
}

.store-name {
  font-size: 30rpx;
  font-weight: 700;
  color: #ffffff;
  max-width: 380rpx;
}

.store-addr {
  display: block;
  font-size: 22rpx;
  color: rgba(255, 255, 255, 0.85);
  margin-top: 2rpx;
}

.switch-pill {
  flex-shrink: 0;
  margin-left: 16rpx;
  font-size: 22rpx;
  padding: 8rpx 20rpx;
  border-radius: 999rpx;
  background: rgba(255, 255, 255, 0.2);
  color: #ffffff;
  font-weight: 500;
}
</style>
