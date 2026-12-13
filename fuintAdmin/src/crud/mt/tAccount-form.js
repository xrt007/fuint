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
      locked: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      }
    },
    column: [
      {
        label: '主键id',
        prop: 'acctId',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '账户编码',
        prop: 'accountKey',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '账户名称',
        prop: 'accountName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '密码',
        prop: 'password',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '0 无效 1 有效',
        prop: 'accountStatus',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '0 未激活 1已激活',
        prop: 'isActive',
        display: true,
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
        label: '修改时间',
        prop: 'modifyDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '随机码',
        prop: 'salt',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '角色ID',
        prop: 'roleIds',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '是否禁用',
        prop: 'locked',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 1,

        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: [
          {
            value: 1,
            label: '是'
          },
          {
            value: 0,
            label: '否'
          }
        ]
      },

      {
        label: '所属平台',
        prop: 'ownerId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '姓名',
        prop: 'realName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '所属商户ID',
        prop: 'merchantId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '所属店铺ID',
        prop: 'storeId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '关联员工ID',
        prop: 'staffId',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
