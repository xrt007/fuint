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
        label: '礼品卡充值记录id',
        prop: 'id',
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
        label: '充值金额',
        prop: 'amount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '充值前金额',
        prop: 'beforeAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '充值后金额',
        prop: 'afterAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '备注',
        prop: 'remark',
        display: true,
        type: 'textarea',
        disabled: false,
        span: 24
      },

      {
        label: '创建者',
        prop: 'createBy',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '创建时间',
        prop: 'createDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '更新者',
        prop: 'updateBy',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '更新时间',
        prop: 'updateDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      }
    ]
  }
}
export default aformOption
