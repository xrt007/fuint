<template>
  <view class="page-container detail-page">
    <EmptyState v-if="loading" loading loading-text="加载售后详情..." />

    <template v-else-if="detail">
      <view class="status-hero">
        <text class="st-title">{{ detail.statusText || REFUND_STATUS_LABEL[detail.status] || detail.status }}</text>
        <text class="st-sub">售后单号：#{{ detail.id }} · {{ REFUND_TYPE_LABEL[detail.type] || detail.type }}</text>
      </view>

      <view class="section">
        <view class="card box">
          <view class="kv">
            <text class="lbl">退款金额</text>
            <text class="price-text">¥{{ formatPrice(detail.amount) }}</text>
          </view>
          <view class="kv">
            <text class="lbl">申请时间</text>
            <text>{{ detail.createTime || '-' }}</text>
          </view>
          <view class="kv">
            <text class="lbl">申请原因</text>
            <text>{{ detail.remark || '-' }}</text>
          </view>
        </view>
      </view>

      <!-- 审核通过后支持填写寄回物流 -->
      <view v-if="detail.status === 'B'" class="section">
        <view class="card box">
          <text class="sec-title">回填退货物流</text>
          <input v-model="expressCompany" class="field" placeholder="快递公司名称（如：顺丰速运）" />
          <input v-model="expressNo" class="field" placeholder="请输入退货快递单号" />
          <button class="submit-btn btn-primary-gradient" @click="submitDelivery">提交退货单号</button>
        </view>
      </view>
    </template>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import EmptyState from '@/components/EmptyState.vue'
import * as RefundApi from '@/api/refund'
import type { RefundRecord } from '@/api/refund'
import { REFUND_STATUS_LABEL, REFUND_TYPE_LABEL } from '@/types/enums'
import { formatPrice } from '@/utils/format'

const loading = ref(true)
const detail = ref<RefundRecord | null>(null)
const expressCompany = ref('')
const expressNo = ref('')

async function loadDetail(refundId: number) {
  loading.value = true
  try {
    const res = await RefundApi.getRefundDetail(refundId)
    detail.value = res.data || null
  } finally {
    loading.value = false
  }
}

onLoad((options) => {
  const id = Number(options?.refundId || 0)
  if (id) loadDetail(id)
  else loading.value = false
})

async function submitDelivery() {
  if (!detail.value) return
  if (!expressCompany.value.trim() || !expressNo.value.trim()) {
    uni.showToast({ title: '请填写完整的快递公司和单号', icon: 'none' })
    return
  }
  await RefundApi.submitRefundDelivery({
    refundId: detail.value.id,
    expressCompany: expressCompany.value.trim(),
    expressNo: expressNo.value.trim()
  })
  uni.showToast({ title: '物流信息已提交', icon: 'success' })
  loadDetail(detail.value.id)
}
</script>

<style lang="scss" scoped>
.status-hero {
  background: linear-gradient(135deg, #00acac, #008585);
  color: #ffffff;
  padding: 36rpx 32rpx;
}

.st-title {
  display: block;
  font-size: 38rpx;
  font-weight: 800;
}

.st-sub {
  display: block;
  margin-top: 8rpx;
  font-size: 24rpx;
  opacity: 0.85;
}

.section {
  padding: 20rpx 24rpx 0;
}

.box {
  padding: 26rpx;
}

.kv {
  display: flex;
  justify-content: space-between;
  padding: 14rpx 0;
  border-bottom: 1rpx solid #f1f5f9;
  font-size: 26rpx;

  &:last-child {
    border-bottom: none;
  }
}

.lbl {
  color: #94a3b8;
}

.sec-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 18rpx;
}

.field {
  height: 80rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 22rpx;
  font-size: 26rpx;
  margin-bottom: 18rpx;
}

.submit-btn {
  height: 82rpx;
  line-height: 82rpx;
  font-size: 28rpx;
}
</style>
