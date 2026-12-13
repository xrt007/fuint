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
    viewBtn: true, // 查看按钮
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
    labelWidth: 130,
    menuWidth: 160,
    dictDatas: {
      type: {
        dictParams: {
          dictName: 'tz_gift_card_recycling_type',
          dictType: 'tz_gift_card_recycling_type'
        },
        dicData: {
          0: '回收卡（退卡）',
          1: '换卡'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_recycling_status',
          dictType: 'tz_gift_card_recycling_status'
        },
        dicData: {
          0: '待审核',
          1: '审核通过',
          2: '审核拒绝'
        }
      }
    },
    column: [
      {
        label: 'ID',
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
        label: '礼品卡列表',
        prop: 'giftCardIds',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 340
      },

      {
        label: '类型',
        prop: 'type',
        hide: false,
        type: 'select',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
        value: 0,
        dictParams: {
          dictName: 'tz_gift_card_recycling_type',
          dictType: 'tz_gift_card_recycling_type'
        },
        dicData: [
          {
            value: 0,
            label: '回收卡（退卡）'
          },
          {
            value: 1,
            label: '换卡'
          }
        ]
      },

      {
        label: '状态',
        prop: 'status',
        hide: false,
        type: 'select',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
        value: 0,
        dictParams: {
          dictName: 'tz_gift_card_recycling_status',
          dictType: 'tz_gift_card_recycling_status'
        },
        dicData: [
          {
            value: 0,
            label: '待审核'
          },
          {
            value: 1,
            label: '审核通过'
          },
          {
            value: 2,
            label: '审核拒绝'
          }
        ]
      },

      {
        label: '审核意见',
        prop: 'shenheRemarks',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      },

      {
        label: '创建者',
        prop: 'createBy',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false
        // width: 140,
      },

      {
        label: '创建时间',
        prop: 'createDate',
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
        label: '更新者',
        prop: 'updateBy',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false
        // width: 140,
      },

      {
        label: '更新时间',
        prop: 'updateDate',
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
        label: '备注信息',
        prop: 'remarks',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true
        // width: 140,
      }

      // {
      //   label: '所属商户',
      //   prop: 'merchantId',
      //   hide: false,
      //   type: 'select',
      //   search: true,
      //   searchslot: true,
      //   formslot: true,
      //   overHidden: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   viewDisplay: true,
      //   // width: 140,
      //   dictParams: {},
      //   dicData: []
      // },
      //
      // {
      //   label: '商户号',
      //   prop: 'merchantNo',
      //   hide: false,
      //   type: 'input',
      //   search: true,
      //   overHidden: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   viewDisplay: true
      //   // width: 140,
      // }
    ]
  }
}
export default tableOption
