<template>
  <view class="result-page">
    <view class="result-card card">
      <view class="status-circle">
        <wd-icon name="check" size="36px" color="#FFFFFF" />
      </view>
      <text class="title">支付成功</text>
      <text class="sub">感谢您的惠顾，我们正在为您准备订单</text>

      <view class="btn-row">
        <button class="btn secondary" @click="goHome">返回首页</button>
        <button v-if="orderId" class="btn btn-primary-gradient" @click="goOrderDetail">查看订单</button>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'

const orderId = ref(0)

onLoad((options) => {
  orderId.value = Number(options?.orderId || 0)
})

function goHome() {
  uni.switchTab({ url: '/pages/index/index' })
}

function goOrderDetail() {
  uni.redirectTo({ url: `/subPackages/order/detail?orderId=${orderId.value}` })
}
</script>

<style lang="scss" scoped>
.result-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding: 80rpx 36rpx;
}

.result-card {
  padding: 64rpx 36rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.status-circle {
  width: 120rpx;
  height: 120rpx;
  border-radius: 50%;
  background: linear-gradient(135deg, #00acac, #008b8b);
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 12rpx 28rpx rgba(0, 172, 172, 0.3);
}

.title {
  margin-top: 28rpx;
  font-size: 38rpx;
  font-weight: 800;
  color: #0f172a;
}

.sub {
  margin-top: 12rpx;
  font-size: 25rpx;
  color: #64748b;
}

.btn-row {
  margin-top: 48rpx;
  width: 100%;
  display: flex;
  gap: 20rpx;
}

.btn {
  flex: 1;
  height: 82rpx;
  line-height: 82rpx;
  border-radius: 999rpx;
  font-size: 28rpx;
  font-weight: 600;

  &.secondary {
    background: #f1f5f9;
    color: #334155;
    border: none;
  }
}
</style>
