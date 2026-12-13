import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { StoreInfo } from '@/types/api'
import * as SystemApi from '@/api/system'
import * as UserApi from '@/api/user'

export const useStoreStore = defineStore('store', () => {
  const storeInfo = ref<StoreInfo | null>(null)
  const merchantNo = ref<string>(
    String(uni.getStorageSync('merchantNo') || import.meta.env.VITE_MERCHANT_NO || '10001')
  )
  const storeId = ref<number>(Number(uni.getStorageSync('storeId') || 0))
  const needRefreshHome = ref<boolean>(false)

  async function initStoreContext() {
    await fetchStoreInfo()
    // #ifdef MP-WEIXIN
    uni.getLocation({
      type: 'gcj02',
      success: (res) => {
        uni.setStorageSync('latitude', String(res.latitude))
        uni.setStorageSync('longitude', String(res.longitude))
        fetchStoreInfo()
      }
    })
    // #endif
  }

  async function fetchStoreInfo() {
    try {
      const res = await SystemApi.getSystemConfig()
      if (res.data?.storeInfo) {
        storeInfo.value = res.data.storeInfo
        storeId.value = res.data.storeInfo.id
        uni.setStorageSync('storeId', res.data.storeInfo.id)
        if (res.data.storeInfo.merchantNo) {
          merchantNo.value = res.data.storeInfo.merchantNo
          uni.setStorageSync('merchantNo', res.data.storeInfo.merchantNo)
        }
      }
    } catch {
      // ignore
    }
  }

  async function switchStore(target: StoreInfo) {
    storeInfo.value = target
    storeId.value = target.id
    uni.setStorageSync('storeId', target.id)
    if (target.merchantNo) {
      merchantNo.value = target.merchantNo
      uni.setStorageSync('merchantNo', target.merchantNo)
    }
    needRefreshHome.value = true
    await UserApi.setDefaultStore(target.id).catch(() => {})
  }

  return {
    storeInfo,
    merchantNo,
    storeId,
    needRefreshHome,
    initStoreContext,
    fetchStoreInfo,
    switchStore
  }
})
