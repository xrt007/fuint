<template>
  <view class="login-page">
    <view class="brand-header">
      <view class="brand-logo">兴</view>
      <text class="brand-title">欢迎来到兴创会员商城</text>
      <text class="brand-sub">登录后立享会员折扣、积分抵现与储值好礼</text>
    </view>

    <view class="form-card card">
      <!-- #ifdef MP-WEIXIN -->
      <view class="wx-quick">
        <button
          class="wx-btn btn-primary-gradient"
          open-type="getPhoneNumber"
          @getphonenumber="onWxPhoneLogin"
        >
          微信手机号一键登录
        </button>
        <view class="divider-row">
          <view class="line" />
          <text class="divider-text">或使用手机验证码登录</text>
          <view class="line" />
        </view>
      </view>
      <!-- #endif -->

      <view class="input-group">
        <text class="label">手机号码</text>
        <input
          v-model="mobile"
          type="number"
          maxlength="11"
          class="field-input"
          placeholder="请输入 11 位手机号"
        />
      </view>

      <view class="input-group">
        <text class="label">图形验证码</text>
        <view class="inline-row">
          <input
            v-model="captchaCode"
            type="text"
            maxlength="6"
            class="field-input flex-1"
            placeholder="请输入图形验证码"
          />
          <image
            v-if="captchaImg"
            class="captcha-img"
            :src="captchaImg"
            mode="aspectFit"
            @click="refreshCaptcha"
          />
          <view v-else class="captcha-placeholder" @click="refreshCaptcha">点击获取</view>
        </view>
      </view>

      <view class="input-group">
        <text class="label">短信验证码</text>
        <view class="inline-row">
          <input
            v-model="verifyCode"
            type="number"
            maxlength="6"
            class="field-input flex-1"
            placeholder="请输入短信验证码"
          />
          <view class="sms-btn" :class="{ disabled: countdown > 0 }" @click="handleSendSms">
            {{ countdown > 0 ? `${countdown}s 后重发` : '获取验证码' }}
          </view>
        </view>
      </view>

      <view class="agree-row" @click="agreed = !agreed">
        <view class="check-box" :class="{ checked: agreed }">
          <wd-icon v-if="agreed" name="check" size="12px" color="#FFFFFF" />
        </view>
        <text class="agree-text">我已阅读并同意《用户服务协议》与《隐私保护指引》</text>
      </view>

      <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleSmsLogin">
        立即登录
      </button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'
import * as AuthApi from '@/api/auth'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()

const mobile = ref('')
const captchaCode = ref('')
const captchaUuid = ref('')
const captchaImg = ref('')
const verifyCode = ref('')
const agreed = ref(true)
const submitting = ref(false)
const countdown = ref(0)
let timer: ReturnType<typeof setInterval> | null = null

async function refreshCaptcha() {
  try {
    const res = await AuthApi.getCaptchaCode()
    captchaUuid.value = res.data?.uuid || ''
    const raw = res.data?.captcha || ''
    captchaImg.value = raw.startsWith('data:') ? raw : raw ? `data:image/png;base64,${raw}` : ''
  } catch {
    // ignore
  }
}

onMounted(() => {
  refreshCaptcha()
})

onBeforeUnmount(() => {
  if (timer) clearInterval(timer)
})

async function handleSendSms() {
  if (countdown.value > 0) return
  if (!/^1\d{10}$/.test(mobile.value)) {
    uni.showToast({ title: '请输入正确的手机号', icon: 'none' })
    return
  }
  if (!captchaCode.value.trim()) {
    uni.showToast({ title: '请先输入图形验证码', icon: 'none' })
    return
  }
  try {
    await AuthApi.sendSmsVerifyCode({
      mobile: mobile.value,
      captchaCode: captchaCode.value.trim(),
      uuid: captchaUuid.value
    })
    uni.showToast({ title: '验证码已发送', icon: 'success' })
    countdown.value = 60
    timer = setInterval(() => {
      countdown.value -= 1
      if (countdown.value <= 0 && timer) {
        clearInterval(timer)
        timer = null
      }
    }, 1000)
  } catch {
    refreshCaptcha()
  }
}

