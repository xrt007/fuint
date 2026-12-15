<template>
  <div class="page-card">
    <div style="display: flex; justify-content: space-between; margin-bottom: 14px">
      <h3 style="margin: 0">大额与批量兑换二级审批队列</h3>
      <el-button size="small" @click="load">刷新列表</el-button>
    </div>

    <el-table :data="orders" border stripe>
      <el-table-column prop="exchangeNo" label="兑换单号" width="200" />
      <el-table-column prop="direction" label="方向" width="150">
        <template #default="{ row }">
          <el-tag>{{ row.direction === 'ONLINE_TO_OFFLINE' ? '线上→线下' : '线下→线上' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="memberMobile" label="会员手机号" width="130" />
      <el-table-column prop="sourceTotalAmt" label="源面额(元)" width="110" />
      <el-table-column prop="targetTotalAmt" label="目标面额(元)" width="110" />
      <el-table-column prop="operatorName" label="提交人" width="120" />
      <el-table-column prop="orderStatus" label="审批状态" width="120">
        <template #default="{ row }">
          <el-tag :type="row.orderStatus === 'PENDING_AUDIT' ? 'warning' : row.orderStatus === 'REJECTED' ? 'danger' : 'success'">
            {{ row.orderStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审批操作" width="170">
        <template #default="{ row }">
          <template v-if="row.orderStatus === 'PENDING_AUDIT'">
            <el-button link type="success" @click="onApprove(row)">通过并执行</el-button>
            <el-button link type="danger" @click="onReject(row)">驳回解冻</el-button>
          </template>
          <span v-else style="color: var(--admin-muted); font-size: 12px">已处理</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { exchangeApi, type ExchangeOrder } from '@/api/exchange'

const orders = ref<ExchangeOrder[]>([])

async function load() {
  const res = await exchangeApi.pageAudit({ pageNo: 1, pageSize: 50 })
  orders.value = res?.records || []
}

async function onApprove(row: ExchangeOrder) {
  const { value } = await ElMessageBox.prompt('请输入审批通过意见', '二级审批通过', { inputValue: '核对无误，同意兑换' })
  await exchangeApi.approveAudit(row.exchangeNo, value)
  ElMessage.success('已审批通过并原子执行完成')
  await load()
}

async function onReject(row: ExchangeOrder) {
  const { value } = await ElMessageBox.prompt('请输入驳回原因', '驳回并释放冻结权益', { inputValue: '资料核对不符' })
  await exchangeApi.rejectAudit(row.exchangeNo, value)
  ElMessage.warning('已驳回并释放冻结权益')
  await load()
}

onMounted(load)
</script>
