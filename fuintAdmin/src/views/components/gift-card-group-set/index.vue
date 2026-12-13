<template>
  <el-dialog :title="'设置分组'" :width="'30%'" :close-on-click-modal="false" :visible="true">
    <el-form>
      <el-form-item label="分组">
        <gift-card-group-search v-model="form.groupIdNew" :condition="{ status: 0 }" />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="onSubmit">确定</el-button>
        <el-button @click="onCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import GiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import { batchSetGroupGiftCard } from '../../../api/tz/tzGiftCard'

export default {
  name: 'GiftCardGroupSet',
  components: { GiftCardGroupSearch },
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
    return {
      options: [],
      storeId: '',
      loading: false,
      form: {
        groupIdNew: ''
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
      if (this.params.shop) {
        this.onSubmitShop()
      } else {
        this.onSubmitGiftCard()
      }
    },
    onSubmitGiftCard() {
      let self = this
      let params = { ...this.params, ...this.form }
      if (!this.form.groupIdNew && !this.form.groupIdNew.trim()) {
        this.$message({
          message: '请选择一个分组',
          type: 'error',
          duration: 1500
        })
        return
      }
      this.$confirm('确定当前操作吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        batchSetGroupGiftCard(params)
          .then((data) => {
            this.$message({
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
    },
    onSubmitShop() {
      let self = this
      let params = { ...this.params, ...this.form, shop: null }
      if (!this.form.groupIdNew && !this.form.groupIdNew.trim()) {
        this.$message({
          message: '请选择一个分组',
          type: 'error',
          duration: 1500
        })
        return
      }
      this.$confirm('确定当前操作吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        batchSetGroupGiftCard({ ...params, giftCardGroupIdNew: params.groupIdNew })
          .then((data) => {
            this.$message({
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
