interface StoredValue<T> {
  value: T
  expireAt?: number
}

export const storage = {
  set<T>(key: string, value: T, ttlSeconds?: number): void {
    const payload: StoredValue<T> = {
      value,
      expireAt: ttlSeconds ? Date.now() + ttlSeconds * 1000 : undefined
    }
    uni.setStorageSync(key, payload)
  },

  get<T>(key: string, fallback: T): T {
    try {
      const raw = uni.getStorageSync(key)
      if (raw === '' || raw === null || raw === undefined) return fallback
      if (typeof raw === 'object' && 'value' in raw) {
        const stored = raw as StoredValue<T>
        if (stored.expireAt && Date.now() > stored.expireAt) {
          uni.removeStorageSync(key)
          return fallback
        }
        return stored.value ?? fallback
      }
      return raw as T
    } catch {
      return fallback
    }
  },

  remove(key: string): void {
    try {
      uni.removeStorageSync(key)
    } catch {
      // ignore
    }
  }
}
