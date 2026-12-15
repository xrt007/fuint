<template>
  <view class="page-container skin-center" :style="themeStore.themeCssStyle">
    <view class="sc-header">
      <text class="sc-title">主题皮肤中心</text>
      <text class="sc-sub">当前生效：{{ themeStore.activeSkin.skinName }}（免发版热切换）</text>
    </view>

    <view class="sc-grid">
      <view
        v-for="item in skins"
        :key="item.id"
        class="sc-card card"
        :class="{ active: themeStore.activeSkin.skinId === item.id }"
        @click="onSelect(item)"
      >
        <view
          class="sc-swatch"
          :style="{ background: item.config?.tokens?.['--brand-gradient'] || item.config?.tokens?.['--brand-primary'] || '#0F766E' }"
        >
          <text class="sc-mode">{{ item.mode === 'dark' ? '暗黑' : '亮色' }}</text>
          <text v-if="themeStore.activeSkin.skinId === item.id" class="sc-active-tag">使用中</text>
        </view>
        <view class="sc-info">
          <text class="sc-name">{{ item.skinName }}</text>
          <text class="sc-code">{{ item.skinCode }}</text>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { getAvailableSkins, type SkinPackConfig } from '@/api/skin'
import { useThemeStore } from '@/stores/theme'

const themeStore = useThemeStore()
const skins = ref<Array<{ id: number; skinCode: string; skinName: string; mode: string; config: SkinPackConfig }>>([])

async function load() {
  const res = await getAvailableSkins()
  const list = res?.data
  skins.value = Array.isArray(list) ? list : []
}

async function onSelect(item: { id: number; skinCode: string; skinName: string; mode: string; config: SkinPackConfig }) {
  try {
    await themeStore.switchUserSkin(item.id, item.config)
    uni.showToast({ title: `已切换「${item.skinName}」`, icon: 'success' })
  } catch {
    // 即使未登录也允许本地即时体验预览
    themeStore.applySkinPayload({
      ...themeStore.activeSkin,
      skinId: item.id,
      skinCode: item.skinCode,
      skinName: item.skinName,
      mode: (item.mode as 'light' | 'dark') || 'light',
      config: item.config
    })
    uni.showToast({ title: `本地已应用「${item.skinName}」`, icon: 'none' })
  }
}

onMounted(load)
</script>

<style lang="scss" scoped>
.skin-center {
  padding: 24rpx;
}
.sc-header {
  margin-bottom: 24rpx;
}
.sc-title {
  display: block;
  font-size: 36rpx;
  font-weight: 700;
  color: var(--text-primary, #0f172a);
}
.sc-sub {
  display: block;
  font-size: 24rpx;
  color: var(--text-secondary, #64748b);
  margin-top: 6rpx;
}
.sc-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20rpx;
}
.sc-card {
  overflow: hidden;
  border: 3rpx solid transparent;
}
.sc-card.active {
  border-color: var(--brand-primary, #0f766e);
}
.sc-swatch {
  height: 150rpx;
  padding: 16rpx;
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  color: #fff;
}
.sc-mode,
.sc-active-tag {
  font-size: 20rpx;
  background: rgba(0, 0, 0, 0.28);
  padding: 4rpx 12rpx;
  border-radius: 999rpx;
}
.sc-info {
  padding: 16rpx;
  display: flex;
  flex-direction: column;
  gap: 4rpx;
}
.sc-name {
  font-size: 28rpx;
  font-weight: 700;
  color: var(--text-primary, #0f172a);
}
.sc-code {
  font-size: 21rpx;
  color: var(--text-secondary, #64748b);
}
</style>
