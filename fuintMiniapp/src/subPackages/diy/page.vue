<template>
  <view class="page-container" :style="themeStore.themeCssStyle">
    <DiyDispatcher
      v-for="blk in visibleBlocks"
      :key="blk.id"
      :block="blk"
      :hydrated="hydratedData[blk.id]"
    />
    <EmptyState v-if="!loading && !visibleBlocks.length" tips="该专题页尚未配置组件" />
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import { previewDiyPage, renderDiyPage, type DiyBlock } from '@/api/diy'
import { useThemeStore } from '@/stores/theme'
import { useStoreStore } from '@/stores/store'
import DiyDispatcher from '@/components/diy/DiyDispatcher.vue'
import EmptyState from '@/components/EmptyState.vue'

const themeStore = useThemeStore()
const storeStore = useStoreStore()
const loading = ref(true)
const blocks = ref<DiyBlock[]>([])
const hydratedData = ref<Record<string, any>>({})
const visibleBlocks = computed(() => blocks.value.filter((b) => b.visible !== false))

onLoad(async (query) => {
  themeStore.applyNavigationBar()
  try {
    const token = query?.previewToken
    const code = query?.code
    const resp = token
      ? await previewDiyPage(String(token))
      : await renderDiyPage({
          pageCode: code ? String(code) : undefined,
          pageType: query?.type ? String(query.type) : 'TOPIC',
          storeId: storeStore.storeId || 0,
          skinId: themeStore.activeSkin.skinId || 0
        })
    const res = resp?.data
    blocks.value = res?.schema?.components || []
    hydratedData.value = res?.hydratedData || {}
    if (res?.pageName) {
      uni.setNavigationBarTitle({ title: res.pageName })
    }
  } finally {
    loading.value = false
  }
})
</script>
