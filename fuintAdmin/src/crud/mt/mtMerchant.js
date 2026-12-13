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
    menuWidth: 160,
    dictDatas: {},
    column: [
      {
        label: '自增ID',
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
        label: '类型，restaurant',
        prop: 'type',
        hide: false,
        type: 'select',
        search: true,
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
        label: 'logo',
        prop: 'logo',
        hide: false,
        search: false,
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
        listType: 'picture-card'
        // width: 140,
      },

      {
        label: '商户号',
        prop: 'no',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '商户名称',
        prop: 'name',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '联系人姓名',
        prop: 'contact',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '联系电话',
        prop: 'phone',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '联系地址',
        prop: 'address',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '微信小程序appId',
        prop: 'wxAppId',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '微信小程序秘钥',
        prop: 'wxAppSecret',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '微信公众号appId',
        prop: 'wxOfficialAppId',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '微信公众号秘钥',
        prop: 'wxOfficialAppSecret',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '备注信息',
        prop: 'description',
        hide: false,
        type: 'textarea',
        search: false,
        formslot: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '创建时间',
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
      },

      {
        label: '更新时间',
        prop: 'updateTime',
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
      },

      {
        label: '状态，A',
        prop: 'status',
        hide: false,
        type: 'radio',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      },

      {
        label: '最后操作人',
        prop: 'operator',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      }
    ]
  }
}
export default tableOption
