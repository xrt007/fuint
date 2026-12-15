<template>
  <div class="studio-wrap">
    <!-- 左栏：皮肤画廊与操作 -->
    <div class="page-card left-col">
      <div class="panel-header">
        <h3>皮肤主题库（内置 + 自定义）</h3>
        <div style="display: flex; gap: 8px">
          <el-button size="small" type="primary" @click="onCreateBlank">新建皮肤</el-button>
          <el-button size="small" @click="importVisible = true">导入 .skin.json</el-button>
        </div>
      </div>

      <div class="skin-grid">
        <div
          v-for="item in themes"
          :key="item.id"
          class="skin-card"
          :class="{ active: current?.id === item.id }"
          @click="selectTheme(item)"
        >
          <div class="swatch-bar" :style="{ background: parseTokens(item)['--brand-primary'] || '#0F766E' }">
            <span>{{ item.skinName }}</span>
            <el-tag size="small" :type="item.status === 1 ? 'success' : 'info'">
              {{ item.status === 1 ? '已发布' : '草稿' }}
            </el-tag>
          </div>
          <div class="swatch-meta">
            <span>{{ item.skinCode }} · v{{ item.version }}</span>
            <div class="card-actions" @click.stop>
              <el-button link size="small" @click="onClone(item)">克隆</el-button>
              <el-button link size="small" type="primary" @click="onExport(item)">导出</el-button>
              <el-button link size="small" type="success" @click="onApplyToAdmin(item)">同步后台</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 中栏：可视化 Token & TabBar 编辑器 -->
    <div v-if="current" class="page-card mid-col">
      <div class="panel-header">
        <h3>可视化皮肤工坊：{{ current.skinName }}</h3>
        <div style="display: flex; gap: 8px">
          <el-button size="small" @click="onSave">保存草稿</el-button>
          <el-button size="small" type="primary" @click="onPublish">发布热更新</el-button>
        </div>
      </div>

      <el-form label-width="110px" size="small">
        <el-form-item label="皮肤名称">
          <el-input v-model="current.skinName" />
        </el-form-item>
        <el-form-item label="明暗模式">
          <el-radio-group v-model="current.mode">
            <el-radio value="light">亮色模式</el-radio>
            <el-radio value="dark">暗黑模式</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="C端可选切换">
          <el-switch v-model="current.allowUserSelect" :active-value="1" :inactive-value="0" />
        </el-form-item>

        <el-divider content-position="left">Design Tokens 色板与圆角</el-divider>
        <div class="token-grid">
          <el-form-item label="品牌主色">
            <el-color-picker v-model="editConfig.tokens['--brand-primary']" @change="syncThemeToken" />
            <span class="hex-label">{{ editConfig.tokens['--brand-primary'] }}</span>
          </el-form-item>
          <el-form-item label="辅助强调色">
            <el-color-picker v-model="editConfig.tokens['--brand-accent']" />
            <span class="hex-label">{{ editConfig.tokens['--brand-accent'] }}</span>
          </el-form-item>
          <el-form-item label="页面底色">
            <el-color-picker v-model="editConfig.tokens['--bg-page']" />
            <span class="hex-label">{{ editConfig.tokens['--bg-page'] }}</span>
          </el-form-item>
          <el-form-item label="卡片底色">
            <el-color-picker v-model="editConfig.tokens['--bg-card']" />
            <span class="hex-label">{{ editConfig.tokens['--bg-card'] }}</span>
          </el-form-item>
          <el-form-item label="主文字色">
            <el-color-picker v-model="editConfig.tokens['--text-primary']" />
          </el-form-item>
          <el-form-item label="卡片圆角">
            <el-select v-model="editConfig.tokens['--radius-md']" style="width: 110px">
              <el-option label="极简 4px" value="4px" />
              <el-option label="标准 12px" value="12px" />
              <el-option label="圆润 18px" value="18px" />
            </el-select>
          </el-form-item>
        </div>

        <el-divider content-position="left">自定义动态 TabBar</el-divider>
        <el-form-item label="选中高亮色">
          <el-color-picker v-model="editConfig.tabBar.selectedColor" />
        </el-form-item>
        <el-form-item label="中枢凸起礼卡">
          <el-switch v-model="editConfig.tabBar.floatingCenter" />
        </el-form-item>
      </el-form>
    </div>

    <!-- 右栏：375px 仿真手机实时预览 -->
    <div v-if="current" class="right-col">
      <div class="phone-frame" :style="previewStyle">
        <div class="sim-nav" :style="{ background: editConfig.tokens['--brand-primary'], color: '#fff' }">
          <span>兴创会员商城 · 皮肤预览</span>
        </div>
        <div class="sim-body" :style="{ background: editConfig.tokens['--bg-page'], color: editConfig.tokens['--text-primary'] }">
          <div class="sim-hero" :style="{ background: editConfig.tokens['--brand-primary'], borderRadius: editConfig.tokens['--radius-md'] }">
            <div style="font-size: 15px; font-weight: 700">兴创尊享会员 · 礼遇升级</div>
            <div style="font-size: 12px; opacity: 0.9; margin-top: 4px">余额 ¥1,280.00 · 积分 3,560</div>
          </div>
          <div class="sim-card" :style="{ background: editConfig.tokens['--bg-card'], borderRadius: editConfig.tokens['--radius-md'] }">
            <div style="font-weight: 600; margin-bottom: 8px">兴创礼品卡专区</div>
            <div class="sim-btn" :style="{ background: editConfig.tokens['--brand-primary'], color: '#fff' }">
              扫码激活 / 线上卡券互通
            </div>
          </div>
          <div class="sim-card" :style="{ background: editConfig.tokens['--bg-card'], borderRadius: editConfig.tokens['--radius-md'] }">
            <div style="font-weight: 600; margin-bottom: 6px">精选推荐商品</div>
            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 8px">
              <div class="sim-goods" :style="{ borderColor: editConfig.tokens['--border-color'] }">
                <div class="sim-goods-img">礼盒 A</div>
                <div :style="{ color: editConfig.tokens['--brand-primary'], fontWeight: 700 }">¥299.00</div>
              </div>
              <div class="sim-goods" :style="{ borderColor: editConfig.tokens['--border-color'] }">
                <div class="sim-goods-img">礼盒 B</div>
                <div :style="{ color: editConfig.tokens['--brand-primary'], fontWeight: 700 }">¥599.00</div>
              </div>
            </div>
          </div>
        </div>
        <div class="sim-tabbar" :style="{ background: editConfig.tabBar.bgColor, borderTop: `1px solid ${editConfig.tabBar.borderColor}` }">
          <div
            v-for="(tab, idx) in editConfig.tabBar.items"
            :key="tab.pagePath"
            class="sim-tab"
            :style="{ color: idx === 0 ? editConfig.tabBar.selectedColor : editConfig.tabBar.textColor }"
          >
            {{ tab.text }}
          </div>
        </div>
      </div>
    </div>

    <!-- 导入 .skin.json 弹窗 -->
    <el-dialog v-model="importVisible" title="导入标准 .skin.json 皮肤包" width="560px">
      <el-input v-model="importRawJson" type="textarea" :rows="10" placeholder="粘贴标准 .skin.json 内容..." />
      <template #footer>
        <el-button @click="importVisible = false">取消</el-button>
        <el-button type="primary" @click="onImportSubmit">校验并导入</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { skinApi, type SkinThemeRecord } from '@/api/skin'
