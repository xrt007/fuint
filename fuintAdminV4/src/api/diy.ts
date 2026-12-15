import { request } from '@/utils/request'

export interface DiyComponentMeta {
  id: number
  componentType: string
  componentName: string
  category: 'BASIC' | 'MARKETING' | 'BUSINESS'
  iconName: string
  defaultPropsJson: string
  propSchemaJson: string
  maxCountPerPage: number
}

export interface DiyPageTemplate {
  id?: number
  pageCode: string
  pageName: string
  pageType: 'HOME' | 'TOPIC' | 'GIFTCARD'
  publishedVerId?: number
  draftSchemaJson: string
  isDefault?: number
  status?: number
  updateTime?: string
}

export interface DiyPageVersion {
  id: number
  pageId: number
  versionNo: number
  schemaJson: string
  changeLog: string
  publishBy: string
  publishTime: string
}

export const diyApi = {
  listComponentMetas: () =>
    request<DiyComponentMeta[]>({ url: '/backendApi/diy/component/meta-list', method: 'GET' }),
  listPages: (params: Record<string, any>) =>
    request<{ records: DiyPageTemplate[]; total: number }>({ url: '/backendApi/diy/page/list', method: 'GET', params }),
  createPage: (data: Partial<DiyPageTemplate>) =>
    request<DiyPageTemplate>({ url: '/backendApi/diy/page/create', method: 'POST', data }),
  getDetail: (id: number) =>
    request<DiyPageTemplate>({ url: `/backendApi/diy/page/detail/${id}`, method: 'GET' }),
  saveDraft: (data: { id: number; pageName?: string; draftSchemaJson: string }) =>
    request<DiyPageTemplate>({ url: '/backendApi/diy/page/save-draft', method: 'PUT', data }),
  publishPage: (id: number, changeLog?: string) =>
    request<DiyPageVersion>({ url: `/backendApi/diy/page/publish/${id}`, method: 'POST', data: { changeLog } }),
  listVersions: (id: number) =>
    request<DiyPageVersion[]>({ url: `/backendApi/diy/page/versions/${id}`, method: 'GET' }),
  rollbackVersion: (pageId: number, versionId: number) =>
    request<DiyPageTemplate>({ url: '/backendApi/diy/page/rollback', method: 'POST', data: { pageId, versionId } }),
  clonePage: (id: number, pageName?: string) =>
    request<DiyPageTemplate>({ url: `/backendApi/diy/page/clone/${id}`, method: 'POST', data: { pageName } }),
  listBindings: (pageId?: number) =>
    request<any[]>({ url: '/backendApi/diy/binding/list', method: 'GET', params: { pageId } }),
  saveBinding: (data: Record<string, any>) =>
    request<any>({ url: '/backendApi/diy/binding/save', method: 'POST', data }),
  createPreviewQrcode: (id: number) =>
    request<{ previewToken: string; miniappPath: string; expireMinutes: number }>({
      url: `/backendApi/diy/page/preview-qrcode/${id}`,
      method: 'POST'
    })
}
