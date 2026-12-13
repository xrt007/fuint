/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    dictDatas: {
      status: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_pay_status',
          dictType: 'tz_gift_card_use_record_pay_status'
        },
        dicData: {
          0: '未支付',
          1: '已支付'
        }
      }
    },
    column: [
      {
        label: '结算ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '商家',
        prop: 'storeId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '店铺名称',
        prop: 'shopName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺手机',
        prop: 'mobile',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '开户人',
        prop: 'accountName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '银行卡',
        prop: 'accountCode',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '开户银行',
        prop: 'bankName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '金额',
        prop: 'amount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '结算扣点',
        prop: 'settlementPointDeduction',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '结算扣点金额',
        prop: 'settlementDeductionMoney',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '结算后最终金额',
        prop: 'settlementTotalAmountLeft',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '入账最小时间',
        prop: 'caclDateStart',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '入账最大时间',
        prop: 'caclDateEnd',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '结算时间',
        prop: 'settlementDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '支付时间',
        prop: 'payDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '状态',
        prop: 'status',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_use_record_pay_status',
          dictType: 'tz_gift_card_use_record_pay_status'
        },
        dicData: [
          {
            value: 0,
            label: '未支付'
          },
          {
            value: 1,
            label: '已支付'
          }
        ]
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
      },

      {
        label: '分组',
        prop: 'giftCardGroupId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '分组名称',
        prop: 'giftCardGroupName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '未支付金额',
        prop: 'settlementNotPay',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '未支付金额历史',
        prop: 'settlementNotPayHistory',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '所属商户',
        prop: 'merchantId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '商户号',
        prop: 'merchantNo',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
