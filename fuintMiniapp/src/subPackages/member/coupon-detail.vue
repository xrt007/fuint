<template>
  <view class="page-container detail-wrap">
    <EmptyState v-if="loading" loading loading-text="加载卡券详情..." />

    <view v-else-if="detail" class="ticket card">
      <view class="ticket-head">
        <text class="badge">{{ COUPON_TYPE_LABEL[detail.type] || '卡券' }}</text>
        <text class="name">{{ detail.name }}</text>
        <view class="amount">
          <text v-if="detail.type !== 'T'" class="sym">¥</text>
          <text class="val">{{ detail.balance ?? detail.amount ?? 0 }}</text>
          <text v-if="detail.type === 'T'" class="sym">次</text>
        </view>
        <text v-if="detail.effectiveDate" class="date">有效期：{{ detail.effectiveDate }}</text>
      </view>

      <view v-if="detail.qrCode || detail.code" class="qr-box">
        <image v-if="detail.qrCode" class="qr-img" :src="detail.qrCode" mode="aspectFit" />
        <text v-if="detail.code" class="code-text">核销码：{{ detail.code }}</text>
        <text class="qr-tip">到店向收银员出示即可核销使用</text>
      </view>

      <view class="rule-box">
        <text class="rule-title">使用说明</text>
        <text class="rule-text">{{ detail.description || '本卡券适用于门店消费或微店下单抵扣，具体以门店规则为准。' }}</text>
      </view>

      <view class="btn-wrap">
        <button
          v-if="!userCouponId"
          class="action-btn btn-primary-gradient"
          @click="handleReceive"
        >
          立即领取
        </button>
        <button v-else class="action-btn btn-primary-gradient" @click="goUse">
          去微店使用
        </button>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as CouponApi from '@/api/coupon'
import { COUPON_TYPE_LABEL } from '@/types/enums'

const loading = ref(true)
const couponId = ref(0)
const userCouponId = ref(0)
const detail = ref<any>(null)

onLoad(async (options) => {
  couponId.value = Number(options?.couponId || 0)
  userCouponId.value = Number(options?.userCouponId || 0)
  try {
    if (userCouponId.value) {
      const res = await CouponApi.getMyCouponDetail(userCouponId.value)
      detail.value = res.data || null
    } else if (couponId.value) {
      const res = await CouponApi.getCouponDetail(couponId.value)
      detail.value = res.data || null
    }
  } finally {
    loading.value = false
  }
})

async function handleReceive() {
  if (!couponId.value) return
  await CouponApi.receiveCoupon({ couponId: couponId.value })
  uni.showToast({ title: '领取成功', icon: 'success' })
}

function goUse() {
  uni.switchTab({ url: '/pages/category/index' })
}
</script>

<style lang="scss" scoped>
.detail-wrap {
  padding: 28rpx;
}

.ticket {
  overflow: hidden;
}

.ticket-head {
  background: linear-gradient(135deg, #00acac, #008585);
  color: #ffffff;
  padding: 40rpx 32rpx;
  text-align: center;
}

.badge {
  display: inline-block;
  padding: 6rpx 20rpx;
  border-radius: 999rpx;
  background: rgba(255, 255, 255, 0.2);
  font-size: 22rpx;
}

.name {
  display: block;
  margin-top: 16rpx;
  font-size: 34rpx;
  font-weight: 700;
}

.amount {
  margin-top: 16rpx;

  .sym {
    font-size: 28rpx;
  }

  .val {
    font-size: 64rpx;
    font-weight: 800;
  }
}

.date {
  display: block;
  margin-top: 10rpx;
  font-size: 23rpx;
  opacity: 0.85;
}

.qr-box {
  padding: 36rpx;
  display: flex;
  flex-direction: column;
  align-items: center;
  border-bottom: 2rpx dashed #e2e8f0;
}

.qr-img {
  width: 320rpx;
  height: 320rpx;
}

.code-text {
  margin-top: 18rpx;
  font-size: 30rpx;
  font-weight: 700;
  letter-spacing: 4rpx;
}

.qr-tip {
  margin-top: 8rpx;
  font-size: 22rpx;
  color: #94a3b8;
}

.rule-box {
  padding: 28rpx 32rpx;
}

.rule-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 12rpx;
}

.rule-text {
  font-size: 25rpx;
  color: #64748b;
  line-height: 1.7;
}

.btn-wrap {
  padding: 12rpx 32rpx 36rpx;
}

.action-btn {
  height: 84rpx;
  line-height: 84rpx;
  font-size: 28rpx;
}
</style>
