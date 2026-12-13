// vue/list // yudao-ui-admin/src/views/system/DictData/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-system-dictData">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #dictType="scope">
        <system-dict-type-search
          v-model="avueForm.dictType"
          :disabled="scope.disabled"
          placeholder="请输入字典名称"
        />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/system/systemDictData-form'
import api from '@/api/system/systemDictData'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import SystemDictTypeSearch from '@/components/system-dict-type-search'
const checkPermission = checkPermi

export default {
  components: {
    SystemDictTypeSearch
  },
  data() {
    return {
      avueForm: {},
      avueApiMethod: api,
      aformOptionComputed: applyDict(
        aformOption(this, { detail: false }),
        this.$store.state.dict.dictMap
      )
    }
  },
  created() {},

  methods: {
    onCrudSubmitEvent(form, done) {}
  }
}
</script>
<style lang="scss" scoped>
.mod-system-dictData {
}
</style>
