import { request } from '@/utils/request'

export interface SkinThemeRecord {
  id?: number
  merchantId?: number
  skinCode: string
  skinName: string
  category: string
  mode: 'light' | 'dark'
  previewCover?: string
  skinConfigJson: string
  configSha256?: string
  version: string
  allowUserSelect: number
  isBuiltin?: number
  status: number
  sortOrder?: number
}

export interface SkinBindingRule {
  id?: number
  merchantId?: number
  storeId: number
  scopeType: 'PLATFORM' | 'MERCHANT' | 'STORE' | 'SCHEDULE'
  skinId: number
  bindDiyPageId?: number | null
  allowUserSwitch: number
  startTime?: string | null
  endTime?: string | null
  priority: number
  status: number
  remark?: string
}

export const skinApi = {
  pageThemes: (params: Record<string, any>) =>
    request<{ records: SkinThemeRecord[]; total: number }>({ url: '/backendApi/skin/theme/page', method: 'GET', params }),
  createTheme: (data: SkinThemeRecord) =>
    request<SkinThemeRecord>({ url: '/backendApi/skin/theme/create', method: 'POST', data }),
  updateTheme: (data: SkinThemeRecord) =>
    request<SkinThemeRecord>({ url: '/backendApi/skin/theme/update', method: 'PUT', data }),
  publishTheme: (id: number) =>
    request<SkinThemeRecord>({ url: `/backendApi/skin/theme/publish/${id}`, method: 'POST' }),
  cloneTheme: (id: number, skinName?: string) =>
    request<SkinThemeRecord>({ url: `/backendApi/skin/theme/clone/${id}`, method: 'POST', data: { skinName } }),
  importSkin: (skinConfigJson: string) =>
    request<SkinThemeRecord>({ url: '/backendApi/skin/theme/import', method: 'POST', data: { skinConfigJson } }),
  exportSkinUrl: (id: number) => `/backendApi/skin/theme/export/${id}`,
  listRules: () => request<SkinBindingRule[]>({ url: '/backendApi/skin/rule/list', method: 'GET' }),
  saveRule: (data: SkinBindingRule) =>
    request<SkinBindingRule>({ url: '/backendApi/skin/rule/save', method: 'POST', data })
}
