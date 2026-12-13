/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self) => {
  let selection = isPc()
  return {
    border: false,
    index: selection,
    rowKey: 'id',
    menuType: 'text',
    indexLabel: '序号',
    stripe: true,
    size: 'mini',
    menuAlign: 'center',
    align: 'center',
    menu: true, // 列表操作列
    columnBtn: false, // 列表字段展示隐藏按钮
    refreshBtn: true, // 刷新按钮
    viewBtn: false, // 查看按钮
    gridBtn: false, // grid按钮
    addBtn: true, // 新增按钮
    editBtn: true, // 编辑按钮
    delBtn: true, // 删除按钮
    selectClearBtn: false, // 搜索清空按钮
    selection: false, // 是否显示行选择列
    reserveSelection: false, //
    dialogEscape: false,
    dialogClickModal: false,
    searchShow: true,
    cellBtn: false,
    dialogCustomClass: 'common-dialog',
    header: false,
    height: '500',
    // calcHeight: 20,
    searchMenuSpan: 6,
    searchLabelWidth: 100,
    searchGutter: 10,
    searchMenuPosition: 'left',
    menuWidth: 160,
    dictDatas: {},
    column: [
      {
        label: '主键',
        prop: 'id',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '属性类型',
        prop: 'propType',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        // width: 140,
        dictParams: {},
        dicData: []
      },

      {
        label: '属性名称',
        prop: 'propName',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        // width: 140,
        dictParams: {},
        dicData: []
      },

      {
        label: '店铺',
        prop: 'storeId',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        // width: 140,
        dictParams: {},
        dicData: []
      },

      {
        label: '绑定时间',
        prop: 'createTime',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm',
        search: false,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        searchSpan: 12
        // width: 170,
      }
    ]
  }
}
export default tableOption
