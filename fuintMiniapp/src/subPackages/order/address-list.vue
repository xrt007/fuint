<template>
  <view class="addr-page">
    <EmptyState v-if="loading" loading loading-text="加载收货地址..." />
    <EmptyState v-else-if="!list.length" tips="还没有收货地址" action-text="新增收货地址" @action="goEdit()" />

    <view v-else class="addr-list">
      <view v-for="item in list" :key="item.id" class="addr-card card" @click="selectAddress(item)">
        <view class="top-row">
          <text class="name">{{ item.name }}</text>
          <text class="mobile">{{ item.mobile }}</text>
          <text v-if="item.isDefault === 'Y'" class="def-tag">默认</text>
        </view>
        <text class="detail">
          {{ item.provinceName }}{{ item.cityName }}{{ item.regionName }}{{ item.detail }}
        </text>
        <view class="ops" @click.stop>
          <text class="op-link" @click="setDefault(item)">
            {{ item.isDefault === 'Y' ? '当前默认' : '设为默认' }}
          </text>
          <view class="op-right">
            <text class="op-link" @click="goEdit(item.id)">编辑</text>
            <text class="op-link danger" @click="removeItem(item)">删除</text>
          </view>
        </view>
      </view>
    </view>

    <view class="bottom-wrap safe-bottom">
      <button class="add-btn btn-primary-gradient" @click="goEdit()">+ 新增收货地址</button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as AddressApi from '@/api/address'
import type { AddressItem } from '@/types/api'

const loading = ref(true)
const list = ref<AddressItem[]>([])

async function fetchList() {
  loading.value = true
  try {
    const res = await AddressApi.getAddressList()
    list.value = res.data?.list || []
  } finally {
    loading.value = false
  }
}

onShow(() => {
  fetchList()
})

function goEdit(id?: number) {
  uni.navigateTo({ url: id ? `/subPackages/order/address-edit?id=${id}` : '/subPackages/order/address-edit' })
}

async function setDefault(item: AddressItem) {
  if (item.isDefault === 'Y') return
  await AddressApi.saveAddress({ ...item, isDefault: 'Y' })
  uni.showToast({ title: '已设为默认', icon: 'success' })
  fetchList()
}

function removeItem(item: AddressItem) {
  uni.showModal({
    title: '删除地址',
    content: '确认删除该收货地址吗？',
    success: async (res) => {
      if (!res.confirm) return
      await AddressApi.saveAddress({ ...item, status: 'D' })
      uni.showToast({ title: '已删除', icon: 'success' })
      fetchList()
    }
  })
}

async function selectAddress(item: AddressItem) {
  await setDefault(item)
  uni.navigateBack()
}
</script>

<style lang="scss" scoped>
.addr-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding: 24rpx 24rpx 140rpx;
}

.addr-list {
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}

.addr-card {
  padding: 26rpx;
}

.top-row {
  display: flex;
  align-items: center;
  gap: 16rpx;
}

.name {
  font-size: 30rpx;
  font-weight: 700;
}

.mobile {
  font-size: 26rpx;
  color: #64748b;
}

.def-tag {
  font-size: 20rpx;
  padding: 4rpx 14rpx;
  border-radius: 999rpx;
  background: #e6f7f7;
  color: #008b8b;
  font-weight: 600;
}

.detail {
  display: block;
  margin-top: 12rpx;
  font-size: 25rpx;
  color: #475569;
  padding-bottom: 18rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.ops {
  margin-top: 16rpx;
  display: flex;
  justify-content: space-between;
  font-size: 24rpx;
}

.op-right {
  display: flex;
  gap: 28rpx;
}

.op-link {
  color: #475569;

  &.danger {
    color: #ef4444;
  }
}

.bottom-wrap {
  position: fixed;
  left: 28rpx;
  right: 28rpx;
  bottom: 24rpx;
}

.add-btn {
  height: 86rpx;
  line-height: 86rpx;
  font-size: 28rpx;
}
</style>
