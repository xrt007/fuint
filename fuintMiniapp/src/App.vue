<script setup lang="ts">
import { onLaunch, onShow } from '@dcloudio/uni-app'
import { useAuthStore } from '@/stores/auth'
import { useStoreStore } from '@/stores/store'
import { useThemeStore } from '@/stores/theme'

onLaunch((options) => {
  const query = (options?.query || {}) as Record<string, string>
  if (query.spm) {
    uni.setStorageSync('shareId', query.spm)
  }
  if (query.storeId) {
    uni.setStorageSync('storeId', Number(query.storeId))
  }

  const authStore = useAuthStore()
  authStore.initSilentLogin()

  const storeStore = useStoreStore()
  storeStore.initStoreContext()

  const themeStore = useThemeStore()
  themeStore.syncActiveSkin(storeStore.storeId || undefined)

  // #ifdef MP-WEIXIN
  const updateManager = uni.getUpdateManager()
  updateManager.onUpdateReady(() => {
    uni.showModal({
      title: '版本更新提示',
      content: '新版本已经准备好，是否立即重启应用？',
      showCancel: false,
      success: (res) => {
        if (res.confirm) updateManager.applyUpdate()
      }
    })
  })
  // #endif
})

onShow(() => {
  // 页面切回前台时维持会话状态
})
</script>

<style lang="scss">
@import './styles/theme.scss';
</style>
