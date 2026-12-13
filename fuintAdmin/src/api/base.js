import request from '@/utils/request'

// 有分页
export function page(url, params) {
  return request({
    url,
    method: 'get',
    params
  })
}

// 没有分页
export function list(url, params) {
  return request({
    url,
    method: 'get',
    params
  })
}

// 预留统计接口
export function staticData(url, params) {
  return request({
    url,
    method: 'get',
    params
  })
}

export function infoParamKey(url, params) {
  return request({
    url: url + '?' + params.field + '=' + params.value,
    method: 'get'
  })
}

export function info(url, id) {
  return request({
    url: url + '?id=' + id,
    method: 'get'
  })
}

export function infoParams(url, params) {
  return request({
    url: url,
    method: 'get',
    params
  })
}

export function add(url, data) {
  return request({
    url,
    method: 'post',
    data
  })
}

export function del(url, ids) {
  let data = ids
  if (ids && !Array.isArray(ids)) {
    data = [ids]
  }
  return request({
    url: url + '?id=' + data.join(','),
    method: 'delete',
    data
  })
}

export function edit(url, data) {
  return request({
    url,
    method: 'put',
    data
  })
}

export function download(url, params) {
  return request({
    url: url,
    method: 'get',
    params,
    responseType: 'arraybuffer'
  })
}

export function downloadFile(url, params, data, method = 'get') {
  return request({
    url: url,
    method,
    params,
    data,
    responseType: 'arraybuffer'
  }).then((res) => {
    var blob = new Blob([res.data])
    var downloadElement = document.createElement('a')
    var href = window.URL.createObjectURL(blob) // 创建下载的链接
    downloadElement.href = href
    const headers = res.headers['content-disposition'] || res.headers['Content-Disposition']
    downloadElement.download = decodeURIComponent(
      headers.substring(headers.indexOf('filename=') + 9)
    ) // 下载后文件名
    document.body.appendChild(downloadElement)
    downloadElement.click() // 点击下载
    document.body.removeChild(downloadElement) // 下载完成移除元素
    window.URL.revokeObjectURL(href) // 释放掉blob对象
  })
}

// 下载导入模板
export function importTemplate(url, params) {
  return request({
    url: url,
    method: 'get',
    params,
    responseType: 'arraybuffer'
  })
}

// 导入数据
export function importData(url, data) {
  return request({
    url,
    header: { 'Content-Type': 'multipart/form-data' },
    method: 'post',
    data
  })
}

export default {
  page,
  list,
  staticData,
  info,
  infoParamKey,
  infoParams,
  add,
  del,
  edit,
  download,
  downloadFile,
  importData,
  importTemplate
}
