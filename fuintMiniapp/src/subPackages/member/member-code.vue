<template>
  <view class="code-page">
    <view class="code-card card">
      <view class="card-top">
        <image
          class="avatar"
          :src="resolveImageUrl(authStore.userInfo?.avatar, '/static/default-avatar.png')"
          mode="aspectFill"
        />
        <view>
          <text class="name">{{ authStore.userInfo?.name || '尊享会员' }}</text>
          <text class="grade">{{ authStore.gradeInfo?.name || '普通会员' }}</text>
        </view>
      </view>

      <view class="qr-area">
        <image v-if="qrCode" class="qr-img" :src="qrCode" mode="aspectFit" />
        <EmptyState v-else-if="loading" loading loading-text="生成会员码中..." />
        <text v-else class="qr-placeholder">请先登录后查看专属会员码</text>

        <text class="user-no">会员号：{{ userNo || authStore.userInfo?.userNo || '-' }}</text>
        <text class="tip">门店结账时出示，享会员折扣与余额扣款</text>
      </view>

      <view class="asset-strip">
        <view class="col">
          <text class="val">¥{{ formatPrice(authStore.userInfo?.balance) }}</text>
          <text class="lbl">账户余额</text>
        </view>
        <view class="col">
          <text class="val">{{ authStore.userInfo?.point || 0 }}</text>
          <text class="lbl">可用积分</text>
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
import * as UserApi from '@/api/user'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const authStore = useAuthStore()
const loading = ref(true)
const qrCode = ref('')
const userNo = ref('')

onShow(async () => {
  loading.value = true
  try {
    await authStore.refreshProfile()
    const res = await UserApi.getUserQrCode()
    const raw = res.data?.qrCode || ''
    qrCode.value = raw && !raw.startsWith('data:') && !raw.startsWith('http') ? `data:image/png;base64,${raw}` : raw
    userNo.value = res.data?.userNo || ''
  } catch {
    // ignore
  } finally {
    loading.value = false
  }
})
</script>

<style lang="scss" scoped>
.code-page {
  min-height: 100vh;
  background: linear-gradient(180deg, #00acac 0%, #008585 45%, #f5f7fa 45%);
  padding: 40rpx 32rpx;
}

.code-card {
  padding: 36rpx;
}

.card-top {
  display: flex;
  align-items: center;
  gap: 20rpx;
  padding-bottom: 28rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.avatar {
  width: 96rpx;
  height: 96rpx;
  border-radius: 50%;
  background: #f1f5f9;
}

.name {
  display: block;
  font-size: 32rpx;
  font-weight: 700;
}

.grade {
  display: inline-block;
  margin-top: 6rpx;
  font-size: 22rpx;
  padding: 4rpx 16rpx;
  border-radius: 999rpx;
  background: #e6f7f7;
  color: #008b8b;
}

.qr-area {
  padding: 44rpx 0;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.qr-img {
  width: 380rpx;
  height: 380rpx;
}

.qr-placeholder {
  font-size: 26rpx;
  color: #94a3b8;
  padding: 80rpx 0;
}

.user-no {
  margin-top: 24rpx;
  font-size: 30rpx;
  font-weight: 700;
  letter-spacing: 3rpx;
}

.tip {
  margin-top: 10rpx;
  font-size: 23rpx;
  color: #94a3b8;
}

.asset-strip {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  padding-top: 24rpx;
  border-top: 1rpx solid #f1f5f9;
  text-align: center;
}

.val {
  display: block;
  font-size: 34rpx;
  font-weight: 800;
  color: #00acac;
}

.lbl {
  display: block;
  margin-top: 6rpx;
  font-size: 22rpx;
  color: #64748b;
}
</style>
