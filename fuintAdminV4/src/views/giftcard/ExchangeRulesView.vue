<template>
  <div class="page-card">
    <div style="display: flex; justify-content: space-between; margin-bottom: 14px">
      <h3 style="margin: 0">卡券与礼品卡双向兑换映射规则白名单</h3>
      <el-button type="primary" size="small" @click="openNew">新增白名单规则</el-button>
    </div>

    <el-table :data="rules" border stripe>
      <el-table-column prop="ruleCode" label="规则编码" width="130" />
      <el-table-column prop="ruleName" label="规则名称" />
      <el-table-column prop="direction" label="允许方向" width="160">
        <template #default="{ row }">
          <el-tag>{{ dirLabel(row.direction) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="couponId" label="线上券ID" width="90" />
      <el-table-column prop="giftCardGroupId" label="礼品卡组ID" width="100" />
      <el-table-column label="配比(券:卡)" width="100">
        <template #default="{ row }">{{ row.couponQty }} : {{ row.giftCardQty }}</template>
      </el-table-column>
      <el-table-column prop="giftCardFaceAmt" label="卡面额(元)" width="100" />
      <el-table-column prop="auditAmountLimit" label="审批金额阈值" width="115" />
      <el-table-column prop="reverseHoursLimit" label="冲正窗口(h)" width="105" />
      <el-table-column label="操作" width="90">
        <template #default="{ row }">
          <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" title="配置双向兑换映射规则" width="580px">
      <el-form :model="form" label-width="130px" size="small">
        <el-form-item label="规则名称"><el-input v-model="form.ruleName" /></el-form-item>
        <el-form-item label="兑换方向">
          <el-select v-model="form.direction" style="width: 100%">
            <el-option label="双向互换 (BIDIRECTIONAL)" value="BIDIRECTIONAL" />
            <el-option label="仅线上券 → 线下卡" value="ONLINE_TO_OFFLINE" />
            <el-option label="仅线下卡 → 线上券" value="OFFLINE_TO_ONLINE" />
          </el-select>
        </el-form-item>
        <el-form-item label="线上卡券模板ID"><el-input-number v-model="form.couponId" :min="1" /></el-form-item>
        <el-form-item label="线下礼品卡分组ID"><el-input-number v-model="form.giftCardGroupId" :min="0" /></el-form-item>
        <el-form-item label="配比（线上券张数）"><el-input-number v-model="form.couponQty" :min="1" /></el-form-item>
        <el-form-item label="配比（线下卡张数）"><el-input-number v-model="form.giftCardQty" :min="1" /></el-form-item>
        <el-form-item label="要求卡面额(元)"><el-input-number v-model="form.giftCardFaceAmt" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="金额校验模式">
          <el-radio-group v-model="form.amountCheckMode">
            <el-radio value="STRICT_EQUAL">严格等面值</el-radio>
            <el-radio value="MIN_THRESHOLD">源面值 ≥ 目标</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="二级审批金额阈值"><el-input-number v-model="form.auditAmountLimit" :min="0" /></el-form-item>
        <el-form-item label="二级审批张数阈值"><el-input-number v-model="form.auditCountLimit" :min="1" /></el-form-item>
        <el-form-item label="允许冲正小时数"><el-input-number v-model="form.reverseHoursLimit" :min="1" :max="168" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="visible = false">取消</el-button>
        <el-button type="primary" @click="onSave">保存规则</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { exchangeApi, type ExchangeRule } from '@/api/exchange'

const rules = ref<ExchangeRule[]>([])
const visible = ref(false)
const form = reactive<ExchangeRule>({
  ruleName: '',
  direction: 'BIDIRECTIONAL',
  couponId: 1,
  couponQty: 1,
  giftCardGroupId: 0,
  giftCardFaceAmt: 100,
  giftCardQty: 1,
  amountCheckMode: 'STRICT_EQUAL',
  requireCardPass: 0,
  auditAmountLimit: 5000,
  auditCountLimit: 10,
  reverseHoursLimit: 24,
  status: 1
})

function dirLabel(d: string) {
  if (d === 'BIDIRECTIONAL') return '双向互换'
  if (d === 'ONLINE_TO_OFFLINE') return '线上→线下'
  return '线下→线上'
}

async function load() {
  const res = await exchangeApi.pageRules({ pageNo: 1, pageSize: 50 })
  rules.value = res?.records || []
}

function openNew() {
  Object.assign(form, {
    id: undefined,
    ruleName: '100元通用线上下互换规则',
    direction: 'BIDIRECTIONAL',
    couponId: 1,
    couponQty: 1,
    giftCardGroupId: 0,
    giftCardFaceAmt: 100,
    giftCardQty: 1,
    amountCheckMode: 'STRICT_EQUAL',
    auditAmountLimit: 5000,
    auditCountLimit: 10,
    reverseHoursLimit: 24,
    status: 1
  })
  visible.value = true
}

function openEdit(row: ExchangeRule) {
  Object.assign(form, row)
  visible.value = true
}

async function onSave() {
  await exchangeApi.saveRule({ ...form })
  ElMessage.success('白名单规则保存成功')
  visible.value = false
  await load()
}

onMounted(load)
</script>
