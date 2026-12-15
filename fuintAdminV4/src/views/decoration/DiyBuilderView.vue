<template>
  <div class="builder-root">
    <!-- 顶部操作栏 -->
    <div class="page-card builder-toolbar">
      <div style="display: flex; align-items: center; gap: 12px">
        <strong>正在装修：</strong>
        <el-input v-model="pageName" size="small" style="width: 220px" />
        <el-select v-model="previewPrimary" size="small" style="width: 150px" placeholder="切换预览皮肤">
          <el-option label="兴创青绿" value="#0F766E" />
          <el-option label="黑金尊享" value="#C5A059" />
          <el-option label="春节喜庆红" value="#DC2626" />
          <el-option label="中秋雅金" value="#B45309" />
        </el-select>
      </div>
      <div style="display: flex; gap: 8px">
        <el-button size="small" @click="onOpenVersions">历史版本与回滚</el-button>
        <el-button size="small" @click="onGeneratePreview">生成真机预览码</el-button>
        <el-button size="small" @click="onSaveDraft">保存草稿</el-button>
        <el-button size="small" type="primary" @click="onPublish">发布上线</el-button>
      </div>
    </div>

    <!-- 三栏核心画布 -->
    <div class="builder-columns">
      <!-- 左栏：16+ 组件物料库 -->
      <div class="page-card palette-col">
        <h4 class="col-title">组件物料库（点击添加）</h4>
        <div v-for="cat in categories" :key="cat.key" class="cat-group">
          <div class="cat-label">{{ cat.label }}</div>
          <div class="meta-grid">
            <div
              v-for="meta in metas.filter((m) => m.category === cat.key)"
              :key="meta.componentType"
              class="meta-item"
              @click="addBlock(meta)"
            >
              <div class="meta-name">{{ meta.componentName }}</div>
              <div class="meta-code">{{ meta.componentType }}</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 中栏：375px 仿真手机画布（支持 SortableJS 拖拽排序） -->
      <div class="canvas-col">
        <div class="phone-frame">
          <div class="canvas-nav" :style="{ background: previewPrimary }">{{ pageName }}</div>
          <div ref="canvasListRef" class="canvas-body">
            <div
              v-for="(blk, idx) in schema.components"
              :key="blk.id"
              class="canvas-block"
              :class="{ selected: selectedId === blk.id }"
              @click="selectedId = blk.id"
            >
              <div class="block-badge">
                <span>{{ idx + 1 }}. {{ getMetaName(blk.type) }}</span>
                <div class="block-ops" @click.stop>
                  <el-button link size="small" @click="moveBlock(idx, -1)">上移</el-button>
                  <el-button link size="small" @click="moveBlock(idx, 1)">下移</el-button>
                  <el-button link size="small" type="danger" @click="removeBlock(idx)">删</el-button>
                </div>
              </div>
              <div class="block-preview" :style="{ borderColor: previewPrimary }">
                <span v-if="blk.type === 'DiyGiftCardZone'">🎁 {{ blk.props?.title || '兴创尊享礼品卡专区' }}</span>
                <span v-else-if="blk.type === 'DiyBanner'">🖼️ 轮播焦点图（高度 {{ blk.props?.heightRpx || 320 }}rpx）</span>
                <span v-else-if="blk.type === 'DiyGoodsList'">🛍️ 精选商品流（{{ blk.props?.layout || 'grid-2' }} · {{ blk.props?.limit || 10 }}条）</span>
                <span v-else-if="blk.type === 'DiyCouponZone'">🎫 {{ blk.props?.title || '领券中心专区' }}</span>
                <span v-else-if="blk.type === 'DiyNavGrid'">🧭 金刚区导航（{{ blk.props?.columns || 4 }} 列）</span>
                <span v-else>🧩 {{ getMetaName(blk.type) }} ({{ blk.id }})</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 右栏：动态属性面板 -->
      <div class="page-card props-col">
        <h4 class="col-title">属性面板（JSON Schema 实时绑定）</h4>
        <div v-if="selectedBlock">
          <el-form label-position="top" size="small">
            <el-form-item label="组件标识">
              <el-input :model-value="`${selectedBlock.type} (${selectedBlock.id})`" disabled />
            </el-form-item>
            <el-form-item label="是否显示">
              <el-switch v-model="selectedBlock.visible" />
            </el-form-item>
            <el-form-item label="跟随当前皮肤 Token">
              <el-switch v-model="selectedBlock.style.followSkin" />
            </el-form-item>
            <el-form-item v-if="'title' in selectedBlock.props" label="标题文案">
              <el-input v-model="selectedBlock.props.title" />
            </el-form-item>
            <el-form-item v-if="'subTitle' in selectedBlock.props" label="副标题">
              <el-input v-model="selectedBlock.props.subTitle" />
            </el-form-item>
            <el-form-item v-if="'placeholder' in selectedBlock.props" label="搜索占位提示">
              <el-input v-model="selectedBlock.props.placeholder" />
            </el-form-item>
            <el-form-item v-if="'limit' in selectedBlock.props" label="展示条数">
              <el-input-number v-model="selectedBlock.props.limit" :min="1" :max="30" />
            </el-form-item>
            <el-form-item v-if="'layout' in selectedBlock.props" label="排列版式">
              <el-select v-model="selectedBlock.props.layout" style="width: 100%">
                <el-option label="双列瀑布流 (grid-2)" value="grid-2" />
                <el-option label="单列大图 (list-1)" value="list-1" />
                <el-option label="横向滑动 (scroll-x)" value="scroll-x" />
              </el-select>
            </el-form-item>
            <el-form-item label="高级 Props JSON">
              <el-input
                :model-value="JSON.stringify(selectedBlock.props, null, 2)"
                type="textarea"
                :rows="8"
                @change="onEditRawProps"
              />
            </el-form-item>
          </el-form>
        </div>
        <el-empty v-else description="点击中间画布任意组件编辑属性" />
      </div>
    </div>

    <!-- 历史版本弹窗 -->
    <el-dialog v-model="verVisible" title="发布历史版本与一键回滚" width="600px">
      <el-table :data="versions" border size="small">
        <el-table-column prop="versionNo" label="版本" width="70">
          <template #default="{ row }">v{{ row.versionNo }}</template>
        </el-table-column>
        <el-table-column prop="changeLog" label="变更说明" />
        <el-table-column prop="publishBy" label="发布人" width="100" />
        <el-table-column prop="publishTime" label="发布时间" width="160" />
        <el-table-column label="操作" width="90">
          <template #default="{ row }">
            <el-button link type="danger" @click="onRollback(row.id)">回滚</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute } from 'vue-router'
