/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    emptyText: '取消',
    span: 24,
    labelWidth: 130,
    dictDatas: {
      totalAmount: {
        dictParams: {
          dictName: 'tz_gift_card_total_amount',
          dictType: 'tz_gift_card_total_amount'
        },
        dicData: {
          50: '50',
          100: '100',
          200: '200',
          300: '300',
          400: '400',
          500: '500',
          600: '600',
          700: '700',
          800: '800',
          900: '900',
          1000: '1000'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_create_supply_status',
          dictType: 'tz_gift_card_create_supply_status'
        },
        dicData: {
          0: '待审核',
          1: '审核通过',
          2: '审核拒绝'
        }
      }
    },
    column: [
      {
        label: 'ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '公司',
        prop: 'merchantId',
        display: true,
        type: 'select',
        disabled: false,
        dictParams: {},
        dicData: [],
        rules: [{ required: true, message: '请选择公司' }]
      },

      {
        label: '卡起始编号',
        prop: 'startNo',
        display: true,
        type: 'input',
        disabled: false,
        rules: [{ required: true, message: '请输入卡起始编号' }]
      },
      {
        label: '',
        type: 'title',
        prop: 'startNoDesc',
        styles: {
          color: 'red',
          fontSize: '18px'
        }
      },
      {
        label: '卡面金额',
        prop: 'totalAmount',
        display: true,
        type: 'select',
        disabled: false,
        value: 100,

        dictParams: {
          dictName: 'tz_gift_card_total_amount',
          dictType: 'tz_gift_card_total_amount'
        },
        dicData: [
          {
            value: 100,
            label: '100'
          },
          {
            value: 500,
            label: '500'
          },
          {
            value: 1000,
            label: '1000'
          }
        ],
        rules: [{ required: true, message: '请输入卡面金额' }]
      },

      {
        label: '卡数量',
        prop: 'num',
        display: true,
        type: 'input',
        disabled: false,
        rules: [{ required: true, message: '请输入卡数量' }]
      },

      {
        label: '有效年数',
        prop: 'validYear',
        display: true,
        type: 'number',
        controls: false,
        disabled: false,
        value: 5,
        rules: [{ required: true, message: '请输入有效年数' }]
      },

      {
        label: '备注信息',
        prop: 'remarks',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
