<template>
  <view class="page-container points-page">
    <view class="points-hero">
      <text class="label">当前可用积分</text>
      <text class="val">{{ authStore.userInfo?.point || 0 }}</text>
      <view class="hero-actions">
        <button class="hero-btn" @click="goCouponCenter">积分兑券</button>
        <button class="hero-btn ghost" @click="giftPopup = true">转赠好友</button>
      </view>
    </view>

    <view class="log-section">
      <text class="sec-title">积分变动明细</text>
      <EmptyState v-if="loading" loading loading-text="加载积分明细..." />
      <EmptyState v-else-if="!logs.length" tips="暂无积分变动记录" />
      <view v-else class="log-card card">
        <view v-for="item in logs" :key="item.id" class="log-row">
          <view>
            <text class="desc">{{ item.description || '积分变动' }}</text>
            <text class="time">{{ item.createTime }}</text>
          </view>
          <text class="amt" :class="{ plus: Number(item.amount) > 0 }">
            {{ Number(item.amount) > 0 ? `+${item.amount}` : item.amount }}
          </text>
        </view>
      </view>
    </view>

    <!-- 积分转赠弹窗 -->
    <wd-popup v-model="giftPopup" position="bottom" custom-style="border-radius: 28rpx 28rpx 0 0;">
      <view class="gift-box safe-bottom">
        <text class="gift-title">积分转赠好友</text>
        <input v-model="giftForm.mobile" type="number" maxlength="11" class="gift-input" placeholder="受赠好友手机号" />
        <input v-model="giftForm.amount" type="number" class="gift-input" placeholder="转赠积分数量" />
        <input v-model="giftForm.remark" class="gift-input" placeholder="转赠留言（选填）" />
        <button class="gift-btn btn-primary-gradient" @click="submitGift">确认转赠</button>
      </view>
    </wd-popup>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import { useAuthStore } from '@/stores/auth'
import * as WalletApi from '@/api/wallet'
import type { PointLogItem } from '@/types/api'

const authStore = useAuthStore()
const loading = ref(true)
const logs = ref<PointLogItem[]>([])
const giftPopup = ref(false)

const giftForm = reactive({
  mobile: '',
  amount: '',
  remark: ''
})

async function loadData() {
  loading.value = true
  try {
    await authStore.refreshProfile()
    const res = await WalletApi.getPointsLogList({ page: 1, pageSize: 30 })
    logs.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onShow(() => {
  loadData()
})

function goCouponCenter() {
  uni.navigateTo({ url: '/subPackages/member/coupon-center?type=C' })
}

async function submitGift() {
  if (!/^1\d{10}$/.test(giftForm.mobile)) {
    uni.showToast({ title: '请输入正确的好友手机号', icon: 'none' })
    return
  }
  const amount = Number(giftForm.amount)
  if (!Number.isInteger(amount) || amount <= 0) {
    uni.showToast({ title: '请输入正整数积分', icon: 'none' })
    return
  }
  await WalletApi.giftPoints({
    mobile: giftForm.mobile,
    amount,
    remark: giftForm.remark.trim()
  })
  uni.showToast({ title: '转赠成功', icon: 'success' })
  giftPopup.value = false
  giftForm.mobile = ''
  giftForm.amount = ''
  giftForm.remark = ''
  loadData()
}
</script>

<style lang="scss" scoped>
.points-page {
  padding: 24rpx;
}

.points-hero {
  border-radius: 28rpx;
  background: linear-gradient(135deg, #1e293b, #0f172a);
  color: #ffffff;
  padding: 44rpx 32rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.label {
  font-size: 25rpx;
  opacity: 0.8;
}

.val {
  margin-top: 12rpx;
  font-size: 68rpx;
  font-weight: 800;
  color: #fbbf24;
  font-variant-numeric: tabular-nums;
}

.hero-actions {
  margin-top: 28rpx;
  display: flex;
  gap: 20rpx;
}

.hero-btn {
  height: 70rpx;
  line-height: 70rpx;
  padding: 0 40rpx;
  border-radius: 999rpx;
  font-size: 25rpx;
  font-weight: 600;
  background: #fbbf24;
  color: #0f172a;
  border: none;

  &.ghost {
    background: rgba(255, 255, 255, 0.16);
    color: #ffffff;
  }
}

.log-section {
  margin-top: 28rpx;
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

  &.plus {
    color: #00acac;
  }
}

.gift-box {
  padding: 36rpx 32rpx 28rpx;
  background: #ffffff;
}

.gift-title {
  display: block;
  font-size: 32rpx;
  font-weight: 700;
  margin-bottom: 24rpx;
}

.gift-input {
  height: 82rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 24rpx;
  font-size: 27rpx;
  margin-bottom: 20rpx;
}

.gift-btn {
  height: 86rpx;
  line-height: 86rpx;
  font-size: 28rpx;
}
</style>
