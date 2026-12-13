/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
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
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺',
        prop: 'storeId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '礼品卡名称',
        prop: 'giftCardName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '副标题',
        prop: 'subTitle',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '编号',
        prop: 'cardSn',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '卡号',
        prop: 'cardNo',
        display: true,
        type: 'number',
        disabled: false
      },

      {
        label: '密码',
        prop: 'cardPass',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '盐值',
        prop: 'salt',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '发售类型',
        prop: 'giftCardCreateType',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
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
        display: true,
        type: 'select',
        disabled: false,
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
        display: true,
        type: 'select',
        disabled: false,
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
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '卡面金额',
        prop: 'totalAmount',
        display: true,
        type: 'select',
        disabled: false,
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
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '购买金额',
        prop: 'buyAmount',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '生效类型',
        prop: 'validTimeType',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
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
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '结束时间',
        prop: 'endTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '领券后X天起生效',
        prop: 'afterReceiveDays',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '有效天数',
        prop: 'validDays',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '库存',
        prop: 'stocks',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '适用商品类型',
        prop: 'suitableProdType',
        display: true,
        type: 'select',
        disabled: false,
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
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '版本号',
        prop: 'version',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '礼品卡过期状态',
        prop: 'overdueStatus',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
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
        display: true,
        type: 'select',
        disabled: false,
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
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '销售',
        prop: 'sellManagerId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '用户',
        prop: 'userId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '分组',
        prop: 'groupId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '真实姓名',
        prop: 'realName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '身份证号码',
        prop: 'idCard',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '绑定手机号',
        prop: 'bindMobile',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '使用状态',
        prop: 'useStatus',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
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
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '销售接管时间',
        prop: 'sellManagerGetTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '制卡时间',
        prop: 'genTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '启用时间',
        prop: 'enableTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '绑定时间',
        prop: 'receiveTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '创建者',
        prop: 'createBy',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '创建时间',
        prop: 'createDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '更新者',
        prop: 'updateBy',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '更新时间',
        prop: 'updateDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '是否专用',
        prop: 'zhuanyongFlag',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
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
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '换卡时间',
        prop: 'huankaDate',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '所属商户',
        prop: 'merchantId',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '商户号',
        prop: 'merchantNo',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
