import { defineStore } from 'pinia'
import { ref } from 'vue'

export interface AdminThemePreset {
  code: string
  name: string
  primary: string
  dark: boolean
}

export const ADMIN_THEME_PRESETS: AdminThemePreset[] = [
  { code: 'xingchuang-teal', name: '兴创青绿', primary: '#0F766E', dark: false },
  { code: 'obsidian-gold', name: '黑金尊享', primary: '#C5A059', dark: true },
  { code: 'spring-fest', name: '春节喜庆红', primary: '#DC2626', dark: false },
  { code: 'midautumn-jade', name: '中秋雅金', primary: '#B45309', dark: false },
  { code: 'royal-blue', name: '现代科技蓝', primary: '#2563EB', dark: false },
  { code: 'midnight-dark', name: '暗夜护眼', primary: '#2DD4BF', dark: true }
]

function mixColor(c1: string, c2: string, ratio: number): string {
  const hex = (s: string) => s.replace('#', '')
  const h1 = hex(c1)
  const h2 = hex(c2)
  const r = Math.round(parseInt(h1.slice(0, 2), 16) * (1 - ratio) + parseInt(h2.slice(0, 2), 16) * ratio)
  const g = Math.round(parseInt(h1.slice(2, 4), 16) * (1 - ratio) + parseInt(h2.slice(2, 4), 16) * ratio)
  const b = Math.round(parseInt(h1.slice(4, 6), 16) * (1 - ratio) + parseInt(h2.slice(4, 6), 16) * ratio)
  return `#${[r, g, b].map((v) => v.toString(16).padStart(2, '0')).join('')}`
}

export const useAdminThemeStore = defineStore('adminTheme', () => {
  const isDark = ref<boolean>(localStorage.getItem('FUINT_ADMIN_DARK') === '1')
  const primaryColor = ref<string>(localStorage.getItem('FUINT_ADMIN_PRIMARY') || '#0F766E')

  function applyTheme() {
    const html = document.documentElement
    if (isDark.value) {
      html.classList.add('dark')
    } else {
      html.classList.remove('dark')
    }
    const base = primaryColor.value
    const mixTarget = isDark.value ? '#141414' : '#ffffff'
    html.style.setProperty('--el-color-primary', base)
    for (const level of [3, 5, 7, 8, 9]) {
      html.style.setProperty(`--el-color-primary-light-${level}`, mixColor(base, mixTarget, level / 10))
    }
    html.style.setProperty('--el-color-primary-dark-2', mixColor(base, '#000000', 0.2))
    localStorage.setItem('FUINT_ADMIN_DARK', isDark.value ? '1' : '0')
    localStorage.setItem('FUINT_ADMIN_PRIMARY', base)
  }

  function toggleDark(val?: boolean) {
    isDark.value = val !== undefined ? val : !isDark.value
    applyTheme()
  }

  function setPrimaryColor(color: string) {
    primaryColor.value = color
    applyTheme()
  }

  function applyPreset(preset: AdminThemePreset) {
    isDark.value = preset.dark
    primaryColor.value = preset.primary
    applyTheme()
  }

  return { isDark, primaryColor, applyTheme, toggleDark, setPrimaryColor, applyPreset }
})
