import { http } from '@/utils/request'
import type { AddressItem } from '@/types/api'

export function getAddressList() {
  return http.get<{ list: AddressItem[] }>('clientApi/address/list')
}

export function getAddressDetail(addressId: number) {
  return http.get<{ address: AddressItem }>('clientApi/address/detail', { addressId })
}

export function saveAddress(data: AddressItem & { status?: string }) {
  return http.post('clientApi/address/save', data, { showLoading: true })
}

export function getRegionTree() {
  return http.get<{ list: any[] }>('clientApi/region/tree')
}
