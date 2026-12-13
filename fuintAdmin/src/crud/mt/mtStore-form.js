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
      isDefault: {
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
        label: '自增ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '所属商户',
        prop: 'merchantId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺名称',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺二维码',
        prop: 'qrCode',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '店铺LOGO',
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
        label: '是否默认',
        prop: 'isDefault',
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
        label: '联系人姓名',
        prop: 'contact',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信支付商户号',
        prop: 'wxMchId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信支付APIv2密钥',
        prop: 'wxApiV2',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '微信支付证书',
        prop: 'wxCertPath',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '支付宝appId',
        prop: 'alipayAppId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '支付宝应用私钥',
        prop: 'alipayPrivateKey',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '支付宝应用公钥',
        prop: 'alipayPublicKey',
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
        label: '地址',
        prop: 'address',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '坐标',
        prop: 'location',
        display: true,
        type: 'map',
        change: ({ value, column, item, dic }) => {
          self.avueForm.latitude = value[0]
          self.avueForm.longitude = value[1]
          self.avueForm.address = value[2]
        }
      },
      {
        label: '经度',
        prop: 'latitude',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '维度',
        prop: 'longitude',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '距离',
        prop: 'distance',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '营业时间',
        prop: 'hours',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '营业执照',
        prop: 'license',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '统一社会信用码',
        prop: 'creditCode',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '银行名称',
        prop: 'bankName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '银行卡账户名',
        prop: 'bankCardName',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '银行卡卡号',
        prop: 'bankCardNo',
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
