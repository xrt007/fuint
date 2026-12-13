import { http } from '@/utils/request'
import type { CouponItem, PageResult, UserCouponItem } from '@/types/api'

export function getCouponCenterList(data: { type?: string; page?: number; pageSize?: number; needPoint?: string } = {}) {
  return http.post<PageResult<CouponItem>>('clientApi/coupon/list', data)
}

export function receiveCoupon(data: { couponId?: number; receiveCode?: string }) {
  return http.post('clientApi/coupon/receive', data, { showLoading: true })
}

export function getCouponDetail(couponId: number) {
  return http.post<CouponItem>('clientApi/coupon/detail', { couponId })
}

export function getMyCouponList(data: { type?: string; status?: string; page?: number; pageSize?: number } = {}) {
  return http.post<PageResult<UserCouponItem>>('clientApi/myCoupon/list', data)
}

export function getMyCouponDetail(userCouponId: number) {
  return http.get<UserCouponItem>('clientApi/userCouponApi/detail', { userCouponId })
}

export function removeMyCoupon(userCouponId: number) {
  return http.post('clientApi/myCoupon/remove', { userCouponId }, { showLoading: true })
}
