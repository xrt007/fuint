<template>
  <div class="mod-platform-giftCard">
    <avue-form
      ref="form"
      v-model="crud.model"
      :option="crud.tableOption"
      @submit="onFormSaveEvent"
    />
  </div>
</template>

<script>
import { addSetting, infoSetting } from '../../api/mt/mtSetting'

export default {
  components: {},
  props: {
    storeId: null,
    shopIdObjName: null
  },
  data() {
    return {
      config: {},
      crud: {
        tableOption: {
          span: 24,
          labelWidth: 140,
          emptyBtn: false,
          column: [
            {
              label: '单笔最大限制',
              prop: 'oneLimit',
              type: 'input',
              append: '元',
              rules: [
                {
                  required: true,
                  message: '请输入单笔最大限制',
                  trigger: 'blur'
                },
                {
                  validator: (rule, value, callback) => {
                    if (!value || Number.isNaN(Number(value))) {
                      callback(new Error('请输入正确的数字'))
                    } else {
                      callback()
                    }
                  },
                  trigger: 'blur'
                }
              ]
            },
            {
              label: '日累计最大限制',
              prop: 'oneDayLimit',
              type: 'input',
              append: '元',
              rules: [
                {
                  required: true,
                  message: '请输入日累计最大限制',
                  trigger: 'blur'
                },
                {
                  validator: (rule, value, callback) => {
                    if (!value || Number.isNaN(Number(value))) {
                      callback(new Error('请输入正确的数字'))
                    } else if (Number(value) < Number(this.crud.model.oneLimit)) {
                      callback(new Error('日累计不能小于单笔限额'))
                    } else {
                      callback()
                    }
                  },
                  trigger: 'blur'
                }
              ]
            },
            {
              label: '扣点设置',
              prop: 'pointDeduction',
              type: 'input',
              // append: "%",
              precision: 5,
              tip: '扣除多少费率，比如填写0.01则扣除1%',
              rules: [
                {
                  validator: (rule, value, callback) => {
                    if (!value || Number.isNaN(Number(value))) {
                      callback(new Error('请输入正确的数字'))
                    } else {
                      callback()
                    }
                  },
                  trigger: 'blur'
                }
              ]
            }
          ]
        }
      },
      common: {}
    }
  },
  created() {
    this.onGetDataList({
      storeId: this.storeId
    })
  },
  mounted() {},
  methods: {
    onGetDataList(params) {
      if (!params.storeId) {
        return
      }
      this.crud.dataListLoading = true
      infoSetting({ storeId: params.storeId, type: 'gift_card' }).then(({ data }) => {
        if (!data) {
          return
        }
        this.config = data
        var res = JSON.parse(data.value)
        if (res) {
          this.crud.model = res
        }
      })
    },
    onFormSaveEvent(data, done, loading) {
      let self = this
      if (!this.storeId) {
        this.$message({
          message: '参数错误',
          type: 'success',
          duration: 2500
        })
        return
      }
      if (Number(data.oneLimit) > Number(data.oneDayLimit)) {
        this.$message({
          message: '单笔金额不能大于日累计金额',
          type: 'success',
          duration: 2500
        })
        return
      }
      this.$confirm('确定当前操作吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          addSetting({
            ...this.config,
            storeId: this.storeId,
            type: 'gift_card',
            value: JSON.stringify(data)
          })
            .then(({ data }) => {
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500
              })
              done()
              self.$emit('change', true)
            })
            .catch((e) => {
              done()
              self.$emit('change', true)
            })
        })
        .catch(() => {
          done()
        })
    }
  }
}
</script>
<style lang="scss">
.mod-platform-giftCard {
}

.dialog-width100 {
  width: 100%;
}
</style>
