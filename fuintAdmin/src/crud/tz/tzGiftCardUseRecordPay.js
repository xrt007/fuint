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
    header: true,
    height: '500',
    // calcHeight: 20,
    searchMenuSpan: 6,
    searchLabelWidth: 100,
    menuWidth: 160,
    dictDatas: {
      status: {
        dictParams: {
          dictName: 'tz_gift_card_use_record_pay_status',
          dictType: 'tz_gift_card_use_record_pay_status'
        },
        dicData: {
          0: '未支付',
          1: '已支付'
        }
      }
    },
    column: [
      {
        label: '结算ID',
        prop: 'id',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      /* {
        label: '店铺名称',
        prop: 'shopIdObjName',
        slot: false,
        formslot: false,
        search: false,
        editDisplay: false,
        addDisplay: false,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.shopIdObj && row.shopIdObj.shopName
        },
      }, */
      {
        label: '商家',
        prop: 'storeId',
        hide: true,
        show: false,
        slot: false,
        formslot: false,
        search: false,
        editDisplay: false,
        addDisplay: false
      },
      {
        label: '店铺名称',
        prop: 'shopName',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '店铺属性',
        prop: 'shopProp',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      {
        label: '店铺手机',
        prop: 'mobile',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '开户人',
        prop: 'accountName',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '银行卡',
        prop: 'accountCode',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '开户银行',
        prop: 'bankName',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '开户行联行号',
        prop: 'bankNo',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '金额',
        prop: 'amount',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '结算扣点',
        prop: 'settlementPointDeduction',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '结算扣点金额',
        prop: 'settlementDeductionMoney',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '结算后最终金额',
        prop: 'settlementTotalAmountLeft',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      // {
      //   label: '分组',
      //   prop: 'giftCardGroupId',
      //   hide: false,
      //   type: 'select',
      //   search: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   width: 140,
      //   dictParams: {},
      //   dicData: [
      //   ]
      // },
      {
        label: '分组名称',
        prop: 'giftCardGroupName',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '未支付金额',
        prop: 'settlementNotPay',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      // {
      //   label: '未支付金额历史',
      //   prop: 'settlementNotPayHistory',
      //   hide: false,
      //   type: 'input',
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   width: 140,
      // },
      {
        label: '入账最小时间',
        prop: 'caclDateStart',
        hide: true,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 170
      },
      {
        label: '入账最大时间',
        prop: 'caclDateEnd',
        hide: true,
        type: 'datetime',
        format: 'yyyy-MM-dd hh:mm',
        valueFormat: 'yyyy-MM-dd hh:mm:ss',
        search: false,
        searchRange: true,
        searchSpan: 12,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 170
      },
      {
        label: '结算时间',
        prop: 'settlementDate',
        hide: false,
        type: 'datetime',
        format: 'yyyy-MM-dd hh:mm',
        valueFormat: 'yyyy-MM-dd hh:mm:ss',
        search: true,
        searchRange: true,
        searchSpan: 12,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 170
      },
      {
        label: '支付时间',
        prop: 'payDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 170
      },
      {
        label: '状态',
        prop: 'status',
        hide: false,
        type: 'select',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140,
        dictParams: {
          dictName: 'tz_gift_card_use_record_pay_status',
          dictType: 'tz_gift_card_use_record_pay_status'
        },
        dicData: [
          {
            value: 0,
            label: '未支付'
          },
          {
            value: 1,
            label: '已支付'
          }
        ]
      },
      {
        label: '备注',
        prop: 'remark',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      /* {
        label: '创建者',
        prop: 'createBy',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
      }, */
      {
        label: '创建时间',
        prop: 'createDate',
        hide: true,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 170
      },
      /* {
        label: '更新者',
        prop: 'updateBy',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
      }, */
      {
        label: '更新时间',
        prop: 'updateDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 170
      },
      {
        label: '商户编号',
        prop: 'merchantId',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      }
    ]
  }
}
export default tableOption
