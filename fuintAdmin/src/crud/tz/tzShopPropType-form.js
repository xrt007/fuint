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
      isSys: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_shop_prop_type_status',
          dictType: 'tz_shop_prop_type_status'
        },
        dicData: {
          0: '正常',
          1: '删除',
          2: '停用'
        }
      }
    },
    column: [
      {
        label: '编号',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '字典名称',
        prop: 'propName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '字典类型',
        prop: 'propType',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '是否系统字典',
        prop: 'isSys',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: '1',

        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: [
          {
            value: '1',
            label: '是'
          },
          {
            value: '0',
            label: '否'
          }
        ]
      },

      {
        label: '状态',
        prop: 'status',
        display: true,
        type: 'select',
        disabled: false,
        value: '0',

        dictParams: {
          dictName: 'tz_shop_prop_type_status',
          dictType: 'tz_shop_prop_type_status'
        },
        dicData: [
          {
            value: '0',
            label: '正常'
          },
          {
            value: '1',
            label: '删除'
          },
          {
            value: '2',
            label: '停用'
          }
        ]
      },

      {
        label: '排序',
        prop: 'treeSort',
        display: true,
        type: 'number',
        disabled: false,
        value: 0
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
      }
    ]
  }
}
export default aformOption
