import { request } from '@/utils/request'

export interface ExchangeRule {
  id?: number
  ruleCode?: string
  ruleName: string
  direction: 'ONLINE_TO_OFFLINE' | 'OFFLINE_TO_ONLINE' | 'BIDIRECTIONAL'
  couponId: number
  couponType?: string
  couponQty: number
  giftCardGroupId: number
  giftCardFaceAmt: number
  giftCardQty: number
  amountCheckMode: 'STRICT_EQUAL' | 'MIN_THRESHOLD'
  requireCardPass: number
  auditAmountLimit: number
  auditCountLimit: number
  reverseHoursLimit: number
  status: number
}

export interface ExchangeOrder {
  id: number
  exchangeNo: string
  direction: string
  execMode: string
  memberUserId: number
  memberMobile: string
  sourceCount: number
  sourceTotalAmt: number
  targetCount: number
  targetTotalAmt: number
  orderStatus: string
  operatorName: string
  reverseDeadline?: string
  reversedTime?: string
  reverseReason?: string
  remark?: string
  createTime: string
}

export const exchangeApi = {
  pageRules: (params: Record<string, any>) =>
    request<{ records: ExchangeRule[]; total: number }>({ url: '/tz/giftCard/exchangeRule/page', method: 'GET', params }),
  saveRule: (data: ExchangeRule) =>
    request<ExchangeRule>({ url: '/tz/giftCard/exchangeRule/save', method: 'POST', data }),
  precheckSingle: (data: Record<string, any>) =>
    request<any>({ url: '/tz/giftCard/exchange/precheck', method: 'POST', data }),
  executeSingle: (data: Record<string, any>) =>
    request<ExchangeOrder>({ url: '/tz/giftCard/exchange/execute', method: 'POST', data }),
  batchPrecheck: (data: Record<string, any>) =>
    request<any>({ url: '/tz/giftCard/exchange/batch/precheck', method: 'POST', data }),
  batchSubmit: (data: Record<string, any>) =>
    request<any>({ url: '/tz/giftCard/exchange/batch/submit', method: 'POST', data }),
  batchTemplateUrl: () => '/tz/giftCard/exchange/batch/template',
  pageAudit: (params: Record<string, any>) =>
    request<{ records: ExchangeOrder[]; total: number }>({ url: '/tz/giftCard/exchange/audit/page', method: 'GET', params }),
  approveAudit: (exchangeNo: string, comment: string) =>
    request<ExchangeOrder>({ url: '/tz/giftCard/exchange/audit/approve', method: 'POST', data: { exchangeNo, comment } }),
  rejectAudit: (exchangeNo: string, comment: string) =>
    request<ExchangeOrder>({ url: '/tz/giftCard/exchange/audit/reject', method: 'POST', data: { exchangeNo, comment } }),
  reverseOrder: (exchangeNo: string, reason: string) =>
    request<ExchangeOrder>({ url: `/tz/giftCard/exchange/reverse/${exchangeNo}`, method: 'POST', data: { reason } }),
  queryLedger: (params: Record<string, any>) =>
    request<{ summary: any; page: { records: ExchangeOrder[]; total: number } }>({
      url: '/tz/giftCard/exchange/ledger/page',
      method: 'GET',
      params
    }),
  exportLedgerUrl: (params?: { direction?: string; orderStatus?: string }) => {
    const qs = new URLSearchParams()
    if (params?.direction) qs.set('direction', params.direction)
    if (params?.orderStatus) qs.set('orderStatus', params.orderStatus)
    return `/tz/giftCard/exchange/ledger/export?${qs.toString()}`
  }
}
