<template>
  <view class="page-container">
    <!-- 会员头部渐变卡片 -->
    <view class="user-hero">
      <view class="profile-row">
        <image
          class="avatar"
          :src="resolveImageUrl(authStore.userInfo?.avatar, '/static/default-avatar.png')"
          mode="aspectFill"
          @click="onProfileTap"
        />
        <view class="user-meta" @click="onProfileTap">
          <view class="name-line">
            <text class="nickname">
              {{
                authStore.isLogin
                  ? authStore.userInfo?.name || maskMobile(authStore.userInfo?.mobile) || '尊享会员'
                  : '点击登录 / 注册'
              }}
            </text>
            <text v-if="authStore.gradeInfo?.name" class="grade-pill">
              {{ authStore.gradeInfo.name }}
            </text>
          </view>
          <text class="sub-line">
            {{
              authStore.isLogin
                ? `会员号：${authStore.userInfo?.userNo || '-'}`
                : '解锁积分抵现、储值满赠与专属卡券'
            }}
          </text>
        </view>
        <view class="qr-btn" @click="requireAuthGo('/subPackages/member/member-code')">
          <wd-icon name="qrcode" size="22px" color="#FFFFFF" />
        </view>
      </view>

      <!-- 余额 / 积分 / 充值快捷卡 -->
      <view class="asset-glass">
        <view class="asset-col" @click="requireAuthGo('/subPackages/member/wallet')">
          <text class="asset-val">{{ formatPrice(authStore.userInfo?.balance) }}</text>
          <text class="asset-label">余额（元）</text>
        </view>
        <view class="asset-divider" />
        <view class="asset-col" @click="requireAuthGo('/subPackages/member/points')">
          <text class="asset-val">{{ authStore.userInfo?.point || 0 }}</text>
          <text class="asset-label">可用积分</text>
        </view>
        <view class="asset-divider" />
        <view class="asset-col" @click="requireAuthGo('/subPackages/member/recharge')">
          <view class="recharge-pill">储值有礼</view>
          <text class="asset-label">去充值</text>
        </view>
      </view>
    </view>

    <!-- 付费会员升级横向卡片 -->
    <view v-if="authStore.memberGrades.length" class="section">
      <view class="section-head">
        <text class="sec-title">会员等级升级</text>
        <text class="sec-sub">享买单折扣与积分加倍</text>
      </view>
      <scroll-view scroll-x class="grade-scroll">
        <view class="grade-row">
          <view
            v-for="grade in authStore.memberGrades"
            :key="grade.id"
            class="grade-card"
            @click="onUpgradeGrade(grade)"
          >
            <text class="grade-tag">
              {{ Number(grade.validDay) > 0 ? `${grade.validDay}天有效` : '永久有效' }}
            </text>
            <text class="grade-name">{{ grade.name }}</text>
            <view class="grade-price">
              <text class="sym">¥</text>
              <text class="val">{{ grade.catchValue || 0 }}</text>
            </view>
            <text v-if="grade.discount && Number(grade.discount) > 0" class="grade-perk">
              买单 {{ grade.discount }} 折
            </text>
            <text v-if="grade.speedPoint && Number(grade.speedPoint) > 1" class="grade-perk">
              积分翻 {{ grade.speedPoint }} 倍
            </text>
          </view>
        </view>
      </scroll-view>
    </view>

    <!-- 我的订单 -->
    <view class="section">
      <view class="panel card">
        <view class="panel-head" @click="requireAuthGo('/subPackages/order/list?dataType=all')">
          <text class="sec-title">我的订单</text>
          <view class="more-row">
            <text>全部订单</text>
            <wd-icon name="arrow-right" size="13px" color="#94A3B8" />
          </view>
        </view>
        <view class="order-grid">
          <view
            v-for="item in orderEntries"
            :key="item.key"
            class="order-item"
            @click="requireAuthGo(`/subPackages/order/list?dataType=${item.key}`)"
          >
            <view class="icon-wrap">
              <wd-icon :name="item.icon" size="24px" color="#0F172A" />
              <text v-if="item.count > 0" class="badge">{{ item.count }}</text>
            </view>
            <text class="order-label">{{ item.label }}</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 我的卡券资产 -->
    <view class="section">
      <view class="panel card coupon-bar">
        <view class="coupon-col" @click="requireAuthGo('/subPackages/member/my-coupon?type=C')">
          <text class="coupon-num">{{ authStore.assets.coupon }}</text>
          <text class="coupon-name">优惠券</text>
        </view>
        <view class="coupon-col" @click="requireAuthGo('/subPackages/member/my-coupon?type=P')">
          <text class="coupon-num">{{ authStore.assets.prestore }}</text>
          <text class="coupon-name">储值卡</text>
        </view>
        <view class="coupon-col" @click="requireAuthGo('/subPackages/member/my-coupon?type=T')">
          <text class="coupon-num">{{ authStore.assets.timer }}</text>
          <text class="coupon-name">计次卡</text>
        </view>
      </view>
    </view>

    <!-- 我的服务九宫格 -->
    <view class="section">
      <view class="panel card">
        <view class="panel-head">
          <text class="sec-title">常用服务</text>
        </view>
        <view class="service-grid">
          <view
            v-for="srv in services"
            :key="srv.name"
            class="service-item"
            @click="srv.auth ? requireAuthGo(srv.url) : goUrl(srv.url)"
          >
            <view class="srv-icon">
              <wd-icon :name="srv.icon" size="22px" color="#00ACAC" />
            </view>
            <text class="srv-name">{{ srv.name }}</text>
          </view>
        </view>
      </view>
    </view>

    <!-- 商户专属工作台入口（仅商户/员工账号显示） -->
    <view v-if="authStore.isMerchant" class="section">
      <view class="merchant-entry card" @click="goUrl('/subPackages/merchant/index')">
        <view class="m-left">
          <view class="m-badge">商家</view>
          <view>
            <text class="m-title">进入商家管理工作台</text>
            <text class="m-sub">扫码核销 · 扫码收款 · 兴创礼品卡到店付</text>
          </view>
        </view>
        <wd-icon name="arrow-right" size="16px" color="#FBBF24" />
      </view>
    </view>

    <!-- 退出登录 -->
    <view v-if="authStore.isLogin" class="section">
      <button class="logout-btn" @click="handleLogout">退出当前账号</button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { computed, reactive } from 'vue'
import { onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import { useAuthStore } from '@/stores/auth'
import * as OrderApi from '@/api/order'
import * as SettlementApi from '@/api/settlement'
import type { UserGradeDto } from '@/types/api'
import { formatPrice, maskMobile, resolveImageUrl } from '@/utils/format'

const authStore = useAuthStore()

const todoCounts = reactive({
  toPay: 0,
  paid: 0,
  delivered: 0
})

const orderEntries = computed(() => [
  { key: 'toPay', label: '待支付', icon: 'wallet', count: todoCounts.toPay },
  { key: 'paid', label: '待发货/核销', icon: 'goods', count: todoCounts.paid },
  { key: 'delivered', label: '待收货', icon: 'transfer', count: todoCounts.delivered },
  { key: 'all', label: '全部订单', icon: 'list', count: 0 }
])

const services = [
  { name: '领券中心', icon: 'discount', url: '/subPackages/member/coupon-center', auth: false },
  { name: '门店预约', icon: 'calendar', url: '/subPackages/book/index', auth: false },
  { name: '退换售后', icon: 'transfer', url: '/subPackages/refund/list', auth: true },
  { name: '邀请有礼', icon: 'share', url: '/subPackages/marketing/share', auth: true },
  { name: '卡券兑换', icon: 'coupon', url: '/subPackages/marketing/coupon-redeem', auth: true },
  { name: '转赠记录', icon: 'gift', url: '/subPackages/marketing/give', auth: true },
  { name: '资讯帮助', icon: 'help-circle', url: '/subPackages/marketing/article-list', auth: false },
  { name: '收货地址', icon: 'location', url: '/subPackages/order/address-list', auth: true },
  { name: '到店买单', icon: 'scan', url: '/subPackages/shop/quick-pay', auth: true },
  { name: '购物车', icon: 'cart', url: '/subPackages/shop/cart', auth: false },
  { name: '切换门店', icon: 'shop', url: '/subPackages/shop/location', auth: false },
  { name: '个人信息', icon: 'setting', url: '/subPackages/member/profile', auth: true }
]

async function loadUserData() {
  await authStore.refreshProfile()
  if (authStore.isLogin) {
    try {
      const res = await OrderApi.getOrderTodoCounts()
      todoCounts.toPay = Number(res.data?.toPay || 0)
      todoCounts.paid = Number(res.data?.paid || 0)
      todoCounts.delivered = Number(res.data?.delivered || 0)
    } catch {
      // ignore
    }
  } else {
    todoCounts.toPay = 0
    todoCounts.paid = 0
    todoCounts.delivered = 0
  }
}

onShow(() => {
  loadUserData()
})

onPullDownRefresh(async () => {
  await loadUserData()
  uni.stopPullDownRefresh()
})

function onProfileTap() {
  if (!authStore.isLogin) {
    uni.navigateTo({ url: '/pages/login/index' })
  } else {
    uni.navigateTo({ url: '/subPackages/member/profile' })
  }
}

function goUrl(url: string) {
  uni.navigateTo({ url })
}

function requireAuthGo(url: string) {
  if (!authStore.isLogin) {
    uni.navigateTo({ url: '/pages/login/index' })
    return
  }
  uni.navigateTo({ url })
}

function onUpgradeGrade(grade: UserGradeDto) {
  if (!authStore.isLogin) {
    uni.navigateTo({ url: '/pages/login/index' })
    return
  }
  uni.showModal({
    title: `升级「${grade.name}」`,
    content: `确认支付 ¥${grade.catchValue || 0} 升级为 ${grade.name} 吗？`,
    success: async (res) => {
      if (!res.confirm) return
      try {
        const payRes = await SettlementApi.submitSettlement({
          type: 'member',
          targetId: grade.id,
          payType: 'BALANCE'
        })
        if (payRes.data?.orderInfo) {
          uni.showToast({ title: '升级成功', icon: 'success' })
          loadUserData()
        }
      } catch {
        // handled by request
      }
    }
  })
}

function handleLogout() {
  uni.showModal({
    title: '退出登录',
    content: '确认退出当前会员账号吗？',
    success: (res) => {
      if (res.confirm) {
        authStore.logout()
        uni.showToast({ title: '已退出登录', icon: 'none' })
      }
    }
  })
}
</script>

<style lang="scss" scoped>
.user-hero {
  background: linear-gradient(150deg, #00acac 0%, #007d7d 100%);
  padding: 28rpx 28rpx 34rpx;
  border-radius: 0 0 40rpx 40rpx;
  color: #ffffff;
}

.profile-row {
  display: flex;
  align-items: center;
}

.avatar {
  width: 112rpx;
  height: 112rpx;
  border-radius: 50%;
  border: 4rpx solid rgba(255, 255, 255, 0.45);
  background: #ffffff;
  flex-shrink: 0;
}

.user-meta {
  flex: 1;
  min-width: 0;
  padding: 0 20rpx;
}

.name-line {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.nickname {
  font-size: 34rpx;
  font-weight: 700;
  color: #ffffff;
}

.grade-pill {
  font-size: 20rpx;
  padding: 4rpx 16rpx;
  border-radius: 999rpx;
  background: #0f172a;
  color: #fbbf24;
  font-weight: 600;
}

.sub-line {
  display: block;
  margin-top: 8rpx;
  font-size: 23rpx;
  color: rgba(255, 255, 255, 0.85);
}

.qr-btn {
  width: 76rpx;
  height: 76rpx;
  border-radius: 22rpx;
  background: rgba(255, 255, 255, 0.18);
  display: flex;
  align-items: center;
  justify-content: center;
}

.asset-glass {
  margin-top: 30rpx;
  background: rgba(255, 255, 255, 0.15);
  border-radius: 24rpx;
  padding: 24rpx 12rpx;
  display: flex;
  align-items: center;
}

.asset-col {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.asset-divider {
  width: 1rpx;
  height: 52rpx;
  background: rgba(255, 255, 255, 0.25);
}

.asset-val {
  font-size: 36rpx;
  font-weight: 800;
  color: #ffffff;
  font-variant-numeric: tabular-nums;
}

.asset-label {
  font-size: 22rpx;
  color: rgba(255, 255, 255, 0.88);
  margin-top: 6rpx;
}

.recharge-pill {
  padding: 6rpx 22rpx;
  border-radius: 999rpx;
  background: #fbbf24;
  color: #0f172a;
  font-size: 22rpx;
  font-weight: 700;
}

.section {
  padding: 24rpx 28rpx 0;
}

.section-head {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  margin-bottom: 16rpx;
}

.sec-title {
  font-size: 30rpx;
  font-weight: 700;
  color: #0f172a;
}

.sec-sub {
  font-size: 22rpx;
  color: #94a3b8;
}

.grade-scroll {
  white-space: nowrap;
}

.grade-row {
  display: inline-flex;
  gap: 18rpx;
}

.grade-card {
  width: 240rpx;
  padding: 24rpx 22rpx;
  border-radius: 24rpx;
  background: linear-gradient(145deg, #1e293b, #0f172a);
  color: #ffffff;
  display: flex;
  flex-direction: column;
  gap: 8rpx;
}

.grade-tag {
  align-self: flex-start;
  font-size: 18rpx;
  padding: 4rpx 12rpx;
  border-radius: 999rpx;
  background: rgba(251, 191, 36, 0.18);
  color: #fbbf24;
}

.grade-name {
  font-size: 28rpx;
  font-weight: 700;
}

.grade-price {
  color: #fbbf24;
  font-weight: 800;

  .sym {
    font-size: 22rpx;
  }

  .val {
    font-size: 36rpx;
  }
}

.grade-perk {
  font-size: 20rpx;
  color: rgba(255, 255, 255, 0.78);
}

.panel {
  padding: 26rpx 24rpx;
}

.panel-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 22rpx;
}

.more-row {
  display: flex;
  align-items: center;
  font-size: 24rpx;
  color: #94a3b8;
}

.order-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
}

.order-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10rpx;
}

.icon-wrap {
  position: relative;
}

.badge {
  position: absolute;
  top: -10rpx;
  right: -16rpx;
  min-width: 32rpx;
  height: 32rpx;
  line-height: 32rpx;
  text-align: center;
  border-radius: 999rpx;
  background: #ff4d4f;
  color: #ffffff;
  font-size: 18rpx;
  padding: 0 6rpx;
}

.order-label {
  font-size: 23rpx;
  color: #334155;
}

.coupon-bar {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  text-align: center;
}

.coupon-col {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6rpx;
}

.coupon-num {
  font-size: 36rpx;
  font-weight: 800;
  color: #00acac;
  font-variant-numeric: tabular-nums;
}

.coupon-name {
  font-size: 24rpx;
  color: #475569;
}

.service-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  row-gap: 28rpx;
}

.service-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10rpx;
}

.srv-icon {
  width: 76rpx;
  height: 76rpx;
  border-radius: 22rpx;
  background: #e6f7f7;
  display: flex;
  align-items: center;
  justify-content: center;
}

.srv-name {
  font-size: 23rpx;
  color: #334155;
}

.merchant-entry {
  padding: 26rpx 28rpx;
  background: linear-gradient(135deg, #0f172a, #1e293b);
  color: #ffffff;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.m-left {
  display: flex;
  align-items: center;
  gap: 18rpx;
}

.m-badge {
  width: 68rpx;
  height: 68rpx;
  border-radius: 20rpx;
  background: rgba(251, 191, 36, 0.18);
  color: #fbbf24;
  font-size: 24rpx;
  font-weight: 800;
  display: flex;
  align-items: center;
  justify-content: center;
}

.m-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
}

.m-sub {
  display: block;
  margin-top: 4rpx;
  font-size: 22rpx;
  color: rgba(255, 255, 255, 0.72);
}

.logout-btn {
  height: 84rpx;
  line-height: 84rpx;
  border-radius: 999rpx;
  background: #ffffff;
  color: #ef4444;
  font-size: 28rpx;
  font-weight: 600;
  border: 1rpx solid #fee2e2;
}
</style>
