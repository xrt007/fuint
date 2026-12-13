<template>
  <view class="page-container">
    <view class="type-tabs">
      <view
        v-for="tab in typeTabs"
        :key="tab.key"
        class="tab"
        :class="{ active: activeType === tab.key }"
        @click="switchType(tab.key)"
      >
        {{ tab.label }}
      </view>
    </view>

    <view class="status-pills">
      <view
        v-for="st in statusTabs"
        :key="st.key"
        class="pill"
        :class="{ active: activeStatus === st.key }"
        @click="switchStatus(st.key)"
      >
        {{ st.label }}
      </view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载我的卡券..." />
    <EmptyState
      v-else-if="!list.length"
      tips="暂无此类卡券"
      action-text="去领券中心看看"
      @action="goCenter"
    />

    <view v-else class="list-wrap">
      <CouponCard
        v-for="item in list"
        :key="item.id"
        :type="item.type"
        :name="item.name"
        :amount-text="item.balance ?? item.amount ?? 0"
        :effective-date="item.effectiveDate"
        :description="item.tips || item.description"
        :status-text="USER_COUPON_STATUS_LABEL[item.status] || item.status"
        :action-text="item.status === 'A' ? '去使用' : '查看详情'"
        :disabled="item.status !== 'A'"
        @click="goDetail(item.id)"
        @action="goDetail(item.id)"
      />
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad, onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import CouponCard from '@/components/CouponCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import * as CouponApi from '@/api/coupon'
import type { UserCouponItem } from '@/types/api'
import { USER_COUPON_STATUS_LABEL } from '@/types/enums'

const typeTabs = [
  { key: 'C', label: '优惠券' },
  { key: 'P', label: '储值卡' },
  { key: 'T', label: '计次卡' }
]

const statusTabs = [
  { key: 'A', label: '未使用' },
  { key: 'B', label: '已使用' },
  { key: 'C', label: '已过期' }
]

const activeType = ref('C')
const activeStatus = ref('A')
const loading = ref(true)
const list = ref<UserCouponItem[]>([])

async function fetchList() {
  loading.value = true
  try {
    const res = await CouponApi.getMyCouponList({
      type: activeType.value,
      status: activeStatus.value,
      page: 1,
      pageSize: 30
    })
    list.value = res.data?.content || []
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.type) activeType.value = options.type
})

onShow(() => {
  fetchList()
})

onPullDownRefresh(async () => {
  await fetchList()
  uni.stopPullDownRefresh()
})

function switchType(k: string) {
  activeType.value = k
  fetchList()
}

function switchStatus(k: string) {
  activeStatus.value = k
  fetchList()
}

function goDetail(userCouponId: number) {
  uni.navigateTo({ url: `/subPackages/member/coupon-detail?userCouponId=${userCouponId}` })
}

function goCenter() {
  uni.navigateTo({ url: `/subPackages/member/coupon-center?type=${activeType.value}` })
}
</script>

<style lang="scss" scoped>
.type-tabs {
  display: flex;
  background: #ffffff;
  border-bottom: 1rpx solid #f1f5f9;
}

.tab {
  flex: 1;
  text-align: center;
  height: 82rpx;
  line-height: 82rpx;
  font-size: 27rpx;
  color: #64748b;

  &.active {
    color: #00acac;
    font-weight: 700;
    border-bottom: 6rpx solid #00acac;
  }
}

.status-pills {
  display: flex;
  gap: 16rpx;
  padding: 20rpx 24rpx 0;
}

.pill {
  padding: 10rpx 26rpx;
  border-radius: 999rpx;
  background: #ffffff;
  color: #64748b;
  font-size: 24rpx;

  &.active {
    background: #00acac;
    color: #ffffff;
    font-weight: 600;
  }
}

.list-wrap {
  padding: 24rpx;
}
</style>
