<template>
  <div class="qr-container">
    <el-dialog
      class="common-dialog"
      title="查看二维码"
      width="560px"
      :visible="showDialog"
      destroy-on-close
      @close="close"
    >
      <div v-loading="loadQr" class="dialog-qr">
        <div v-if="minAppQrCode" class="qr-detail">
          <div class="title">小程序：</div>
          <img class="qr-code" title="二维码" :src="minAppQrCode" />
        </div>
        <div v-if="h5QrCode" class="qr-detail">
          <div class="title">h5：</div>
          <img class="qr-code" title="二维码" :src="h5QrCode" />
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="close()">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { createQrCode } from '@/api/common'
export default {
  name: 'FuintQrCode',
  props: {
    showDialog: {
      type: [Boolean],
      default: () => false
    },
    qr: {
      type: [Object],
      default: () => {}
    }
  },
  data() {
    return {
      loadQr: false,
      minAppQrCode: '',
      h5QrCode: ''
    }
  },
  watch: {
    showDialog(value) {
      if (value) {
        this.confirm()
      }
    }
  },
  methods: {
    confirm() {
      const app = this
      const param = { type: this.qr.type, id: this.qr.id }
      app.loadQr = true
      createQrCode(param).then((response) => {
        if (response.data) {
          app.open = true
          app.minAppQrCode = response.data.minAppQrCode
          app.h5QrCode = response.data.h5QrCode
          app.loadQr = false
        } else {
          app.loadQr = false
        }
      })
    },
    close() {
      this.$emit('closeDialog')
    }
  }
}
</script>
