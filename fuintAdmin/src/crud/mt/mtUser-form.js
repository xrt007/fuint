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
      isStaff: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      }
    },
    column: [
      {
        label: '会员ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '手机号码',
        prop: 'mobile',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '分组ID',
        prop: 'groupId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '会员号',
        prop: 'userNo',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '头像',
        prop: 'avatar',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '称呼',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信open_id',
        prop: 'openId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '证件号码',
        prop: 'idcard',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '等级ID',
        prop: 'gradeId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '会员开始时间',
        prop: 'startTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '会员结束时间',
        prop: 'endTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '余额',
        prop: 'balance',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '积分',
        prop: 'point',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '性别 1男；0女',
        prop: 'sex',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '出生日期',
        prop: 'birthday',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '车牌号',
        prop: 'carNo',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '来源渠道',
        prop: 'source',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '密码',
        prop: 'password',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: 'salt',
        prop: 'salt',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '地址',
        prop: 'address',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '所属商户ID',
        prop: 'merchantId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '所属店铺ID',
        prop: 'storeId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '是否员工',
        prop: 'isStaff',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: '1',

        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: [
          {
            value: '1',
            label: '是'
          },
          {
            value: '0',
            label: '否'
          }
        ]
      },

      {
        label: '创建时间',
        prop: 'createTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '更新时间',
        prop: 'updateTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '状态，A',
        prop: 'status',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: '备注信息',
        prop: 'description',
        display: true,
        type: 'editor',
        disabled: false,
        span: 24
      },

      {
        label: '最后操作人',
        prop: 'operator',
        display: true,
        type: 'input',
        disabled: false
      }
    ]
  }
}
export default aformOption
