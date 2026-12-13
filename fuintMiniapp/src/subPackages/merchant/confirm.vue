<template>
  <view class="page-container confirm-page">
    <view class="card box">
      <text class="title">卡券核销确认</text>
      <view class="scan-row">
        <input v-model="code" class="input flex-1" placeholder="扫描或输入卡券核销码" />
        <view class="scan-pill" @click="scanCode">扫一扫</view>
      </view>
      <input v-model="amount" type="digit" class="input mt" placeholder="核销金额 / 次数（储值卡必填，优惠券可留空）" />
      <input v-model="remark" class="input mt" placeholder="核销备注（选填）" />
      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleConfirm">
        确认核销
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import * as MerchantApi from '@/api/merchant'

const code = ref('')
const amount = ref('')
const remark = ref('')
const submitting = ref(false)

onLoad((options) => {
  if (options?.code) code.value = options.code
})

function scanCode() {
  uni.scanCode({
    success: (res) => {
      code.value = res.result || ''
    },
    fail: () => uni.showToast({ title: '请在微信环境扫码或手动输入', icon: 'none' })
  })
}

async function handleConfirm() {
  if (!code.value.trim()) {
    uni.showToast({ title: '请输入或扫描核销码', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    await MerchantApi.doConfirmCoupon({
      code: code.value.trim(),
      amount: amount.value.trim() || undefined,
      remark: remark.value.trim()
    })
    uni.showToast({ title: '核销成功', icon: 'success' })
    code.value = ''
    amount.value = ''
    remark.value = ''
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.confirm-page {
  padding: 28rpx;
}

.box {
  padding: 36rpx 30rpx;
}

.title {
  display: block;
  font-size: 32rpx;
  font-weight: 800;
  margin-bottom: 28rpx;
}

.scan-row {
  display: flex;
  gap: 14rpx;
}

.flex-1 {
  flex: 1;
}

.input {
  height: 84rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 22rpx;
  font-size: 27rpx;

  &.mt {
    margin-top: 20rpx;
  }
}

.scan-pill {
  height: 84rpx;
  line-height: 84rpx;
  padding: 0 28rpx;
  border-radius: 16rpx;
  background: #e6f7f7;
  color: #008b8b;
  font-size: 25rpx;
  font-weight: 700;
}

.submit-btn {
  margin-top: 34rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
