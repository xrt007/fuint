/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self) => {
  let selection = isPc()
  return {
    border: false,
    index: selection,
    rowKey: 'giftCardUseRecordId',
    menuType: 'text',
    indexLabel: '序号',
    stripe: true,
    size: 'mini',
    menuAlign: 'center',
    align: 'center',
    menu: false, // 列表操作列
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
        width: 140,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      // {
      //   label: "用户",
      //   prop: "userIdObjName",
      //   hide: true,
      //   showColumn: false,
      //   type: "input",
      //   search: true,
      //   searchslot: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      // },
      // {
      //   label: "收银员",
      //   prop: "cashierIdObjName",
      //   hide: true,
      //   type: "input",
      //   search: true,
      //   searchslot: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      // },
      // {
      //   label: "店铺",
      //   prop: "shopIdObjName",
      //   hide: true,
      //   type: "input",
      //   search: true,
      //   width: 1,
      //   searchslot: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      // },
      {
        label: '入账日期',
        prop: 'caclDateRange',
        hide: true,
        type: 'datetime',
        search: true,
        searchRange: true,
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        searchSpan: 12,
        change({ value }) {
          self.crud.query.caclDate = [...value]
        }
      },
      {
        label: '结算日期',
        prop: 'settlementDateRange',
        hide: true,
        type: 'datetime',
        search: true,
        searchRange: true,
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        searchSpan: 12,
        change({ value }) {
          self.crud.query.settlementDate = [...value]
        }
      },
      // {
      //   label: "开卡日期",
      //   prop: "enableTime",
      //   hide: true,
      //   type: "input",
      //   search: true,
      //   searchslot: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      //   searchSpan: 12,
      // },
      {
        label: '卡号',
        prop: 'giftCardNo',
        hide: false,
        type: 'number',
        width: 140,
        search: true,
        formslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        dictParams: {},
        dicData: [],
        formatter: function (row, value, label, column) {
          return row.giftCard?.cardNo || '-'
        }
      },
      {
        label: '分组',
        prop: 'groupId',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.giftCard?.group?.name || '-'
        }
      },
      {
        label: '卡真实姓名',
        prop: 'giftCardIdObjRealNameLike',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.giftCard && row.giftCard.realName
        }
      },
      {
        label: '是否专用',
        prop: 'zhuanyongFlag',
        hide: false,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
        dictParams: {
          dictName: 'tz_gift_card_zhuanyong_flag',
          dictType: 'tz_gift_card_zhuanyong_flag'
        },
        dicData: [
          {
            value: 0,
            label: '否'
          },
          {
            value: 1,
            label: '是'
          }
        ],
        formatter: function (row, value, label, column) {
          let zhuanyongFlag = row.giftCard && row.giftCard.zhuanyongFlag
          return zhuanyongFlag ? '是' : '否'
        }
      },
      // {
      //   label: '小程序',
      //   prop: 'userType',
      //   hide: false,
      //   type: 'select',
      //   search: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      //   value: 0,
      //   value: 0,
      //   dicData: [
      //     {
      //       value: 0,
      //       label: '万悦'
      //     },
      //     {
      //       value: 1,
      //       label: '万悦'
      //     },
      //   ]
      // },
      {
        label: '店铺名称',
        prop: 'shopIdObjName',
        slot: false,
        width: 140,
        editDisplay: false,
        addDisplay: false,
        search: true,
        searchslot: true,
        formatter: function (row, value, label, column) {
          return row.shop && row.shop.name
        }
      },
      {
        label: '订单状态',
        prop: 'orderNumberObjStatus',
        hide: true,
        slot: false,
        width: 140,
        editDisplay: false,
        addDisplay: false,
        dictOrderData: {
          0: '创建',
          1: '待付款',
          2: '待发货',
          3: '待收货',
          4: '待评价',
          5: '成功',
          6: '失败',
          7: '待成团'
        },
        formatter: function (row, value, label, column) {
          if (row.orderNumberObj) {
            if (row.orderNumberObj.refundStatus === 1) {
              return '退款申请中'
            } else {
              return column.dictOrderData[row.orderNumberObj.status]
            }
          }

          return '未知'
        }
      },
      {
        label: '消费金额',
        prop: 'amount',
        hide: false,
        type: 'input',
        width: 140,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      {
        label: '订单总金额',
        prop: 'totalAmount',
        hide: true,
        width: 140,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      {
        label: '消费前金额',
        prop: 'beforeAmount',
        hide: true,
        type: 'input',
        width: 140,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      {
        label: '消费后金额',
        prop: 'afterAmount',
        hide: true,
        type: 'input',
        width: 140,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      {
        label: '使用时间',
        prop: 'useTime',
        hide: false,
        type: 'datetime',
        width: 180,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      {
        label: '开卡时间',
        prop: 'enableTime',
        hide: false,
        type: 'datetime',
        width: 180,
        searchSpan: 12,
        search: true,
        searchRange: true,
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        searchValue: null,
        // change({ value }) {
        //   self.crud.query.enableTime = [...value]
        // },
        formatter: function (row, value, label, column) {
          return row.giftCard && row.giftCard.enableTime ? row.giftCard.enableTime : '-'
        }
      },
      {
        label: '使用状态',
        prop: 'status',
        hide: false,
        type: 'select',
        width: 140,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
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
        slot: true,
        type: 'select',
        width: 140,
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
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
            label: '待结算'
          },
          {
            value: 2,
            label: '已结算'
          }
        ]
      },
      {
        label: '卡身份证号',
        prop: 'giftCardIdObjIdCardLike',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.giftCard && row.giftCard.idCard
        }
      },
      {
        label: '卡绑定手机',
        prop: 'giftCardIdObjBindMobileLike',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.giftCard && row.giftCard.bindMobile
        }
      },
      {
        label: '用户姓名',
        prop: 'userIdObjName',
        width: 140,
        slot: false,
        formslot: true,
        search: true,
        searchslot: true,
        formatter: function (row, value, label, column) {
          return row.user ? row.user.name : '一类用户'
        }
      },
      {
        label: '用户手机',
        prop: 'userIdObjMobile',
        width: 140,
        slot: false,
        editDisplay: false,
        addDisplay: false,
        formatter: function (row, value, label, column) {
          return row.user && row.user.mobile
        }
      },
      {
        label: '收银员姓名',
        prop: 'cashierIdObjName',
        width: 140,
        slot: false,
        formslot: false,
        search: true,
        searchslot: true,
        formatter: function (row, value, label, column) {
          return row.cashier ? row.cashier.realName : '一类收银员'
        }
      },
      {
        label: '收银员手机',
        prop: 'cashierIdObjMobile',
        width: 140,
        slot: false,
        editDisplay: false,
        addDisplay: false,
        formatter: function (row, value, label, column) {
          return row.cashier && row.cashier.mobile
        }
      },
      {
        label: '订单号',
        prop: 'orderNumber',
        width: 240,
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        dictParams: {},
        dicData: []
      },

      {
        label: '结算时间',
        prop: 'settlementDate',
        hide: false,
        type: 'datetime',
        search: false,
        width: 180,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
      },
      /* {
        label: '结算扣点',
        prop: 'settlementPointDeduction',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: true,
        addDisplay: false,
        editDisplay: false,
        width: 140,
      },
      {
        label: '结算扣点金额',
        prop: 'settlementDeductionMoney',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: true,
        addDisplay: false,
        editDisplay: false,
        width: 140,
      },
      {
        label: '结算后最终金额',
        prop: 'settlementTotalAmountLeft',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: true,
        addDisplay: false,
        editDisplay: false,
        width: 140,
      }, */
      {
        label: '入账时间',
        prop: 'caclDate',
        hide: false,
        type: 'datetime',
        search: false,
        width: 180,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '备注',
        prop: 'remark',
        hide: false,
        width: 180,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true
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
      },
      {
        label: '礼品卡商户编号',
        prop: 'cardMerchantId',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      }
    ]
  }
}
export default tableOption
