<template>
  <view class="page-container wallet-page">
    <view class="wallet-hero">
      <text class="label">当前可用余额（元）</text>
      <text class="balance">{{ formatPrice(authStore.userInfo?.balance) }}</text>
      <button class="recharge-btn" @click="goRecharge">立即储值充值</button>
    </view>

    <view class="log-section">
      <text class="sec-title">余额变动明细</text>
      <EmptyState v-if="loading" loading loading-text="加载账单中..." />
      <EmptyState v-else-if="!logs.length" tips="暂无余额变动记录" />
      <view v-else class="log-card card">
        <view v-for="item in logs" :key="item.id" class="log-row">
          <view class="left">
            <text class="desc">{{ item.description || '余额变动' }}</text>
            <text class="time">{{ item.createTime }}</text>
          </view>
          <text class="amt" :class="{ plus: Number(item.amount) > 0 }">
            {{ Number(item.amount) > 0 ? `+${formatPrice(item.amount)}` : formatPrice(item.amount) }}
          </text>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import { useAuthStore } from '@/stores/auth'
import * as WalletApi from '@/api/wallet'
import type { BalanceLogItem } from '@/types/api'
import { formatPrice } from '@/utils/format'

const authStore = useAuthStore()
const loading = ref(true)
const logs = ref<BalanceLogItem[]>([])

onShow(async () => {
  loading.value = true
  try {
    await authStore.refreshProfile()
    const res = await WalletApi.getBalanceLogList({ page: 1, pageSize: 30 })
    logs.value = res.data?.content || []
  } finally {
    loading.value = false
  }
})

function goRecharge() {
  uni.navigateTo({ url: '/subPackages/member/recharge' })
}
</script>

<style lang="scss" scoped>
.wallet-page {
  padding: 24rpx;
}

.wallet-hero {
  border-radius: 28rpx;
  background: linear-gradient(135deg, #00acac, #007d7d);
  color: #ffffff;
  padding: 44rpx 32rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.label {
  font-size: 25rpx;
  opacity: 0.88;
}

.balance {
  margin-top: 14rpx;
  font-size: 66rpx;
  font-weight: 800;
  font-variant-numeric: tabular-nums;
}

.recharge-btn {
  margin-top: 30rpx;
  height: 76rpx;
  line-height: 76rpx;
  padding: 0 56rpx;
  border-radius: 999rpx;
  background: #ffffff;
  color: #008b8b;
  font-size: 28rpx;
  font-weight: 700;
  border: none;
}

.log-section {
  margin-top: 30rpx;
}

.sec-title {
  display: block;
  font-size: 30rpx;
  font-weight: 700;
  margin-bottom: 18rpx;
}

.log-card {
  padding: 8rpx 26rpx;
}

.log-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.desc {
  display: block;
  font-size: 27rpx;
  font-weight: 600;
  color: #0f172a;
}

.time {
  display: block;
  font-size: 22rpx;
  color: #94a3b8;
  margin-top: 6rpx;
}

.amt {
  font-size: 30rpx;
  font-weight: 700;
  color: #0f172a;
  font-variant-numeric: tabular-nums;

  &.plus {
    color: #00acac;
  }
}
</style>
