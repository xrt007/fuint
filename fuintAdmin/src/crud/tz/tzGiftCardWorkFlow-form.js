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
      type: {
        dictParams: {
          dictName: 'tz_gift_card_work_flow_type',
          dictType: 'tz_gift_card_work_flow_type'
        },
        dicData: {
          0: '设置专用',
          1: '设置非专用'
        }
      },
      status: {
        dictParams: {
          dictName: 'tz_gift_card_work_flow_status',
          dictType: 'tz_gift_card_work_flow_status'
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
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '名称',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺列表',
        prop: 'shopIds',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '礼品卡列表',
        prop: 'giftCardIds',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '公司名称',
        prop: 'companyName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '营业执照',
        prop: 'businessLicensePic',
        display: true,
        disabled: false,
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
        listType: 'picture-card',
        viewType: 'picture-card',
        span: 24,
        width: 140
      },

      {
        label: '联络人',
        prop: 'concatName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '联络电话',
        prop: 'concatMobile',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '类型',
        prop: 'type',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_work_flow_type',
          dictType: 'tz_gift_card_work_flow_type'
        },
        dicData: [
          {
            value: 0,
            label: '设置专用'
          },
          {
            value: 1,
            label: '设置非专用'
          }
        ]
      },

      {
        label: '状态',
        prop: 'status',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_work_flow_status',
          dictType: 'tz_gift_card_work_flow_status'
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
        display: true,
        type: 'input',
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
        label: '备注信息',
        prop: 'remarks',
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
