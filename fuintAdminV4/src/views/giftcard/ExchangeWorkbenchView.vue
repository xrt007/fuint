<template>
  <div class="workbench-wrap">
    <div class="page-card">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px">
        <div>
          <h3 style="margin: 0">线上卡券 ↔ 线下礼品卡双向兑换工作台（礼品卡管理员专属）</h3>
          <p style="margin: 4px 0 0; font-size: 12px; color: var(--admin-muted)">
            支持扫码枪即时录入、白名单规则校验、幂等防重与企业卡号段批量提交
          </p>
        </div>
        <el-button size="small" @click="downloadTpl">下载企业批量 Excel 模板</el-button>
      </div>

      <el-tabs v-model="activeTab" type="border-card">
        <!-- Tab 1: 方向 A 线上卡券 -> 线下实体礼品卡 -->
        <el-tab-pane label="方向 A：线上卡券 → 线下实体礼品卡" name="ONLINE_TO_OFFLINE">
          <el-form :model="formA" label-width="130px" style="max-width: 680px">
            <el-form-item label="客户线上券核销码" required>
              <el-input v-model="formA.couponCode" placeholder="扫描或输入 mt_user_coupon.code" clearable />
            </el-form-item>
            <el-form-item label="待发放实体礼品卡号" required>
              <el-input v-model="formA.giftCardNo" placeholder="扫描或输入已入库/已出库实体卡 card_no" clearable />
            </el-form-item>
            <el-form-item label="指定映射规则(可选)">
              <el-select v-model="formA.ruleId" clearable placeholder="留空自动按白名单匹配" style="width: 100%">
                <el-option v-for="r in rules" :key="r.id" :label="`${r.ruleName} (${r.ruleCode})`" :value="r.id!" />
              </el-select>
            </el-form-item>
            <el-form-item label="操作备注">
              <el-input v-model="formA.remark" placeholder="如：柜台当面核销换领实体礼卡" />
            </el-form-item>
            <el-form-item>
              <el-button @click="onPrecheck('ONLINE_TO_OFFLINE')">1. 扫码预检</el-button>
              <el-button type="primary" :loading="submitting" @click="onExecute('ONLINE_TO_OFFLINE')">
                2. 确认核销并发放实体卡
              </el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>

        <!-- Tab 2: 方向 B 线下实体礼品卡 -> 线上卡券 -->
        <el-tab-pane label="方向 B：线下实体礼品卡 → 线上卡券" name="OFFLINE_TO_ONLINE">
          <el-form :model="formB" label-width="130px" style="max-width: 680px">
            <el-form-item label="线下实体礼品卡号" required>
              <el-input v-model="formB.giftCardNo" placeholder="扫描或输入已投放未使用的实体卡号" clearable />
            </el-form-item>
            <el-form-item label="礼品卡密码(若需)">
              <el-input v-model="formB.cardPass" placeholder="积分卡/密码卡必填，普通卡可留空" show-password />
            </el-form-item>
            <el-form-item label="接收会员手机号" required>
              <el-input v-model="formB.memberMobile" placeholder="输入目标会员手机号，电子券将直发至其小程序账户" clearable />
            </el-form-item>
            <el-form-item label="指定映射规则(可选)">
              <el-select v-model="formB.ruleId" clearable placeholder="留空自动匹配线下转线上规则" style="width: 100%">
                <el-option v-for="r in rules" :key="r.id" :label="`${r.ruleName} (${r.ruleCode})`" :value="r.id!" />
              </el-select>
            </el-form-item>
            <el-form-item label="操作备注">
              <el-input v-model="formB.remark" placeholder="如：客户持实体礼卡转存线上会员券" />
            </el-form-item>
            <el-form-item>
              <el-button @click="onPrecheck('OFFLINE_TO_ONLINE')">1. 扫码预检</el-button>
              <el-button type="primary" :loading="submitting" @click="onExecute('OFFLINE_TO_ONLINE')">
                2. 核销实体卡并签发线上券
              </el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>

        <!-- Tab 3: 企业大客户卡号段批量兑换 -->
        <el-tab-pane label="企业大客户批量兑换（卡号段）" name="BATCH">
          <el-form :model="batchForm" label-width="130px" style="max-width: 680px">
            <el-form-item label="批量兑换方向">
              <el-radio-group v-model="batchForm.direction">
                <el-radio value="OFFLINE_TO_ONLINE">线下实体卡段 → 批量转线上卡券</el-radio>
                <el-radio value="ONLINE_TO_OFFLINE">线上卡券 → 批量换领线下卡</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="起始卡号" required>
              <el-input v-model="batchForm.startCardNo" placeholder="例如：8800001001" />
            </el-form-item>
            <el-form-item label="结束卡号" required>
              <el-input v-model="batchForm.endCardNo" placeholder="例如：8800001020（单批≤500张）" />
            </el-form-item>
            <el-form-item label="目标企业会员手机" required>
              <el-input v-model="batchForm.memberMobile" placeholder="用于归属企业账户或接收线上卡券" />
            </el-form-item>
            <el-form-item label="映射规则">
              <el-select v-model="batchForm.ruleId" clearable style="width: 100%">
                <el-option v-for="r in rules" :key="r.id" :label="`${r.ruleName} (${r.ruleCode})`" :value="r.id!" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button @click="onBatchPrecheck">执行批量预检</el-button>
              <el-button type="primary" :loading="submitting" @click="onBatchSubmit">提交批量任务</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>

      <!-- 实时预检结果反馈卡片 -->
      <el-alert
        v-if="precheckRes"
        style="margin-top: 16px"
        :type="precheckRes.valid ? (precheckRes.needAudit ? 'warning' : 'success') : 'error'"
        :title="precheckRes.message || '预检结果'"
        show-icon
        :closable="false"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { exchangeApi, type ExchangeRule } from '@/api/exchange'

