import request from '@/utils/request'

export const giftCardInfo = (params) => {
  return request.get("merchantApi/tz/giftCard/info", params)
}

export const giftCardSimpleCenterInfo = (params) => {
  return request.get("merchantApi/tz/giftCard/simpleCenterInfo", params)
}
export const giftCardShopCenterInfo = (params) => {
  return request.get("merchantApi/tz/giftCard/shop/centerInfo", params)
}

export const giftCardOfflineSubmitOrder = (data) => {
  return request.post("merchantApi/tz/giftCard/offline/submitOrder", data)
}

export const giftCardGiftCardUseRecordPage = (data) => {
  return request.get("merchantApi/tz/giftCardUseRecord/page", data)
}

export const giftCardGiftCardUseRecordGet = (data) => {
  return request.get("merchantApi/tz/giftCardUseRecord/get", data)
}
