import { http } from '@/utils/request'

export interface RefundRecord {
  id: number
  orderId: number
  orderSn?: string
  type: string
  amount: number
  status: string
  statusText?: string
  remark?: string
  images?: string
  createTime?: string
  updateTime?: string
  storeInfo?: { name?: string; address?: string; phone?: string }
  orderInfo?: any
}

export function getRefundList(params: { status?: string; page?: number } = {}) {
  return http.get<{ content: RefundRecord[] }>('clientApi/refund/list', {
    page: params.page || 1,
    status: params.status || ''
  })
}

export function submitRefund(data: {
  orderId: number
  type: 'return' | 'exchange'
  remark: string
  images?: string
}) {
  return http.post<{ refundInfo: RefundRecord }>('clientApi/refund/submit', data, { showLoading: true })
}

export function getRefundDetail(refundId: number) {
  return http.get<RefundRecord>('clientApi/refund/detail', { refundId })
}

export function submitRefundDelivery(data: {
  refundId: number
  expressCompany: string
  expressNo: string
}) {
  return http.post('clientApi/refund/delivery', data, { showLoading: true })
}
