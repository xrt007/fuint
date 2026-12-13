// vue/list // yudao-ui-admin/src/views/tz/GiftCardWorkFlow/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-giftCardWorkFlow">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #merchantId="scope">
        <mt-merchant-search
          v-model="avueForm.merchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/tz/tzGiftCardWorkFlow-form'
import api from '@/api/tz/tzGiftCardWorkFlow'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import MtMerchantSearch from '@/components/mt-merchant-search'
const checkPermission = checkPermi

export default {
  components: {
    MtMerchantSearch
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
.mod-tz-giftCardWorkFlow {
}
</style>
