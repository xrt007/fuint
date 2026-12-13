<template>
  <el-card>
    <avue-form ref="form" v-model="crud.model" :option="crud.tableOption" @submit="onFormSaveEvent">
      <template slot-scope="{ row }" slot="name">
        <el-tag v-if="row.$index === 0">{{ row.name }}</el-tag>
        <el-input v-else v-model="row.name" size="small" />
      </template>
      <template slot-scope="{ row }" slot="num">
        <el-tag v-if="row.$index === 0">{{ row.num }}</el-tag>
        <el-input-number v-else v-model="row.num" controls-position="right" size="small" />
      </template>
      <template slot-scope="{ row }" slot="status">
        <el-tag v-if="row.$index === 0">{{ row.status ? '启用' : '禁用' }}</el-tag>
        <el-radio-group v-model="row.status" size="small">
          <el-radio-button :label="0">禁用</el-radio-button>
          <el-radio-button :label="1">启用</el-radio-button>
        </el-radio-group>
      </template>
    </avue-form>
  </el-card>
</template>

<script>
import { isMobile } from '../../../utils/validate'
import { addSetting, infoSetting } from '../../../api/mt/mtSetting'

export default {
  components: {},
  data() {
    return {
      crud: {
        tableOption: {
          span: 24,
          labelWidth: 140,
          emptyBtn: false,
          column: [
            {
              label: '时间范围',
              prop: 'useTimeRange',
              type: 'timerange',
              startPlaceholder: '时间开始范围自定义',
              endPlaceholder: '时间结束范围自定义'
            },
            {
              label: '使用权限',
              prop: 'useLimit',
              type: 'checkbox',
              dicData: [
                // { label: "线上使用", value: "1" },
                { label: '线下使用', value: '2' }
              ]
            },
            {
              label: '单笔最大限制',
              display: false,
              prop: 'oneLimit',
              type: 'number'
            },
            {
              label: '日累计最大限制',
              display: false,
              prop: 'oneDayLimit',
              type: 'number'
            },
            {
              label: '结算周期',
              prop: 'settlementPeriod',
              type: 'radio',
              border: true,
              dicData: [
                { label: '一天', value: '1' },
                { label: '一周', value: '2' },
                { label: '一月', value: '3' }
              ]
            },
            {
              label: '安全预警阈值%',
              prop: 'safeAlterLine',
              dataType: 'number',
              type: 'input'
            },
            {
              label: '管理员报警手机号',
              prop: 'adminMobiles',
              dataType: 'number',
              type: 'array',
              rules: [
                {
                  validator: function (rule, value, callback) {
                    console.log('val', value)
                    if (!value) {
                      return callback()
                    }
                    var vals = value.split(',')
                    for (var i of vals) {
                      var flag = isMobile(value)
                      if (!flag) {
                        return callback(new Error('请输入正确的电话'))
                      }
                    }
                    return callback()
                  },
                  trigger: 'blur'
                }
              ]
            },
            {
              label: '卡号说明',
              prop: 'cardDescList',
              type: 'dynamic',
              span: 24,
              children: {
                align: 'center',
                headerAlign: 'center',
                rowAdd: (done) => {
                  done({
                    name: '',
                    num: 1,
                    status: 1
                  })
                },
                rowDel: (row, done) => {
                  if (row.$index === 0) {
                    this.$message.error('第一位只能是公司，不能删除')
                    return
                  }
                  done()
                },
                column: [
                  {
                    label: '描述',
                    prop: 'name'
                  },
                  {
                    label: '位数',
                    prop: 'num',
                    type: 'number',
                    value: 1,
                    width: 150
                  },
                  {
                    label: '状态',
                    prop: 'status',
                    type: 'radio',
                    button: true,
                    value: 1,
                    dicData: [
                      {
                        label: '禁用',
                        value: 0
                      },
                      {
                        label: '启用',
                        value: 1
                      }
                    ],
                    width: 150
                  }
                ]
              }
            },
            {
              label: '强制结算',
              prop: 'settlementForce',
              display: false,
              hide: true,
              row: true,
              type: 'switch',
              value: 0,
              dicData: [
                { label: '是', value: 0 },
                { label: '否', value: 1 }
              ]
            }
          ]
        },
        model: {
          cardDescList: [
            {
              $index: 0,
              name: '公司',
              num: 1,
              status: 1
            }
          ]
        }
      },
      common: {}
    }
  },
  created() {
    this.onGetDataList()
  },
  mounted() {},
  methods: {
    onGetDataList(page, params) {
      this.crud.dataListLoading = true
      infoSetting({ storeId: 0, type: 'gift_card' }).then(({ data }) => {
        if (!data) {
          return
        }
        var res = JSON.parse(data.value)
        if (res) {
          this.crud.model = res
        }
      })
    },
    // 清空自定义数据
    onSearchReset() {
      this.crud.searchModel.userIdObjName = ''
      this.crud.searchData.userIdObjName = ''
    },
    onFormSaveEvent(data, done, loading) {
      console.log('onFormSaveEvent', data)
      addSetting({
        ...this.config,
        storeId: 0,
        type: 'gift_card',
        value: JSON.stringify(data)
      })
        .then(({ data }) => {
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              done()
            }
          })
        })
        .catch((e) => {
          done()
          this.$message.error(e.message || '操作失败，请稍后再试')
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
