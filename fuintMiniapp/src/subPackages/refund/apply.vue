<template>
  <view class="page-container apply-page">
    <view class="card box">
      <text class="sec-title">售后类型</text>
      <view class="type-row">
        <view class="type-pill" :class="{ active: type === 'return' }" @click="type = 'return'">
          退货退款
        </view>
        <view class="type-pill" :class="{ active: type === 'exchange' }" @click="type = 'exchange'">
          申请换货
        </view>
      </view>

      <text class="sec-title mt">申请原因说明</text>
      <textarea
        v-model="remark"
        class="textarea"
        maxlength="200"
        placeholder="请详细描述退换货原因，方便客服快速审核..."
      />

      <text class="sec-title mt">上传凭证图片（最多 3 张）</text>
      <view class="img-grid">
        <view v-for="(img, idx) in images" :key="idx" class="img-item">
          <image class="thumb" :src="resolveImageUrl(img)" mode="aspectFill" />
          <view class="remove" @click="images.splice(idx, 1)">×</view>
        </view>
        <view v-if="images.length < 3" class="upload-slot" @click="pickImage">
          <wd-icon name="add" size="24px" color="#94A3B8" />
          <text>上传凭证</text>
        </view>
      </view>
    </view>

    <button class="submit-btn btn-primary-gradient" :loading="submitting" @click="handleSubmit">
      提交售后申请
    </button>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { onLoad } from '@dcloudio/uni-app'
import * as RefundApi from '@/api/refund'
import { uploadFile } from '@/utils/request'
import { resolveImageUrl } from '@/utils/format'

const orderId = ref(0)
const type = ref<'return' | 'exchange'>('return')
const remark = ref('')
const images = ref<string[]>([])
const submitting = ref(false)

onLoad((options) => {
  orderId.value = Number(options?.orderId || 0)
})

function pickImage() {
  uni.chooseImage({
    count: 3 - images.value.length,
    success: async (res) => {
      for (const path of res.tempFilePaths) {
        try {
          const url = await uploadFile(path)
          if (url) images.value.push(url)
        } catch {
          uni.showToast({ title: '图片上传失败', icon: 'none' })
        }
      }
    }
  })
}

async function handleSubmit() {
  if (!orderId.value) {
    uni.showToast({ title: '缺少订单参数', icon: 'none' })
    return
  }
  if (!remark.value.trim()) {
    uni.showToast({ title: '请填写售后原因', icon: 'none' })
    return
  }
  submitting.value = true
  try {
    const res = await RefundApi.submitRefund({
      orderId: orderId.value,
      type: type.value,
      remark: remark.value.trim(),
      images: images.value.join(',')
    })
    uni.showToast({ title: '售后申请已提交', icon: 'success' })
    const refundId = res.data?.refundInfo?.id
    setTimeout(() => {
      if (refundId) {
        uni.redirectTo({ url: `/subPackages/refund/detail?refundId=${refundId}` })
      } else {
        uni.redirectTo({ url: '/subPackages/refund/list' })
      }
    }, 500)
  } finally {
    submitting.value = false
  }
}
</script>

<style lang="scss" scoped>
.apply-page {
  padding: 24rpx;
}

.box {
  padding: 28rpx;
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

.type-row {
  display: flex;
  gap: 18rpx;
}

.type-pill {
  flex: 1;
  text-align: center;
  padding: 20rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  font-size: 26rpx;

  &.active {
    background: #e6f7f7;
    border-color: #00acac;
    color: #008b8b;
    font-weight: 700;
  }
}

.textarea {
  width: 100%;
  height: 200rpx;
  padding: 20rpx;
  border-radius: 16rpx;
  background: #f8fafc;
  border: 2rpx solid #e2e8f0;
  font-size: 26rpx;
}

.img-grid {
  display: flex;
  gap: 16rpx;
  flex-wrap: wrap;
}

.img-item,
.upload-slot {
  width: 170rpx;
  height: 170rpx;
  border-radius: 16rpx;
  position: relative;
  overflow: hidden;
}

.thumb {
  width: 100%;
  height: 100%;
}

.remove {
  position: absolute;
  top: 6rpx;
  right: 6rpx;
  width: 36rpx;
  height: 36rpx;
  line-height: 36rpx;
  text-align: center;
  border-radius: 50%;
  background: rgba(15, 23, 42, 0.65);
  color: #ffffff;
  font-size: 24rpx;
}

.upload-slot {
  background: #f8fafc;
  border: 2rpx dashed #cbd5e1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  font-size: 22rpx;
  color: #94a3b8;
  gap: 8rpx;
}

.submit-btn {
  margin-top: 36rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