import { useAdminThemeStore } from '@/stores/theme'

const adminTheme = useAdminThemeStore()
const themes = ref<SkinThemeRecord[]>([])
const current = ref<SkinThemeRecord | null>(null)
const importVisible = ref(false)
const importRawJson = ref('')

const editConfig = reactive<any>({
  tokens: {
    '--brand-primary': '#0F766E',
    '--brand-accent': '#14B8A6',
    '--bg-page': '#F8FAFC',
    '--bg-card': '#FFFFFF',
    '--text-primary': '#0F172A',
    '--border-color': '#E2E8F0',
    '--radius-md': '12px',
    '--wot-color-theme': '#0F766E'
  },
  navigationBar: { frontColor: '#ffffff', backgroundColor: '#0F766E' },
  tabBar: {
    bgColor: '#FFFFFF',
    borderColor: '#E2E8F0',
    textColor: '#64748B',
    selectedColor: '#0F766E',
    floatingCenter: false,
    items: [
      { pagePath: '/pages/index/index', text: '首页' },
      { pagePath: '/pages/category/index', text: '分类' },
      { pagePath: '/subPackages/giftcard/home', text: '礼品卡' },
      { pagePath: '/pages/user/index', text: '我的' }
    ]
  }
})

const previewStyle = computed(() => ({ ...editConfig.tokens }))

function parseTokens(item: SkinThemeRecord) {
  try {
    return JSON.parse(item.skinConfigJson)?.tokens || {}
  } catch {
    return {}
  }
}

function selectTheme(item: SkinThemeRecord) {
  current.value = { ...item }
  try {
    const parsed = JSON.parse(item.skinConfigJson)
    Object.assign(editConfig.tokens, parsed.tokens || {})
    if (parsed.tabBar) Object.assign(editConfig.tabBar, parsed.tabBar)
    if (parsed.navigationBar) Object.assign(editConfig.navigationBar, parsed.navigationBar)
  } catch {
    // keep defaults
  }
}

