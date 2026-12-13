// vue/list // yudao-ui-admin/src/views/tz/GiftCardUseRecord/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-giftCardUseRecord">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #cashierId="scope">
        <mt-staff-search
          v-model="avueForm.cashierId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #storeId="scope">
        <mt-store-search
          v-model="avueForm.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #userId="scope">
        <mt-user-search
          v-model="avueForm.userId"
          :disabled="scope.disabled"
          placeholder="请输入会员ID"
        />
      </template>
      <template #giftCardId="scope">
        <tz-gift-card-search
          v-model="avueForm.giftCardId"
          :disabled="scope.disabled"
          placeholder="请输入礼品卡ID"
        />
      </template>
      <template #merchantId="scope">
        <mt-merchant-search
          v-model="avueForm.merchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #cardMerchantId="scope">
        <mt-merchant-search
          v-model="avueForm.cardMerchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/tz/tzGiftCardUseRecord-form'
import api from '@/api/tz/tzGiftCardUseRecord'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import MtStaffSearch from '@/components/mt-staff-search'
import MtStoreSearch from '@/components/mt-store-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardSearch from '@/components/tz-gift-card-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
const checkPermission = checkPermi

export default {
  components: {
    MtStaffSearch,
    MtStoreSearch,
    MtUserSearch,
    TzGiftCardSearch,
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
.mod-tz-giftCardUseRecord {
}
</style>
