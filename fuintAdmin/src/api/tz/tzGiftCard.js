/* * Copyright 2019-2020 YunChaoq */
// import request from '@/utils/request'
import base from '@/api/base'
import request from '@/utils/request'

const preUrl = '/tz/giftCard'

// 有分页
const pageUrl = preUrl + '/page'
export function page(params) {
  return base.page(pageUrl, params)
}

export const pageGiftCard = page

const pageSimpleUrl = preUrl + '/page-simple'
export function pageSimple(params, config = {}) {
  return base.page(pageSimpleUrl, params, config)
}

export const pageGiftCardSimple = pageSimple

// 没有分页
const listUrl = preUrl + '/list'
export function list(params) {
  return base.list(listUrl, params)
}
export const listGiftCard = list

const listSimpleUrl = preUrl + '/list-simple'
export function listSimple(params) {
  return base.list(listSimpleUrl, params)
}
export const listGiftCardSimple = listSimple

// 预留统计接口
const staticUrl = preUrl + '/staticData'
export function staticData(params) {
  return request({
    method: 'post',
    params,
    url: staticUrl
  })
}
export const staticDataGiftCard = staticData

const infoUrl = preUrl + '/get'
export function info(params) {
  return base.infoParams(infoUrl, params)
}
export const infoGiftCard = info

const addUrl = preUrl + '/create'
export function add(data) {
  return base.add(addUrl, data)
}
export const addGiftCard = add

const delUrl = preUrl + '/delete'
export function del(ids) {
  return base.del(delUrl, ids)
}
export const deleteGiftCard = del

const editUrl = preUrl + '/update'
export function edit(data) {
  // data.giftCardId
  return base.edit(editUrl, data)
}
export const editGiftCard = edit

const editStatusUrl = preUrl + '/update-status'
export function editStatus(data) {
  // data.giftCardId
  return base.edit(editStatusUrl, data)
}
export const editStatusGiftCard = editStatus

// 导出
// const downloadUrl = preUrl + '/export-excel'
const downloadUrl = preUrl + '/exportData'
export function download(data) {
  return base.download(downloadUrl, data)
}
export const downloadGiftCard = download

// 下载导入模板
const importTemplateUrl = preUrl + '/importTemplate'
export function importTemplate(params) {
  return base.importTemplate(importTemplateUrl, params)
}
export const importTemplateGiftCard = importTemplate

// 导入数据
const importDataUrl = preUrl + '/importData'
export function importData(data) {
  return base.importData(importDataUrl, data)
}
export const importDataGiftCard = importData
export function bindUserGiftCard(data) {
  return request({
    method: 'post',
    data,
    url: preUrl + '/bindUser'
  })
}
export function enableBatchGiftCard(data) {
  return request({
    method: 'put',
    data,
    url: preUrl + '/enableBatch'
  })
}

export function enableGiftCard(data) {
  return request({
    method: 'put',
    data,
    url: preUrl + '/enable'
  })
}
export function settingGiftCard(params) {
  return request({
    method: 'get',
    params,
    url: preUrl + '/settingGiftCard'
  })
}

export function deleteBatchGiftCard(data) {
  return request({
    method: 'delete',
    data,
    url: preUrl + '/deleteBatch'
  })
}

export function batchSetGroupGiftCard(data) {
  return request({
    method: 'put',
    data,
    url: preUrl + '/batchSetGroup'
  })
}

export function exportDataGiftCard(params) {
  return base.downloadFile(preUrl + '/exportData', params, null, 'post')
}

export function qrCodeCreateExcelGiftCard(params) {
  return base.downloadFile(preUrl + '/qrCodeCreateExcel', params, null, 'post')
}

export function doSetStoreManagerGiftCard(data) {
  return request({
    method: 'post',
    data,
    url: preUrl + '/doSetStoreManager'
  })
}
export function doSetSellManagerGiftCard(data) {
  return request({
    method: 'post',
    data,
    url: preUrl + '/doSetSellManager'
  })
}
export function doSellManagerSetOpenedGiftCard(data) {
  return request({
    method: 'post',
    data,
    url: preUrl + '/doSellManagerSetOpened'
  })
}

export function batchSetShopPropsGiftCard(data) {
  return request({
    method: 'put',
    data,
    url: preUrl + '/batchSetShopProps'
  })
}

export default {
  page,
  list,
  pageSimple,
  listSimple,
  staticData,
  info,
  add,
  del,
  edit,
  editStatus,
  download,
  importData,
  importTemplate,
  url: {
    pageUrl,
    listUrl,
    staticUrl,
    infoUrl,
    addUrl,
    delUrl,
    editUrl,
    downloadUrl,
    importTemplateUrl,
    importDataUrl
  }
}
