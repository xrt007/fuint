<template>
  <div style="display: flex; flex-direction: column; gap: 14px">
    <!-- 财务对账 KPI 卡片 -->
    <div class="kpi-row">
      <div class="page-card kpi-card">
        <div class="kpi-label">成功兑换总笔数</div>
        <div class="kpi-val">{{ summary.successCount || 0 }}</div>
      </div>
      <div class="page-card kpi-card">
        <div class="kpi-label">线上卡券 → 线下礼品卡总额</div>
        <div class="kpi-val" style="color: #059669">¥{{ summary.onlineToOfflineAmt || 0 }}</div>
      </div>
      <div class="page-card kpi-card">
        <div class="kpi-label">线下礼品卡 → 线上卡券总额</div>
        <div class="kpi-val" style="color: #2563eb">¥{{ summary.offlineToOnlineAmt || 0 }}</div>
      </div>
      <div class="page-card kpi-card">
        <div class="kpi-label">24h 红冲回退总额（{{ summary.reversedCount || 0 }} 笔）</div>
        <div class="kpi-val" style="color: #dc2626">¥{{ summary.reversedAmt || 0 }}</div>
      </div>
    </div>

    <div class="page-card">
      <div style="display: flex; justify-content: space-between; margin-bottom: 14px">
        <div style="display: flex; gap: 10px">
          <el-select v-model="query.direction" clearable placeholder="全部方向" size="small" style="width: 150px" @change="load">
            <el-option label="线上券→线下卡" value="ONLINE_TO_OFFLINE" />
            <el-option label="线下卡→线上券" value="OFFLINE_TO_ONLINE" />
          </el-select>
          <el-select v-model="query.orderStatus" clearable placeholder="全部状态" size="small" style="width: 140px" @change="load">
            <el-option label="已成功 (SUCCESS)" value="SUCCESS" />
            <el-option label="已冲正 (REVERSED)" value="REVERSED" />
            <el-option label="待审批 (PENDING_AUDIT)" value="PENDING_AUDIT" />
          </el-select>
          <el-input v-model="query.keyword" placeholder="搜单号/手机号/操作员" size="small" style="width: 200px" @keyup.enter="load" />
          <el-button size="small" type="primary" @click="load">查询</el-button>
        </div>
        <el-button size="small" type="success" @click="exportExcel">导出财务对账 Excel</el-button>
      </div>

      <el-table :data="records" border stripe>
        <el-table-column prop="exchangeNo" label="兑换单号" width="195" />
        <el-table-column prop="direction" label="兑换方向" width="145">
          <template #default="{ row }">
            <el-tag :type="row.direction === 'ONLINE_TO_OFFLINE' ? 'success' : 'primary'">
              {{ row.direction === 'ONLINE_TO_OFFLINE' ? '线上→线下' : '线下→线上' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="memberMobile" label="会员手机号" width="125" />
        <el-table-column prop="sourceTotalAmt" label="源面额" width="95" />
        <el-table-column prop="targetTotalAmt" label="目标面额" width="95" />
        <el-table-column prop="orderStatus" label="状态" width="115">
          <template #default="{ row }">
            <el-tag :type="row.orderStatus === 'SUCCESS' ? 'success' : row.orderStatus === 'REVERSED' ? 'danger' : 'warning'">
              {{ row.orderStatus }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operatorName" label="操作员" width="115" />
        <el-table-column prop="createTime" label="兑换时间" width="165" />
        <el-table-column label="风控操作" width="130">
          <template #default="{ row }">
            <el-button
              v-if="row.orderStatus === 'SUCCESS'"
              link
              type="danger"
              @click="onReverse(row)"
            >
              24h 一键冲正
            </el-button>
            <span v-else style="font-size: 12px; color: var(--admin-muted)">{{ row.reverseReason || '-' }}</span>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { exchangeApi, type ExchangeOrder } from '@/api/exchange'

const summary = ref<any>({})
const records = ref<ExchangeOrder[]>([])
const query = reactive({ direction: '', orderStatus: '', keyword: '', pageNo: 1, pageSize: 30 })

async function load() {
  const res = await exchangeApi.queryLedger(query)
  summary.value = res?.summary || {}
  records.value = res?.page?.records || []
}

async function onReverse(row: ExchangeOrder) {
  const { value } = await ElMessageBox.prompt(
    `系统将校验目标券/卡未被消费且未超过冲正截止时间，确认红冲单据 ${row.exchangeNo}？`,
    '24h 可控一键冲正',
    { inputPlaceholder: '请填写冲正原因（如：扫错实体卡号）' }
  )
  await exchangeApi.reverseOrder(row.exchangeNo, value || '人工操作冲正回退')
  ElMessage.success('冲正成功！原券与原卡状态已原子恢复并记入红冲台账')
  await load()
}

function exportExcel() {
  window.open(exchangeApi.exportLedgerUrl({ direction: query.direction, orderStatus: query.orderStatus }), '_blank')
}

onMounted(load)
</script>

<style scoped>
.kpi-row {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 14px;
}
.kpi-card {
  padding: 16px;
}
.kpi-label {
  font-size: 12px;
  color: var(--admin-muted);
  margin-bottom: 6px;
}
.kpi-val {
  font-size: 24px;
  font-weight: 700;
}
</style>
