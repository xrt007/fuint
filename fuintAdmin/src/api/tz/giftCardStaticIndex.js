import request from '@/utils/request'
import base from '@/api/base'

const preUrl = '/tz/giftCardUseRecord'

export function giftCardUseRecordDownloadStaticDataDateType(params) {
  return base.downloadFile('/tz/giftCardUseRecord/downloadStaticDataDateType', params, null, 'post')
}

export function giftCardUseRecordGetStaticDataDateType(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCardUseRecord/getStaticDataDateType'
  })
}

export function giftCardDownloadStaticDataDateType(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCard/downloadStaticDataDateType'
  })
}

export function giftCardGetStaticDataDateType(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCard/getStaticDataDateType'
  })
}

export function giftCardStaticData(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCard/staticData'
  })
}

export function giftCardStaticDataPutonStatus(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCard/staticDataPutonStatus'
  })
}

export function giftCardStaticDataGroups(params) {
  return request({
    method: 'post',
    params,
    url: '/tz/giftCard/staticDataGroups'
  })
}
