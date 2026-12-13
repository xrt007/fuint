<template>
  <view class="page-container">
    <!-- 顶部今日经营 3 指标 -->
    <view class="gc-hero">
      <text class="shop-title">{{ shopName }}</text>
      <view class="today-grid">
        <view class="col" @click="goOrders(-1)">
          <text class="val">{{ stats.allCountToday }}</text>
          <text class="lbl">今日订单量</text>
        </view>
        <view class="col" @click="goOrders(-1)">
          <text class="val">{{ stats.payedToday }}</text>
          <text class="lbl">今日成交量</text>
        </view>
        <view class="col" @click="goOrders(-1)">
          <text class="val">¥{{ formatPrice(stats.payedMoneyToday) }}</text>
          <text class="lbl">今日成交额</text>
        </view>
      </view>
    </view>

    <!-- 礼品卡流水笔数 4 宫格 -->
    <view class="section">
      <view class="card panel">
        <text class="sec-title">礼品卡流水笔数</text>
        <view class="grid-4">
          <view class="cell" @click="goOrders(-1)">
            <text class="num">{{ gc.allCountToday }}</text>
            <text class="lbl">总流水(单)</text>
          </view>
          <view class="cell" @click="goOrders(0)">
            <text class="num warn">{{ gc.unCountedToday }}</text>
            <text class="lbl">未入账(单)</text>
          </view>
          <view class="cell" @click="goOrders(1)">
            <text class="num info">{{ gc.countedToday }}</text>
            <text class="lbl">待结算(单)</text>
          </view>
          <view class="cell" @click="goOrders(2)">
            <text class="num ok">{{ gc.settledToday }}</text>
            <text class="lbl">已结算(单)</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 礼品卡流水金额 4 宫格 -->
    <view class="section">
      <view class="card panel">
        <text class="sec-title">礼品卡流水金额（元）</text>
        <view class="grid-4">
          <view class="cell" @click="goOrders(-1)">
            <text class="num">{{ formatPrice(gc.allCountMoneyToday) }}</text>
            <text class="lbl">总流水</text>
          </view>
          <view class="cell" @click="goOrders(0)">
            <text class="num warn">{{ formatPrice(gc.unCountedMoneyToday) }}</text>
            <text class="lbl">未入账</text>
          </view>
          <view class="cell" @click="goOrders(1)">
            <text class="num info">{{ formatPrice(gc.countedMoneyToday) }}</text>
            <text class="lbl">待结算</text>
          </view>
          <view class="cell" @click="goOrders(2)">
            <text class="num ok">{{ formatPrice(gc.settledMoneyToday) }}</text>
            <text class="lbl">已结算</text>
          </view>
        </view>
      </view>
    </view>

    <view class="section">
      <button class="cashier-btn btn-primary-gradient" @click="goCashier">
        打开礼品卡到店付收银台
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { onShow } from '@dcloudio/uni-app'
import * as GiftCardApi from '@/api/giftcard'
import { formatPrice } from '@/utils/format'

const shopName = ref('兴创礼品卡商家工作台')
const stats = reactive({
  allCountToday: 0,
  payedToday: 0,
  payedMoneyToday: 0
})
const gc = reactive({
  allCountToday: 0,
  unCountedToday: 0,
  countedToday: 0,
  settledToday: 0,
  allCountMoneyToday: 0,
  unCountedMoneyToday: 0,
  countedMoneyToday: 0,
  settledMoneyToday: 0
})

onShow(async () => {
  try {
    const res = await GiftCardApi.getGiftCardShopCenter()
    const d = res.data || {}
    if (d.shopName) shopName.value = d.shopName
    const s = d.shopData || d
    const g = d.giftCardData || d
    stats.allCountToday = Number(s.allCountToday || 0)
    stats.payedToday = Number(s.payedToday || 0)
    stats.payedMoneyToday = Number(s.payedMoneyToday || 0)
    gc.allCountToday = Number(g.allCountToday || 0)
    gc.unCountedToday = Number(g.unCountedToday || 0)
    gc.countedToday = Number(g.countedToday || 0)
    gc.settledToday = Number(g.settledToday || 0)
    gc.allCountMoneyToday = Number(g.allCountMoneyToday || 0)
    gc.unCountedMoneyToday = Number(g.unCountedMoneyToday || 0)
    gc.countedMoneyToday = Number(g.countedMoneyToday || 0)
    gc.settledMoneyToday = Number(g.settledMoneyToday || 0)
  } catch {
    // 保留 0 占位，绝不执行旧版失效跳转
  }
})

function goOrders(sts: number) {
  uni.navigateTo({ url: `/subPackages/merchant/giftcard-orders?sts=${sts}` })
}

function goCashier() {
  uni.navigateTo({ url: '/subPackages/merchant/giftcard-pay' })
}
</script>

<style lang="scss" scoped>
.gc-hero {
  background: linear-gradient(145deg, #0f172a 0%, #1e293b 100%);
  color: #ffffff;
  padding: 32rpx 28rpx 40rpx;
  border-radius: 0 0 36rpx 36rpx;
}

.shop-title {
  display: block;
  font-size: 32rpx;
  font-weight: 800;
  margin-bottom: 28rpx;
}

.today-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  text-align: center;
  background: rgba(255, 255, 255, 0.08);
  border-radius: 22rpx;
  padding: 24rpx 8rpx;

  .val {
    display: block;
    font-size: 34rpx;
    font-weight: 800;
    color: #fbbf24;
    font-variant-numeric: tabular-nums;
  }

  .lbl {
    display: block;
    margin-top: 6rpx;
    font-size: 22rpx;
    color: rgba(255, 255, 255, 0.78);
  }
}

.section {
  padding: 24rpx 24rpx 0;
}

.panel {
  padding: 26rpx 20rpx;
}

.sec-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 22rpx;
  padding-left: 8rpx;
}

.grid-4 {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  text-align: center;
  gap: 8rpx;
}

.cell {
  padding: 16rpx 6rpx;
  border-radius: 16rpx;
  background: #f8fafc;

  .num {
    display: block;
    font-size: 28rpx;
    font-weight: 800;
    color: #0f172a;
    font-variant-numeric: tabular-nums;

    &.warn {
      color: #f59e0b;
    }

    &.info {
      color: #2563eb;
    }

    &.ok {
      color: #00acac;
    }
  }

  .lbl {
    display: block;
    margin-top: 8rpx;
    font-size: 21rpx;
    color: #64748b;
  }
}

.cashier-btn {
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