const activeTab = ref('ONLINE_TO_OFFLINE')
const submitting = ref(false)
const rules = ref<ExchangeRule[]>([])
const precheckRes = ref<any>(null)

const formA = reactive({ couponCode: '', giftCardNo: '', ruleId: undefined as number | undefined, remark: '' })
const formB = reactive({ giftCardNo: '', cardPass: '', memberMobile: '', ruleId: undefined as number | undefined, remark: '' })
const batchForm = reactive({
  direction: 'OFFLINE_TO_ONLINE',
  startCardNo: '',
  endCardNo: '',
  memberMobile: '',
  ruleId: undefined as number | undefined,
  remark: '企业批量兑换'
})

async function loadRules() {
  const res = await exchangeApi.pageRules({ pageNo: 1, pageSize: 100, status: 1 })
  rules.value = res?.records || []
}

async function onPrecheck(direction: string) {
  const payload = direction === 'ONLINE_TO_OFFLINE' ? { direction, ...formA } : { direction, ...formB }
  precheckRes.value = await exchangeApi.precheckSingle(payload)
}

async function onExecute(direction: string) {
  submitting.value = true
  try {
    const payload = {
      ...(direction === 'ONLINE_TO_OFFLINE' ? formA : formB),
      direction,
      idempotentKey: `EX-${Date.now()}-${Math.random().toString(36).slice(2, 8)}`
    }
    const order = await exchangeApi.executeSingle(payload)
    ElMessage.success(`兑换受理成功！单号：${order.exchangeNo}（状态：${order.orderStatus}）`)
    precheckRes.value = null
  } finally {
    submitting.value = false
  }
}

async function onBatchPrecheck() {
  const res = await exchangeApi.batchPrecheck({ ...batchForm })
  precheckRes.value = {
    valid: res.failCount === 0 && res.passCount > 0,
    needAudit: res.needAudit,
    message: `批量预检完成：总计 ${res.totalRows} 条，通过 ${res.passCount} 条，失败 ${res.failCount} 条，总面额 ¥${res.totalAmount}${res.needAudit ? '（达到阈值，提交后将进入二级审批）' : ''}`
  }
}

async function onBatchSubmit() {
  submitting.value = true
  try {
    const res = await exchangeApi.batchSubmit({ ...batchForm })
    ElMessage.success(`已提交 ${res.submittedCount} 笔批量兑换任务`)
  } finally {
    submitting.value = false
  }
}

function downloadTpl() {
  window.open(exchangeApi.batchTemplateUrl(), '_blank')
}

onMounted(loadRules)
</script>