async function handleSmsLogin() {
  if (!agreed.value) {
    uni.showToast({ title: '请先勾选同意协议', icon: 'none' })
    return
  }
  if (!/^1\d{10}$/.test(mobile.value)) {
    uni.showToast({ title: '请输入正确的手机号', icon: 'none' })
    return
  }
  if (!verifyCode.value.trim()) {
    uni.showToast({ title: '请输入短信验证码', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    const res = await AuthApi.signInBySms({
      mobile: mobile.value,
      verifyCode: verifyCode.value.trim(),
      captchaCode: captchaCode.value.trim(),
      uuid: captchaUuid.value,
      shareId: uni.getStorageSync('shareId') || 0
    })
    if (res.data?.token) {
      authStore.setSession(res.data)
      await authStore.refreshProfile()
      uni.showToast({ title: '登录成功', icon: 'success' })
      setTimeout(() => {
        uni.navigateBack({
          fail: () => uni.switchTab({ url: '/pages/user/index' })
        })
      }, 500)
    }
  } finally {
    submitting.value = false
  }
}

async function onWxPhoneLogin(e: any) {
  if (!agreed.value) {
    uni.showToast({ title: '请先勾选同意协议', icon: 'none' })
    return
  }
  const detail = e?.detail || {}
  if (!detail.code && !detail.encryptedData) {
    uni.showToast({ title: '已取消手机号授权', icon: 'none' })
    return
  }
  try {
    const loginRes = await new Promise<UniApp.LoginRes>((resolve, reject) => {
      uni.login({ provider: 'weixin', success: resolve, fail: reject })
    })
    const res = await AuthApi.mpWxLogin({
      code: loginRes.code,
      shareId: uni.getStorageSync('shareId') || 0,
      userInfo: {
        type: 'phone',
        code: detail.code || '',
        encryptedData: detail.encryptedData || '',
        iv: detail.iv || ''
      }
    })
    if (res.data?.token) {
      authStore.setSession(res.data)
      await authStore.refreshProfile()
      uni.showToast({ title: '授权登录成功', icon: 'success' })
      setTimeout(() => {
        uni.navigateBack({
          fail: () => uni.switchTab({ url: '/pages/user/index' })
        })
      }, 500)
    }
  } catch {
    uni.showToast({ title: '微信授权登录失败，请重试', icon: 'none' })
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(180deg, #e6f7f7 0%, #f5f7fa 45%);
  padding: 64rpx 36rpx 40rpx;
}

.brand-header {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 48rpx;
}

.brand-logo {
  width: 112rpx;
  height: 112rpx;
  border-radius: 32rpx;
  background: linear-gradient(135deg, #00acac, #007d7d);
  color: #ffffff;
  font-size: 52rpx;
  font-weight: 800;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 12rpx 28rpx rgba(0, 172, 172, 0.3);
}

.brand-title {
  margin-top: 24rpx;
  font-size: 38rpx;
  font-weight: 800;
  color: #0f172a;
}

.brand-sub {
  margin-top: 10rpx;
  font-size: 24rpx;
  color: #64748b;
}

.form-card {
  padding: 40rpx 32rpx;
}

.wx-btn {
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}

.divider-row {
  display: flex;
  align-items: center;
  gap: 16rpx;
  margin: 32rpx 0;

  .line {
    flex: 1;
    height: 1rpx;
    background: #e2e8f0;
  }

  .divider-text {
    font-size: 22rpx;
    color: #94a3b8;
  }
}

.input-group {
  margin-bottom: 26rpx;
}

.label {
  display: block;
  font-size: 24rpx;
  font-weight: 600;
  color: #334155;
  margin-bottom: 12rpx;
}

.field-input {
  height: 84rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  border-radius: 18rpx;
  padding: 0 24rpx;
  font-size: 28rpx;
  color: #0f172a;
}

.inline-row {
  display: flex;
  align-items: center;
  gap: 16rpx;
}

.flex-1 {
  flex: 1;
}

.captcha-img,
.captcha-placeholder {
  width: 200rpx;
  height: 84rpx;
  border-radius: 16rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.captcha-placeholder {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24rpx;
  color: #00acac;
}

.sms-btn {
  height: 84rpx;
  line-height: 84rpx;
  padding: 0 28rpx;
  border-radius: 16rpx;
  background: #e6f7f7;
  color: #008b8b;
  font-size: 24rpx;
  font-weight: 600;
  flex-shrink: 0;

  &.disabled {
    background: #f1f5f9;
    color: #94a3b8;
  }
}

.agree-row {
  display: flex;
  align-items: center;
  gap: 14rpx;
  margin: 24rpx 0 32rpx;
}

.check-box {
  width: 34rpx;
  height: 34rpx;
  border-radius: 8rpx;
  border: 2rpx solid #cbd5e1;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;

  &.checked {
    background: #00acac;
    border-color: #00acac;
  }
}

.agree-text {
  font-size: 22rpx;
  color: #64748b;
}

.submit-btn {
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
