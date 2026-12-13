<template>
  <view class="settlement-page">
    <!-- 配送方式切换 -->
    <view class="section">
      <view class="mode-switch card">
        <view
          class="mode-tab"
          :class="{ active: orderMode === 'oneself' }"
          @click="switchMode('oneself')"
        >
          门店自提
        </view>
        <view
          class="mode-tab"
          :class="{ active: orderMode === 'express' }"
          @click="switchMode('express')"
        >
          快递配送
        </view>
      </view>
    </view>

    <!-- 门店自提 / 快递地址卡片 -->
    <view class="section">
      <view v-if="orderMode === 'oneself'" class="addr-card card" @click="goSwitchStore">
        <wd-icon name="shop" size="22px" color="#00ACAC" />
        <view class="addr-body">
          <text class="addr-title">{{ storeStore.storeInfo?.name || '请选择自提门店' }}</text>
          <text class="addr-sub">{{ storeStore.storeInfo?.address || '点击切换附近门店' }}</text>
        </view>
        <wd-icon name="arrow-right" size="14px" color="#94A3B8" />
      </view>
      <view v-else class="addr-card card" @click="goSelectAddress">
        <wd-icon name="location" size="22px" color="#00ACAC" />
        <view class="addr-body">
          <template v-if="address">
            <text class="addr-title">{{ address.name }} {{ address.mobile }}</text>
            <text class="addr-sub">
              {{ address.provinceName }}{{ address.cityName }}{{ address.regionName }}{{ address.detail }}
            </text>
          </template>
          <text v-else class="addr-title">请选择收货地址</text>
        </view>
        <wd-icon name="arrow-right" size="14px" color="#94A3B8" />
      </view>
    </view>

    <!-- 商品明细 -->
    <view class="section">
      <view class="card goods-box">
        <view v-for="item in summary.list" :key="item.id" class="g-row">
          <image class="g-img" :src="resolveImageUrl(item.goodsInfo?.logo, '/static/empty.png')" mode="aspectFill" />
          <view class="g-info">
            <text class="g-name ellipsis-2">{{ item.goodsInfo?.name }}</text>
            <text v-if="item.specList?.length" class="g-spec">
              {{ item.specList.map((s) => `${s.specName}:${s.specValue}`).join(' ') }}
            </text>
            <view class="g-bottom">
              <text class="price-text">¥{{ formatPrice(item.goodsInfo?.price) }}</text>
              <text class="g-qty">x {{ item.num }}</text>
            </view>
          </view>
        </view>
      </view>
    </view>

    <!-- 费用与优惠明细 -->
    <view class="section">
      <view class="card fee-card">
        <view class="fee-row">
          <text class="fee-label">商品总额</text>
          <text class="fee-val">¥{{ formatPrice(summary.totalPrice) }}</text>
        </view>
        <view v-if="orderMode === 'express'" class="fee-row">
          <text class="fee-label">运费</text>
          <text class="fee-val">+¥{{ formatPrice(summary.deliveryFee) }}</text>
        </view>
        <view class="fee-row" @click="couponPopup = true">
          <text class="fee-label">优惠券抵扣</text>
          <view class="fee-right">
            <text v-if="selectedCoupon" class="discount-val">-¥{{ formatPrice(selectedCoupon.amount) }}</text>
            <text v-else-if="summary.couponList?.length" class="discount-val">
              {{ summary.couponList.length }} 张可用
            </text>
            <text v-else class="muted">暂无可用</text>
            <wd-icon name="arrow-right" size="13px" color="#94A3B8" />
          </view>
        </view>
        <view v-if="(summary.usePoint || 0) > 0" class="fee-row">
          <text class="fee-label">使用 {{ summary.usePoint }} 积分抵扣 ¥{{ formatPrice(summary.usePointAmount) }}</text>
          <switch :checked="isUsePoint" color="#00ACAC" @change="onPointToggle" />
        </view>
        <view v-if="(summary.discountAmount || 0) > 0" class="fee-row">
          <text class="fee-label">会员等级折扣</text>
          <text class="discount-val">-¥{{ formatPrice(summary.discountAmount) }}</text>
        </view>
      </view>
    </view>

    <!-- 支付方式 & 备注 -->
    <view class="section">
      <view class="card fee-card">
        <view class="fee-row" @click="payType = 'JSAPI'">
          <text class="fee-label">微信支付</text>
          <view class="radio-dot" :class="{ active: payType === 'JSAPI' }" />
        </view>
        <view class="fee-row" @click="payType = 'BALANCE'">
          <text class="fee-label">余额支付（可用 ¥{{ formatPrice(authStore.userInfo?.balance) }}）</text>
          <view class="radio-dot" :class="{ active: payType === 'BALANCE' }" />
        </view>
        <view class="remark-row">
          <text class="fee-label">订单备注</text>
          <input v-model="remark" class="remark-input" placeholder="选填：口味、配送要求等" />
        </view>
      </view>
    </view>

    <!-- 底部提交栏 -->
    <view class="submit-bar safe-bottom">
      <view>
        <text class="pay-label">实付金额：</text>
        <text class="price-text pay-val">¥{{ formatPrice(summary.payPrice ?? summary.totalPrice) }}</text>
      </view>
      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleSubmit">
        提交订单
      </button>
    </view>

    <!-- 可用卡券弹窗 -->
    <wd-popup v-model="couponPopup" position="bottom" custom-style="border-radius: 28rpx 28rpx 0 0;">
      <view class="popup-box safe-bottom">
        <view class="popup-head">
          <text class="popup-title">选择优惠券</text>
          <text class="popup-clear" @click="selectCoupon(null)">不使用</text>
        </view>
        <scroll-view scroll-y class="popup-scroll">
          <CouponCard
            v-for="c in summary.couponList || []"
            :key="c.id"
            :type="c.type"
            :name="c.name"
            :amount-text="c.amount || 0"
            :effective-date="c.effectiveDate"
            :action-text="selectedCoupon?.id === c.id ? '已选用' : '使用'"
            @action="selectCoupon(c)"
          />
        </scroll-view>
      </view>
    </wd-popup>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { onLoad, onShow } from '@dcloudio/uni-app'
