import { http } from '@/utils/request'
import type { CartSummaryResponse } from '@/types/api'

export function getCartList(data: Record<string, any> = {}) {
  return http.post<CartSummaryResponse>('clientApi/cart/list', data, { showError: false })
}

export function saveCartItem(data: {
  goodsId: number
  skuId?: number
  buyNum?: number
  action?: '+' | '-' | 'del'
  cartId?: number
}) {
  return http.post('clientApi/cart/save', data)
}

export function clearCart(cartIds?: string) {
  return http.post('clientApi/cart/clear', cartIds ? { cartId: cartIds } : {})
}
