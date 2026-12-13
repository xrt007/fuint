// vue/list // yudao-ui-admin/src/views/tz/ShopPropData/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-shopPropData">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #propType="scope">
        <tz-shop-prop-type-search
          v-model="avueForm.propType"
          :disabled="scope.disabled"
          placeholder="请输入编号"
        />
      </template>
      <template #description="scope">
        <Editor v-model="avueForm.description" height="150px" />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/tz/tzShopPropData-form'
import api from '@/api/tz/tzShopPropData'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import TzShopPropTypeSearch from '@/components/tz-shop-prop-type-search'
const checkPermission = checkPermi

export default {
  components: {
    TzShopPropTypeSearch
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
.mod-tz-shopPropData {
}
</style>
