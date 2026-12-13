import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import type { UserAssetDto, UserGradeDto, UserInfoDto } from '@/types/api'
import * as AuthApi from '@/api/auth'
import * as UserApi from '@/api/user'
import {
  beginSilentAuthLock,
  endSilentAuthLock,
  MOBILE_KEY,
  TOKEN_KEY,
  USER_ID_KEY
} from '@/utils/request'
import { storage } from '@/utils/storage'

export const useAuthStore = defineStore('auth', () => {
  const token = ref<string>(storage.get<string>(TOKEN_KEY, ''))
  const userId = ref<number>(storage.get<number>(USER_ID_KEY, 0))
  const mobile = ref<string>(storage.get<string>(MOBILE_KEY, ''))
  const userInfo = ref<UserInfoDto | null>(null)
  const gradeInfo = ref<UserGradeDto | null>(null)
  const memberGrades = ref<UserGradeDto[]>([])
  const gradeEndTime = ref<string>('')
  const isMerchant = ref<boolean>(false)
  const assets = ref<UserAssetDto>({ coupon: 0, prestore: 0, timer: 0 })

  const isLogin = computed(() => Boolean(token.value && userId.value > 0))

  function setSession(payload: {
    token?: string
    userId?: number
    mobile?: string
    isMerchant?: boolean
  }) {
    const ttl = 30 * 86400
    if (payload.token) {
      token.value = payload.token
      storage.set(TOKEN_KEY, payload.token, ttl)
    }
    if (payload.userId) {
      userId.value = payload.userId
      storage.set(USER_ID_KEY, payload.userId, ttl)
    }
    if (payload.mobile) {
      mobile.value = payload.mobile
      storage.set(MOBILE_KEY, payload.mobile, ttl)
    }
    if (payload.isMerchant !== undefined) {
      isMerchant.value = Boolean(payload.isMerchant)
    }
  }

  function logout() {
    token.value = ''
    userId.value = 0
    mobile.value = ''
    userInfo.value = null
    gradeInfo.value = null
    isMerchant.value = false
    assets.value = { coupon: 0, prestore: 0, timer: 0 }
    storage.remove(TOKEN_KEY)
    storage.remove(USER_ID_KEY)
    storage.remove(MOBILE_KEY)
  }

  async function initSilentLogin() {
    // #ifdef MP-WEIXIN
    beginSilentAuthLock()
    try {
      const loginRes = await new Promise<UniApp.LoginRes>((resolve, reject) => {
        uni.login({ provider: 'weixin', success: resolve, fail: reject })
      })
      const shareId = uni.getStorageSync('shareId') || 0
      const res = await AuthApi.mpWxLogin({
        code: loginRes.code,
        shareId,
        userInfo: { type: 'base' }
      })
      if (res.data?.token) {
        setSession(res.data)
      }
    } catch {
      // 静默登录失败时降级为游客态，不阻塞首页浏览
    } finally {
      endSilentAuthLock()
    }
    // #endif
  }

  async function refreshProfile() {
    try {
      const [infoRes, assetRes] = await Promise.all([
        UserApi.getUserInfo(),
        isLogin.value ? UserApi.getUserAssets().catch(() => null) : Promise.resolve(null)
      ])
      if (infoRes.data) {
        userInfo.value = infoRes.data.userInfo || null
        gradeInfo.value = infoRes.data.gradeInfo || null
        memberGrades.value = infoRes.data.memberGrade || []
        gradeEndTime.value = infoRes.data.gradeEndTime || ''
        if (infoRes.data.isMerchant !== undefined) {
          isMerchant.value = Boolean(infoRes.data.isMerchant)
        }
        if (userInfo.value?.id) {
          userId.value = userInfo.value.id
        }
        if (userInfo.value?.mobile) {
          mobile.value = userInfo.value.mobile
        }
      }
      if (assetRes?.data?.asset) {
        assets.value = assetRes.data.asset
      }
    } catch {
      // ignore
    }
  }

  return {
    token,
    userId,
    mobile,
    userInfo,
    gradeInfo,
    memberGrades,
    gradeEndTime,
    isMerchant,
    assets,
    isLogin,
    setSession,
    logout,
    initSilentLogin,
    refreshProfile
  }
})
