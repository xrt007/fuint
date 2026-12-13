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
      type: {
        dictParams: {
          dictName: 'tz_gift_card_recycling_type',
          dictType: 'tz_gift_card_recycling_type'
        },
        dicData: {
          0: '回收卡（退卡）',
          1: '换卡'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_recycling_status',
          dictType: 'tz_gift_card_recycling_status'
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
        label: '礼品卡列表',
        prop: 'giftCardIds',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '类型',
        prop: 'type',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_recycling_type',
          dictType: 'tz_gift_card_recycling_type'
        },
        dicData: [
          {
            value: 0,
            label: '回收卡（退卡）'
          },
          {
            value: 1,
            label: '换卡'
          }
        ]
      },

      {
        label: '状态',
        prop: 'status',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_recycling_status',
          dictType: 'tz_gift_card_recycling_status'
        },
        dicData: [
          {
            value: 0,
            label: '待审核'
          },
          {
            value: 1,
            label: '审核通过'
          },
          {
            value: 2,
            label: '审核拒绝'
          }
        ]
      },

      {
        label: '审核意见',
        prop: 'shenheRemarks',
        display: true,
        type: 'input',
        disabled: false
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
        label: '备注信息',
        prop: 'remarks',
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
