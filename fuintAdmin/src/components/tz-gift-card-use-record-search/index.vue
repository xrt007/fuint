<template>
  <el-select
    v-model="modelValue"
    filterable
    remote
    clearable
    :multiple="multiple"
    reserve-keyword
    :disabled="disabledVal"
    :placeholder="placeholder"
    :remote-method="onRemoteQuery"
    autocomplete="off"
    @focus="onRemoteQuery(null, null)"
  >
    <el-option
      v-for="item in options"
      :key="item[idName]"
      :label="item.label"
      :value="item[idName]"
    />
  </el-select>
</template>
<script>
import api from '@/api/tz/tzGiftCardUseRecord'
export default {
  name: 'TzGiftCardUseRecordSearch',
  props: {
    value: {
      type: [String, Number, Array, null],
      require: true,
      default: null
    },
    idName: {
      type: String,
      require: true,
      default: 'giftCardUseRecordId'
    },
    // 绑定的label对应的key
    labelName: {
      type: [String, Array, Function, null],
      default: null
    },
    // 是否多选
    multiple: {
      type: Boolean,
      default: false
    },
    dataType: {
      type: String,
      default: 'string'
    },
    placeholder: {
      type: String,
      require: false,
      default: '礼品卡使用记录礼品卡使用记录id'
    },
    disabled: {
      type: Boolean,
      require: false,
      default: false
    },
    searchStart: {
      type: Boolean,
      require: false,
      default: true
    },
    firstOption: {
      type: Boolean,
      require: false,
      default: false
    },
    condition: {
      type: [Object, null],
      require: false,
      default: () => {}
    }
  },
  data() {
    return {
      options: null
      // controller: null,
    }
  },
  computed: {
    modelValue: {
      get() {
        let val = this.value
        if (val && this.multiple) {
          if (Array.isArray(val)) {
            return val
          } else {
            return val.split(',')
          }
        } else {
          return val
        }
      },
      set(val) {
        this.$emit('input', val)
        if (val) {
          let self = this
          let multiple = this.multiple
          let idName = this.idName
          let tmpOptions = this.options.filter((it) =>
            multiple ? val.includes(it[idName]) : it[idName] == val
          )
          let labels = tmpOptions ? tmpOptions.map((it) => self.getLabelName(it)).join('_') : []
          this.$emit('change', val, labels, tmpOptions)
          this.$emit('update:label', labels)
          let names = tmpOptions ? tmpOptions.map((it) => it.giftCardUseRecordId) : []
          this.$emit('update:giftCardUseRecordId', names.join(multiple ? ',' : ''))
        }
      }
    },
    disabledVal: {
      get() {
        return this.disabled
      },
      set(val) {
        this.$emit('update:disabled', val)
      }
    }
  },
  watch: {
    condition: {
      handler: function (val, valOld) {
        if (this.searchStart) {
          this.onRemoteQuery(null, null)
        }
      },
      deep: true
    },
    value: {
      handler: function (val, valOld) {
        // TODO 执行一次
        // this.onRemoteQuery(null, val)
      }
    }
  },
  mounted() {
    if (this.searchStart) {
      this.onRemoteQuery(null, this.value)
    }
  },
  methods: {
    getLabelName(item) {
      let labelName = this.labelName
      let val = item.giftCardUseRecordId
      if (labelName) {
        if (Array.isArray(labelName)) {
          val = labelName
            .map((it) => item[it])
            .filter((it) => it !== null && it !== '')
            .join('_')
        } else if (labelName instanceof Function) {
          val = labelName(item)
        } else {
          val = item[labelName]
        }
      }
      return val
    },

    getReturnVal(val) {
      if (val === null || val === '') {
        return val
      }
      if (this.dataType === 'array') {
        if (Array.isArray(val)) {
          return val
        } else {
          return [val]
        }
      } else {
        if (Array.isArray(val)) {
          return val.join(',')
        } else {
          return val
        }
      }
    },

    onRemoteQuery(query, id) {
      const self = this
      let params = query ? { query } : {}
      if (id) {
        if (this.multiple) {
          params[this.idName + 's'] = id.join(',')
        } else {
          params[this.idName] = id
        }
      }
      if (this.condition) {
        params = { ...params, ...this.condition }
      }
      params.pageNo = 1
      params.pageSize = 20
      // if (this.controller) {
      //   this.controller.abort()
      // }
      // this.controller = new AbortController()
      api
        .pageSimple(params /*, { signal: self.controller.signal }*/)
        .then((res) => {
          let list = res.data && res.data.list ? res.data.list : []
          let labels = []
          list = list.map((o) => {
            // 多选
            if (self.multiple) {
              o.checked = id?.includes(o[self.idName])
            } else {
              o.checked = o[self.idName] == id
            }
            o.label = self.getLabelName(o)
            if (o.checked) {
              labels.push(o.label)
            }
            return o
          })
          if (self.firstOption && !labels.length && res.data.list && res.data.list.length) {
            labels.push(self.getLabelName(res.data.list[0]))
            self.value = res.data.list[0][self.idName]
          }
          self.options = list
          self.$emit('update:label', labels.length ? labels.join(',') : '')
        })
        .then(() => {
          // self.controller && self.controller.abort()
          // self.controller = null
        })
        .catch(() => {
          // self.controller && self.controller.abort()
          // self.controller = null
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
