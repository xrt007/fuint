import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import { getActiveSkin, saveUserSkinPref, type ActiveSkinPayload, type SkinPackConfig } from '@/api/skin'

const STORAGE_KEY = 'FUINT_ACTIVE_SKIN_V2'

const BUILTIN_FALLBACK: ActiveSkinPayload = {
  skinId: 1,
  skinCode: 'xingchuang-teal',
  skinName: '兴创青绿（默认）',
  mode: 'light',
  version: '2.0.0',
  resolvedSource: 'BUILTIN_LOCAL',
  allowUserSwitch: true,
  config: {
    schemaVersion: '1.0.0',
    skinCode: 'xingchuang-teal',
    skinName: '兴创青绿（默认）',
    mode: 'light',
    tokens: {
      '--brand-primary': '#0F766E',
      '--brand-primary-light': '#CCFBF1',
      '--brand-primary-dark': '#115E59',
      '--brand-accent': '#14B8A6',
      '--brand-gradient': 'linear-gradient(135deg, #0F766E 0%, #14B8A6 100%)',
      '--bg-page': '#F8FAFC',
      '--bg-card': '#FFFFFF',
      '--bg-elevated': '#F1F5F9',
      '--text-primary': '#0F172A',
      '--text-secondary': '#64748B',
      '--text-inverse': '#FFFFFF',
      '--border-color': '#E2E8F0',
      '--radius-sm': '8px',
      '--radius-md': '12px',
      '--radius-lg': '18px',
      '--shadow-card': '0 6px 20px rgba(15,118,110,0.08)',
      '--wot-color-theme': '#0F766E'
    },
    navigationBar: {
      frontColor: '#ffffff',
      backgroundColor: '#0F766E'
    },
    tabBar: {
      bgColor: '#FFFFFF',
      borderColor: '#E2E8F0',
      textColor: '#64748B',
      selectedColor: '#0F766E',
      floatingCenter: false,
      items: [
        { pagePath: '/pages/index/index', text: '首页', icon: 'home', selectedIcon: 'home' },
        { pagePath: '/pages/category/index', text: '微店', icon: 'app', selectedIcon: 'app' },
        { pagePath: '/subPackages/merchant/giftcard-center', text: '礼品卡', icon: 'gift', selectedIcon: 'gift' },
        { pagePath: '/pages/user/index', text: '我的', icon: 'user', selectedIcon: 'user' }
      ]
    }
  }
}

export const useThemeStore = defineStore('miniappTheme', () => {
  const activeSkin = ref<ActiveSkinPayload>(loadCachedSkin())

  function loadCachedSkin(): ActiveSkinPayload {
    try {
      const raw = uni.getStorageSync(STORAGE_KEY)
      if (raw && typeof raw === 'object' && raw.config?.tokens) {
        return raw as ActiveSkinPayload
      }
    } catch {
      // ignore storage failure
    }
    return BUILTIN_FALLBACK
  }

  const tokens = computed<Record<string, string>>(() => activeSkin.value?.config?.tokens || BUILTIN_FALLBACK.config.tokens)

  const themeCssStyle = computed<string>(() => {
    const map = tokens.value
    return Object.entries(map)
      .map(([k, v]) => `${k}:${v}`)
      .join(';')
  })

  const tabBarConfig = computed(() => activeSkin.value?.config?.tabBar || BUILTIN_FALLBACK.config.tabBar!)

  function applyNavigationBar() {
    const nav = activeSkin.value?.config?.navigationBar
    if (nav) {
      try {
        uni.setNavigationBarColor({
          frontColor: nav.frontColor === '#000000' ? '#000000' : '#ffffff',
          backgroundColor: nav.backgroundColor || '#0F766E'
        })
      } catch {
        // non-page context ignore
      }
    }
    const tb = activeSkin.value?.config?.tabBar
    if (tb) {
      try {
        uni.setTabBarStyle({
          color: tb.textColor || '#64748B',
          selectedColor: tb.selectedColor || '#0F766E',
          backgroundColor: tb.bgColor || '#FFFFFF'
        })
      } catch {
        // non-tabbar page ignore
      }
    }
  }

  function applySkinPayload(payload: ActiveSkinPayload) {
    if (!payload?.config?.tokens) return
    activeSkin.value = payload
    try {
      uni.setStorageSync(STORAGE_KEY, payload)
    } catch {
      // ignore
    }
    applyNavigationBar()
  }

  async function syncActiveSkin(storeId?: number) {
    try {
      const res = await getActiveSkin(storeId ? { storeId } : undefined)
      const data = res?.data
      if (data && data.config?.tokens) {
        applySkinPayload(data)
      }
    } catch {
      // fallback silently to cached/builtin skin
    }
  }

  async function switchUserSkin(skinId: number, previewConfig?: SkinPackConfig) {
    if (previewConfig) {
      applySkinPayload({
        ...activeSkin.value,
        skinId,
        skinCode: previewConfig.skinCode,
        skinName: previewConfig.skinName,
        mode: previewConfig.mode,
        config: previewConfig
      })
    }
    const res = await saveUserSkinPref(skinId)
    const updated = res?.data
    if (updated?.config?.tokens) {
      applySkinPayload(updated)
    }
  }

  return {
    activeSkin,
    tokens,
    themeCssStyle,
    tabBarConfig,
    applyNavigationBar,
    applySkinPayload,
    syncActiveSkin,
    switchUserSkin
  }
})
