/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'id',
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
        hide: true,
        type: 'input',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        width: 140
      },

      {
        label: '字典名称',
        prop: 'propName',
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
        label: '是否系统字典',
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
