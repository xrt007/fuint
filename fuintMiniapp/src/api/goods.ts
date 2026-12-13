import { http } from '@/utils/request'
import type { GoodsCate, GoodsItem, PageResult } from '@/types/api'

export function getGoodsCateList() {
  return http.get<GoodsCate[]>('clientApi/goodsApi/cateList')
}

export function getGoodsList(params: {
  cateId?: number
  page?: number
  pageSize?: number
  name?: string
  sortType?: string
  sortPrice?: number
} = {}) {
  return http.get<GoodsItem[] | PageResult<GoodsItem>>('clientApi/goodsApi/list', params)
}

export function searchGoods(data: {
  name?: string
  cateId?: number
  page?: number
  pageSize?: number
  sortType?: string
  sortPrice?: number
}) {
  return http.post<PageResult<GoodsItem> | GoodsItem[]>('clientApi/goodsApi/search', data)
}

export function getGoodsDetail(goodsId: number) {
  return http.post<GoodsItem>('clientApi/goodsApi/detail', { goodsId })
}
