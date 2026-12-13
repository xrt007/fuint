/* * Copyright 2019-2020 YunChaoq */
// import request from '@/utils/request'
import base from '@/api/base'

const preUrl = '/tz/giftCardProd'

// 有分页
const pageUrl = preUrl + '/page'
export function page(params) {
  return base.page(pageUrl, params)
}

export const pageGiftCardProd = page

const pageSimpleUrl = preUrl + '/page-simple'
export function pageSimple(params, config = {}) {
  return base.page(pageSimpleUrl, params, config)
}

export const pageGiftCardProdSimple = pageSimple

// 没有分页
const listUrl = preUrl + '/list'
export function list(params) {
  return base.list(listUrl, params)
}
export const listGiftCardProd = list

const listSimpleUrl = preUrl + '/list-simple'
export function listSimple(params) {
  return base.list(listSimpleUrl, params)
}
export const listGiftCardProdSimple = listSimple

// 预留统计接口
const staticUrl = preUrl + '/staticData'
export function staticData(params) {
  return base.staticData(staticUrl, params)
}
export const staticDataGiftCardProd = staticData

const infoUrl = preUrl + '/get'
export function info(params) {
  return base.infoParams(infoUrl, params)
}
export const infoGiftCardProd = info

const addUrl = preUrl + '/create'
export function add(data) {
  return base.add(addUrl, data)
}
export const addGiftCardProd = add

const delUrl = preUrl + '/delete'
export function del(ids) {
  return base.del(delUrl, ids)
}
export const deleteGiftCardProd = del

const editUrl = preUrl + '/update'
export function edit(data) {
  // data.giftCardProdId
  return base.edit(editUrl, data)
}
export const editGiftCardProd = edit

const editStatusUrl = preUrl + '/update-status'
export function editStatus(data) {
  // data.giftCardProdId
  return base.edit(editStatusUrl, data)
}
export const editStatusGiftCardProd = editStatus

// 导出
// const downloadUrl = preUrl + '/export-excel'
const downloadUrl = preUrl + '/exportData'
export function download(data) {
  return base.download(downloadUrl, data)
}
export const downloadGiftCardProd = download

// 下载导入模板
const importTemplateUrl = preUrl + '/importTemplate'
export function importTemplate(params) {
  return base.importTemplate(importTemplateUrl, params)
}
export const importTemplateGiftCardProd = importTemplate

// 导入数据
const importDataUrl = preUrl + '/importData'
export function importData(data) {
  return base.importData(importDataUrl, data)
}
export const importDataGiftCardProd = importData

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
