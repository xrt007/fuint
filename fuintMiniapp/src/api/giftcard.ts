import { http } from '@/utils/request'

export interface GiftCardCenterStats {
  shopName?: string
  shopData?: {
    allCountToday?: number
    payedToday?: number
    payedMoneyToday?: number
  }
  giftCardData?: {
    allCountToday?: number
    unCountedToday?: number
    countedToday?: number
    settledToday?: number
    allCountMoneyToday?: number
    unCountedMoneyToday?: number
    countedMoneyToday?: number
    settledMoneyToday?: number
  }
  allCountToday?: number
  payedToday?: number
  payedMoneyToday?: number
  unCountedToday?: number
  countedToday?: number
  settledToday?: number
  allCountMoneyToday?: number
  unCountedMoneyToday?: number
  countedMoneyToday?: number
  settledMoneyToday?: number
}

export interface GiftCardInfoVo {
  id?: number
  cardNo: string
  giftCardType?: number
  leftAmount: number
  limit?: number
  realName?: string
  idCard?: string
  bindMobile?: string
}

export interface GiftCardUseRecord {
  giftCardUseRecordId?: number
  id?: number
  orderNumber?: string
  amount: number
  type: number
  status: number
  settlementStatus: number
  createTime?: string
  shop?: { name?: string }
  giftCard?: { cardNo?: string }
}

export function getGiftCardShopCenter() {
  return http.get<GiftCardCenterStats>('merchantApi/tz/giftCard/shop/centerInfo')
}

export function getGiftCardInfo(params: { sn: string }) {
  return http.get<GiftCardInfoVo>('merchantApi/tz/giftCard/info', params)
}

export function submitGiftCardOfflineOrder(data: {
  sn: string
  totalMoney: number | string
  cardPass?: string
  validateCode?: string
}) {
  return http.post<any>('merchantApi/tz/giftCard/offline/submitOrder', data, { showLoading: true })
}

export function getGiftCardUseRecordPage(params: {
  pageNo?: number
  pageSize?: number
  settlementStatus?: number
}) {
  return http.get<{ list?: GiftCardUseRecord[]; records?: GiftCardUseRecord[]; total?: number }>(
    'merchantApi/tz/giftCardUseRecord/page',
    params
  )
}

export function getGiftCardUseRecordDetail(id: number) {
  return http.get<GiftCardUseRecord>('merchantApi/tz/giftCardUseRecord/get', { id })
}
