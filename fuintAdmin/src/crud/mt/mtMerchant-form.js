/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    dictDatas: {},
    column: [
      {
        label: '自增ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '类型，restaurant',
        prop: 'type',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
      },

      {
        label: 'logo',
        prop: 'logo',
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
        label: '商户号',
        prop: 'no',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '商户名称',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '联系人姓名',
        prop: 'contact',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '联系电话',
        prop: 'phone',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '联系地址',
        prop: 'address',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信小程序appId',
        prop: 'wxAppId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信小程序秘钥',
        prop: 'wxAppSecret',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信公众号appId',
        prop: 'wxOfficialAppId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信公众号秘钥',
        prop: 'wxOfficialAppSecret',
        display: true,
        type: 'input',
        disabled: false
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