import CouponCard from '@/components/CouponCard.vue'
import * as CartApi from '@/api/cart'
import * as AddressApi from '@/api/address'
import * as SettlementApi from '@/api/settlement'
import { useStoreStore } from '@/stores/store'
import { useAuthStore } from '@/stores/auth'
import { useCartStore } from '@/stores/cart'
import type { AddressItem, CartSummaryResponse, UserCouponItem } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const storeStore = useStoreStore()
const authStore = useAuthStore()
const cartStore = useCartStore()

const orderMode = ref<'oneself' | 'express'>('oneself')
const payType = ref<'JSAPI' | 'BALANCE'>('JSAPI')
const isUsePoint = ref(false)
const remark = ref('')
const submitting = ref(false)
const couponPopup = ref(false)
const selectedCoupon = ref<UserCouponItem | null>(null)
const address = ref<AddressItem | null>(null)

const queryParams = reactive({
  cartIds: '',
  goodsId: 0,
  skuId: 0,
  buyNum: 1
})

const summary = reactive<CartSummaryResponse>({
  list: [],
  totalNum: 0,
  totalPrice: 0,
  payPrice: 0,
  deliveryFee: 0,
  couponList: [],
  usePoint: 0,
  usePointAmount: 0,
  discountAmount: 0
})

async function recalc() {
  try {
    const res = await CartApi.getCartList({
      cartIds: queryParams.cartIds || undefined,
      goodsId: queryParams.goodsId || undefined,
      skuId: queryParams.skuId || undefined,
      buyNum: queryParams.goodsId ? queryParams.buyNum : undefined,
      couponId: selectedCoupon.value?.id || 0,
      point: isUsePoint.value ? 1 : 0,
      orderMode: orderMode.value
    })
    if (res.data) {
      Object.assign(summary, res.data)
      if (!selectedCoupon.value && res.data.useCouponInfo) {
        selectedCoupon.value = res.data.useCouponInfo
      }
    }
  } catch {
    // ignore
  }
}

async function loadAddress() {
  try {
    const res = await AddressApi.getAddressList()
    const list = res.data?.list || []
    address.value = list.find((a) => a.isDefault === 'Y') || list[0] || null
  } catch {
    // ignore
  }
}

onLoad((options) => {
  queryParams.cartIds = options?.cartIds || ''
  queryParams.goodsId = Number(options?.goodsId || 0)
  queryParams.skuId = Number(options?.skuId || 0)
  queryParams.buyNum = Number(options?.buyNum || 1)
})

onShow(() => {
  authStore.refreshProfile()
  loadAddress()
  recalc()
})

function switchMode(mode: 'oneself' | 'express') {
  orderMode.value = mode
  recalc()
}

function onPointToggle(e: any) {
  isUsePoint.value = Boolean(e?.detail?.value)
  recalc()
}

function selectCoupon(c: UserCouponItem | null) {
  selectedCoupon.value = c
  couponPopup.value = false
  recalc()
}

function goSwitchStore() {
  uni.navigateTo({ url: '/subPackages/shop/location' })
}

function goSelectAddress() {
  uni.navigateTo({ url: '/subPackages/order/address-list' })
}

