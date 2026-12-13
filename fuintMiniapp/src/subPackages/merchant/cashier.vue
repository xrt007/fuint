<template>
  <view class="page-container cashier-page">
    <view class="card box">
      <text class="title">商户扫码收款</text>
      <view class="amount-row">
        <text class="sym">¥</text>
        <input v-model="payAmount" type="digit" class="amt-input" placeholder="0.00" />
      </view>
      <view class="scan-row">
        <input v-model="authCode" class="input flex-1" placeholder="扫描顾客付款码或会员码" />
        <view class="scan-pill" @click="scanCustomerCode">扫付款码</view>
      </view>
      <input v-model="remark" class="input mt" placeholder="收款备注（选填）" />
      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleCollect">
        确认发起收款
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import * as SettlementApi from '@/api/settlement'
import { useStoreStore } from '@/stores/store'

const storeStore = useStoreStore()
const payAmount = ref('')
const authCode = ref('')
const remark = ref('')
const submitting = ref(false)

function scanCustomerCode() {
  uni.scanCode({
    success: (res) => {
      authCode.value = res.result || ''
    },
    fail: () => uni.showToast({ title: '请在微信环境扫码或手动输入', icon: 'none' })
  })
}

async function handleCollect() {
  const num = Number(payAmount.value)
  if (!Number.isFinite(num) || num <= 0) {
    uni.showToast({ title: '请输入大于 0 的收款金额', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    await SettlementApi.submitSettlement({
      type: 'payment',
      payAmount: num.toFixed(2),
      payType: 'MICROPAY',
      remark: `${remark.value.trim()} ${authCode.value ? `[码:${authCode.value}]` : ''}`.trim(),
      storeId: storeStore.storeId
    })
    uni.showToast({ title: '收款成功', icon: 'success' })
    payAmount.value = ''
    authCode.value = ''
    remark.value = ''
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.cashier-page {
  padding: 28rpx;
}

.box {
  padding: 36rpx 30rpx;
}

.title {
  display: block;
  font-size: 32rpx;
  font-weight: 800;
  margin-bottom: 24rpx;
}

.amount-row {
  display: flex;
  align-items: baseline;
  border-bottom: 2rpx solid #e2e8f0;
  padding: 16rpx 0;
  margin-bottom: 24rpx;

  .sym {
    font-size: 44rpx;
    font-weight: 800;
    margin-right: 12rpx;
  }

  .amt-input {
    flex: 1;
    font-size: 56rpx;
    font-weight: 800;
    height: 80rpx;
  }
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
  padding: 0 26rpx;
  border-radius: 16rpx;
  background: #fef3c7;
  color: #b45309;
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
