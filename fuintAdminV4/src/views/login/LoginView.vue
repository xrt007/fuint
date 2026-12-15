<template>
  <div class="login-page">
    <div class="login-card">
      <div class="login-header">
        <h2>兴创会员与礼品卡系统 v4.0</h2>
        <p>JDK 21 + Spring Boot 3.4 + Vue 3 现代化全栈工作台</p>
      </div>
      <el-form :model="form" label-position="top" @submit.prevent="onSubmit">
        <el-form-item label="管理员账号">
          <el-input v-model="form.username" placeholder="如 admin 或 giftcard_admin" size="large" />
        </el-form-item>
        <el-form-item label="登录密码">
          <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" size="large" />
        </el-form-item>
        <el-form-item label="图形验证码">
          <div style="display: flex; gap: 10px; width: 100%">
            <el-input v-model="form.captchaCode" placeholder="输入右侧验证码" size="large" />
            <img
              v-if="captchaImg"
              :src="captchaImg"
              class="captcha-img"
              title="点击刷新验证码"
              @click="loadCaptcha"
            />
          </div>
        </el-form-item>
        <el-button type="primary" size="large" style="width: 100%" :loading="loading" @click="onSubmit">
          登 录 系 统
        </el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { request } from '@/utils/request'
import { useAuthStore } from '@/stores/auth'

const router = useRouter()
const authStore = useAuthStore()
const loading = ref(false)
const captchaImg = ref('')
const form = reactive({
  username: 'admin',
  password: '',
  captchaCode: '',
  uuid: ''
})

async function loadCaptcha() {
  try {
    const res = await request<any>({ url: '/backendApi/captcha/getCode', method: 'GET' })
    captchaImg.value = res?.captcha || ''
    form.uuid = res?.uuid || ''
  } catch {
    // ignore offline
  }
}

async function onSubmit() {
  if (!form.username || !form.password) {
    ElMessage.warning('请填写账号和密码')
    return
  }
  loading.value = true
  try {
    await authStore.login(form)
    ElMessage.success('登录成功')
    router.push(authStore.isGiftCardOnly ? '/giftcard/exchange-workbench' : '/decoration/skin-studio')
  } finally {
    loading.value = false
  }
}

onMounted(loadCaptcha)
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #0f172a 0%, #0f766e 100%);
}
.login-card {
  width: 420px;
  background: var(--admin-card-bg);
  border-radius: 16px;
  padding: 32px;
  box-shadow: 0 24px 60px rgba(0, 0, 0, 0.35);
}
.login-header {
  text-align: center;
  margin-bottom: 24px;
}
.login-header h2 {
  margin: 0 0 6px;
  font-size: 20px;
}
.login-header p {
  margin: 0;
  color: var(--admin-muted);
  font-size: 13px;
}
.captcha-img {
  height: 40px;
  border-radius: 6px;
  cursor: pointer;
  border: 1px solid var(--admin-border);
}
</style>
