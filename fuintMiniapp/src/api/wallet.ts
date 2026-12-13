import { http } from '@/utils/request'
import type { BalanceLogItem, PageResult, PointLogItem, RechargeRuleItem } from '@/types/api'

export function getBalanceSetting() {
  return http.get<{
    planList: RechargeRuleItem[]
    remark?: string
    isOpen?: boolean
  }>('clientApi/balance/setting')
}

export function getBalanceLogList(params: { page?: number; pageSize?: number } = {}) {
  return http.get<PageResult<BalanceLogItem>>('clientApi/balance/list', params)
}

export function doBalanceRecharge(data: { rechargeAmount: number | string; customAmount?: number | string }) {
  return http.post<{
    orderInfo?: any
    payment?: Record<string, any>
  }>('clientApi/balance/doRecharge', data, { showLoading: true })
}

export function getPointsLogList(params: { page?: number; pageSize?: number } = {}) {
  return http.get<PageResult<PointLogItem>>('clientApi/points/list', params)
}

export function giftPoints(data: { mobile: string; amount: number; remark?: string }) {
  return http.post('clientApi/points/doGive', data, { showLoading: true })
}
