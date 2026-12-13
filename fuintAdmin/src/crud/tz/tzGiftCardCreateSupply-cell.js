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
    // menuType: 'text',
    // indexLabel: '序号',
    // indexWidth: 60,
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
    // height: 'auto',
    // calcHeight: 110,
    // searchMenuSpan:8,
    dialogDrag: true,
    dialogFullscreen: false,
    // searchLabelWidth: 120,
    dialogWidth: selection ? '60%' : '100%',
    dictDatas: {
      totalAmount: {
        dictParams: {
          dictName: 'tz_gift_card_create_supply_total_amount',
          dictType: 'tz_gift_card_create_supply_total_amount'
        },
        dicData: {
          100: '100',
          500: '500',
          1000: '1000',
          5000: '5000',
          10000: '10000'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_create_supply_status',
          dictType: 'tz_gift_card_create_supply_status'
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
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        width: 140
      },

      {
        label: '所属商户',
        prop: 'merchantId',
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
        label: '卡起始编号',
        prop: 'startNo',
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
        label: '卡面金额',
        prop: 'totalAmount',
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
        value: 100,
        dictParams: {
          dictName: 'tz_gift_card_create_supply_total_amount',
          dictType: 'tz_gift_card_create_supply_total_amount'
        },
        dicData: [
          {
            value: 100,
            label: '100'
          },
          {
            value: 500,
            label: '500'
          },
          {
            value: 1000,
            label: '1000'
          },
          {
            value: 5000,
            label: '5000'
          },
          {
            value: 10000,
            label: '10000'
          }
        ]
      },

      {
        label: '卡数量',
        prop: 'num',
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
        label: '有效年数',
        prop: 'validYear',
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
        value: 0,
        dictParams: {
          dictName: 'tz_gift_card_create_supply_status',
          dictType: 'tz_gift_card_create_supply_status'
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
        label: '礼品卡列表',
        prop: 'giftCardIds',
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
