<template>
  <el-dialog
    :title="'专用卡申请:' + (params.type ? '设置非专用' : '设置专用')"
    :width="'60%'"
    :close-on-click-modal="false"
    @close="onCancel"
    :visible="true"
  >
    <avue-form ref="avueForm" v-model="form" :option="aformOptionComputed" @submit="onSubmit">
      <template slot-scope="scope" slot="shopIdList">
        <shop-search v-model="form.shopIdList" :multiple="true" />
      </template>

      <template slot-scope="scope" slot="groupId">
        <gift-card-group-search v-model="form.groupId" :allow-create="false" />
      </template>
    </avue-form>
  </el-dialog>
</template>
<script>
import GiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import { aformOption } from '@/crud/tz/tzGiftCardWorkFlowCreate-form'
import ShopSearch from '@/components/mt-store-search'
import TAccountSearch from '@/components/t-account-search'
import MtUserSearch from '@/components/mt-user-search'
import GiftCardSearch from '@/components/tz-gift-card-search'
import { submitTzGiftCardWorkFlow } from '@/api/tz/tzGiftCardWorkFlow'

export default {
  name: 'GiftCardWorkFlowSubmit',
  components: { GiftCardSearch, ShopSearch, GiftCardGroupSearch },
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
        shopIdList: null,
        groupId: null
      },
      aformOptionComputed: aformOption(this, { detail: false })
    }
  },
  mounted() {},
  methods: {
    onCancel: function () {
      this.$emit('change', false)
    },
    // 提交
    onSubmit(form, done) {
      let self = this
      let data = {
        params: this.params,
        ...this.form,
        type: this.params.type,
        name: '设置专用'
      }
      this.$confirm('确定当前操作吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          submitTzGiftCardWorkFlow(data)
            .then((data) => {
              done()
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500
              })
              self.$emit('change', false)
              self.$router.push({
                name: 'giftcard-giftCardWorkFlow',
                params: {
                  refresh: true
                }
              })
            })
            .catch((e) => {
              done()
              // self.$emit("change", t);
            })
        })
        .catch(() => {
          done()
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
