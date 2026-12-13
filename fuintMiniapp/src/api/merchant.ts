import { http } from '@/utils/request'

export interface MerchantDashboard {
  confirmInfo?: {
    realName?: string
    storeInfo?: { id: number; name: string }
    merchantInfo?: { id: number; name: string }
  }
  payMoney?: number
  userCount?: number
  todayUser?: number
  orderCount?: number
  confirmCount?: number
}

export function getMerchantInfo() {
  return http.get<MerchantDashboard>('merchantApi/merchant/info', undefined, { showLoading: true })
}

export function doConfirmCoupon(data: { code: string; amount?: number | string; remark?: string }) {
  return http.post('clientApi/confirm/doConfirm', data, { showLoading: true })
}

export function getMerchantMemberList(params: { keyword?: string; dataType?: string; page?: number; pageSize?: number } = {}) {
  return http.get<{ content: any[] }>('merchantApi/member/list', params)
}

export function getMerchantOrderList(params: { dataType?: string; orderSn?: string; page?: number; pageSize?: number } = {}) {
  return http.get<{ content: any[] }>('merchantApi/order/list', params)
}
