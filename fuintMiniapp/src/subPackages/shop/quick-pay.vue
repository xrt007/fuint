<template>
  <view class="page-container quick-pay">
    <view class="store-banner">
      <text class="store-label">当前付款门店</text>
      <text class="store-name">{{ storeStore.storeInfo?.name || '默认门店' }}</text>
    </view>

    <view class="pay-card card">
      <text class="field-title">消费总额（元）</text>
      <view class="amount-input-row">
        <text class="currency">¥</text>
        <input
          v-model="amount"
          type="digit"
          class="amount-input"
          placeholder="0.00"
        />
      </view>

      <view class="pay-methods">
        <view class="method-item" :class="{ active: payType === 'JSAPI' }" @click="payType = 'JSAPI'">
          微信支付
        </view>
        <view class="method-item" :class="{ active: payType === 'BALANCE' }" @click="payType = 'BALANCE'">
          余额支付（¥{{ formatPrice(authStore.userInfo?.balance) }}）
        </view>
      </view>

      <input v-model="remark" class="remark" placeholder="添加买单备注（选填）" />

      <button class="pay-btn btn-primary-gradient" :loading="submitting" @click="submitPay">
        确认买单
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import { useStoreStore } from '@/stores/store'
import { useAuthStore } from '@/stores/auth'
import * as SettlementApi from '@/api/settlement'
import { formatPrice } from '@/utils/format'

const storeStore = useStoreStore()
const authStore = useAuthStore()

const amount = ref('')
const remark = ref('')
const payType = ref<'JSAPI' | 'BALANCE'>('BALANCE')
const submitting = ref(false)

onShow(() => {
  storeStore.fetchStoreInfo()
  if (authStore.isLogin) authStore.refreshProfile()
})

async function submitPay() {
  const num = Number(amount.value)
  if (!Number.isFinite(num) || num <= 0) {
    uni.showToast({ title: '请输入大于 0 的买单金额', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    const res = await SettlementApi.submitSettlement({
      type: 'payment',
      payAmount: num.toFixed(2),
      payType: payType.value,
      remark: remark.value.trim(),
      storeId: storeStore.storeId
    })
    const orderId = res.data?.orderInfo?.id || 0
    uni.redirectTo({ url: `/subPackages/shop/pay-result?orderId=${orderId}&status=success` })
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.quick-pay {
  padding: 28rpx;
}

.store-banner {
  padding: 28rpx 32rpx;
  border-radius: 24rpx;
  background: linear-gradient(135deg, #00acac, #008b8b);
  color: #ffffff;
  margin-bottom: 24rpx;
}

.store-label {
  display: block;
  font-size: 22rpx;
  opacity: 0.85;
}

.store-name {
  display: block;
  margin-top: 8rpx;
  font-size: 34rpx;
  font-weight: 700;
}

.pay-card {
  padding: 36rpx 32rpx;
}

.field-title {
  font-size: 26rpx;
  color: #475569;
  font-weight: 600;
}

.amount-input-row {
  display: flex;
  align-items: baseline;
  border-bottom: 2rpx solid #e2e8f0;
  padding: 24rpx 0 18rpx;
  margin-bottom: 28rpx;
}

.currency {
  font-size: 46rpx;
  font-weight: 800;
  color: #0f172a;
  margin-right: 12rpx;
}

.amount-input {
  flex: 1;
  font-size: 60rpx;
  font-weight: 800;
  height: 84rpx;
}

.pay-methods {
  display: flex;
  gap: 16rpx;
  margin-bottom: 24rpx;
}

.method-item {
  flex: 1;
  text-align: center;
  padding: 18rpx 12rpx;
  border-radius: 16rpx;
  background: #f5f7fa;
  font-size: 24rpx;
  color: #475569;
  border: 2rpx solid transparent;

  &.active {
    background: #e6f7f7;
    color: #008b8b;
    border-color: #00acac;
    font-weight: 600;
  }
}

.remark {
  height: 78rpx;
  background: #f8fafc;
  border-radius: 16rpx;
  padding: 0 24rpx;
  font-size: 26rpx;
  margin-bottom: 32rpx;
}

.pay-btn {
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
