<template>
  <view class="page-container gc-pay-page">
    <view class="card box">
      <text class="title">兴创礼品卡到店付收银台</text>
      <view class="scan-row">
        <input v-model="sn" class="input flex-1" placeholder="扫描礼品卡二维码或输入卡密" @confirm="queryCard" />
        <view class="scan-btn" @click="scanCard">扫卡</view>
        <view class="query-btn" @click="queryCard">查询</view>
      </view>

      <view v-if="cardInfo" class="card-detail">
        <view class="kv">
          <text class="lbl">卡号</text>
          <text class="val">{{ cardInfo.cardNo }}</text>
        </view>
        <view class="kv">
          <text class="lbl">可用余额</text>
          <text class="val teal">¥{{ formatPrice(cardInfo.leftAmount) }}</text>
        </view>
        <view class="kv">
          <text class="lbl">单次限额</text>
          <text class="val">¥{{ formatPrice(cardInfo.limit) }}</text>
        </view>
        <view v-if="cardInfo.realName" class="kv">
          <text class="lbl">持卡人</text>
          <text class="val">{{ cardInfo.realName }}</text>
        </view>
      </view>

      <view class="field-group">
        <text class="field-lbl">消费总额（元）*</text>
        <input v-model="totalMoney" type="digit" class="input" placeholder="请输入本次扣款金额" />
      </view>

      <view v-if="cardInfo?.giftCardType === 2 && !cardInfo?.bindMobile" class="field-group">
        <text class="field-lbl">6 位卡密码 *</text>
        <input v-model="cardPass" password maxlength="6" class="input" placeholder="请输入 6 位礼品卡密码" />
      </view>

      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="submitOrder">
        确认礼品卡扣款
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onHide, onLoad, onShow, onUnload } from '@dcloudio/uni-app'
import * as GiftCardApi from '@/api/giftcard'
import type { GiftCardInfoVo } from '@/api/giftcard'
import { formatPrice } from '@/utils/format'

const sn = ref('')
const totalMoney = ref('')
const cardPass = ref('')
const cardInfo = ref<GiftCardInfoVo | null>(null)
const submitting = ref(false)
let timeoutHandle: ReturnType<typeof setTimeout> | null = null

function clearSafetyTimer() {
  if (timeoutHandle) {
    clearTimeout(timeoutHandle)
    timeoutHandle = null
  }
}

onLoad((options) => {
  if (options?.q) {
    const decoded = decodeURIComponent(options.q)
    const idx = decoded.indexOf('scene=')
    sn.value = (idx >= 0 ? decoded.slice(idx + 6) : decoded).trim()
    if (sn.value) queryCard()
  }
})

// 保留 90 秒收银安全超时，但严格在 onHide / onUnload 释放定时器，彻底修复旧版泄漏 Bug
onShow(() => {
  clearSafetyTimer()
  timeoutHandle = setTimeout(() => {
    uni.showToast({ title: '收银操作超时，请重新扫码', icon: 'none' })
    cardInfo.value = null
  }, 90000)
})

onHide(() => clearSafetyTimer())
onUnload(() => clearSafetyTimer())

function scanCard() {
  uni.scanCode({
    success: (res) => {
      const raw = res.result || ''
      const idx = raw.indexOf('scene=')
      sn.value = (idx >= 0 ? raw.slice(idx + 6) : raw).trim()
      if (sn.value) queryCard()
    },
    fail: () => uni.showToast({ title: '请在微信环境扫码或手动输入卡密', icon: 'none' })
  })
}

async function queryCard() {
  if (!sn.value.trim()) {
    uni.showToast({ title: '请先扫码或输入卡密', icon: 'none' })
    return
  }
  try {
    const res = await GiftCardApi.getGiftCardInfo({ sn: sn.value.trim() })
    cardInfo.value = res.data || null
  } catch {
    cardInfo.value = null
  }
}

async function submitOrder() {
  if (!sn.value.trim()) {
    uni.showToast({ title: '请先扫描礼品卡', icon: 'none' })
    return
  }
  const num = Number(totalMoney.value)
  if (!Number.isFinite(num) || num <= 0) {
    uni.showToast({ title: '请输入有效的消费总额', icon: 'none' })
    return
  }
  if (cardInfo.value?.giftCardType === 2 && !cardInfo.value?.bindMobile && cardPass.value.length < 6) {
    uni.showToast({ title: '请输入 6 位卡密码', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    await GiftCardApi.submitGiftCardOfflineOrder({
      sn: sn.value.trim(),
      totalMoney: num.toFixed(2),
      cardPass: cardPass.value || undefined
    })
    clearSafetyTimer()
    uni.showModal({
      title: '礼品卡扣款成功',
      content: `卡号：${cardInfo.value?.cardNo || sn.value}\n本次扣款：¥${num.toFixed(2)}`,
      showCancel: false,
      success: () => {
        uni.redirectTo({ url: '/subPackages/merchant/giftcard-orders?sts=-1' })
      }
    })
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.gc-pay-page {
  padding: 28rpx;
}

.box {
  padding: 36rpx 28rpx;
}

.title {
  display: block;
  font-size: 32rpx;
  font-weight: 800;
  margin-bottom: 24rpx;
}

.scan-row {
  display: flex;
  gap: 12rpx;
}

.flex-1 {
  flex: 1;
}

.input {
  height: 82rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  padding: 0 20rpx;
  font-size: 26rpx;
}

.scan-btn,
.query-btn {
  height: 82rpx;
  line-height: 82rpx;
  padding: 0 22rpx;
  border-radius: 16rpx;
  font-size: 24rpx;
  font-weight: 700;
  flex-shrink: 0;
}

.scan-btn {
  background: #fef3c7;
  color: #b45309;
}

.query-btn {
  background: #e6f7f7;
  color: #008b8b;
}

.card-detail {
  margin-top: 24rpx;
  padding: 20rpx 24rpx;
  border-radius: 18rpx;
  background: #f0fdfa;
  border: 1rpx solid #ccfbf1;
}

.kv {
  display: flex;
  justify-content: space-between;
  padding: 10rpx 0;
  font-size: 25rpx;

  .lbl {
    color: #64748b;
  }

  .val {
    font-weight: 700;
    color: #0f172a;

    &.teal {
      color: #00acac;
      font-size: 30rpx;
    }
  }
}

.field-group {
  margin-top: 24rpx;
}

.field-lbl {
  display: block;
  font-size: 25rpx;
  font-weight: 600;
  color: #334155;
  margin-bottom: 12rpx;
}

.submit-btn {
  margin-top: 36rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
