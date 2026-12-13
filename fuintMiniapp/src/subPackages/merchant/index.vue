<template>
  <view class="page-container">
    <!-- 深色商户商务头部 -->
    <view class="merchant-hero">
      <view class="top-row">
        <view>
          <text class="store-name">
            {{
              info?.confirmInfo?.storeInfo?.name ||
              info?.confirmInfo?.merchantInfo?.name ||
              '商家管理工作台'
            }}
          </text>
          <text class="staff-name">
            操作员：{{ info?.confirmInfo?.realName || authStore.userInfo?.name || '门店员工' }}
          </text>
        </view>
        <view class="today-money">
          <text class="lbl">今日交易额（元）</text>
          <text class="val">{{ formatPrice(info?.payMoney) }}</text>
        </view>
      </view>

      <!-- 高频双扫码入口 -->
      <view class="scan-actions">
        <view class="scan-btn" @click="goPage('/subPackages/merchant/confirm')">
          <wd-icon name="scan" size="22px" color="#00ACAC" />
          <text>扫码核销卡券</text>
        </view>
        <view class="scan-btn" @click="goPage('/subPackages/merchant/cashier')">
          <wd-icon name="wallet" size="22px" color="#F59E0B" />
          <text>扫码收款</text>
        </view>
      </view>
    </view>

    <!-- 经营概览 3 指标 -->
    <view class="section">
      <view class="stats-card card">
        <view class="stat-col" @click="goPage('/subPackages/merchant/member-list')">
          <text class="num">{{ info?.userCount || 0 }}</text>
          <text class="lbl">总会员</text>
        </view>
        <view class="stat-col" @click="goPage('/subPackages/merchant/member-list?dataType=todayActive')">
          <text class="num">{{ info?.todayUser || 0 }}</text>
          <text class="lbl">今日活跃</text>
        </view>
        <view class="stat-col" @click="goPage('/subPackages/merchant/order-list')">
          <text class="num">{{ info?.orderCount || 0 }}</text>
          <text class="lbl">今日订单</text>
        </view>
      </view>
    </view>

    <!-- 兴创礼品卡专属工作台 -->
    <view class="section">
      <view class="card panel">
        <text class="panel-title">兴创礼品卡业务</text>
        <view class="tool-grid">
          <view class="tool-item" @click="goPage('/subPackages/merchant/giftcard-pay')">
            <view class="ico gold"><wd-icon name="scan" size="22px" color="#D97706" /></view>
            <text class="name">礼品卡收银台</text>
          </view>
          <view class="tool-item" @click="goPage('/subPackages/merchant/giftcard-center')">
            <view class="ico teal"><wd-icon name="chart" size="22px" color="#00ACAC" /></view>
            <text class="name">礼品卡工作台</text>
          </view>
          <view class="tool-item" @click="goPage('/subPackages/merchant/giftcard-orders')">
            <view class="ico blue"><wd-icon name="list" size="22px" color="#2563EB" /></view>
            <text class="name">礼品卡流水</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 常规商户管理 -->
    <view class="section">
      <view class="card panel">
        <text class="panel-title">门店常规管理</text>
        <view class="tool-grid">
          <view class="tool-item" @click="goPage('/subPackages/merchant/member-list')">
            <view class="ico teal"><wd-icon name="user" size="22px" color="#00ACAC" /></view>
            <text class="name">会员管理</text>
          </view>
          <view class="tool-item" @click="goPage('/subPackages/merchant/order-list')">
            <view class="ico blue"><wd-icon name="goods" size="22px" color="#2563EB" /></view>
            <text class="name">订单管理</text>
          </view>
          <view class="tool-item" @click="goPage('/subPackages/merchant/confirm')">
            <view class="ico gold"><wd-icon name="discount" size="22px" color="#D97706" /></view>
            <text class="name">输码核销</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import * as MerchantApi from '@/api/merchant'
import type { MerchantDashboard } from '@/api/merchant'
import { useAuthStore } from '@/stores/auth'
import { formatPrice } from '@/utils/format'

const authStore = useAuthStore()
const info = ref<MerchantDashboard | null>(null)

async function loadData() {
  try {
    const res = await MerchantApi.getMerchantInfo()
    info.value = res.data || null
  } catch {
    // 非商户员工时展示提示
  }
}

onShow(() => {
  loadData()
})

onPullDownRefresh(async () => {
  await loadData()
  uni.stopPullDownRefresh()
})

function goPage(url: string) {
  uni.navigateTo({ url })
}
</script>

<style lang="scss" scoped>
.merchant-hero {
  background: linear-gradient(145deg, #0f172a 0%, #1e293b 100%);
  color: #ffffff;
  padding: 32rpx 28rpx 36rpx;
  border-radius: 0 0 36rpx 36rpx;
}

.top-row {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.store-name {
  display: block;
  font-size: 34rpx;
  font-weight: 800;
}

.staff-name {
  display: block;
  margin-top: 8rpx;
  font-size: 23rpx;
  color: rgba(255, 255, 255, 0.72);
}

.today-money {
  text-align: right;

  .lbl {
    display: block;
    font-size: 21rpx;
    color: rgba(255, 255, 255, 0.72);
  }

  .val {
    display: block;
    margin-top: 6rpx;
    font-size: 40rpx;
    font-weight: 800;
    color: #fbbf24;
    font-variant-numeric: tabular-nums;
  }
}

.scan-actions {
  margin-top: 32rpx;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 18rpx;
}

.scan-btn {
  height: 92rpx;
  border-radius: 22rpx;
  background: rgba(255, 255, 255, 0.1);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12rpx;
  font-size: 27rpx;
  font-weight: 600;
}

.section {
  padding: 24rpx 24rpx 0;
}

.stats-card {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  padding: 28rpx 12rpx;
  text-align: center;
}

.stat-col {
  .num {
    display: block;
    font-size: 36rpx;
    font-weight: 800;
    color: #0f172a;
    font-variant-numeric: tabular-nums;
  }

  .lbl {
    display: block;
    margin-top: 6rpx;
    font-size: 23rpx;
    color: #64748b;
  }
}

.panel {
  padding: 26rpx;
}

.panel-title {
  display: block;
  font-size: 29rpx;
  font-weight: 700;
  margin-bottom: 22rpx;
}

.tool-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16rpx;
}

.tool-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12rpx;
}

.ico {
  width: 84rpx;
  height: 84rpx;
  border-radius: 24rpx;
  display: flex;
  align-items: center;
  justify-content: center;

  &.teal {
    background: #e6f7f7;
  }

  &.gold {
    background: #fef3c7;
  }

  &.blue {
    background: #dbeafe;
  }
}

.name {
  font-size: 24rpx;
  color: #334155;
  font-weight: 500;
}
</style>
