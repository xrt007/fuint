// vue/list // yudao-ui-admin/src/views/tz/GiftCardUseRecordPay/ // form.vue /* * Copyright
2019-2020 YunChaoq */
<template>
  <div class="app-container mod-tz-giftCardUseRecordPay">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #storeId="scope">
        <mt-store-search
          v-model="avueForm.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #giftCardGroupId="scope">
        <tz-gift-card-group-search
          v-model="avueForm.giftCardGroupId"
          :disabled="scope.disabled"
          placeholder="请输入名称"
        />
      </template>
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
import { aformOption } from '@/crud/tz/tzGiftCardUseRecordPay-form'
import api from '@/api/tz/tzGiftCardUseRecordPay'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import MtStoreSearch from '@/components/mt-store-search'
import TzGiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
const checkPermission = checkPermi

export default {
  components: {
    MtStoreSearch,
    TzGiftCardGroupSearch,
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
.mod-tz-giftCardUseRecordPay {
}
</style>
