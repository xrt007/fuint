import { http } from '@/utils/request'

export interface LoginResult {
  token: string
  userId: number
  mobile?: string
  staffInfo?: any
  isMerchant?: boolean
}

export function mpWxLogin(data: Record<string, any>) {
  return http.post<LoginResult>('clientApi/sign/mpWxLogin', data, {
    showError: false,
    skipAuthWait: true
  })
}

export function signInBySms(data: {
  mobile: string
  verifyCode: string
  captchaCode?: string
  uuid?: string
  shareId?: string | number
}) {
  return http.post<LoginResult>('clientApi/sign/signIn', data, { showLoading: true })
}

export function getCaptchaCode() {
  return http.get<{ uuid: string; captcha: string }>('clientApi/captcha/getCode', undefined, {
    skipAuthWait: true
  })
}

export function sendSmsVerifyCode(data: { mobile: string; captchaCode: string; uuid: string }) {
  return http.post('clientApi/sms/sendVerifyCode', data, { showLoading: true })
}

export function getAuthLoginConfig() {
  return http.get<Record<string, any>>('clientApi/sign/authLoginConfig', undefined, {
    showError: false
  })
}
