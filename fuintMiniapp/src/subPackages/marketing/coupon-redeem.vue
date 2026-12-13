<template>
  <view class="page-container redeem-page">
    <view class="card box">
      <text class="title">卡券兑换码兑换</text>
      <text class="sub">输入线下获得的卡券兑换码，兑换成功后将自动发放至您的「我的卡券」</text>
      <input
        v-model="receiveCode"
        class="code-input"
        placeholder="请输入卡券兑换码"
      />
      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleRedeem">
        立即兑换
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import * as CouponApi from '@/api/coupon'

const receiveCode = ref('')
const submitting = ref(false)

async function handleRedeem() {
  if (!receiveCode.value.trim()) {
    uni.showToast({ title: '请输入兑换码', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    await CouponApi.receiveCoupon({ receiveCode: receiveCode.value.trim() })
    uni.showToast({ title: '兑换成功，已发放至卡包', icon: 'success' })
    receiveCode.value = ''
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.redeem-page {
  padding: 36rpx 28rpx;
}

.box {
  padding: 40rpx 32rpx;
}

.title {
  display: block;
  font-size: 34rpx;
  font-weight: 800;
  color: #0f172a;
}

.sub {
  display: block;
  margin-top: 12rpx;
  font-size: 24rpx;
  color: #64748b;
  line-height: 1.6;
}

.code-input {
  margin-top: 32rpx;
  height: 88rpx;
  border-radius: 18rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 24rpx;
  font-size: 28rpx;
}

.submit-btn {
  margin-top: 32rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
