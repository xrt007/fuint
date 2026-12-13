<template>
  <view class="coupon-card" :class="[`type-${type}`, { disabled }]" @click="emit('click')">
    <view class="coupon-left">
      <text class="type-badge">{{ COUPON_TYPE_LABEL[type] || '卡券' }}</text>
      <view class="amount-box">
        <text v-if="type !== 'T'" class="currency">¥</text>
        <text class="value">{{ amountText }}</text>
        <text v-if="type === 'T'" class="unit">次</text>
      </view>
      <text v-if="subHint" class="sub-hint ellipsis-1">{{ subHint }}</text>
    </view>

    <view class="divider-line">
      <view class="notch top" />
      <view class="dashed" />
      <view class="notch bottom" />
    </view>

    <view class="coupon-right">
      <text class="coupon-name ellipsis-1">{{ name }}</text>
      <text v-if="effectiveDate" class="coupon-date ellipsis-1">有效期：{{ effectiveDate }}</text>
      <text v-if="description" class="coupon-desc ellipsis-1">{{ description }}</text>
      <view class="right-footer">
        <text v-if="statusText" class="status-tag">{{ statusText }}</text>
        <view v-if="actionText" class="action-pill" @click.stop="emit('action')">
          {{ actionText }}
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { COUPON_TYPE_LABEL } from '@/types/enums'

withDefaults(
  defineProps<{
    type?: string
    name: string
    amountText: string | number
    subHint?: string
    effectiveDate?: string
    description?: string
    statusText?: string
    actionText?: string
    disabled?: boolean
  }>(),
  { type: 'C', disabled: false }
)

const emit = defineEmits<{
  (e: 'click'): void
  (e: 'action'): void
}>()
</script>

<style lang="scss" scoped>
.coupon-card {
  display: flex;
  background: #ffffff;
  border-radius: 22rpx;
  overflow: hidden;
  box-shadow: 0 6rpx 22rpx rgba(15, 23, 42, 0.05);
  margin-bottom: 22rpx;

  &.disabled {
    opacity: 0.62;
  }

  &.type-C .coupon-left {
    background: linear-gradient(135deg, #00acac 0%, #008585 100%);
  }

  &.type-P .coupon-left {
    background: linear-gradient(135deg, #d99b26 0%, #b7791f 100%);
  }

  &.type-T .coupon-left {
    background: linear-gradient(135deg, #4f46e5 0%, #3730a3 100%);
  }
}

.coupon-left {
  width: 210rpx;
  padding: 24rpx 16rpx;
  color: #ffffff;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.type-badge {
  font-size: 20rpx;
  padding: 4rpx 14rpx;
  border-radius: 999rpx;
  background: rgba(255, 255, 255, 0.22);
  margin-bottom: 10rpx;
}

.amount-box {
  display: flex;
  align-items: baseline;
  font-variant-numeric: tabular-nums;
}

.currency,
.unit {
  font-size: 24rpx;
  font-weight: 600;
}

.value {
  font-size: 46rpx;
  font-weight: 800;
  line-height: 1.1;
}

.sub-hint {
  font-size: 20rpx;
  color: rgba(255, 255, 255, 0.88);
  margin-top: 8rpx;
  max-width: 180rpx;
}

.divider-line {
  width: 20rpx;
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #ffffff;

  .dashed {
    height: 70%;
    border-left: 2rpx dashed #e2e8f0;
  }

  .notch {
    position: absolute;
    width: 24rpx;
    height: 24rpx;
    border-radius: 50%;
    background: #f5f7fa;
    left: -2rpx;

    &.top {
      top: -12rpx;
    }

    &.bottom {
      bottom: -12rpx;
    }
  }
}

.coupon-right {
  flex: 1;
  min-width: 0;
  padding: 22rpx 24rpx 20rpx 12rpx;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.coupon-name {
  font-size: 30rpx;
  font-weight: 700;
  color: #0f172a;
}

.coupon-date,
.coupon-desc {
  font-size: 22rpx;
  color: #64748b;
  margin-top: 6rpx;
}

.right-footer {
  margin-top: 14rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.status-tag {
  font-size: 22rpx;
  color: #94a3b8;
}

.action-pill {
  padding: 8rpx 24rpx;
  border-radius: 999rpx;
  background: #e6f7f7;
  color: #008b8b;
  font-size: 24rpx;
  font-weight: 600;
  margin-left: auto;
}
</style>
