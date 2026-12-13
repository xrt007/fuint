// vue/list // yudao-ui-admin/src/views/tz/GiftCardProd/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-giftCardProd">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
      <template #prodId="scope">
        <mt-goods-search
          v-model="avueForm.prodId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #giftCardId="scope">
        <tz-gift-card-search
          v-model="avueForm.giftCardId"
          :disabled="scope.disabled"
          placeholder="请输入礼品卡ID"
        />
      </template>
    </avue-form>
  </div>
</template>

<script>
import { aformOption } from '@/crud/tz/tzGiftCardProd-form'
import api from '@/api/tz/tzGiftCardProd'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import MtGoodsSearch from '@/components/mt-goods-search'
import TzGiftCardSearch from '@/components/tz-gift-card-search'
const checkPermission = checkPermi

export default {
  components: {
    MtGoodsSearch,
    TzGiftCardSearch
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
.mod-tz-giftCardProd {
}
</style>
