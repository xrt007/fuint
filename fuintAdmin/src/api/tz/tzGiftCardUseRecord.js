/* * Copyright 2019-2020 YunChaoq */
import request from '@/utils/request'
import base from '@/api/base'

const preUrl = '/tz/giftCardUseRecord'

// 有分页
const pageUrl = preUrl + '/page'
export function page(params) {
  return base.page(pageUrl, params)
}

export const pageGiftCardUseRecord = page

const pageSimpleUrl = preUrl + '/page-simple'
export function pageSimple(params, config = {}) {
  return base.page(pageSimpleUrl, params, config)
}

export const pageGiftCardUseRecordSimple = pageSimple

// 没有分页
const listUrl = preUrl + '/list'
export function list(params) {
  return base.list(listUrl, params)
}
export const listGiftCardUseRecord = list

const listSimpleUrl = preUrl + '/list-simple'
export function listSimple(params) {
  return base.list(listSimpleUrl, params)
}
export const listGiftCardUseRecordSimple = listSimple

// 预留统计接口
const staticUrl = preUrl + '/staticData'
export function staticData(params) {
  return base.staticData(staticUrl, params)
}
export const staticDataGiftCardUseRecord = staticData

const infoUrl = preUrl + '/get'
export function info(params) {
  return base.infoParams(infoUrl, params)
}
export const infoGiftCardUseRecord = info

const addUrl = preUrl + '/create'
export function add(data) {
  return base.add(addUrl, data)
}
export const addGiftCardUseRecord = add

const delUrl = preUrl + '/delete'
export function del(ids) {
  return base.del(delUrl, ids)
}
export const deleteGiftCardUseRecord = del

const editUrl = preUrl + '/update'
export function edit(data) {
  // data.giftCardUseRecordId
  return base.edit(editUrl, data)
}
export const editGiftCardUseRecord = edit

const editStatusUrl = preUrl + '/update-status'
export function editStatus(data) {
  // data.giftCardUseRecordId
  return base.edit(editStatusUrl, data)
}
export const editStatusGiftCardUseRecord = editStatus

// 导出
// const downloadUrl = preUrl + '/export-excel'
const downloadUrl = preUrl + '/exportData'
export function download(data) {
  return base.download(downloadUrl, data)
}
export const downloadGiftCardUseRecord = download

// 下载导入模板
const importTemplateUrl = preUrl + '/importTemplate'
export function importTemplate(params) {
  return base.importTemplate(importTemplateUrl, params)
}
export const importTemplateGiftCardUseRecord = importTemplate

// 导入数据
const importDataUrl = preUrl + '/importData'
export function importData(data) {
  return base.importData(importDataUrl, data)
}
export const importDataGiftCardUseRecord = importData

export function changeSettlementStatusBatchGiftCardUseRecord(params) {
  return request({
    method: 'get',
    params,
    url: preUrl + '/changeSettlementStatusBatch'
  })
}

export function exportDataGiftCardUseRecord(params) {
  return base.downloadFile(preUrl + '/exportData', params, null, 'post')
}
export function exportDataDetailGiftCardUseRecord(params) {
  return base.downloadFile(preUrl + '/exportDataDetail', params, null, 'post')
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
