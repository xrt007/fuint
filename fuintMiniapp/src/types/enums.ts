export enum OrderStatus {
  CREATED = 'A',
  PAID = 'B',
  CANCEL = 'C',
  DELIVERY = 'D',
  DELIVERED = 'E',
  RECEIVED = 'F',
  DELETED = 'G',
  REFUND = 'H'
}

export const ORDER_STATUS_LABEL: Record<string, string> = {
  A: '待支付',
  B: '已支付',
  C: '已取消',
  D: '待发货',
  E: '待收货',
  F: '已完成',
  G: '已删除',
  H: '已退款'
}

export enum OrderMode {
  EXPRESS = 'express',
  ONESELF = 'oneself'
}

export enum PayType {
  JSAPI = 'JSAPI',
  BALANCE = 'BALANCE',
  CASH = 'CASH',
  MICROPAY = 'MICROPAY',
  ALISCAN = 'ALISCAN'
}

export enum CouponType {
  COUPON = 'C',
  PRESTORE = 'P',
  TIMER = 'T'
}

export const COUPON_TYPE_LABEL: Record<string, string> = {
  C: '优惠券',
  P: '储值卡',
  T: '计次卡'
}

export enum UserCouponStatus {
  UNUSED = 'A',
  USED = 'B',
  EXPIRED = 'C',
  DISABLED = 'D',
  UNSEND = 'E'
}

export const USER_COUPON_STATUS_LABEL: Record<string, string> = {
  A: '未使用',
  B: '已使用',
  C: '已过期',
  D: '不可用',
  E: '待领取'
}

export const BOOK_STATUS_LABEL: Record<string, string> = {
  A: '待审核',
  B: '预约成功',
  F: '未通过',
  C: '已取消',
  D: '已删除',
  E: '已完成'
}

export const REFUND_STATUS_LABEL: Record<string, string> = {
  A: '待审核',
  B: '已同意',
  C: '已拒绝',
  D: '已取消',
  E: '已完成'
}

export const REFUND_TYPE_LABEL: Record<string, string> = {
  return: '退货退款',
  exchange: '换货'
}

export const GIFTCARD_SETTLEMENT_LABEL: Record<number, string> = {
  0: '未入账',
  1: '待结算',
  2: '已结算'
}

export const GIFTCARD_CHANNEL_LABEL: Record<number, string> = {
  0: '线上订单',
  1: '小程序收银',
  2: '后台收银',
  3: '用户扫码'
}
