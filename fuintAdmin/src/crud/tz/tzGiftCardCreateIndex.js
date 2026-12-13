/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self) => {
  let selection = isPc()
  return {
    border: false,
    index: selection,
    rowKey: 'giftCardId',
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
    addBtn: false, // 新增按钮
    editBtn: false, // 编辑按钮
    delBtn: false, // 删除按钮
    selectClearBtn: false, // 搜索清空按钮
    selection: false, // 是否显示行选择列
    reserveSelection: false, //
    dialogEscape: false,
    dialogClickModal: false,
    searchShow: true,
    searchBtnShow: false,
    cellBtn: false,
    dialogCustomClass: 'common-dialog',
    header: true,
    height: '500',
    // calcHeight: 20,
    searchMenuSpan: 12,
    searchLabelWidth: 100,
    searchGutter: 10,
    searchMenuPosition: 'left',
    menuWidth: 160,
    dictDatas: {
      giftCardCreateType: {
        dictParams: {
          dictName: 'tz_gift_card_gift_card_create_type',
          dictType: 'tz_gift_card_gift_card_create_type'
        },
        dicData: {
          1: '晟达·心悦'
        }
      },
      sellChannel: {
        dictParams: {
          dictName: 'tz_gift_card_sell_channel',
          dictType: 'tz_gift_card_sell_channel'
        },
        dicData: {
          1: '渠道1',
          2: '渠道2',
          3: '渠道3',
          4: '渠道4',
          5: '渠道5',
          6: '渠道6',
          7: '渠道7',
          8: '渠道8',
          9: '渠道9',
          0: '渠道0'
        }
      },
      giftCardType: {
        dictParams: {
          dictName: 'tz_gift_card_gift_card_type',
          dictType: 'tz_gift_card_gift_card_type'
        },
        dicData: {
          1: '不记名不挂失',
          2: '积分卡有密码',
          3: '会员卡实名'
        }
      },
      totalAmount: {
        dictParams: {
          dictName: 'tz_gift_card_total_amount',
          dictType: 'tz_gift_card_total_amount'
        },
        dicData: {
          100: '100',
          500: '500',
          1000: '1000',
          5000: '5000',
          10000: '10000'
        }
      },
      validTimeType: {
        dictParams: {
          dictName: 'tz_gift_card_valid_time_type',
          dictType: 'tz_gift_card_valid_time_type'
        },
        dicData: {
          1: '固定时间'
        }
      },
      suitableProdType: {
        dictParams: {
          dictName: 'tz_gift_card_suitable_prod_type',
          dictType: 'tz_gift_card_suitable_prod_type'
        },
        dicData: {
          0: '全部商品参与',
          1: '指定商品参与',
          2: '指定商品不参与'
        }
      },
      overdueStatus: {
        dictParams: {
          dictName: 'tz_gift_card_overdue_status',
          dictType: 'tz_gift_card_overdue_status'
        },
        dicData: {
          0: '过期',
          1: '未过期'
        }
      },
      putonStatus: {
        dictParams: {
          dictName: 'tz_gift_card_puton_status',
          dictType: 'tz_gift_card_puton_status'
        },
        dicData: {
          '-1': '未制卡',
          0: '已制卡',
          1: '已投放',
          2: '已下架',
          3: '等待审核',
          6: '入库',
          9: '出库',
          12: '换卡'
        }
      },
      useStatus: {
        dictParams: {
          dictName: 'tz_gift_card_use_status',
          dictType: 'tz_gift_card_use_status'
        },
        dicData: {
          0: '未使用',
          1: '使用中'
        }
      },
      zhuanyongFlag: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          0: '否',
          1: '是'
        }
      }
    },
    column: [
      {
        label: '礼品卡ID',
        prop: 'giftCardId',
        hide: true,
        type: 'number',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '店铺名称',
        prop: 'shopIdObjName',
        slot: false,
        hide: true,
        formslot: false,
        search: false,
        editDisplay: false,
        addDisplay: false,
        formatter: function (row, value, label, column) {
          return row.shop && row.shop.name
        }
      },
      {
        label: '名称',
        prop: 'giftCardName',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '副标题',
        prop: 'subTitle',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '卡号最小',
        prop: 'cardNoStart',
        hide: true,
        type: 'number',
        search: true,
        searchslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '卡号最大',
        prop: 'cardNoEnd',
        hide: true,
        type: 'number',
        search: true,
        searchslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '创建日期',
        prop: 'createDateRange',
        hide: true,
        type: 'input',
        search: true,
        searchslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        searchSpan: 12
      },
      {
        label: '库管人员',
        prop: 'storeManagerId',
        hide: true,
        type: 'input',
        search: true,
        searchslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '销售人员',
        prop: 'sellManagerId',
        hide: true,
        type: 'input',
        search: true,
        searchslot: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      // {
      //   label: "创建日期",
      //   prop: "createDateRange",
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
        label: '入库时间',
        prop: 'storeManagerGetTimeRange',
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
          self.crud.query.storeManagerGetTime = [...value]
        }
      },
      {
        label: '出库时间',
        prop: 'sellManagerGetTimeRange',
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
          self.crud.query.sellManagerGetTime = [...value]
        }
      },
      {
        label: '开卡时间',
        prop: 'enableTimeRange',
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
          self.crud.query.enableTime = [...value]
        }
      },
      {
        label: '创建时间',
        prop: 'createTimeRange',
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
          self.crud.query.createTime = [...value]
        }
      },
      {
        label: '卡号',
        prop: 'cardNo',
        hide: false,
        type: 'number',
        search: true,
        addDisplay: true,
        editDisabled: true,
        editDisplay: true,
        rules: [
          {
            required: true,
            message: '请输入卡号，卡号必须是9位数字'
          },
          {
            validator: function (rule, value, callback) {
              var tmpVal = value + ''
              var flag = validator.isNumeric(tmpVal + '', { no_symbols: true })
              if (!flag) {
                return callback(new Error('卡号必须是9位数字'))
              }
              if (tmpVal.length != 9) {
                return callback(new Error('卡号必须是9位数字'))
              }
              return callback()
            },
            trigger: 'blur'
          }
        ]
      },
      {
        label: '密码',
        prop: 'cardPass',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '发售类型',
        prop: 'giftCardCreateType',
        hide: true,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        dictParams: {},
        dicData: [
          {
            value: '1',
            label: '安永万悦通'
          }
        ]
      },
      {
        label: '发售渠道',
        prop: 'sellChannel',
        hide: false,
        type: 'select',
        search: false,
        editDisabled: true,
        addDisplay: true,
        editDisplay: true,
        dictParams: {
          dictName: 'tz_gift_card_sell_channel',
          dictType: 'tz_gift_card_sell_channel'
        },
        dicData: [
          {
            value: 1,
            label: '渠道1'
          },
          {
            value: 2,
            label: '渠道2'
          },
          {
            value: 3,
            label: '渠道3'
          },
          {
            value: 4,
            label: '渠道4'
          },
          {
            value: 5,
            label: '渠道5'
          },
          {
            value: 6,
            label: '渠道6'
          },
          {
            value: 7,
            label: '渠道7'
          },
          {
            value: 8,
            label: '渠道8'
          },
          {
            value: 9,
            label: '渠道9'
          },
          {
            value: 0,
            label: '渠道0'
          }
        ],
        rules: [
          {
            required: true,
            message: '渠道必须选择'
          }
        ]
      },
      {
        label: '类型',
        prop: 'giftCardType',
        hide: true,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        dictParams: {},
        dicData: [
          {
            value: 1,
            label: '不记名不挂失'
          }
        ]
      },
      {
        label: '使用条件',
        prop: 'cashCondition',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '卡面金额',
        prop: 'totalAmount',
        hide: false,
        type: 'select',
        search: true,
        editDisabled: true,
        addDisplay: true,
        editDisplay: true,
        dictParams: {
          dictName: 'tz_gift_card_total_amount',
          dictType: 'tz_gift_card_total_amount'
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
        ],
        rules: [
          {
            required: true,
            message: '卡面金额必须填写'
          }
        ]
      },
      {
        label: '已使用',
        prop: 'useAmount',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '购买金额',
        prop: 'buyAmount',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '生效类型',
        prop: 'validTimeType',
        hide: true,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        dictParams: {},
        dicData: [
          {
            value: 1,
            label: '固定时间'
          }
        ]
      },
      {
        label: '有效期',
        prop: 'startTimeRange',
        hide: false,
        type: 'daterange',
        search: false,
        editDisabled: false,
        addDisplay: true,
        width: 210,
        editDisplay: true,
        format: 'yyyy-MM-dd',
        valueFormat: 'yyyy-MM-dd',
        rules: [
          {
            required: true,
            message: '有效期必须填写'
          },
          {
            validator: function (rule, value, callback) {
              var flag = !value || value.length != 2
              if (flag) {
                return callback(new Error('请选择正确的有效期'))
              }
              return callback()
            },
            trigger: 'blur'
          }
        ],
        formatter: function (row, value, label, column) {
          return row.startTime + '至' + row.endTime
        }
      },
      {
        label: '结束时间',
        prop: 'endTime',
        hide: true,
        type: 'date',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        format: 'yyyy-MM-dd',
        valueFormat: 'yyyy-MM-dd'
      },
      {
        label: '领券后X天起生效',
        prop: 'afterReceiveDays',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '有效天数',
        prop: 'validDays',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '库存',
        prop: 'stocks',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '适用商品类型',
        prop: 'suitableProdType',
        hide: true,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        dictParams: {
          dictName: 'tz_gift_card_suitable_prod_type',
          dictType: 'tz_gift_card_suitable_prod_type'
        },
        dicData: [
          {
            value: 0,
            label: '全部商品参与'
          },
          {
            value: 1,
            label: '指定商品参与'
          },
          {
            value: 2,
            label: '指定商品不参与'
          }
        ]
      },
      {
        label: '每个用户领券上限，如不填则默认为1',
        prop: 'limitNum',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '版本号',
        prop: 'version',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '过期状态',
        prop: 'overdueStatus',
        hide: true,
        slot: true,
        type: 'select',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        value: 1,
        dictParams: {
          dictName: 'tz_gift_card_overdue_status',
          dictType: 'tz_gift_card_overdue_status'
        },
        dicData: [
          {
            value: 0,
            label: '过期'
          },
          {
            value: 1,
            label: '未过期'
          }
        ]
      },
      {
        label: '投放状态',
        prop: 'putonStatus',
        hide: false,
        type: 'select',
        slot: true,
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        value: -1,
        dictParams: {
          dictName: 'tz_gift_card_puton_status',
          dictType: 'tz_gift_card_puton_status'
        },
        dicData: [
          {
            value: -1,
            label: '未投放'
          },
          {
            value: 0,
            label: '等待投放'
          },
          {
            value: 1,
            label: '启用中'
          },
          {
            value: 2,
            label: '禁用中'
          },
          {
            value: 3,
            label: '等待审核'
          },
          {
            value: 6,
            label: '入库'
          },
          {
            value: 9,
            label: '出库'
          }
        ]
      },
      {
        label: '库管姓名',
        prop: 'storeManagerObjUsername',
        hide: false,
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '入库时间',
        prop: 'storeManagerGetTime',
        hide: false,
        type: 'datetime',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '销售姓名',
        prop: 'sellManagerObjUsername',
        hide: false,
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '出库时间',
        prop: 'sellManagerGetTime',
        hide: false,
        type: 'datetime',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      /* {
        label: '绑定用户',
        prop: 'userId',
        slot: false,
        hide: true,
        formslot: false,
        addDisplay: false,
        editDisplay: false,
      },
      {
        label: '用户姓名',
        prop: 'userIdObjName',
        hide: true,
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        formatter: function (row, value, label, column) {
          return row.user && row.user.nickName
        }
      },
      {
        label: '用户手机',
        prop: 'userIdObjMobile',
        hide: true,
        slot: false,
        editDisplay: false,
        addDisplay: false,
        formatter: function (row, value, label, column) {
          return row.user && row.user.mobile
        }
      }, */
      {
        label: '绑定时间',
        prop: 'receiveTime',
        hide: true,
        type: 'datetime',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
      },
      {
        label: '创建时间',
        prop: 'createDate',
        hide: false,
        type: 'datetime',
        solt: true,
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false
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
          return row.groupIdObj ? row.groupIdObj.name + '[' + row.groupIdObj.concatMobile + ']' : ''
        }
      },
      {
        label: '是否专用',
        prop: 'zhuanyongFlag',
        hide: false,
        type: 'select',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        value: false,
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
        ]
      },
      {
        label: '真实姓名',
        prop: 'realName',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '身份证号',
        prop: 'idCard',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '绑定手机',
        prop: 'bindMobile',
        hide: false,
        type: 'input',
        search: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 140
      },
      {
        label: '回收时间',
        prop: 'huishouDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 170
      },
      {
        label: '换卡时间',
        prop: 'huankaDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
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
