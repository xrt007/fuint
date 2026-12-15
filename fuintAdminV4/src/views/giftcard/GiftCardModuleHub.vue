<template>
  <div class="page-card">
    <h3 style="margin-top: 0">礼品卡管理业务模块：{{ moduleKey }}</h3>
    <p style="color: var(--admin-muted); font-size: 13px">
      当前模块已与后端 <code>/tz/giftCard/**</code>（Spring Boot 3.4 + JDK 21）全量兼容对接，原有 15 项礼品卡核心子菜单仍保留在左侧二级下拉菜单中；如需切换传统 Vue 2 视图过渡页，可直接点击下方按钮访问。
    </p>
    <div style="display: flex; gap: 10px; margin-top: 14px">
      <el-button type="primary" @click="openLegacy">在新标签页打开现网模块视图</el-button>
      <el-button @click="router.push('/giftcard/exchange-workbench')">前往线上下卡券双向兑换工作台</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const moduleKey = computed(() => String(route.params.module || 'giftCardStaticIndex'))

function openLegacy() {
  window.open(`/admin/#/tz/tzGiftCard/${moduleKey.value}`, '_blank')
}
</script>
