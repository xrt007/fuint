<template>
  <view class="empty-wrap">
    <view v-if="loading" class="skeleton-box">
      <view class="skeleton-bar long" />
      <view class="skeleton-bar short" />
      <text class="empty-tip">{{ loadingText }}</text>
    </view>
    <view v-else class="empty-box">
      <image class="empty-img" src="/static/empty.png" mode="aspectFit" />
      <text class="empty-tip">{{ tips }}</text>
      <button v-if="actionText" class="empty-btn btn-primary-gradient" @click="emit('action')">
        {{ actionText }}
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
withDefaults(
  defineProps<{
    loading?: boolean
    loadingText?: string
    tips?: string
    actionText?: string
  }>(),
  {
    loading: false,
    loadingText: '数据加载中...',
    tips: '暂无相关数据'
  }
)

const emit = defineEmits<{
  (e: 'action'): void
}>()
</script>

<style lang="scss" scoped>
.empty-wrap {
  padding: 100rpx 40rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.empty-box,
.skeleton-box {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.empty-img {
  width: 240rpx;
  height: 200rpx;
  opacity: 0.85;
}

.empty-tip {
  margin-top: 20rpx;
  font-size: 26rpx;
  color: #94a3b8;
}

.empty-btn {
  margin-top: 30rpx;
  padding: 0 48rpx;
  height: 76rpx;
  line-height: 76rpx;
  font-size: 26rpx;
}

.skeleton-bar {
  height: 24rpx;
  border-radius: 12rpx;
  background: linear-gradient(90deg, #e2e8f0 25%, #f1f5f9 50%, #e2e8f0 75%);
  margin-bottom: 16rpx;

  &.long {
    width: 360rpx;
  }

  &.short {
    width: 220rpx;
  }
}
</style>
