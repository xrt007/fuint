import { http } from '@/utils/request'
import type { BannerItem } from '@/types/api'

export function getHomePage() {
  return http.get<{ banner: BannerItem[] }>('clientApi/page/home', undefined, { showError: false })
}
