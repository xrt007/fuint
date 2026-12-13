import type { ResponseObject } from '@/types/api'
import { storage } from './storage'

export const TOKEN_KEY = 'AccessToken'
export const USER_ID_KEY = 'userId'
export const MOBILE_KEY = 'mobile'

export interface RequestOptions {
  method?: 'GET' | 'POST' | 'PUT' | 'DELETE'
  data?: Record<string, any>
  header?: Record<string, string>
  showLoading?: boolean
  showError?: boolean
  skipAuthWait?: boolean
}

let isLoginModalOpen = false
let authReadyPromise: Promise<void> | null = null
let resolveAuthReady: (() => void) | null = null

export function beginSilentAuthLock(): void {
  if (!authReadyPromise) {
    authReadyPromise = new Promise<void>((resolve) => {
      resolveAuthReady = resolve
    })
  }
}

export function endSilentAuthLock(): void {
  if (resolveAuthReady) {
    resolveAuthReady()
    resolveAuthReady = null
  }
  authReadyPromise = null
}

function getBaseUrl(): string {
  // #ifdef H5
  return import.meta.env.VITE_H5_PROXY_PREFIX || '/dev-api/'
  // #endif
  // #ifndef H5
  return import.meta.env.VITE_API_BASE_URL || 'http://localhost:18800/'
  // #endif
}

function getPlatformHeader(): string {
  // #ifdef MP-WEIXIN
  return 'MP-WEIXIN'
  // #endif
  // #ifdef H5
  return 'H5'
  // #endif
  // #ifdef APP-PLUS
  return 'APP'
  // #endif
  return 'H5'
}

function getIsWechatHeader(): 'Y' | 'N' {
  // #ifdef MP-WEIXIN
  return 'Y'
  // #endif
  // #ifdef H5
  if (typeof navigator !== 'undefined' && /MicroMessenger/i.test(navigator.userAgent)) {
    return 'Y'
  }
  // #endif
  return 'N'
}

function buildUrl(path: string, method: string, data?: Record<string, any>): string {
  const base = getBaseUrl().replace(/\/+$/, '')
  const cleanPath = path.replace(/^\/+/, '')
  let url = `${base}/${cleanPath}`
  if (method === 'GET' && data && Object.keys(data).length > 0) {
    const query = Object.entries(data)
      .filter(([, v]) => v !== undefined && v !== null && v !== '')
      .map(([k, v]) => `${encodeURIComponent(k)}=${encodeURIComponent(String(v))}`)
      .join('&')
    if (query) {
      url += (url.includes('?') ? '&' : '?') + query
    }
  }
  return url
}

export async function request<T = any>(
  path: string,
  options: RequestOptions = {}
): Promise<ResponseObject<T>> {
  const {
    method = 'GET',
    data,
    header = {},
    showLoading = false,
    showError = true,
    skipAuthWait = false
  } = options

  // 静默登录进行中时，非登录接口自动排队等待
  if (!skipAuthWait && authReadyPromise && !path.includes('clientApi/sign/mpWxLogin')) {
    await authReadyPromise
  }

  const token = storage.get<string>(TOKEN_KEY, '')
  const merchantNo = String(uni.getStorageSync('merchantNo') || import.meta.env.VITE_MERCHANT_NO || '10001')
  const storeId = String(uni.getStorageSync('storeId') || 0)
  const latitude = String(uni.getStorageSync('latitude') || '')
  const longitude = String(uni.getStorageSync('longitude') || '')

  const mergedHeader: Record<string, string> = {
    'content-type': 'application/json;charset=utf-8',
    platform: getPlatformHeader(),
    merchantNo,
    storeId,
    latitude,
    longitude,
    isWechat: getIsWechatHeader(),
    ...header
  }
  if (token) {
    mergedHeader['Access-Token'] = token
  }

  if (showLoading) {
    uni.showLoading({ title: '加载中...', mask: true })
  }

  return new Promise<ResponseObject<T>>((resolve, reject) => {
    uni.request({
      url: buildUrl(path, method, data),
      method,
      data: method === 'GET' ? undefined : data,
      header: mergedHeader,
      timeout: 30000,
      success: (res) => {
        if (showLoading) uni.hideLoading()
        if (res.statusCode !== 200) {
          const msg = `网络异常 (${res.statusCode})`
          if (showError) uni.showToast({ title: msg, icon: 'none' })
          reject(new Error(msg))
          return
        }

        const body = (typeof res.data === 'string' ? JSON.parse(res.data) : res.data) as ResponseObject<T>
        if (!body || typeof body !== 'object') {
          reject(new Error('服务返回格式错误'))
          return
        }

        // 1001: 未登录或会话过期
        if (body.code === 1001) {
          storage.remove(TOKEN_KEY)
          storage.remove(USER_ID_KEY)
          if (showError && !isLoginModalOpen) {
            isLoginModalOpen = true
            uni.showModal({
              title: '温馨提示',
              content: '该操作需要登录后继续，是否立即前往登录？',
              confirmText: '去登录',
              cancelText: '再逛逛',
              success: (modalRes) => {
                isLoginModalOpen = false
                if (modalRes.confirm) {
                  uni.navigateTo({ url: '/pages/login/index' })
                }
              },
              fail: () => {
                isLoginModalOpen = false
              }
            })
          }
          reject(body)
          return
        }

        // 200 为 fuint 标准成功码，0 为兴创 tz/CommonResult 标准成功码
        if (body.code !== 200 && body.code !== 0) {
          const errMsg = body.message || (body as any).msg || '请求失败'
          if (showError && errMsg) {
            uni.showToast({ title: errMsg, icon: 'none', duration: 2200 })
          }
          reject(body)
          return
        }

        resolve(body)
      },
      fail: (err) => {
        if (showLoading) uni.hideLoading()
        const msg = err.errMsg?.includes('timeout') ? '请求超时，请检查网络' : '网络连接失败'
        if (showError) uni.showToast({ title: msg, icon: 'none' })
        reject(err)
      }
    })
  })
}

export const http = {
  get<T = any>(url: string, data?: Record<string, any>, options?: Omit<RequestOptions, 'method' | 'data'>) {
    return request<T>(url, { ...options, method: 'GET', data })
  },
  post<T = any>(url: string, data?: Record<string, any>, options?: Omit<RequestOptions, 'method' | 'data'>) {
    return request<T>(url, { ...options, method: 'POST', data })
  }
}

export function uploadFile(filePath: string): Promise<string> {
  const token = storage.get<string>(TOKEN_KEY, '')
  const merchantNo = String(uni.getStorageSync('merchantNo') || import.meta.env.VITE_MERCHANT_NO || '10001')
  const storeId = String(uni.getStorageSync('storeId') || 0)
  const url = buildUrl('clientApi/file/upload', 'POST')
  return new Promise((resolve, reject) => {
    uni.uploadFile({
      url,
      filePath,
      name: 'file',
      header: {
        'Access-Token': token,
        merchantNo,
        storeId,
        platform: getPlatformHeader()
      },
      success: (res) => {
        try {
          const parsed = JSON.parse(res.data)
          if (parsed.code === 200) {
            resolve(parsed.data?.url || parsed.data?.fileName || '')
          } else {
            reject(new Error(parsed.message || '上传失败'))
          }
        } catch (e) {
          reject(e)
        }
      },
      fail: reject
    })
  })
}