import Sortable from 'sortablejs'
import { ElMessage, ElMessageBox } from 'element-plus'
import { diyApi, type DiyComponentMeta, type DiyPageVersion } from '@/api/diy'

const route = useRoute()
const pageId = ref<number>(Number(route.params.id || 1))
const pageName = ref('兴创标准默认首页')
const previewPrimary = ref('#0F766E')
const metas = ref<DiyComponentMeta[]>([])
const selectedId = ref<string>('')
const canvasListRef = ref<HTMLElement | null>(null)
const verVisible = ref(false)
const versions = ref<DiyPageVersion[]>([])

const categories = [
  { key: 'BASIC', label: '基础导航' },
  { key: 'MARKETING', label: '视觉营销' },
  { key: 'BUSINESS', label: '业务转化（含礼品卡）' }
]

const schema = reactive<{ pageConfig: any; components: any[] }>({
  pageConfig: { title: '兴创会员商城', followSkin: true },
  components: []
})

const selectedBlock = computed(() => schema.components.find((c) => c.id === selectedId.value) || null)

function getMetaName(type: string) {
  return metas.value.find((m) => m.componentType === type)?.componentName || type
}

function addBlock(meta: DiyComponentMeta) {
  let defaultProps = {}
  try {
    defaultProps = JSON.parse(meta.defaultPropsJson)
  } catch {
    defaultProps = {}
  }
  const id = `blk_${meta.componentType.toLowerCase()}_${Date.now() % 100000}`
  schema.components.push({
    id,
    type: meta.componentType,
    visible: true,
    style: { paddingX: 12, marginTop: 10, followSkin: true },
    props: defaultProps
  })
  selectedId.value = id
}

function moveBlock(idx: number, delta: number) {
  const target = idx + delta
  if (target < 0 || target >= schema.components.length) return
  const [moved] = schema.components.splice(idx, 1)
  schema.components.splice(target, 0, moved)
}

