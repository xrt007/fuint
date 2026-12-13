/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'
import { config } from '@/config/axios/config'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    dictDatas: {
      category: {
        dictParams: {
          dictName: 'mt_staff_category',
          dictType: 'mt_staff_category'
        },
        dicData: {
          1: '店长',
          2: '收银员',
          3: '销售人员',
          4: '服务人员'
        }
      },
      auditedStatus: {
        dictParams: {
          dictName: 'mt_staff_audited_status',
          dictType: 'mt_staff_audited_status'
        },
        dicData: {
          A: '审核通过',
          U: '未审核',
          D: '无效'
        }
      }
    },
    column: [
      {
        label: '自增ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '商户',
        prop: 'merchantId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '店铺',
        prop: 'storeId',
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
        label: '员工类别',
        prop: 'category',
        display: true,
        type: 'select',
        disabled: false,
        value: 1,

        dictParams: {
          dictName: 'mt_staff_category',
          dictType: 'mt_staff_category'
        },
        dicData: [
          {
            value: 1,
            label: '店长'
          },
          {
            value: 2,
            label: '收银员'
          },
          {
            value: 3,
            label: '销售人员'
          },
          {
            value: 4,
            label: '服务人员'
          }
        ]
      },

      {
        label: '手机号码',
        prop: 'mobile',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '真实姓名',
        prop: 'realName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信号',
        prop: 'wechat',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '创建时间',
        prop: 'createTime',
        display: false,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '更新时间',
        prop: 'updateTime',
        display: false,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '审核状态',
        prop: 'auditedStatus',
        display: true,
        type: 'select',
        disabled: false,
        value: 'A',

        dictParams: {
          dictName: 'mt_staff_audited_status',
          dictType: 'mt_staff_audited_status'
        },
        dicData: [
          {
            value: 'A',
            label: '审核通过'
          },
          {
            value: 'U',
            label: '未审核'
          },
          {
            value: 'D',
            label: '无效'
          }
        ]
      },

      {
        label: '审核时间',
        prop: 'auditedTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '备注',
        prop: 'description',
        display: true,
        type: 'editor',
        disabled: false,
        span: 24
      }
    ]
  }
}
export default aformOption