function syncThemeToken() {
  editConfig.tokens['--wot-color-theme'] = editConfig.tokens['--brand-primary']
  editConfig.tabBar.selectedColor = editConfig.tokens['--brand-primary']
  editConfig.navigationBar.backgroundColor = editConfig.tokens['--brand-primary']
}

async function loadThemes() {
  const res = await skinApi.pageThemes({ page: 1, pageSize: 50 })
  themes.value = res?.records || []
  if (themes.value.length && !current.value) {
    selectTheme(themes.value[0])
  }
}

async function onCreateBlank() {
  const created = await skinApi.createTheme({
    skinCode: `custom-${Date.now() % 100000}`,
    skinName: '新品牌自定义皮肤',
    category: 'BRAND',
    mode: 'light',
    version: '1.0.0',
    allowUserSelect: 1,
    status: 0,
    skinConfigJson: JSON.stringify({ schemaVersion: '1.0.0', ...editConfig })
  })
  ElMessage.success('已创建新皮肤草稿')
  await loadThemes()
  selectTheme(created)
}

async function onSave() {
  if (!current.value?.id) return
  current.value.skinConfigJson = JSON.stringify({
    schemaVersion: '1.0.0',
    skinCode: current.value.skinCode,
    skinName: current.value.skinName,
    mode: current.value.mode,
    version: current.value.version,
    ...editConfig
  })
  await skinApi.updateTheme(current.value)
  ElMessage.success('皮肤配置已保存')
  await loadThemes()
}

async function onPublish() {
  if (!current.value?.id) return
  await onSave()
  await skinApi.publishTheme(current.value.id)
  ElMessage.success('已发布并刷新 Redis 热更新缓存，小程序免提审即时生效')
  await loadThemes()
}

async function onClone(item: SkinThemeRecord) {
  if (!item.id) return
  await skinApi.cloneTheme(item.id, `${item.skinName}（派生）`)
  ElMessage.success('克隆成功')
  await loadThemes()
}

function onExport(item: SkinThemeRecord) {
  if (!item.id) return
  window.open(skinApi.exportSkinUrl(item.id), '_blank')
}

function onApplyToAdmin(item: SkinThemeRecord) {
  const tokens = parseTokens(item)
  adminTheme.applyPreset({
    code: item.skinCode,
    name: item.skinName,
    primary: tokens['--brand-primary'] || '#0F766E',
    dark: item.mode === 'dark'
  })
  ElMessage.success(`管理后台已同步切换至「${item.skinName}」`)
}

async function onImportSubmit() {
  await skinApi.importSkin(importRawJson.value)
  ElMessage.success('皮肤包校验并导入成功')
  importVisible.value = false
  importRawJson.value = ''
  await loadThemes()
}

onMounted(loadThemes)
</script>

<style scoped>
.studio-wrap {
  display: grid;
  grid-template-columns: 320px 1fr 395px;
  gap: 16px;
  align-items: start;
}
.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 14px;
}
.panel-header h3 {
  margin: 0;
  font-size: 15px;
}
.skin-grid {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.skin-card {
  border: 1.5px solid var(--admin-border);
  border-radius: 10px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.2s;
}
.skin-card.active {
  border-color: var(--el-color-primary);
  box-shadow: 0 4px 16px rgba(15, 118, 110, 0.16);
}
.swatch-bar {
  padding: 10px 12px;
  color: #fff;
  font-weight: 600;
  font-size: 13px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.swatch-meta {
  padding: 8px 12px;
  font-size: 12px;
  color: var(--admin-muted);
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.token-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 4px;
}
.hex-label {
  margin-left: 8px;
  font-size: 12px;
  color: var(--admin-muted);
}
.sim-nav {
  height: 44px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  font-size: 14px;
}
.sim-body {
  flex: 1;
  padding: 12px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.sim-hero {
  padding: 18px 14px;
  color: #fff;
}
.sim-card {
  padding: 12px;
}
.sim-btn {
  padding: 8px 12px;
  border-radius: 8px;
  text-align: center;
  font-size: 12px;
  font-weight: 600;
}
.sim-goods {
  border: 1px solid;
  border-radius: 8px;
  padding: 8px;
  font-size: 12px;
}
.sim-goods-img {
  height: 64px;
  background: rgba(148, 163, 184, 0.18);
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 6px;
}
.sim-tabbar {
  height: 52px;
  display: flex;
  align-items: center;
  justify-content: space-around;
  font-size: 12px;
  font-weight: 600;
}
</style>
