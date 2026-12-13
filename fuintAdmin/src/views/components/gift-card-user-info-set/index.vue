<template>
  <el-dialog :title="'设置分组'" :width="'30%'" :close-on-click-modal="false" :visible="true">
    <el-form ref="form" :model="form" :rules="rules">
      <el-form-item label="真实姓名" prop="realNameNew">
        <el-input v-model="form.realNameNew" />
      </el-form-item>
      <el-form-item label="身份证号" prop="idCardNew">
        <el-input v-model="form.idCardNew" />
      </el-form-item>
      <el-form-item label="绑定手机" prop="bindMobileNew">
        <el-input v-model="form.bindMobileNew" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">确定</el-button>
        <el-button @click="onCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import formValidator from 'validator'
import { isMobile } from '@/utils/validate'

export default {
  name: 'GiftCardUserInfoSet',
  comments: [],
  model: {
    prop: 'value',
    event: 'change'
  },
  props: {
    value: null,
    params: {
      type: Object,
      default: {}
    }
  },
  data() {
    var validatorIdCard = function (rule, value, callback) {
      if (value && !formValidator.isIdentityCard(value, 'zh-CN')) {
        callback(new Error('请输入正确的身份证号'))
      } else {
        callback()
      }
    }
    var validatorBindMobile = function (rule, value, callback) {
      if (value && !isMobile(value)) {
        callback(new Error('请输入正确的手机号'))
      } else {
        callback()
      }
    }

    return {
      options: [],
      storeId: '',
      loading: false,
      form: {
        realNameNew: '',
        idCardNew: '',
        bindMobileNew: ''
      },
      rules: {
        // realName: [
        //   { required: true, message: '请输入真实姓名', trigger: 'blur' },
        // ],,
        bindMobileNew: [{ validator: validatorBindMobile, trigger: 'blur' }],
        idCardNew: [{ validator: validatorIdCard, trigger: 'blur' }]
      }
    }
  },
  mounted() {},
  methods: {
    onCancel: function () {
      this.$emit('change', false)
    },
    // 提交
    onSubmit() {
      let self = this
      this.$refs.form.validate(function (valid) {
        if (valid) {
          let params = { ...self.params, ...self.form }
          self
            .$confirm('确定当前操作吗？', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            })
            .then(() => {
              self
                .$http({
                  url: self.$http.adornUrl('/platform/giftCard/batchSetUserInfo'),
                  method: 'put',
                  data: self.$http.adornData(params)
                })
                .then((data) => {
                  self.$message({
                    message: '操作成功',
                    type: 'success',
                    duration: 1500
                  })
                  self.$emit('change', false)
                })
                .catch((e) => {
                  self.$emit('change', false)
                })
            })
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.el-cascader {
  width: 100% !important;
}

.el-select {
  width: 100% !important;
}

.el-input {
  width: 100% !important;
}

.el-input__inner {
  width: 100% !important;
}
</style>
