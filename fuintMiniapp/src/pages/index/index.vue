<template>
  <view class="page-container diy-home-page" :style="themeStore.themeCssStyle">
    <view v-if="loading && !blocks.length" class="skeleton-wrap">
      <view class="sk-banner" />
      <view class="sk-row" />
      <view class="sk-row" />
    </view>

    <template v-else>
      <DiyDispatcher
        v-for="blk in visibleBlocks"
        :key="blk.id"
        :block="blk"
        :hydrated="hydratedData[blk.id]"
      />
    </template>
  </view>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { onLoad, onPullDownRefresh, onShow } from '@dcloudio/uni-app'
import { renderDiyPage, type DiyBlock } from '@/api/diy'
import { useThemeStore } from '@/stores/theme'
import { useStoreStore } from '@/stores/store'
import DiyDispatcher from '@/components/diy/DiyDispatcher.vue'

const themeStore = useThemeStore()
const storeStore = useStoreStore()
const loading = ref(false)
const blocks = ref<DiyBlock[]>([])
const hydratedData = ref<Record<string, any>>({})

const FALLBACK_BLOCKS: DiyBlock[] = [
  { id: 'fb_store', type: 'DiyStoreBar', visible: true, style: { followSkin: true }, props: { showDistance: true } },
  { id: 'fb_search', type: 'DiySearchBar', visible: true, style: { followSkin: true }, props: { placeholder: '搜索商品名称、优惠好物...' } },
  { id: 'fb_banner', type: 'DiyBanner', visible: true, style: { paddingX: 12, marginTop: 10, followSkin: true }, props: { heightRpx: 320, items: [] } },
  {
    id: 'fb_nav',
    type: 'DiyNavGrid',
    visible: true,
    style: { paddingX: 12, marginTop: 10, followSkin: true },
    props: {
      columns: 4,
      items: [
        { title: '领券中心', tip: '满减好券', icon: 'coupon', link: { linkType: 'PAGE', url: '/subPackages/member/coupon-center' } },
        { title: '会员储值', tip: '充值满赠', icon: 'wallet', link: { linkType: 'PAGE', url: '/subPackages/member/recharge' } },
        { title: '主题换肤', tip: '多套皮肤', icon: 'setting', link: { linkType: 'PAGE', url: '/subPackages/member/skin-center' } },
        { title: '兴创礼卡', tip: '线上下互通', icon: 'gift', link: { linkType: 'PAGE', url: '/subPackages/merchant/giftcard-center' } }
      ]
    }
  },
  { id: 'fb_member', type: 'DiyMemberCard', visible: true, style: { paddingX: 12, marginTop: 10, followSkin: true }, props: { showMemberCode: true } },
  { id: 'fb_giftcard', type: 'DiyGiftCardZone', visible: true, style: { paddingX: 12, marginTop: 12, followSkin: true }, props: { title: '兴创尊享礼品卡' } },
  { id: 'fb_title', type: 'DiyTitleBar', visible: true, style: { paddingX: 12, marginTop: 14, followSkin: true }, props: { title: '精选好物', moreText: '查看全部', moreLink: { linkType: 'PAGE', url: '/subPackages/shop/goods-list' } } },
  { id: 'fb_goods', type: 'DiyGoodsList', visible: true, style: { paddingX: 12, marginTop: 8, followSkin: true }, props: { layout: 'grid-2', limit: 10 } }
]

const visibleBlocks = computed(() => blocks.value.filter((b) => b.visible !== false))

async function loadHome() {
  loading.value = true
  try {
    await themeStore.syncActiveSkin(storeStore.storeId || undefined)
    const resp = await renderDiyPage({
      pageType: 'HOME',
      storeId: storeStore.storeId || 0,
      skinId: themeStore.activeSkin.skinId || 0
    })
    const res = resp?.data
    if (res?.schema?.components?.length) {
      blocks.value = res.schema.components
      hydratedData.value = res.hydratedData || {}
      if (res.schema.pageConfig?.title) {
        uni.setNavigationBarTitle({ title: res.schema.pageConfig.title })
      }
    } else {
      blocks.value = FALLBACK_BLOCKS
    }
  } catch {
    blocks.value = FALLBACK_BLOCKS
  } finally {
    loading.value = false
    uni.stopPullDownRefresh()
  }
}

onLoad(() => {
  loadHome()
})

onShow(() => {
  themeStore.applyNavigationBar()
})

onPullDownRefresh(() => {
  loadHome()
})
</script>

<style lang="scss" scoped>
.diy-home-page {
  min-height: 100vh;
  background: var(--bg-page, #f8fafc);
  padding-bottom: 48rpx;
}
.skeleton-wrap {
  padding: 24rpx;
  display: flex;
  flex-direction: column;
  gap: 20rpx;
}
.sk-banner {
  height: 320rpx;
  border-radius: 20rpx;
  background: #e2e8f0;
}
.sk-row {
  height: 180rpx;
  border-radius: 20rpx;
  background: #e2e8f0;
}
</style>
