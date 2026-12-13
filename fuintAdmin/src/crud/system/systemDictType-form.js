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
          dictName: 'system_dict_type_status',
          dictType: 'system_dict_type_status'
        },
        dicData: {
          0: '正常',
          1: '停用'
        }
      },
      deleted: {
        dictParams: {
          dictName: 'infra_boolean_string',
          dictType: 'infra_boolean_string'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      }
    },
    column: [
      {
        label: '字典主键',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '字典名称',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '字典类型',
        prop: 'type',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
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
          dictName: 'system_dict_type_status',
          dictType: 'system_dict_type_status'
        },
        dicData: [
          {
            value: 0,
            label: '正常'
          },
          {
            value: 1,
            label: '停用'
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
        prop: 'creator',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '创建时间',
        prop: 'createTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '更新者',
        prop: 'updater',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '更新时间',
        prop: 'updateTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '是否删除',
        prop: 'deleted',
        display: false,
        type: 'radio',
        button: true,
        disabled: false,
        value: 1,

        dictParams: {
          dictName: 'infra_boolean_string',
          dictType: 'infra_boolean_string'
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
      }
    ]
  }
}
export default aformOption
