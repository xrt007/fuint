export interface ResponseObject<T = any> {
  code: number
  message: string
  data: T
}

export interface PageResult<T = any> {
  content: T[]
  currentPage?: number
  pageSize?: number
  totalElements?: number
  totalPages?: number
}

export interface StoreInfo {
  id: number
  merchantId?: number
  merchantNo?: string
  name: string
  logo?: string
  contact?: string
  phone?: string
  address?: string
  hours?: string
  latitude?: string
  longitude?: string
  distance?: number
  isDefault?: string
}

export interface BannerItem {
  id: number
  title?: string
  image: string
  url?: string
  description?: string
}

export interface GoodsSpecValue {
  specValueId: number
  specValue: string
}

export interface GoodsSpecGroup {
  specId: number
  name: string
  valueList: GoodsSpecValue[]
}

export interface GoodsSku {
  id: number
  skuNo?: string
  specIds: string
  logo?: string
  price: number
  linePrice?: number
  stock: number
  weight?: number
}

export interface GoodsItem {
  id: number
  name: string
  cateId?: number
  goodsNo?: string
  type?: string
  logo: string
  images?: string[]
  price: number
  linePrice?: number
  stock: number
  initSale?: number
  salePoint?: string
  sellingPoint?: string
  isSingleSpec?: 'Y' | 'N'
  buyNum?: number
  description?: string
  specList?: GoodsSpecGroup[]
  skuList?: GoodsSku[]
}

export interface GoodsCate {
  cateId: number
  name: string
  logo?: string
  total?: number
  goodsList: GoodsItem[]
}

export interface CartSpec {
  specName: string
  specValue: string
}

export interface CartItem {
  id: number
  goodsId: number
  skuId: number
  num: number
  goodsInfo: GoodsItem
  specList?: CartSpec[]
  checked?: boolean
}

export interface CartSummaryResponse {
  list: CartItem[]
  totalNum: number
  totalPrice: number
  payPrice?: number
  deliveryFee?: number
  couponList?: UserCouponItem[]
  useCouponInfo?: UserCouponItem | null
  usePoint?: number
  usePointAmount?: number
  myPoint?: number
  discountAmount?: number
}

export interface UserInfoDto {
  id: number
  userNo?: string
  name?: string
  mobile?: string
  avatar?: string
  sex?: number
  birthday?: string
  gradeId?: string | number
  startTime?: string
  endTime?: string
  balance: number
  point: number
  status?: string
  isMerchant?: boolean
}

export interface UserGradeDto {
  id: number
  grade?: string
  name: string
  catchType?: string
  catchValue?: number
  validDay?: number
  discount?: number
  speedPoint?: number
  catchCondition?: string
  userPrivilege?: string
}

export interface UserAssetDto {
  coupon: number
  prestore: number
  timer: number
}

export interface CouponItem {
  id: number
  name: string
  type: 'C' | 'P' | 'T'
  amount?: number
  outRule?: string
  inRule?: string
  description?: string
  effectiveDate?: string
  beginTime?: string
  endTime?: string
  point?: number
  isReceive?: boolean
  image?: string
  total?: number
  gotNum?: number
  limitNum?: number
  useRule?: string
}

export interface UserCouponItem {
  id: number
  couponId?: number
  code?: string
  name: string
  type: 'C' | 'P' | 'T'
  amount?: number
  balance?: number
  status: string
  effectiveDate?: string
  description?: string
  image?: string
  tips?: string
  qrCode?: string
  confirmCount?: number
  useRule?: string
}

export interface AddressItem {
  id?: number
  name: string
  mobile: string
  provinceId?: number
  cityId?: number
  regionId?: number
  provinceName?: string
  cityName?: string
  regionName?: string
  detail: string
  isDefault?: 'Y' | 'N'
}

export interface OrderGoodsItem {
  id?: number
  goodsId: number
  skuId?: number
  name: string
  image?: string
  price: number
  num: number
  specList?: CartSpec[]
}

export interface OrderItem {
  id: number
  orderSn: string
  type: string
  typeName?: string
  orderMode?: string
  amount: number
  payAmount: number
  discount?: number
  deliveryFee?: number
  pointAmount?: number
  usePoint?: number
  status: string
  statusText?: string
  payStatus?: string
  payType?: string
  createTime: string
  payTime?: string
  remark?: string
  verifyCode?: string
  goods?: OrderGoodsItem[]
  address?: AddressItem
  storeInfo?: StoreInfo
  expressInfo?: {
    expressCompany?: string
    expressNo?: string
    expressTime?: string
  }
}

export interface BalanceLogItem {
  id: number
  amount: number
  description?: string
  createTime: string
  orderSn?: string
}

export interface PointLogItem {
  id: number
  amount: number
  description?: string
  createTime: string
}

export interface RechargeRuleItem {
  rechargeAmount: string | number
  giveAmount: string | number
}
