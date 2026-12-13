<template>
  <view class="page-container">
    <view class="search-bar">
      <input v-model="keyword" class="input" placeholder="输入会员姓名或手机号搜索" @confirm="loadList" />
      <text class="btn" @click="loadList">搜索</text>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载商户会员..." />
    <EmptyState v-else-if="!list.length" tips="暂无匹配会员" />

    <view v-else class="list">
      <view v-for="m in list" :key="m.id" class="member-card card">
        <image class="avatar" :src="resolveImageUrl(m.avatar, '/static/default-avatar.png')" mode="aspectFill" />
        <view class="body">
          <view class="top">
            <text class="name">{{ m.name || '未命名会员' }}</text>
            <text class="mobile">{{ m.mobile || '-' }}</text>
          </view>
          <view class="bottom">
            <text class="meta">余额：¥{{ formatPrice(m.balance) }}</text>
            <text class="meta">积分：{{ m.point || 0 }}</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as MerchantApi from '@/api/merchant'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const keyword = ref('')
const dataType = ref('all')
const loading = ref(true)
const list = ref<any[]>([])

async function loadList() {
  loading.value = true
  try {
    const res = await MerchantApi.getMerchantMemberList({
      keyword: keyword.value.trim(),
      dataType: dataType.value,
      page: 1,
      pageSize: 30
    })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.dataType) dataType.value = options.dataType
  loadList()
})
</script>

<style lang="scss" scoped>
.search-bar {
  display: flex;
  gap: 14rpx;
  padding: 20rpx 24rpx;
  background: #ffffff;
}

.input {
  flex: 1;
  height: 74rpx;
  border-radius: 999rpx;
  background: #f5f7fa;
  padding: 0 26rpx;
  font-size: 26rpx;
}

.btn {
  height: 74rpx;
  line-height: 74rpx;
  padding: 0 30rpx;
  border-radius: 999rpx;
  background: #00acac;
  color: #ffffff;
  font-size: 25rpx;
  font-weight: 600;
}

.list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 18rpx;
}

.member-card {
  display: flex;
  align-items: center;
  padding: 22rpx;
  gap: 18rpx;
}

.avatar {
  width: 88rpx;
  height: 88rpx;
  border-radius: 50%;
  background: #f1f5f9;
}

.body {
  flex: 1;
}

.top,
.bottom {
  display: flex;
  justify-content: space-between;
}

.name {
  font-size: 28rpx;
  font-weight: 700;
}

.mobile,
.meta {
  font-size: 24rpx;
  color: #64748b;
}

.bottom {
  margin-top: 10rpx;
}
</style>
