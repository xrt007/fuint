import { http } from '@/utils/request'

export interface ArticleItem {
  id: number
  title: string
  brief?: string
  image?: string
  description?: string
  clickNum?: number
  createTime?: string
}

export interface GiveLogItem {
  id: number
  couponNames?: string
  userMobile?: string
  mobile?: string
  money?: number
  num?: number
  createTime?: string
  status?: string
  note?: string
}

export function getShareList(data: { page?: number; pageSize?: number } = {}) {
  return http.post<{ content?: any[]; list?: any[]; totalCount?: number }>('clientApi/share/list', data)
}

export function getShareMiniAppLink(data: Record<string, any> = {}) {
  return http.post<{ link?: string; qrCode?: string }>('clientApi/share/getMiniAppLink', data)
}

export function getGiveLogList(data: { type?: string; page?: number; pageSize?: number } = {}) {
  return http.post<{ content: GiveLogItem[] }>('clientApi/give/giveLog', data)
}

export function doGiveCoupon(data: {
  couponId: string | number
  mobile: string
  note?: string
  message?: string
}) {
  return http.post('clientApi/give/doGive', data, { showLoading: true })
}

export function getArticleList(data: { title?: string; page?: number; pageSize?: number } = {}) {
  return http.post<{ content: ArticleItem[] }>('clientApi/article/list', data)
}

export function getArticleDetail(articleId: number) {
  return http.post<{ articleInfo?: ArticleItem } & Partial<ArticleItem>>('clientApi/article/detail', {
    articleId
  })
}
