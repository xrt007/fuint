export function formatPrice(val: number | string | undefined | null): string {
  const num = Number(val ?? 0)
  return Number.isFinite(num) ? num.toFixed(2) : '0.00'
}

export function formatDistance(km: number | string | undefined | null): string {
  const num = Number(km ?? 0)
  if (!Number.isFinite(num) || num <= 0) return ''
  if (num < 1) return `${Math.round(num * 1000)}m`
  return `${num.toFixed(1)}km`
}

export function maskMobile(mobile?: string): string {
  if (!mobile || mobile.length < 7) return mobile || ''
  return `${mobile.slice(0, 3)}****${mobile.slice(-4)}`
}

const LOCAL_STATIC_PREFIXES = ['/static/tabbar/', '/static/default-avatar.png', '/static/empty.png']

export function resolveImageUrl(url?: string, fallback = '/static/default-avatar.png'): string {
  if (!url) return fallback
  if (
    url.startsWith('http://') ||
    url.startsWith('https://') ||
    url.startsWith('data:') ||
    LOCAL_STATIC_PREFIXES.some((p) => url.startsWith(p))
  ) {
    return url
  }
  const base = (import.meta.env.VITE_API_BASE_URL || 'http://localhost:18800/').replace(/\/+$/, '')
  return `${base}/${url.replace(/^\/+/, '')}`
}
