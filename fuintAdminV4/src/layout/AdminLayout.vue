<template>
  <el-container class="admin-shell">
    <el-aside :width="collapsed ? '64px' : '240px'" class="admin-aside">
      <div class="brand-bar">
        <el-icon size="22" color="#2DD4BF"><Present /></el-icon>
        <span v-if="!collapsed" class="brand-title">兴创会员系统 v4</span>
      </div>

      <el-scrollbar class="menu-scroll">
        <el-menu
          :default-active="route.path"
          :collapse="collapsed"
          background-color="transparent"
          text-color="#cbd5e1"
          active-text-color="#2DD4BF"
          router
          :default-openeds="['decoration', 'giftcard']"
        >
          <!-- 视觉装修中心（非仅礼品卡管理员可见） -->
          <el-sub-menu v-if="!authStore.isGiftCardOnly" index="decoration">
            <template #title>
              <el-icon><Brush /></el-icon>
              <span>视觉装修中心</span>
            </template>
            <el-menu-item index="/decoration/skin-studio">皮肤主题工坊</el-menu-item>
            <el-menu-item index="/decoration/skin-rules">皮肤投放与排期</el-menu-item>
            <el-menu-item index="/decoration/diy-builder">小程序首页DIY装修</el-menu-item>
            <el-menu-item index="/decoration/diy-pages">专题与礼品卡微页面</el-menu-item>
          </el-sub-menu>

          <!-- 礼品卡管理（严格保留左侧二级下拉菜单：4 项新增兑换 + 15 项核心模块） -->
          <el-sub-menu index="giftcard">
            <template #title>
              <el-icon><Ticket /></el-icon>
              <span>礼品卡管理</span>
            </template>
            <el-menu-item index="/giftcard/exchange-workbench">卡券兑换工作台</el-menu-item>
            <el-menu-item index="/giftcard/exchange-rules">兑换映射规则</el-menu-item>
            <el-menu-item index="/giftcard/exchange-audit">批量兑换审批</el-menu-item>
            <el-menu-item index="/giftcard/exchange-ledger">兑换流水与对账</el-menu-item>
            <el-menu-item
              v-for="m in legacyGiftCardMenus"
              :key="m.key"
              :index="`/giftcard/legacy/${m.key}`"
            >
              {{ m.label }}
            </el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-scrollbar>
    </el-aside>

    <el-container>
      <el-header class="admin-header">
        <div class="header-left">
          <el-button text @click="collapsed = !collapsed">
            <el-icon size="18"><Fold v-if="!collapsed" /><Expand v-else /></el-icon>
          </el-button>
          <span class="page-title">{{ route.meta.title || '工作台' }}</span>
        </div>

        <div class="header-right">
          <el-dropdown @command="onSelectPreset">
            <el-button size="small" round>
              <el-icon><MagicStick /></el-icon>
              <span style="margin-left: 4px">管理后台皮肤</span>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item v-for="p in ADMIN_THEME_PRESETS" :key="p.code" :command="p">
                  <span class="color-dot" :style="{ background: p.primary }"></span>
                  {{ p.name }}
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>

          <el-switch
            v-model="themeStore.isDark"
            inline-prompt
            active-text="暗黑"
            inactive-text="亮色"
            @change="(val: string | number | boolean) => themeStore.toggleDark(Boolean(val))"
          />

          <el-tag type="success" effect="plain">
            {{ authStore.profile?.accountName || '未登录(本地预览)' }}
          </el-tag>
          <el-button size="small" type="danger" plain @click="onLogout">退出</el-button>
        </div>
      </el-header>

      <el-main class="admin-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAdminThemeStore, ADMIN_THEME_PRESETS, type AdminThemePreset } from '@/stores/theme'
import { useAuthStore } from '@/stores/auth'

const route = useRoute()
const router = useRouter()
const themeStore = useAdminThemeStore()
const authStore = useAuthStore()
const collapsed = ref(false)

const legacyGiftCardMenus = [
  { key: 'giftCardStaticIndex', label: '礼品卡统计看板' },
  { key: 'TzGiftCardCreateIndex', label: '制卡管理' },
  { key: 'TzGiftCardStoreManageIndex', label: '库管管理' },
  { key: 'TzGiftCardSellManageIndex', label: '销售管理' },
  { key: 'index', label: '礼品卡主列表' },
  { key: 'group', label: '礼品卡分组' },
  { key: 'useRecord', label: '礼品卡使用记录' },
  { key: 'recycling', label: '礼品卡回收管理' },
  { key: 'workflow', label: '礼品卡审批工作流' },
  { key: 'setting', label: '礼品卡参数设置' }
]

function onSelectPreset(preset: AdminThemePreset) {
  themeStore.applyPreset(preset)
}

function onLogout() {
  authStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.admin-shell {
  width: 100%;
  height: 100vh;
}
.admin-aside {
  background: var(--admin-sidebar-bg);
  transition: width 0.2s;
  display: flex;
  flex-direction: column;
  border-right: 1px solid var(--admin-border);
}
.brand-bar {
  height: 56px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}
.brand-title {
  color: #f8fafc;
  font-weight: 700;
  font-size: 15px;
  letter-spacing: 0.5px;
}
.menu-scroll {
  flex: 1;
}
.admin-header {
  height: 56px;
  background: var(--admin-card-bg);
  border-bottom: 1px solid var(--admin-border);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}
.header-left, .header-right {
  display: flex;
  align-items: center;
  gap: 12px;
}
.page-title {
  font-size: 15px;
  font-weight: 600;
}
.color-dot {
  display: inline-block;
  width: 10px;
  height: 10px;
  border-radius: 50%;
  margin-right: 6px;
}
.admin-main {
  background: var(--admin-bg);
  padding: 18px;
  overflow-y: auto;
}
</style>
