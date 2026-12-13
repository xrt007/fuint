<template>
  <view class="page-container submit-page">
    <view class="card box">
      <text class="sec-title">1. 选择预约日期</text>
      <scroll-view scroll-x class="date-scroll">
        <view class="date-row">
          <view
            v-for="d in dateOptions"
            :key="d.date"
            class="date-chip"
            :class="{ active: selectedDate === d.date }"
            @click="selectDate(d.date)"
          >
            <text class="week">{{ d.week }}</text>
            <text class="day">{{ d.date.slice(5) }}</text>
          </view>
        </view>
      </scroll-view>

      <text class="sec-title mt">2. 选择预约时段</text>
      <view class="time-grid">
        <view
          v-for="t in timeSlots"
          :key="t.time"
          class="time-chip"
          :class="{ active: selectedTime === t.time, disabled: t.enable === false }"
          @click="t.enable !== false && (selectedTime = t.time)"
        >
          <text>{{ t.time }}</text>
          <text v-if="t.num !== undefined" class="remain">余 {{ t.num }}</text>
        </view>
      </view>
    </view>

    <view class="card box mt-card">
      <text class="sec-title">3. 填写预约人信息</text>
      <view class="row">
        <text class="lbl">联系人</text>
        <input v-model="contact" class="input" placeholder="请输入您的姓名" />
      </view>
      <view class="row">
        <text class="lbl">手机号</text>
        <input v-model="mobile" type="number" maxlength="11" class="input" placeholder="请输入联系电话" />
      </view>
      <view class="row">
        <text class="lbl">备注说明</text>
        <input v-model="remark" class="input" placeholder="选填：特殊需求或人数" />
      </view>
    </view>

    <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleSubmit">
      确认提交预约
    </button>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import * as BookApi from '@/api/book'
import { useAuthStore } from '@/stores/auth'

const authStore = useAuthStore()
const bookId = ref(0)
const selectedDate = ref('')
const selectedTime = ref('')
const contact = ref('')
const mobile = ref('')
const remark = ref('')
const submitting = ref(false)

const dateOptions = ref<Array<{ date: string; week: string }>>([])
const timeSlots = ref<Array<{ time: string; enable?: boolean; num?: number }>>([
  { time: '09:00-11:00', enable: true },
  { time: '11:00-13:00', enable: true },
  { time: '14:00-16:00', enable: true },
  { time: '16:00-18:00', enable: true }
])

function buildNext7Days() {
  const weeks = ['周日', '周一', '周二', '周三', '周四', '周五', '周六']
  const arr: Array<{ date: string; week: string }> = []
  for (let i = 0; i < 7; i++) {
    const dt = new Date(Date.now() + i * 86400000)
    const y = dt.getFullYear()
    const m = String(dt.getMonth() + 1).padStart(2, '0')
    const d = String(dt.getDate()).padStart(2, '0')
    arr.push({ date: `${y}-${m}-${d}`, week: i === 0 ? '今天' : weeks[dt.getDay()] })
  }
  return arr
}

async function selectDate(date: string) {
  selectedDate.value = date
  if (!bookId.value) return
  try {
    const res = await BookApi.checkBookable({ bookId: bookId.value, date })
    const raw = res.data?.timeList || res.data?.times || res.data
    if (Array.isArray(raw) && raw.length) {
      timeSlots.value = raw.map((x: any) =>
        typeof x === 'string' ? { time: x, enable: true } : x
      )
      selectedTime.value = timeSlots.value.find((t) => t.enable !== false)?.time || ''
    }
  } catch {
    // 保留默认时段
  }
}

onLoad(async (options) => {
  bookId.value = Number(options?.bookId || 0)
  dateOptions.value = buildNext7Days()
  selectedDate.value = dateOptions.value[0].date
  selectedTime.value = timeSlots.value[0].time
  contact.value = authStore.userInfo?.name || ''
  mobile.value = authStore.userInfo?.mobile || ''

  if (bookId.value) {
    try {
      const res = await BookApi.getBookDetail(bookId.value)
      const info = res.data?.bookInfo
      if (info?.dateList?.length) {
        dateOptions.value = info.dateList.map((d) => ({ date: d.date, week: d.week || '' }))
        selectedDate.value = dateOptions.value[0].date
      }
      if (info?.timeList?.length) {
        timeSlots.value = info.timeList
        selectedTime.value = info.timeList[0].time
      }
    } catch {
      // ignore
    }
    selectDate(selectedDate.value)
  }
})

async function handleSubmit() {
  if (!selectedDate.value || !selectedTime.value) {
    uni.showToast({ title: '请选择预约日期和时段', icon: 'none' })
    return
  }
  if (!contact.value.trim()) {
    uni.showToast({ title: '请填写联系人姓名', icon: 'none' })
    return
  }
  if (!/^1\d{10}$/.test(mobile.value)) {
    uni.showToast({ title: '请填写正确手机号', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    await BookApi.submitBook({
      bookId: bookId.value,
      date: selectedDate.value,
      time: selectedTime.value,
      contact: contact.value.trim(),
      mobile: mobile.value,
      remark: remark.value.trim()
    })
    uni.showToast({ title: '预约提交成功', icon: 'success' })
    setTimeout(() => {
      uni.redirectTo({ url: '/subPackages/book/my' })
    }, 500)
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.submit-page {
  padding: 24rpx;
}

.box {
  padding: 28rpx;
}

.mt-card {
  margin-top: 20rpx;
}

.sec-title {
  display: block;
  font-size: 28rpx;
  font-weight: 700;
  margin-bottom: 18rpx;

  &.mt {
    margin-top: 28rpx;
  }
}

.date-scroll {
  white-space: nowrap;
}

.date-row {
  display: inline-flex;
  gap: 14rpx;
}

.date-chip {
  width: 120rpx;
  padding: 16rpx 8rpx;
  border-radius: 18rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6rpx;

  &.active {
    background: #e6f7f7;
    border-color: #00acac;
    color: #008b8b;
  }

  .week {
    font-size: 22rpx;
  }

  .day {
    font-size: 26rpx;
    font-weight: 700;
  }
}

.time-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16rpx;
}

.time-chip {
  padding: 20rpx 16rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 25rpx;

  &.active {
    background: #e6f7f7;
    border-color: #00acac;
    color: #008b8b;
    font-weight: 600;
  }

  &.disabled {
    opacity: 0.45;
  }

  .remain {
    font-size: 21rpx;
    color: #64748b;
  }
}

.row {
  display: flex;
  align-items: center;
  padding: 22rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.lbl {
  width: 160rpx;
  font-size: 26rpx;
  font-weight: 600;
  color: #334155;
}

.input {
  flex: 1;
  font-size: 26rpx;
}

.submit-btn {
  margin-top: 36rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
