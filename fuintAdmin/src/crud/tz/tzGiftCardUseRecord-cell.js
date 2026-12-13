/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'giftCardUseRecordId',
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
      type: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_type',
          dictType: 'tz_gift_card_use_record_type'
        },
        dicData: {
          0: '线上订单',
          1: '小程序收银',
          2: '后台收银',
          3: '用户扫码'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_status',
          dictType: 'tz_gift_card_use_record_status'
        },
        dicData: {
          0: '未使用',
          1: '冻结',
          2: '已使用'
        }
      },
      settlementStatus: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_settlement_status',
          dictType: 'tz_gift_card_use_record_settlement_status'
        },
        dicData: {
          0: '未入账',
          1: '已入帐',
          2: '已结算'
        }
      },
      delFlag: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          0: '未删除',
          1: '已删除'
        }
      },
      userType: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_user_type',
          dictType: 'tz_gift_card_use_record_user_type'
        },
        dicData: {
          0: '心悦',
          1: '心悦汇'
        }
      }
    },
    column: [
      {
        label: '礼品卡使用记录id',
        prop: 'giftCardUseRecordId',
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
        label: '礼品卡',
        prop: 'giftCardId',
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
        label: '用户',
        prop: 'userId',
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
        label: '商家',
        prop: 'storeId',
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
        label: '收银员',
        prop: 'cashierId',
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
        label: '订单流水号',
        prop: 'orderNumber',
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
        label: '消费金额',
        prop: 'amount',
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
        label: '订单总金额',
        prop: 'totalAmount',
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
        label: '消费前金额',
        prop: 'beforeAmount',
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
        label: '消费后金额',
        prop: 'afterAmount',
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
        label: '使用时间',
        prop: 'useTime',
        hide: false,
        type: 'datetime',
        valueFormat: 'YYYY-MM-DD HH:mm:ss',
        format: 'YYYY-MM-DD HH:mm',
        search: true,
        cell: true,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        searchSpan: 12,
        width: 170
      },

      {
        label: '类型',
        prop: 'type',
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
          dictName: 'tz_gift_card_use_record_type',
          dictType: 'tz_gift_card_use_record_type'
        },
        dicData: [
          {
            value: 0,
            label: '线上订单'
          },
          {
            value: 1,
            label: '小程序收银'
          },
          {
            value: 2,
            label: '后台收银'
          },
          {
            value: 3,
            label: '用户扫码'
          }
        ]
      },

      {
        label: '使用状态',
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
          dictName: 'tz_gift_card_use_record_status',
          dictType: 'tz_gift_card_use_record_status'
        },
        dicData: [
          {
            value: 0,
            label: '未使用'
          },
          {
            value: 1,
            label: '冻结'
          },
          {
            value: 2,
            label: '已使用'
          }
        ]
      },

      {
        label: '结算状态',
        prop: 'settlementStatus',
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
          dictName: 'tz_gift_card_use_record_settlement_status',
          dictType: 'tz_gift_card_use_record_settlement_status'
        },
        dicData: [
          {
            value: 0,
            label: '未入账'
          },
          {
            value: 1,
            label: '已入帐'
          },
          {
            value: 2,
            label: '已结算'
          }
        ]
      },

      {
        label: '入账时间',
        prop: 'caclDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'YYYY-MM-DD HH:mm:ss',
        format: 'YYYY-MM-DD HH:mm',
        search: true,
        cell: true,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        searchSpan: 12,
        width: 170
      },

      {
        label: '结算时间',
        prop: 'settlementDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'YYYY-MM-DD HH:mm:ss',
        format: 'YYYY-MM-DD HH:mm',
        search: true,
        cell: true,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        searchSpan: 12,
        width: 170
      },

      {
        label: '备注',
        prop: 'remark',
        hide: false,
        type: 'textarea',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140
      },

      {
        label: '是否删除',
        prop: 'delFlag',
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
            label: '未删除'
          },
          {
            value: 1,
            label: '已删除'
          }
        ]
      },

      {
        label: '结算扣点',
        prop: 'settlementPointDeduction',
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
        label: '结算扣点金额',
        prop: 'settlementDeductionMoney',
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
        label: '结算后最终金额',
        prop: 'settlementTotalAmountLeft',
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
        label: '用户类型',
        prop: 'userType',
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
          dictName: 'tz_gift_card_use_record_user_type',
          dictType: 'tz_gift_card_use_record_user_type'
        },
        dicData: [
          {
            value: 0,
            label: '心悦'
          },
          {
            value: 1,
            label: '心悦汇'
          }
        ]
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
        label: '卡所属商户',
        prop: 'cardMerchantId',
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
        label: '商户号',
        prop: 'merchantNo',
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
        label: '卡所属商户号',
        prop: 'cardMerchantNo',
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
      }
    ]
  }
}
export default tableOption
