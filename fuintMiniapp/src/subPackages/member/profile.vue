<template>
  <view class="page-container profile-page">
    <view class="form-card card">
      <view class="row avatar-row" @click="chooseAvatar">
        <text class="label">会员头像</text>
        <view class="right">
          <image
            class="avatar"
            :src="resolveImageUrl(form.avatar, '/static/default-avatar.png')"
            mode="aspectFill"
          />
          <wd-icon name="arrow-right" size="14px" color="#94A3B8" />
        </view>
      </view>
      <view class="row">
        <text class="label">会员昵称</text>
        <input v-model="form.name" class="input" placeholder="请输入昵称" />
      </view>
      <view class="row">
        <text class="label">绑定手机</text>
        <text class="readonly">{{ maskMobile(authStore.userInfo?.mobile) || '未绑定' }}</text>
      </view>
      <view class="row">
        <text class="label">性别</text>
        <view class="sex-group">
          <view class="sex-pill" :class="{ active: form.sex === 1 }" @click="form.sex = 1">男</view>
          <view class="sex-pill" :class="{ active: form.sex === 0 }" @click="form.sex = 0">女</view>
        </view>
      </view>
      <view class="row">
        <text class="label">出生日期</text>
        <picker mode="date" :value="form.birthday" @change="onDateChange">
          <text class="picker-val">{{ form.birthday || '点击选择生日' }}</text>
        </picker>
      </view>
    </view>

    <button class="save-btn btn-primary-gradient" :loading="saving" @click="handleSave">
      保存个人资料
    </button>
  </view>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useAuthStore } from '@/stores/auth'
import * as UserApi from '@/api/user'
import { uploadFile } from '@/utils/request'
import { maskMobile, resolveImageUrl } from '@/utils/format'

const authStore = useAuthStore()
const saving = ref(false)

const form = reactive({
  avatar: '',
  name: '',
  sex: 1,
  birthday: ''
})

onMounted(async () => {
  await authStore.refreshProfile()
  if (authStore.userInfo) {
    form.avatar = authStore.userInfo.avatar || ''
    form.name = authStore.userInfo.name || ''
    form.sex = authStore.userInfo.sex ?? 1
    form.birthday = authStore.userInfo.birthday || ''
  }
})

function chooseAvatar() {
  uni.chooseImage({
    count: 1,
    success: async (res) => {
      const path = res.tempFilePaths[0]
      if (!path) return
      try {
        const url = await uploadFile(path)
        if (url) form.avatar = url
      } catch {
        uni.showToast({ title: '头像上传失败', icon: 'none' })
      }
    }
  })
}

function onDateChange(e: any) {
  form.birthday = e?.detail?.value || ''
}

async function handleSave() {
  saving.value = true
  try {
    await UserApi.saveUserInfo({
      avatar: form.avatar,
      name: form.name.trim(),
      sex: form.sex,
      birthday: form.birthday
    })
    await authStore.refreshProfile()
    uni.showToast({ title: '保存成功', icon: 'success' })
    setTimeout(() => uni.navigateBack(), 400)
  } finally {
    saving.value = false
  }
}
</script>

<style lang="scss" scoped>
.profile-page {
  padding: 24rpx;
}

.form-card {
  padding: 12rpx 28rpx;
}

.row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 26rpx 0;
  border-bottom: 1rpx solid #f1f5f9;

  &:last-child {
    border-bottom: none;
  }
}

.label {
  font-size: 27rpx;
  font-weight: 600;
  color: #334155;
}

.right {
  display: flex;
  align-items: center;
  gap: 12rpx;
}

.avatar {
  width: 88rpx;
  height: 88rpx;
  border-radius: 50%;
  background: #f1f5f9;
}

.input {
  text-align: right;
  font-size: 27rpx;
  flex: 1;
  margin-left: 24rpx;
}

.readonly,
.picker-val {
  font-size: 27rpx;
  color: #475569;
}

.sex-group {
  display: flex;
  gap: 16rpx;
}

.sex-pill {
  padding: 8rpx 28rpx;
  border-radius: 999rpx;
  background: #f1f5f9;
  color: #475569;
  font-size: 24rpx;

  &.active {
    background: #00acac;
    color: #ffffff;
    font-weight: 600;
  }
}

.save-btn {
  margin-top: 40rpx;
  height: 88rpx;
  line-height: 88rpx;
  font-size: 30rpx;
}
</style>
