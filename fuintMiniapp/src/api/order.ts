import { http } from '@/utils/request'
import type { OrderItem, PageResult } from '@/types/api'

export function getOrderTodoCounts() {
  return http.get<{
    toPay: number
    paid: number
    delivered: number
    refund?: number
    [key: string]: number | undefined
  }>('clientApi/order/todoCounts', undefined, { showError: false })
}

export function getOrderList(params: { dataType?: string; page?: number; pageSize?: number }) {
  return http.get<PageResult<OrderItem>>('clientApi/order/list', params)
}

export function getOrderDetail(orderId: number) {
  return http.get<OrderItem>('clientApi/order/detail', { orderId })
}

export function cancelOrder(orderId: number) {
  return http.get('clientApi/order/cancel', { orderId }, { showLoading: true })
}

export function receiptOrder(orderId: number) {
  return http.get('clientApi/order/receipt', { orderId }, { showLoading: true })
}
