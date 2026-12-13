// vue/list // yudao-ui-admin/src/views/system/DictType/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-system-dictType">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/system/systemDictType-form'
import api from '@/api/system/systemDictType'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
const checkPermission = checkPermi

export default {
  components: {},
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
.mod-system-dictType {
}
</style>
