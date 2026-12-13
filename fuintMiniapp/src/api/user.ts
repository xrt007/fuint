import { http } from '@/utils/request'
import type { UserAssetDto, UserGradeDto, UserInfoDto } from '@/types/api'

export function getUserInfo() {
  return http.get<{
    userInfo: UserInfoDto | null
    gradeInfo: UserGradeDto | null
    memberGrade: UserGradeDto[]
    isMerchant?: boolean
    gradeEndTime?: string
  }>('clientApi/user/info', undefined, { showError: false })
}

export function getUserAssets() {
  return http.get<{ asset: UserAssetDto }>('clientApi/user/asset', undefined, { showError: false })
}

export function getUserQrCode() {
  return http.get<{ qrCode: string; userNo?: string; barCode?: string }>('clientApi/user/qrCode')
}

export function saveUserInfo(data: Record<string, any>) {
  return http.post('clientApi/user/saveInfo', data, { showLoading: true })
}

export function setDefaultStore(storeId: number) {
  return http.get('clientApi/user/defaultStore', { storeId }, { showError: false })
}
