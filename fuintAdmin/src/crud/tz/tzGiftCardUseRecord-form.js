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
          dictName: 'tz_gift_card_use_record_type',
          dictType: 'tz_gift_card_use_record_type'
        },
        dicData: {
          0: '线上订单',
          1: '小程序收银',
          2: '后台收银',
          3: '用户扫码'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_status',
          dictType: 'tz_gift_card_use_record_status'
        },
        dicData: {
          0: '未使用',
          1: '冻结',
          2: '已使用'
        }
      },
      settlementStatus: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_settlement_status',
          dictType: 'tz_gift_card_use_record_settlement_status'
        },
        dicData: {
          0: '未入账',
          1: '已入帐',
          2: '已结算'
        }
      },
      delFlag: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          0: '未删除',
          1: '已删除'
        }
      },
      userType: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_user_type',
          dictType: 'tz_gift_card_use_record_user_type'
        },
        dicData: {
          0: '心悦',
          1: '心悦汇'
        }
      }
    },
    column: [
      {
        label: '礼品卡使用记录id',
        prop: 'giftCardUseRecordId',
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
        label: '用户',
        prop: 'userId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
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
        label: '收银员',
        prop: 'cashierId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '订单流水号',
        prop: 'orderNumber',
        display: true,
        type: 'number',
        disabled: false,
        value: 0
      },

      {
        label: '消费金额',
        prop: 'amount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '订单总金额',
        prop: 'totalAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '消费前金额',
        prop: 'beforeAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '消费后金额',
        prop: 'afterAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '使用时间',
        prop: 'useTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '类型',
        prop: 'type',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_use_record_type',
          dictType: 'tz_gift_card_use_record_type'
        },
        dicData: [
          {
            value: 0,
            label: '线上订单'
          },
          {
            value: 1,
            label: '小程序收银'
          },
          {
            value: 2,
            label: '后台收银'
          },
          {
            value: 3,
            label: '用户扫码'
          }
        ]
      },

      {
        label: '使用状态',
        prop: 'status',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_use_record_status',
          dictType: 'tz_gift_card_use_record_status'
        },
        dicData: [
          {
            value: 0,
            label: '未使用'
          },
          {
            value: 1,
            label: '冻结'
          },
          {
            value: 2,
            label: '已使用'
          }
        ]
      },

      {
        label: '结算状态',
        prop: 'settlementStatus',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_use_record_settlement_status',
          dictType: 'tz_gift_card_use_record_settlement_status'
        },
        dicData: [
          {
            value: 0,
            label: '未入账'
          },
          {
            value: 1,
            label: '已入帐'
          },
          {
            value: 2,
            label: '已结算'
          }
        ]
      },

      {
        label: '入账时间',
        prop: 'caclDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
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
        label: '备注',
        prop: 'remark',
        display: true,
        type: 'textarea',
        disabled: false,
        span: 24
      },

      {
        label: '是否删除',
        prop: 'delFlag',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: [
          {
            value: 0,
            label: '未删除'
          },
          {
            value: 1,
            label: '已删除'
          }
        ]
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
        label: '用户类型',
        prop: 'userType',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_use_record_user_type',
          dictType: 'tz_gift_card_use_record_user_type'
        },
        dicData: [
          {
            value: 0,
            label: '心悦'
          },
          {
            value: 1,
            label: '心悦汇'
          }
        ]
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
        label: '卡所属商户',
        prop: 'cardMerchantId',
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
      },

      {
        label: '卡所属商户号',
        prop: 'cardMerchantNo',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
