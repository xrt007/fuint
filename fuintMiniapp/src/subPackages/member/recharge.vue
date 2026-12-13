<template>
  <view class="page-container recharge-page">
    <view class="balance-card card">
      <text class="label">当前余额</text>
      <text class="val">¥{{ formatPrice(authStore.userInfo?.balance) }}</text>
    </view>

    <view class="plan-card card">
      <text class="sec-title">选择充值套餐</text>
      <view v-if="plans.length" class="plan-grid">
        <view
          v-for="(plan, idx) in plans"
          :key="idx"
          class="plan-item"
          :class="{ active: selectedIdx === idx && !customAmount }"
          @click="selectPlan(idx)"
        >
          <text class="plan-amt">¥{{ plan.rechargeAmount }}</text>
          <text v-if="Number(plan.giveAmount) > 0" class="plan-give">送 ¥{{ plan.giveAmount }}</text>
        </view>
      </view>

      <view class="custom-wrap">
        <text class="sec-title">或输入自定义金额</text>
        <input
          v-model="customAmount"
          type="digit"
          class="custom-input"
          placeholder="请输入充值金额（元）"
          @focus="selectedIdx = -1"
        />
      </view>

      <text v-if="remark" class="remark-text">{{ remark }}</text>

      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleRecharge">
        立即充值
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useAuthStore } from '@/stores/auth'
import * as WalletApi from '@/api/wallet'
import type { RechargeRuleItem } from '@/types/api'
import { formatPrice } from '@/utils/format'

const authStore = useAuthStore()
const plans = ref<RechargeRuleItem[]>([])
const remark = ref('')
const selectedIdx = ref(0)
const customAmount = ref('')
const submitting = ref(false)

onMounted(async () => {
  await authStore.refreshProfile()
  try {
    const res = await WalletApi.getBalanceSetting()
    plans.value = res.data?.planList || []
    remark.value = res.data?.remark || ''
  } catch {
    // ignore
  }
})

function selectPlan(idx: number) {
  selectedIdx.value = idx
  customAmount.value = ''
}

async function handleRecharge() {
  const chosen =
    customAmount.value.trim() ||
    (selectedIdx.value >= 0 && plans.value[selectedIdx.value]
      ? String(plans.value[selectedIdx.value].rechargeAmount)
      : '')

  if (!chosen || Number(chosen) <= 0) {
    uni.showToast({ title: '请选择或输入充值金额', icon: 'none' })
    return
  }

  submitting.value = true
  try {
    const res = await WalletApi.doBalanceRecharge({
      rechargeAmount: chosen,
      customAmount: customAmount.value.trim() || ''
    })
    if (res.data?.payment) {
      // #ifdef MP-WEIXIN
      const p = res.data.payment
      uni.requestPayment({
        provider: 'wxpay',
        timeStamp: String(p.timeStamp),
        nonceStr: p.nonceStr,
        package: p.package,
        signType: p.signType || 'MD5',
        paySign: p.paySign,
        success: () => {
          uni.showToast({ title: '充值成功', icon: 'success' })
          authStore.refreshProfile()
        }
      })
      return
      // #endif
    }
    uni.showToast({ title: '充值请求已提交', icon: 'success' })
    authStore.refreshProfile()
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.recharge-page {
  padding: 24rpx;
}

.balance-card {
  padding: 28rpx 32rpx;
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24rpx;
}

.label {
  font-size: 27rpx;
  color: #475569;
}

.val {
  font-size: 40rpx;
  font-weight: 800;
  color: #00acac;
  font-variant-numeric: tabular-nums;
}

.plan-card {
  padding: 32rpx;
}

.sec-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 20rpx;
}

.plan-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16rpx;
  margin-bottom: 32rpx;
}

.plan-item {
  padding: 26rpx 12rpx;
  border-radius: 18rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8rpx;

  &.active {
    background: #e6f7f7;
    border-color: #00acac;

    .plan-amt {
      color: #008b8b;
    }
  }
}

.plan-amt {
  font-size: 32rpx;
  font-weight: 800;
  color: #0f172a;
}

.plan-give {
  font-size: 20rpx;
  color: #ff4d4f;
  background: #fee2e2;
  padding: 4rpx 12rpx;
  border-radius: 999rpx;
}

.custom-input {
  height: 84rpx;
  border-radius: 18rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 24rpx;
  font-size: 28rpx;
  margin-bottom: 24rpx;
}

.remark-text {
  display: block;
  font-size: 23rpx;
  color: #64748b;
  margin-bottom: 28rpx;
  line-height: 1.6;
}

.submit-btn {
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
