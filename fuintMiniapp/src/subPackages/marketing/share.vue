<template>
  <view class="page-container share-page">
    <view class="share-hero">
      <text class="badge">邀请有礼 · 共享福利</text>
      <text class="title">邀请好友下单，赢取专属分佣奖励</text>
      <text class="sub">好友通过您的专属链接或小程序码注册消费，系统自动结算奖励</text>

      <view class="btn-row">
        <!-- #ifdef MP-WEIXIN -->
        <button class="share-btn" open-type="share">分享给微信好友</button>
        <!-- #endif -->
        <button class="share-btn ghost" @click="copyShareLink">复制邀请链接</button>
      </view>
    </view>

    <view class="section">
      <view class="card list-card">
        <view class="head">
          <text class="sec-title">我的邀请记录</text>
          <text class="count">共 {{ records.length }} 人</text>
        </view>
        <EmptyState v-if="loading" loading loading-text="加载邀请记录..." />
        <EmptyState v-else-if="!records.length" tips="还没有邀请好友，快去分享吧" />
        <view v-else>
          <view v-for="(item, idx) in records" :key="idx" class="row">
            <view>
              <text class="name">{{ item.name || item.mobile || '新注册好友' }}</text>
              <text class="time">{{ item.createTime || '-' }}</text>
            </view>
            <text class="tag">{{ item.statusName || '已绑定' }}</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { onShareAppMessage } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as MarketingApi from '@/api/marketing'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()
const loading = ref(true)
const records = ref<any[]>([])
const shareLink = ref('')

onMounted(async () => {
  loading.value = true
  try {
    const [listRes, linkRes] = await Promise.all([
      MarketingApi.getShareList({ page: 1, pageSize: 30 }).catch(() => null),
      MarketingApi.getShareMiniAppLink({}).catch(() => null)
    ])
    records.value = listRes?.data?.content || listRes?.data?.list || []
    shareLink.value = linkRes?.data?.link || ''
  } finally {
    loading.value = false
  }
})

onShareAppMessage(() => ({
  title: '邀您加入兴创会员商城，领专属优惠券！',
  path: `/pages/index/index?spm=${authStore.userId || 0}`
}))

function copyShareLink() {
  const text = shareLink.value || `邀请码：${authStore.userId || ''}`
  uni.setClipboardData({
    data: text,
    success: () => uni.showToast({ title: '已复制邀请信息', icon: 'success' })
  })
}
</script>

<style lang="scss" scoped>
.share-page {
  padding: 24rpx;
}

.share-hero {
  border-radius: 28rpx;
  background: linear-gradient(135deg, #00acac 0%, #0f766e 100%);
  color: #ffffff;
  padding: 44rpx 32rpx;
  text-align: center;
}

.badge {
  display: inline-block;
  padding: 6rpx 20rpx;
  border-radius: 999rpx;
  background: rgba(255, 255, 255, 0.2);
  font-size: 22rpx;
}

.title {
  display: block;
  margin-top: 20rpx;
  font-size: 36rpx;
  font-weight: 800;
}

.sub {
  display: block;
  margin-top: 12rpx;
  font-size: 23rpx;
  opacity: 0.88;
}

.btn-row {
  margin-top: 32rpx;
  display: flex;
  gap: 16rpx;
  justify-content: center;
}

.share-btn {
  height: 76rpx;
  line-height: 76rpx;
  padding: 0 36rpx;
  border-radius: 999rpx;
  background: #ffffff;
  color: #008b8b;
  font-size: 26rpx;
  font-weight: 700;
  border: none;

  &.ghost {
    background: rgba(255, 255, 255, 0.18);
    color: #ffffff;
  }
}

.section {
  margin-top: 24rpx;
}

.list-card {
  padding: 26rpx;
}

.head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16rpx;
}

.sec-title {
  font-size: 28rpx;
  font-weight: 700;
}

.count {
  font-size: 24rpx;
  color: #94a3b8;
}

.row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.name {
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

.tag {
  font-size: 22rpx;
  padding: 6rpx 16rpx;
  border-radius: 999rpx;
  background: #e6f7f7;
  color: #008b8b;
}
</style>