async function handleSubmit() {
  if (orderMode.value === 'express' && !address.value) {
    uni.showToast({ title: '请先选择收货地址', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    const res = await SettlementApi.submitSettlement({
      type: 'goods',
      cartIds: queryParams.cartIds || undefined,
      goodsId: queryParams.goodsId || undefined,
      skuId: queryParams.skuId || undefined,
      buyNum: queryParams.goodsId ? queryParams.buyNum : undefined,
      couponId: selectedCoupon.value?.id || 0,
      usePoint: isUsePoint.value ? summary.usePoint || 0 : 0,
      orderMode: orderMode.value,
      payType: payType.value,
      remark: remark.value.trim(),
      storeId: storeStore.storeId
    })
    cartStore.refreshCart()
    const orderId = res.data?.orderInfo?.id || 0
    if (payType.value === 'JSAPI' && res.data?.payment) {
      // #ifdef MP-WEIXIN
      const p = res.data.payment
      uni.requestPayment({
        provider: 'wxpay',
        timeStamp: String(p.timeStamp),
        nonceStr: p.nonceStr,
        package: p.package,
        signType: p.signType || 'MD5',
        paySign: p.paySign,
        success: () => {
          uni.redirectTo({ url: `/subPackages/shop/pay-result?orderId=${orderId}&status=success` })
        },
        fail: () => {
          uni.redirectTo({ url: `/subPackages/order/detail?orderId=${orderId}` })
        }
      })
      return
      // #endif
    }
    uni.redirectTo({ url: `/subPackages/shop/pay-result?orderId=${orderId}&status=success` })
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.settlement-page {
  min-height: 100vh;
  background: #f5f7fa;
  padding-bottom: 140rpx;
}

.section {
  padding: 20rpx 24rpx 0;
}

.mode-switch {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  padding: 8rpx;
}

.mode-tab {
  height: 72rpx;
  line-height: 72rpx;
  text-align: center;
  border-radius: 18rpx;
  font-size: 28rpx;
  font-weight: 600;
  color: #64748b;

  &.active {
    background: #00acac;
    color: #ffffff;
  }
}

.addr-card {
  padding: 26rpx 24rpx;
  display: flex;
  align-items: center;
  gap: 18rpx;
}

.addr-body {
  flex: 1;
  min-width: 0;
}

.addr-title {
  display: block;
  font-size: 29rpx;
  font-weight: 700;
  color: #0f172a;
}

.addr-sub {
  display: block;
  font-size: 23rpx;
  color: #64748b;
  margin-top: 6rpx;
}

.goods-box {
  padding: 20rpx 24rpx;
}

.g-row {
  display: flex;
  padding: 14rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.g-img {
  width: 136rpx;
  height: 136rpx;
  border-radius: 16rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.g-info {
  flex: 1;
  padding-left: 20rpx;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.g-name {
  font-size: 27rpx;
  font-weight: 600;
}

.g-spec {
  font-size: 22rpx;
  color: #94a3b8;
}

.g-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.g-qty {
  font-size: 24rpx;
  color: #64748b;
}

.fee-card {
  padding: 8rpx 26rpx;
}

.fee-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 24rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.fee-label {
  font-size: 26rpx;
  color: #334155;
}

.fee-val {
  font-size: 26rpx;
  font-weight: 600;
}

.fee-right {
  display: flex;
  align-items: center;
  gap: 8rpx;
}

.discount-val {
  font-size: 26rpx;
  font-weight: 600;
  color: #ff4d4f;
}

.muted {
  font-size: 24rpx;
  color: #94a3b8;
}

.radio-dot {
  width: 36rpx;
  height: 36rpx;
  border-radius: 50%;
  border: 2rpx solid #cbd5e1;

  &.active {
    border: 10rpx solid #00acac;
  }
}

.remark-row {
  padding: 20rpx 0;
  display: flex;
  align-items: center;
  gap: 20rpx;
}

.remark-input {
  flex: 1;
  text-align: right;
  font-size: 26rpx;
}

.submit-bar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  background: #ffffff;
  border-top: 1rpx solid #e2e8f0;
  padding: 16rpx 28rpx;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.pay-label {
  font-size: 24rpx;
  color: #64748b;
}

.pay-val {
  font-size: 38rpx;
}

.submit-btn {
  height: 80rpx;
  line-height: 80rpx;
  padding: 0 48rpx;
  font-size: 28rpx;
}

.popup-box {
  padding: 28rpx;
  background: #f5f7fa;
}

.popup-head {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20rpx;
}

.popup-title {
  font-size: 30rpx;
  font-weight: 700;
}

.popup-clear {
  font-size: 26rpx;
  color: #00acac;
}

.popup-scroll {
  max-height: 600rpx;
}
</style>
