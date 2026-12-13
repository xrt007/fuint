/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'propId',
    //menuType: 'text',
    //indexLabel: '序号',
    //indexWidth: 60,
    stripe: true,
    menuAlign: 'center',
    align: 'center',
    menu: true, // 列表操作列
    columnBtn: false, // 列表字段展示隐藏按钮
    refreshBtn: false, // 刷新按钮
    viewBtn: false, // 查看按钮
    gridBtn: false, // grid按钮
    addBtn: false, // 新增按钮
    addRowBtn: true, // 新增按钮
    editBtn: true, // 编辑按钮
    delBtn: true, // 删除按钮
    selectClearBtn: false, // 搜索清空按钮
    selection: false, // 是否显示行选择列
    reserveSelection: false, //
    dialogEscape: false,
    dialogClickModal: false,
    dialogTop: '15px',
    searchShow: false,
    cellBtn: true,
    //height: 'auto',
    //calcHeight: 110,
    //searchMenuSpan:8,
    dialogDrag: true,
    dialogFullscreen: false,
    //searchLabelWidth: 120,
    dialogWidth: selection ? '60%' : '100%',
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
        hide: true,
        type: 'input',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false,
        width: 140
      },

      {
        label: '本级排序号（升序）',
        prop: 'treeSort',
        hide: false,
        type: 'number',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
        value: 0
      },

      {
        label: '字典标签',
        prop: 'propLabel',
        hide: false,
        type: 'input',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      },

      {
        label: '字典键值',
        prop: 'propValue',
        hide: false,
        type: 'input',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      },

      {
        label: '字典类型',
        prop: 'propType',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
        dictParams: {},
        dicData: []
      },

      {
        label: '系统内置',
        prop: 'isSys',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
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
        hide: false,
        type: 'textarea',
        search: false,
        cell: true,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      },

      {
        label: '图标',
        prop: 'iconUrl',
        hide: false,
        search: false,
        cell: true,
        editDisabled: false,
        addDisplay: true,
        viewDisplay: true,
        editDisplay: true,
        action: process.env.VUE_APP_SERVER_URL + 'backendApi/file/upload',
        headers: { 'Access-Token': getAccessTokenBear() },
        limit: 1,
        propsHttp: {
          res: 'data',
          url: 'fileName',
          name: 'fileName'
        },
        type: 'upload',
        dataType: 'string',
        listType: 'text',
        width: 140
      },

      {
        label: '是否开启广告',
        prop: 'adFlag',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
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
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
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
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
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
        hide: true,
        type: 'input',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false,
        width: 140
      },

      {
        label: '创建时间',
        prop: 'createDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'YYYY-MM-DD HH:mm:ss',
        format: 'YYYY-MM-DD HH:mm',
        search: false,
        cell: true,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        searchSpan: 12,
        width: 170
      },

      {
        label: '更新者',
        prop: 'updateBy',
        hide: true,
        type: 'input',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false,
        width: 140
      },

      {
        label: '更新时间',
        prop: 'updateDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'YYYY-MM-DD HH:mm:ss',
        format: 'YYYY-MM-DD HH:mm',
        search: false,
        cell: true,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        searchSpan: 12,
        width: 170
      },

      {
        label: '备注信息',
        prop: 'remarks',
        hide: false,
        type: 'input',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      }
    ]
  }
}
export default tableOption
