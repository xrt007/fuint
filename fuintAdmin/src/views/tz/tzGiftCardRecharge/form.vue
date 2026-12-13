// vue/list // yudao-ui-admin/src/views/tz/GiftCardRecharge/ // form.vue /* * Copyright 2019-2020
YunChaoq */
<template>
  <div class="app-container mod-tz-giftCardRecharge">
    <avue-form
      ref="avue"
      v-model="avueForm"
      :option="aformOptionComputed"
      @submit="onCrudSubmitEvent"
    >
      <!-- 需要设置  formslot=true    表单-->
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
import { aformOption } from '@/crud/tz/tzGiftCardRecharge-form'
import api from '@/api/tz/tzGiftCardRecharge'
import { applyDict } from '@/utils'
import { checkPermi } from '@/utils/permission'
import TzGiftCardSearch from '@/components/tz-gift-card-search'
const checkPermission = checkPermi

export default {
  components: {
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
.mod-tz-giftCardRecharge {
}
</style>
