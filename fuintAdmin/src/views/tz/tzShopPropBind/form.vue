// vue/list // yudao-ui-admin/src/views/tz/ShopPropBind/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-shopPropBind">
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
      <template #storeId="scope">
        <mt-store-search
          v-model="avueForm.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #propName="scope">
        <tz-shop-prop-data-search
          v-model="avueForm.propName"
          :disabled="scope.disabled"
          placeholder="请输入字典编码"
        />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/tz/tzShopPropBind-form'
import api from '@/api/tz/tzShopPropBind'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import TzShopPropTypeSearch from '@/components/tz-shop-prop-type-search'
import MtStoreSearch from '@/components/mt-store-search'
import TzShopPropDataSearch from '@/components/tz-shop-prop-data-search'
const checkPermission = checkPermi

export default {
  components: {
    TzShopPropTypeSearch,
    MtStoreSearch,
    TzShopPropDataSearch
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
.mod-tz-shopPropBind {
}
</style>