function removeBlock(idx: number) {
  schema.components.splice(idx, 1)
}

function onEditRawProps(val: string) {
  if (!selectedBlock.value) return
  try {
    selectedBlock.value.props = JSON.parse(val)
  } catch {
    ElMessage.warning('JSON 格式有误，未应用')
  }
}

async function onSaveDraft() {
  await diyApi.saveDraft({
    id: pageId.value,
    pageName: pageName.value,
    draftSchemaJson: JSON.stringify({ schemaVersion: '1.0.0', pageType: 'HOME', ...schema })
  })
  ElMessage.success('装修草稿已保存')
}

async function onPublish() {
  await onSaveDraft()
  const ver = await diyApi.publishPage(pageId.value, '可视化拖拽装修发布')
  ElMessage.success(`发布成功（v${ver.versionNo}），小程序首页已同步热生效`)
}

async function onOpenVersions() {
  versions.value = (await diyApi.listVersions(pageId.value)) || []
  verVisible.value = true
}

async function onRollback(versionId: number) {
  await diyApi.rollbackVersion(pageId.value, versionId)
  ElMessage.success('已一键回滚至历史版本')
  verVisible.value = false
  await loadPage()
}

async function onGeneratePreview() {
  const res = await diyApi.createPreviewQrcode(pageId.value)
  ElMessageBox.alert(`真机预览路径：${res.miniappPath}（有效期 ${res.expireMinutes} 分钟）`, '真机扫码预览凭证')
}

async function loadPage() {
  const [metaList, detail] = await Promise.all([diyApi.listComponentMetas(), diyApi.getDetail(pageId.value)])
  metas.value = metaList || []
  if (detail) {
    pageName.value = detail.pageName
    try {
      const parsed = JSON.parse(detail.draftSchemaJson)
      schema.pageConfig = parsed.pageConfig || { title: detail.pageName, followSkin: true }
      schema.components = parsed.components || []
      if (schema.components.length) selectedId.value = schema.components[0].id
    } catch {
      schema.components = []
    }
  }
}

onMounted(async () => {
  await loadPage()
  if (canvasListRef.value) {
    Sortable.create(canvasListRef.value, {
      animation: 180,
      onEnd: (evt) => {
        if (evt.oldIndex !== undefined && evt.newIndex !== undefined) {
          const [moved] = schema.components.splice(evt.oldIndex, 1)
          schema.components.splice(evt.newIndex, 0, moved)
        }
      }
    })
  }
})
</script>

<style scoped>
.builder-root {
  display: flex;
  flex-direction: column;
  gap: 14px;
}
.builder-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 18px;
}
.builder-columns {
  display: grid;
  grid-template-columns: 280px 395px 1fr;
  gap: 16px;
  align-items: start;
}
.col-title {
  margin: 0 0 12px;
  font-size: 14px;
}
.cat-group {
  margin-bottom: 14px;
}
.cat-label {
  font-size: 12px;
  font-weight: 700;
  color: var(--admin-muted);
  margin-bottom: 8px;
}
.meta-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 8px;
}
.meta-item {
  border: 1px solid var(--admin-border);
  border-radius: 8px;
  padding: 8px;
  cursor: pointer;
  transition: border-color 0.2s;
}
.meta-item:hover {
  border-color: var(--el-color-primary);
}
.meta-name {
  font-size: 12px;
  font-weight: 600;
}
.meta-code {
  font-size: 10px;
  color: var(--admin-muted);
  margin-top: 2px;
}
.canvas-nav {
  height: 44px;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  font-size: 14px;
}
.canvas-body {
  flex: 1;
  background: #f8fafc;
  padding: 10px;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.canvas-block {
  background: #fff;
  border: 1.5px solid #e2e8f0;
  border-radius: 10px;
  padding: 8px 10px;
  cursor: move;
  color: #0f172a;
}
.canvas-block.selected {
  border-color: var(--el-color-primary);
  box-shadow: 0 4px 12px rgba(15, 118, 110, 0.16);
}
.block-badge {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 11px;
  color: #64748b;
  margin-bottom: 6px;
}
.block-preview {
  padding: 10px;
  border-radius: 6px;
  background: #f1f5f9;
  border-left: 3px solid;
  font-size: 12px;
  font-weight: 600;
}
</style>
