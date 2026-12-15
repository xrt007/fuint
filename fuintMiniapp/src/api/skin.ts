import { http } from '@/utils/request'

export interface SkinPackConfig {
  schemaVersion?: string
  skinCode: string
  skinName: string
  mode: 'light' | 'dark'
  version?: string
  tokens: Record<string, string>
  navigationBar?: {
    frontColor: '#ffffff' | '#000000'
    backgroundColor: string
  }
  assets?: {
    homeHeaderBg?: string
    memberCardBg?: string
    giftCardBannerBg?: string
    emptyStateImg?: string
  }
  tabBar?: {
    bgColor: string
    borderColor: string
    textColor: string
    selectedColor: string
    floatingCenter?: boolean
    items: Array<{
      pagePath: string
      text: string
      icon: string
      selectedIcon: string
    }>
  }
  diyOverride?: {
    bindHomePageId?: number
    sectionTitleStyle?: string
  }
}

export interface ActiveSkinPayload {
  skinId: number
  skinCode: string
  skinName: string
  mode: 'light' | 'dark'
  version: string
  etag?: string
  resolvedSource: string
  allowUserSwitch: boolean
  bindDiyPageId?: number | null
  config: SkinPackConfig
}

export function getActiveSkin(params?: { merchantId?: number; storeId?: number }) {
  return http.get<ActiveSkinPayload>('clientApi/skin/active', params, { showError: false })
}

export function getAvailableSkins(params?: { merchantId?: number }) {
  return http.get<Array<{ id: number; skinCode: string; skinName: string; category: string; mode: string; config: SkinPackConfig }>>(
    'clientApi/skin/available',
    params,
    { showError: false }
  )
}

export function saveUserSkinPref(skinId: number) {
  return http.post<ActiveSkinPayload>('clientApi/skin/user-pref', { skinId })
}
