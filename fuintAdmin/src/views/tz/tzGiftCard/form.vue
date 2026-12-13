// vue/list // yudao-ui-admin/src/views/tz/GiftCard/ // form.vue /* * Copyright 2019-2020 YunChaoq
*/
<template>
  <div class="app-container mod-tz-giftCard">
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
      <template #storeManagerId="scope">
        <t-account-search
          v-model="avueForm.storeManagerId"
          :disabled="scope.disabled"
          placeholder="请输入账户名称"
        />
      </template>
      <template #sellManagerId="scope">
        <t-account-search
          v-model="avueForm.sellManagerId"
          :disabled="scope.disabled"
          placeholder="请输入账户名称"
        />
      </template>
      <template #userId="scope">
        <mt-user-search
          v-model="avueForm.userId"
          :disabled="scope.disabled"
          placeholder="请输入会员ID"
        />
      </template>
      <template #groupId="scope">
        <tz-gift-card-group-search
          v-model="avueForm.groupId"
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
import { aformOption } from '@/crud/tz/tzGiftCard-form'
import api from '@/api/tz/tzGiftCard'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import MtStoreSearch from '@/components/mt-store-search'
import TAccountSearch from '@/components/t-account-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
const checkPermission = checkPermi

export default {
  components: {
    MtStoreSearch,
    TAccountSearch,
    MtUserSearch,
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
.mod-tz-giftCard {
}
</style>
