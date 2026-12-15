import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import { request } from '@/utils/request'

export interface AdminProfile {
  accountName: string
  realName?: string
  merchantId?: number
  storeId?: number
  roles: string[]
  permissions: string[]
  roleGiftCardManager?: boolean
}

export const useAuthStore = defineStore('adminAuth', () => {
  const token = ref<string>(localStorage.getItem('FUINT_ADMIN_TOKEN') || '')
  const profile = ref<AdminProfile | null>(
    JSON.parse(localStorage.getItem('FUINT_ADMIN_PROFILE') || 'null')
  )

  const isLoggedIn = computed(() => Boolean(token.value))
  // 严格继承礼品卡管理员隔离策略（如 giftcard_admin 仅显示左侧「礼品卡管理」二级菜单）
  const isGiftCardOnly = computed(() => {
    if (!profile.value) return false
    const name = (profile.value.accountName || '').toLowerCase()
    const roles = profile.value.roles || []
    if (roles.includes('admin') || name === 'admin') return false
    return Boolean(profile.value.roleGiftCardManager || name.includes('giftcard'))
  })

  async function login(payload: { username: string; password: string; captchaCode: string; uuid: string }) {
    const res = await request<{ token: string }>({
      url: '/backendApi/login/doLogin',
      method: 'POST',
      data: payload
    })
    token.value = res.token
    localStorage.setItem('FUINT_ADMIN_TOKEN', res.token)
    await fetchInfo()
  }

  async function fetchInfo() {
    const info = await request<any>({
      url: '/backendApi/login/getInfo',
      method: 'GET'
    })
    const acct = info?.accountInfo || info || {}
    profile.value = {
      accountName: acct.accountName || 'admin',
      realName: acct.realName || acct.accountName,
      merchantId: acct.merchantId || 0,
      storeId: acct.storeId || 0,
      roles: info?.roles || [],
      permissions: info?.permissions || [],
      roleGiftCardManager: Boolean(acct.roleGiftCardManager)
    }
    localStorage.setItem('FUINT_ADMIN_PROFILE', JSON.stringify(profile.value))
  }

  function logout() {
    token.value = ''
    profile.value = null
    localStorage.removeItem('FUINT_ADMIN_TOKEN')
    localStorage.removeItem('FUINT_ADMIN_PROFILE')
  }

  return { token, profile, isLoggedIn, isGiftCardOnly, login, fetchInfo, logout }
})
