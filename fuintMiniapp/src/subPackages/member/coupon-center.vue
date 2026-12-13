<template>
  <view class="page-container">
    <view class="type-tabs">
      <view
        v-for="tab in tabs"
        :key="tab.key"
        class="tab"
        :class="{ active: activeType === tab.key }"
        @click="switchType(tab.key)"
      >
        {{ tab.label }}
      </view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载领券中心..." />
    <EmptyState v-else-if="!list.length" tips="当前暂无可领取的卡券" />

    <view v-else class="list-wrap">
      <CouponCard
        v-for="item in list"
        :key="item.id"
        :type="item.type"
        :name="item.name"
        :amount-text="item.type === 'T' ? item.outRule || 1 : item.amount || 0"
        :sub-hint="item.point && item.point > 0 ? `${item.point} 积分兑换` : '免费领取'"
        :effective-date="item.effectiveDate"
        :description="item.description"
        :action-text="item.isReceive ? '已领取' : '立即领取'"
        :disabled="Boolean(item.isReceive)"
        @click="goDetail(item.id)"
        @action="handleReceive(item)"
      />
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad, onPullDownRefresh } from '@dcloudio/uni-app'
import CouponCard from '@/components/CouponCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import * as CouponApi from '@/api/coupon'
import type { CouponItem } from '@/types/api'

const tabs = [
  { key: 'C', label: '优惠券' },
  { key: 'P', label: '储值卡' },
  { key: 'T', label: '计次卡' }
]

const activeType = ref('C')
const loading = ref(true)
const list = ref<CouponItem[]>([])

async function loadCoupons() {
  loading.value = true
  try {
    const res = await CouponApi.getCouponCenterList({ type: activeType.value, page: 1, pageSize: 30 })
    const raw = res.data as any
    list.value = raw?.coupon?.content || raw?.content || []
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.type) activeType.value = options.type
  loadCoupons()
})

onPullDownRefresh(async () => {
  await loadCoupons()
  uni.stopPullDownRefresh()
})

function switchType(key: string) {
  activeType.value = key
  loadCoupons()
}

async function handleReceive(item: CouponItem) {
  if (item.isReceive) return
  await CouponApi.receiveCoupon({ couponId: item.id })
  uni.showToast({ title: '领取成功', icon: 'success' })
  item.isReceive = true
}

function goDetail(couponId: number) {
  uni.navigateTo({ url: `/subPackages/member/coupon-detail?couponId=${couponId}` })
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
  height: 84rpx;
  line-height: 84rpx;
  font-size: 27rpx;
  color: #64748b;

  &.active {
    color: #00acac;
    font-weight: 700;
    border-bottom: 6rpx solid #00acac;
  }
}

.list-wrap {
  padding: 24rpx;
}
</style>
