import { http } from '@/utils/request'

export interface SettlementSubmitPayload {
  type: 'goods' | 'payment' | 'recharge' | 'prestore' | 'member'
  cartIds?: string
  goodsId?: number
  skuId?: number
  buyNum?: number
  couponId?: number
  usePoint?: number
  orderMode?: 'express' | 'oneself'
  payType?: string
  payAmount?: number | string
  targetId?: number
  remark?: string
  storeId?: number
}

export function submitSettlement(data: SettlementSubmitPayload) {
  return http.post<{
    orderInfo: { id: number; orderSn: string; payAmount: number }
    payment?: Record<string, any>
  }>('clientApi/settlement/submit', data, { showLoading: true })
}

export function doPayOrder(data: { orderId: number; payType?: string }) {
  return http.get<{
    orderInfo?: any
    payment?: Record<string, any>
  }>('clientApi/pay/doPay', data, { showLoading: true })
}
