/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'giftCardId',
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
        label: '店铺',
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
        label: '礼品卡名称',
        prop: 'giftCardName',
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
        label: '副标题',
        prop: 'subTitle',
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
        label: '编号',
        prop: 'cardSn',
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
        label: '卡号',
        prop: 'cardNo',
        hide: false,
        type: 'number',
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
        label: '密码',
        prop: 'cardPass',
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
        label: '盐值',
        prop: 'salt',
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
        label: '发售类型',
        prop: 'giftCardCreateType',
        hide: true,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        width: 140,
        value: '1',
        dictParams: {
          dictName: 'tz_gift_card_gift_card_create_type',
          dictType: 'tz_gift_card_gift_card_create_type'
        },
        dicData: [
          {
            value: '1',
            label: '晟达·心悦'
          }
        ]
      },

      {
        label: '发售渠道',
        prop: 'sellChannel',
        hide: false,
        type: 'select',
        search: false,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        width: 140,
        value: 1,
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
        ]
      },

      {
        label: '类型',
        prop: 'giftCardType',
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
        value: 1,
        dictParams: {
          dictName: 'tz_gift_card_gift_card_type',
          dictType: 'tz_gift_card_gift_card_type'
        },
        dicData: [
          {
            value: 1,
            label: '不记名不挂失'
          },
          {
            value: 2,
            label: '积分卡有密码'
          },
          {
            value: 3,
            label: '会员卡实名'
          }
        ]
      },

      {
        label: '使用条件',
        prop: 'cashCondition',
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
        ]
      },

      {
        label: '已使用金额',
        prop: 'useAmount',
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
        label: '购买金额',
        prop: 'buyAmount',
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
        label: '生效类型',
        prop: 'validTimeType',
        hide: true,
        type: 'select',
        search: true,
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        width: 140,
        value: 1,
        dictParams: {
          dictName: 'tz_gift_card_valid_time_type',
          dictType: 'tz_gift_card_valid_time_type'
        },
        dicData: [
          {
            value: 1,
            label: '固定时间'
          }
        ]
      },

      {
        label: '开始时间',
        prop: 'startTime',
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
        label: '结束时间',
        prop: 'endTime',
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
        label: '领券后X天起生效',
        prop: 'afterReceiveDays',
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
        label: '有效天数',
        prop: 'validDays',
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
        label: '库存',
        prop: 'stocks',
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
        label: '适用商品类型',
        prop: 'suitableProdType',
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
        label: '版本号',
        prop: 'version',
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
        label: '礼品卡过期状态',
        prop: 'overdueStatus',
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
        label: '礼品卡投放状态',
        prop: 'putonStatus',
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
        value: -1,
        dictParams: {
          dictName: 'tz_gift_card_puton_status',
          dictType: 'tz_gift_card_puton_status'
        },
        dicData: [
          {
            value: -1,
            label: '未制卡'
          },
          {
            value: 0,
            label: '已制卡'
          },
          {
            value: 1,
            label: '已投放'
          },
          {
            value: 2,
            label: '已下架'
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
          },
          {
            value: 12,
            label: '换卡'
          }
        ]
      },

      {
        label: '库管',
        prop: 'storeManagerId',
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
        label: '销售',
        prop: 'sellManagerId',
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
        label: '分组',
        prop: 'groupId',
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
        label: '真实姓名',
        prop: 'realName',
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
        label: '身份证号码',
        prop: 'idCard',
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
        label: '绑定手机号',
        prop: 'bindMobile',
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
        label: '使用状态',
        prop: 'useStatus',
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
          dictName: 'tz_gift_card_use_status',
          dictType: 'tz_gift_card_use_status'
        },
        dicData: [
          {
            value: 0,
            label: '未使用'
          },
          {
            value: 1,
            label: '使用中'
          }
        ]
      },

      {
        label: '库管接管时间',
        prop: 'storeManagerGetTime',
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
        label: '销售接管时间',
        prop: 'sellManagerGetTime',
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
        label: '制卡时间',
        prop: 'genTime',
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
        label: '启用时间',
        prop: 'enableTime',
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
        label: '绑定时间',
        prop: 'receiveTime',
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
        label: '是否专用',
        prop: 'zhuanyongFlag',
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
            label: '否'
          },
          {
            value: 1,
            label: '是'
          }
        ]
      },

      {
        label: '回收时间',
        prop: 'huishouDate',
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
        label: '换卡时间',
        prop: 'huankaDate',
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
      }
    ]
  }
}
export default tableOption
