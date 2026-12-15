<template>
  <div class="page-card">
    <div style="display: flex; justify-content: space-between; margin-bottom: 14px">
      <h3 style="margin: 0">皮肤投放与节日定时换肤排期（5 级路由仲裁）</h3>
      <el-button type="primary" size="small" @click="openCreate">新增投放规则</el-button>
    </div>

    <el-table :data="rules" border stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="scopeType" label="路由层级" width="130">
        <template #default="{ row }">
          <el-tag>{{ scopeLabels[row.scopeType] || row.scopeType }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="skinId" label="绑定皮肤ID" width="110" />
      <el-table-column prop="storeId" label="门店ID(0=全店)" width="130" />
      <el-table-column prop="allowUserSwitch" label="允许C端换肤" width="120">
        <template #default="{ row }">
          <el-tag :type="row.allowUserSwitch === 1 ? 'success' : 'warning'">
            {{ row.allowUserSwitch === 1 ? '允许' : '锁定品牌' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="startTime" label="定时开始" width="170" />
      <el-table-column prop="endTime" label="定时结束" width="170" />
      <el-table-column prop="priority" label="优先级" width="90" />
      <el-table-column prop="remark" label="备注" />
    </el-table>

    <el-dialog v-model="dialogVisible" title="配置皮肤投放/节日排期规则" width="520px">
      <el-form :model="form" label-width="110px">
        <el-form-item label="路由层级">
          <el-select v-model="form.scopeType" style="width: 100%">
            <el-option label="P2 节日定时皮肤 (SCHEDULE)" value="SCHEDULE" />
            <el-option label="P3 门店专属皮肤 (STORE)" value="STORE" />
            <el-option label="P4 商户默认皮肤 (MERCHANT)" value="MERCHANT" />
            <el-option label="P5 平台兜底皮肤 (PLATFORM)" value="PLATFORM" />
          </el-select>
        </el-form-item>
        <el-form-item label="目标皮肤">
          <el-select v-model="form.skinId" style="width: 100%">
            <el-option v-for="t in themes" :key="t.id" :label="`${t.skinName} (${t.skinCode})`" :value="t.id!" />
          </el-select>
        </el-form-item>
        <el-form-item label="适用门店ID">
          <el-input-number v-model="form.storeId" :min="0" />
        </el-form-item>
        <el-form-item label="允许C端换肤">
          <el-switch v-model="form.allowUserSwitch" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item v-if="form.scopeType === 'SCHEDULE'" label="定时生效窗口">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            value-format="YYYY-MM-DD HH:mm:ss"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
          />
        </el-form-item>
        <el-form-item label="仲裁优先级">
          <el-input-number v-model="form.priority" :min="1" :max="999" />
        </el-form-item>
        <el-form-item label="规则备注">
          <el-input v-model="form.remark" placeholder="例如：2027 春节7天自动切换春节红" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="onSubmit">保存并刷新缓存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { skinApi, type SkinBindingRule, type SkinThemeRecord } from '@/api/skin'

const scopeLabels: Record<string, string> = {
  SCHEDULE: 'P2 节日定时',
  STORE: 'P3 门店专属',
  MERCHANT: 'P4 商户默认',
  PLATFORM: 'P5 平台兜底'
}

const rules = ref<SkinBindingRule[]>([])
const themes = ref<SkinThemeRecord[]>([])
const dialogVisible = ref(false)
const dateRange = ref<string[]>([])
const form = reactive<SkinBindingRule>({
  scopeType: 'SCHEDULE',
  skinId: 1,
  storeId: 0,
  allowUserSwitch: 1,
  priority: 100,
  status: 1,
  remark: ''
})

async function loadData() {
  const [r, t] = await Promise.all([skinApi.listRules(), skinApi.pageThemes({ page: 1, pageSize: 50 })])
  rules.value = r || []
  themes.value = t?.records || []
}

function openCreate() {
  dateRange.value = []
  dialogVisible.value = true
}

async function onSubmit() {
  if (form.scopeType === 'SCHEDULE' && dateRange.value?.length === 2) {
    form.startTime = dateRange.value[0]
    form.endTime = dateRange.value[1]
  }
  await skinApi.saveRule({ ...form })
  ElMessage.success('皮肤投放规则已保存')
  dialogVisible.value = false
  await loadData()
}

onMounted(loadData)
</script>
