/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    dictDatas: {},
    column: [
      {
        label: '礼品卡商品ID',
        prop: 'giftCardProdId',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '礼品卡',
        prop: 'giftCardId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '商品',
        prop: 'prodId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      }
    ]
  }
}
export default aformOption
