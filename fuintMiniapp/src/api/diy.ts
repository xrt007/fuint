import { http } from '@/utils/request'

export interface DiyActionLink {
  linkType?: 'PAGE' | 'TAB' | 'DIY_PAGE' | 'WEB' | 'PHONE'
  url?: string
  targetId?: string | number
}

export interface DiyBlock {
  id: string
  type: string
  visible?: boolean
  style?: {
    paddingX?: number
    marginTop?: number
    marginBottom?: number
    radius?: string
    followSkin?: boolean
  }
  props: Record<string, any>
}

export interface DiyRenderResponse {
  pageId: number
  pageCode: string
  pageName: string
  versionNo: number
  schema: {
    schemaVersion?: string
    pageType?: string
    pageConfig?: {
      title?: string
      navBarStyle?: string
      followSkin?: boolean
      bgColor?: string
    }
    components: DiyBlock[]
  }
  hydratedData: Record<string, any>
}

export function renderDiyPage(params?: {
  pageType?: string
  pageCode?: string
  storeId?: number
  skinId?: number
}) {
  return http.get<DiyRenderResponse>('clientApi/diy/page/render', params, { showError: false })
}

export function previewDiyPage(previewToken: string) {
  return http.get<DiyRenderResponse>('clientApi/diy/page/preview', { previewToken }, { showError: false })
}

export function hydrateDiyBlock(blockType: string, props?: Record<string, any>) {
  return http.post<{ blockType: string; data: any }>('clientApi/diy/block/hydrate', { blockType, props }, { showError: false })
}
