// vue/list // yudao-ui-admin/src/views/mt/Store/ // form.vue /* * Copyright 2019-2020 YunChaoq */
<template>
  <div class="app-container mod-mt-store">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #description="scope">
        <Editor v-model="avueForm.description" height="150px" />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/mt/mtStore-form'
import api from '@/api/mt/mtStore'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
const checkPermission = checkPermi

export default {
  components: {},
  data() {
    return {
      avueForm: {
        latitude: null,
        longitude: null
      },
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
.mod-mt-store {
}
</style>
