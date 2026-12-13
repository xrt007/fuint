<template>
  <el-dialog :title="'设置属性'" width="600px'" :close-on-click-modal="false" :visible="true">
    <el-form>
      <el-form-item label="属性">
        <shop-props-select
          span="24"
          v-model="form.shopPropNew"
          :dataModel="shopPropList"
          :multiple="true"
          :onChange="shopPropsChange"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">确定</el-button>
        <el-button @click="onCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>
<script>
import ShopPropsSelect from '@/components/shop-props-select/index.vue'
import { batchSetShopPropsGiftCard } from '../../api/tz/tzGiftCard'

export default {
  name: 'ShopPropSet',
  components: { ShopPropsSelect },
  model: {
    prop: 'value',
    event: 'change'
  },
  props: {
    value: null,
    params: {
      type: Object,
      default: {}
    },
    shopPropList: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      options: [],
      storeId: '',
      loading: false,
      form: {
        shopPropListNew: ''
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
      this.onSubmitShop()
    },
    shopPropsChange(data) {
      this.form.shopPropListNew = data
    },
    onSubmitShop() {
      let self = this
      let params = { ...this.params, ...this.form, shop: null }
      if (!this.form.shopPropListNew && !this.form.shopPropListNew.trim()) {
        this.$message({
          message: '请选择一个属性',
          type: 'error',
          duration: 1500
        })
        return
      }
      batchSetShopPropsGiftCard({
        ...params,
        shopPropListNew: params.shopPropListNew
          ? params.shopPropListNew.map((item) => {
              return {
                propType: item[0],
                propName: item[1]
              }
            })
          : null
      })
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
