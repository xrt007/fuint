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
      status: {
        dictParams: {
          dictName: 'tz_gift_card_group_status',
          dictType: 'tz_gift_card_group_status'
        },
        dicData: {
          0: '正常',
          1: '删除',
          2: '停用'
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
        label: '状态',
        prop: 'status',
        display: true,
        type: 'select',
        disabled: false,
        value: 0,

        dictParams: {
          dictName: 'tz_gift_card_group_status',
          dictType: 'tz_gift_card_group_status'
        },
        dicData: [
          {
            value: 0,
            label: '正常'
          },
          {
            value: 1,
            label: '删除'
          },
          {
            value: 2,
            label: '停用'
          }
        ]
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
      }
    ]
  }
}
export default aformOption
