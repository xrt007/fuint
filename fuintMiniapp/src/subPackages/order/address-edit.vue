<template>
  <view class="page-container edit-page">
    <view class="form-card card">
      <view class="row">
        <text class="label">收货人</text>
        <input v-model="form.name" class="input" placeholder="请输入收货人姓名" />
      </view>
      <view class="row">
        <text class="label">手机号</text>
        <input v-model="form.mobile" type="number" maxlength="11" class="input" placeholder="请输入 11 位手机号" />
      </view>
      <view class="row">
        <text class="label">所在地区</text>
        <input
          v-model="regionText"
          class="input"
          placeholder="例如：北京市 朝阳区"
        />
      </view>
      <view class="row">
        <text class="label">详细地址</text>
        <input v-model="form.detail" class="input" placeholder="街道、楼栋、门牌号" />
      </view>
      <view class="row switch-row">
        <text class="label">设为默认地址</text>
        <switch :checked="form.isDefault === 'Y'" color="#00ACAC" @change="onDefaultChange" />
      </view>
    </view>

    <button class="save-btn btn-primary-gradient" :loading="saving" @click="handleSave">
      保存地址
    </button>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import * as AddressApi from '@/api/address'
import type { AddressItem } from '@/types/api'

const saving = ref(false)
const regionText = ref('')

const form = reactive<AddressItem>({
  id: undefined,
  name: '',
  mobile: '',
  provinceName: '',
  cityName: '',
  regionName: '',
  detail: '',
  isDefault: 'Y'
})

onLoad(async (options) => {
  const id = Number(options?.id || 0)
  if (!id) return
  try {
    const res = await AddressApi.getAddressDetail(id)
    if (res.data?.address) {
      Object.assign(form, res.data.address)
      regionText.value = [form.provinceName, form.cityName, form.regionName].filter(Boolean).join(' ')
    }
  } catch {
    // ignore
  }
})

function onDefaultChange(e: any) {
  form.isDefault = e?.detail?.value ? 'Y' : 'N'
}

async function handleSave() {
  if (!form.name.trim()) {
    uni.showToast({ title: '请填写收货人姓名', icon: 'none' })
    return
  }
  if (!/^1\d{10}$/.test(form.mobile)) {
    uni.showToast({ title: '请填写正确手机号', icon: 'none' })
    return
  }
  if (!form.detail.trim()) {
    uni.showToast({ title: '请填写详细地址', icon: 'none' })
    return
  }
  const parts = regionText.value.trim().split(/\s+/)
  form.provinceName = parts[0] || form.provinceName || ''
  form.cityName = parts[1] || form.cityName || ''
  form.regionName = parts[2] || form.regionName || ''

  saving.value = true
  try {
    await AddressApi.saveAddress({ ...form })
    uni.showToast({ title: '保存成功', icon: 'success' })
    setTimeout(() => uni.navigateBack(), 400)
  } finally {
    saving.value = false
  }
}
</script>

<style lang="scss" scoped>
.edit-page {
  padding: 24rpx;
}

.form-card {
  padding: 12rpx 28rpx;
}

.row {
  display: flex;
  align-items: center;
  padding: 24rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }

  &.switch-row {
    justify-content: space-between;
  }
}

.label {
  width: 170rpx;
  font-size: 27rpx;
  font-weight: 600;
  color: #334155;
  flex-shrink: 0;
}

.input {
  flex: 1;
  font-size: 27rpx;
}

.save-btn {
  margin-top: 40rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
