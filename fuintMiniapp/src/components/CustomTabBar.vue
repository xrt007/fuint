<template>
  <view
    class="custom-tabbar"
    :style="{
      background: tabBar.bgColor,
      borderTopColor: tabBar.borderColor
    }"
  >
    <view
      v-for="item in tabBar.items"
      :key="item.pagePath"
      class="tabbar-item"
      :class="{ 'is-center': tabBar.floatingCenter && item.icon === 'gift' }"
      @click="onTabClick(item.pagePath)"
    >
      <view
        class="tab-icon-wrap"
        :style="
          tabBar.floatingCenter && item.icon === 'gift'
            ? { background: themeStore.tokens['--brand-gradient'] || themeStore.tokens['--brand-primary'] }
            : {}
        "
      >
        <wd-icon
          :name="item.icon || 'app'"
          :size="tabBar.floatingCenter && item.icon === 'gift' ? '22px' : '20px'"
          :color="
            tabBar.floatingCenter && item.icon === 'gift'
              ? '#FFFFFF'
              : isActive(item.pagePath)
                ? tabBar.selectedColor
                : tabBar.textColor
          "
        />
      </view>
      <text
        class="tab-text"
        :style="{ color: isActive(item.pagePath) ? tabBar.selectedColor : tabBar.textColor }"
      >
        {{ item.text }}
      </text>
    </view>
  </view>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useThemeStore } from '@/stores/theme'

const props = defineProps<{ currentPath: string }>()
const themeStore = useThemeStore()
const tabBar = computed(() => themeStore.tabBarConfig)

const TAB_PAGES = ['/pages/index/index', '/pages/category/index', '/pages/user/index']

function isActive(path: string) {
  return props.currentPath === path
}

function onTabClick(path: string) {
  if (isActive(path)) return
  if (TAB_PAGES.includes(path)) {
    uni.switchTab({ url: path })
  } else {
    uni.navigateTo({ url: path })
  }
}
</script>

<style lang="scss" scoped>
.custom-tabbar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 99;
  display: flex;
  align-items: center;
  justify-content: space-around;
  border-top: 1rpx solid;
  padding: 10rpx 8rpx calc(10rpx + env(safe-area-inset-bottom));
  box-shadow: 0 -4rpx 18rpx rgba(15, 23, 42, 0.06);
}

.tabbar-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 4rpx;
}

.tabbar-item.is-center .tab-icon-wrap {
  width: 78rpx;
  height: 78rpx;
  border-radius: 50%;
  margin-top: -32rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 8rpx 20rpx rgba(0, 0, 0, 0.18);
}

.tab-text {
  font-size: 20rpx;
  font-weight: 600;
}
</style>
