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
          dictName: 'tz_shop_prop_data_is_sys',
          dictType: 'tz_shop_prop_data_is_sys'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      },
      adFlag: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          0: '不启用',
          1: '启用'
        }
      },
      indexShow: {
        dictParams: {
          dictName: 'tz_shop_prop_data_index_show',
          dictType: 'tz_shop_prop_data_index_show'
        },
        dicData: {
          0: '不显示',
          1: '显示'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_shop_prop_data_status',
          dictType: 'tz_shop_prop_data_status'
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
        label: '字典编码',
        prop: 'propId',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '本级排序号（升序）',
        prop: 'treeSort',
        display: true,
        type: 'number',
        disabled: false,
        value: 0
      },

      {
        label: '字典标签',
        prop: 'propLabel',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '字典键值',
        prop: 'propValue',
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
        label: '系统内置',
        prop: 'isSys',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: '1',

        dictParams: {
          dictName: 'tz_shop_prop_data_is_sys',
          dictType: 'tz_shop_prop_data_is_sys'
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
        label: '字典描述',
        prop: 'description',
        display: true,
        type: 'editor',
        disabled: false,
        span: 24
      },

      {
        label: '图标',
        prop: 'iconUrl',
        display: true,
        type: 'upload_file',
        disabled: false
      },

      {
        label: '是否开启广告',
        prop: 'adFlag',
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
            label: '不启用'
          },
          {
            value: 1,
            label: '启用'
          }
        ]
      },

      {
        label: '首页显示',
        prop: 'indexShow',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_shop_prop_data_index_show',
          dictType: 'tz_shop_prop_data_index_show'
        },
        dicData: [
          {
            value: 0,
            label: '不显示'
          },
          {
            value: 1,
            label: '显示'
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
          dictName: 'tz_shop_prop_data_status',
          dictType: 'tz_shop_prop_data_status'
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
