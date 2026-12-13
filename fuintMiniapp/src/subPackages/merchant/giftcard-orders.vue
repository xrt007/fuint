<template>
  <view class="page-container">
    <view class="tabs">
      <view
        v-for="tab in tabs"
        :key="tab.key"
        class="tab"
        :class="{ active: sts === tab.key }"
        @click="switchSts(tab.key)"
      >
        {{ tab.label }}
      </view>
    </view>

    <EmptyState v-if="loading && !list.length" loading loading-text="加载礼品卡流水..." />
    <EmptyState v-else-if="!list.length" tips="暂无礼品卡使用流水" />

    <view v-else class="list">
      <view
        v-for="(item, idx) in list"
        :key="item.giftCardUseRecordId || item.id || idx"
        class="record-card card"
      >
        <view class="head">
          <text class="shop">{{ item.shop?.name || '本门店' }}</text>
          <text class="status">
            {{
              item.status === 1
                ? '未完成/已取消'
                : GIFTCARD_SETTLEMENT_LABEL[item.settlementStatus] || '待处理'
            }}
          </text>
        </view>
        <text class="card-no">卡号：{{ item.giftCard?.cardNo || '-' }}</text>
        <view class="foot">
          <text class="channel">{{ GIFTCARD_CHANNEL_LABEL[item.type] || '礼品卡消费' }}</text>
          <text class="price-text">¥{{ formatPrice(item.amount) }}</text>
        </view>
        <text v-if="item.createTime" class="time">{{ item.createTime }}</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as GiftCardApi from '@/api/giftcard'
import type { GiftCardUseRecord } from '@/api/giftcard'
import { GIFTCARD_CHANNEL_LABEL, GIFTCARD_SETTLEMENT_LABEL } from '@/types/enums'
import { formatPrice } from '@/utils/format'

const tabs = [
  { key: -1, label: '全部' },
  { key: 0, label: '未入账' },
  { key: 1, label: '待结算' },
  { key: 2, label: '已结算' }
]

const sts = ref(-1)
const loading = ref(true)
const list = ref<GiftCardUseRecord[]>([])

async function fetchList() {
  loading.value = true
  try {
    const res = await GiftCardApi.getGiftCardUseRecordPage({
      pageNo: 1,
      pageSize: 30,
      settlementStatus: sts.value >= 0 ? sts.value : undefined
    })
    list.value = res.data?.list || res.data?.records || []
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  if (options?.sts !== undefined) sts.value = Number(options.sts)
  fetchList()
})

function switchSts(k: number) {
  sts.value = k
  fetchList()
}
</script>

<style lang="scss" scoped>
.tabs {
  display: flex;
  background: #ffffff;
  border-bottom: 1rpx solid #f1f5f9;
}

.tab {
  flex: 1;
  text-align: center;
  height: 82rpx;
  line-height: 82rpx;
  font-size: 26rpx;
  color: #64748b;

  &.active {
    color: #00acac;
    font-weight: 700;
    border-bottom: 6rpx solid #00acac;
  }
}

.list {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 18rpx;
}

.record-card {
  padding: 24rpx;
}

.head,
.foot {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.head {
  padding-bottom: 14rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.shop {
  font-size: 28rpx;
  font-weight: 700;
}

.status {
  font-size: 24rpx;
  font-weight: 600;
  color: #00acac;
}

.card-no {
  display: block;
  margin-top: 14rpx;
  font-size: 25rpx;
  color: #475569;
}

.foot {
  margin-top: 14rpx;
}

.channel {
  font-size: 22rpx;
  padding: 4rpx 14rpx;
  border-radius: 999rpx;
  background: #f1f5f9;
  color: #475569;
}

.time {
  display: block;
  margin-top: 10rpx;
  font-size: 21rpx;
  color: #94a3b8;
}
</style>
