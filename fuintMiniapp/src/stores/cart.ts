import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { CartItem } from '@/types/api'
import * as CartApi from '@/api/cart'

export const useCartStore = defineStore('cart', () => {
  const list = ref<CartItem[]>([])
  const totalNum = ref<number>(0)
  const totalPrice = ref<number>(0)

  async function refreshCart() {
    try {
      const res = await CartApi.getCartList({})
      if (res.data) {
        list.value = (res.data.list || []).map((item) => ({ ...item, checked: true }))
        totalNum.value = Number(res.data.totalNum || 0)
        totalPrice.value = Number(res.data.totalPrice || 0)
        syncTabBadge()
      }
    } catch {
      // 未登录或空购物车
      list.value = []
      totalNum.value = 0
      totalPrice.value = 0
    }
  }

  function syncTabBadge() {
    if (totalNum.value > 0) {
      uni.setTabBarBadge({
        index: 1,
        text: totalNum.value > 99 ? '99+' : String(totalNum.value)
      }).catch?.(() => {})
    } else {
      uni.removeTabBarBadge({ index: 1 }).catch?.(() => {})
    }
  }

  async function updateCart(goodsId: number, action: '+' | '-', skuId = 0, buyNum = 1) {
    await CartApi.saveCartItem({ goodsId, skuId, buyNum, action })
    await refreshCart()
  }

  async function removeCartItems(cartIds: number[]) {
    if (!cartIds.length) return
    await CartApi.clearCart(cartIds.join(','))
    await refreshCart()
  }

  return {
    list,
    totalNum,
    totalPrice,
    refreshCart,
    updateCart,
    removeCartItems,
    syncTabBadge
  }
})
