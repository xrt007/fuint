import { http } from '@/utils/request'
import type { StoreInfo } from '@/types/api'

export function getSystemConfig() {
  return http.get<{
    storeInfo: StoreInfo | null
    payTypeList?: Array<{ key: string; name: string }>
    isClose?: string
    [key: string]: any
  }>('clientApi/system/config', undefined, { showError: false })
}

export function getStoreList(keyword = '') {
  return http.post<StoreInfo[]>('clientApi/store/list', { keyword })
}

export function getStoreDetail(storeId: number) {
  return http.post<StoreInfo>('clientApi/store/detail', { storeId })
}
