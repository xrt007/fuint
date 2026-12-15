<template>
  <div class="page-card">
    <div style="display: flex; justify-content: space-between; margin-bottom: 14px">
      <h3 style="margin: 0">页面模板管理（首页 / 专题活动页 / 礼品卡专页）</h3>
      <el-button type="primary" size="small" @click="createVisible = true">新建微页面</el-button>
    </div>

    <el-table :data="pages" border stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="pageName" label="页面名称" />
      <el-table-column prop="pageCode" label="页面编码" width="180" />
      <el-table-column prop="pageType" label="类型" width="120">
        <template #default="{ row }">
          <el-tag>{{ row.pageType }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '已发布' : '草稿' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240">
        <template #default="{ row }">
          <el-button link type="primary" @click="router.push(`/decoration/diy-builder/${row.id}`)">进入装修</el-button>
          <el-button link @click="onClone(row)">克隆</el-button>
          <el-button link type="success" @click="openBind(row)">投放绑定</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="createVisible" title="新建 DIY 页面模板" width="460px">
      <el-form :model="newForm" label-width="90px">
        <el-form-item label="页面名称"><el-input v-model="newForm.pageName" /></el-form-item>
        <el-form-item label="页面编码"><el-input v-model="newForm.pageCode" placeholder="如 giftcard_vip" /></el-form-item>
        <el-form-item label="页面类型">
          <el-select v-model="newForm.pageType" style="width: 100%">
            <el-option label="小程序首页 (HOME)" value="HOME" />
            <el-option label="专题活动页 (TOPIC)" value="TOPIC" />
            <el-option label="礼品卡专页 (GIFTCARD)" value="GIFTCARD" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="createVisible = false">取消</el-button>
        <el-button type="primary" @click="onCreate">创建并进入装修</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="bindVisible" title="配置多门店 / 皮肤联动投放规则" width="480px">
      <el-form :model="bindForm" label-width="100px">
        <el-form-item label="绑定维度">
          <el-select v-model="bindForm.bindType" style="width: 100%">
            <el-option label="皮肤联动首页 (SKIN)" value="SKIN" />
            <el-option label="门店专属首页 (STORE)" value="STORE" />
            <el-option label="商户默认首页 (MERCHANT)" value="MERCHANT" />
            <el-option label="定时档期首页 (SCHEDULE)" value="SCHEDULE" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="bindForm.bindType === 'STORE'" label="门店ID">
          <el-input-number v-model="bindForm.storeId" :min="0" />
        </el-form-item>
        <el-form-item v-if="bindForm.bindType === 'SKIN'" label="皮肤ID">
          <el-input-number v-model="bindForm.skinId" :min="1" />
        </el-form-item>
        <el-form-item label="优先级"><el-input-number v-model="bindForm.priority" :min="1" :max="999" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="bindVisible = false">取消</el-button>
        <el-button type="primary" @click="onSaveBind">保存绑定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { diyApi, type DiyPageTemplate } from '@/api/diy'

const router = useRouter()
const pages = ref<DiyPageTemplate[]>([])
const createVisible = ref(false)
const bindVisible = ref(false)

const newForm = reactive<{ pageName: string; pageCode: string; pageType: 'HOME' | 'TOPIC' | 'GIFTCARD' }>({
  pageName: '',
  pageCode: '',
  pageType: 'GIFTCARD'
})

const bindForm = reactive({
  pageId: 1,
  bindType: 'SKIN',
  storeId: 0,
  skinId: 1,
  priority: 100
})

async function loadPages() {
  const res = await diyApi.listPages({ page: 1, pageSize: 50 })
  pages.value = res?.records || []
}

async function onCreate() {
  const created = await diyApi.createPage(newForm)
  ElMessage.success('页面模板创建成功')
  createVisible.value = false
  router.push(`/decoration/diy-builder/${created.id}`)
}

async function onClone(row: DiyPageTemplate) {
  if (!row.id) return
  await diyApi.clonePage(row.id)
  ElMessage.success('已复制模板')
  await loadPages()
}

function openBind(row: DiyPageTemplate) {
  bindForm.pageId = row.id || 1
  bindVisible.value = true
}

async function onSaveBind() {
  await diyApi.saveBinding({ ...bindForm })
  ElMessage.success('投放绑定已生效')
  bindVisible.value = false
}

onMounted(loadPages)
</script>
