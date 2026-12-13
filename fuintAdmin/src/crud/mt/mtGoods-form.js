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
      isSingleSpec: {
        dictParams: {
          dictName: 'infra_boolean_int',
          dictType: 'infra_boolean_int'
        },
        dicData: {
          1: '是',
          0: '否'
        }
      },
      isMemberDiscount: {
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
        label: '商品类别',
        prop: 'type',
        display: true,
        type: 'select',
        disabled: false,

        dictParams: {},
        dicData: []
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
        label: '商品名称',
        prop: 'name',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '分类ID',
        prop: 'cateId',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '商品编码',
        prop: 'goodsNo',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '是否单规格',
        prop: 'isSingleSpec',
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
        label: '主图地址',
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
        label: '图片地址',
        prop: 'images',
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
        label: '价格',
        prop: 'price',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '划线价格',
        prop: 'linePrice',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '库存',
        prop: 'stock',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '重量',
        prop: 'weight',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '关联卡券ID',
        prop: 'couponIds',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '服务时长，单位',
        prop: 'serviceTime',
        display: true,
        type: 'datetime',
        // valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm:ss',
        disabled: false
      },

      {
        label: '初始销量',
        prop: 'initSale',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '商品卖点',
        prop: 'salePoint',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '可否使用积分抵扣',
        prop: 'canUsePoint',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: '会员是否有折扣',
        prop: 'isMemberDiscount',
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
        label: '排序',
        prop: 'sort',
        display: true,
        type: 'number',
        disabled: false,
        value: 0
      },

      {
        label: '商品描述',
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
        label: '最后操作人',
        prop: 'operator',
        display: true,
        type: 'input',
        disabled: false
      },

      {
        label: 'A',
        prop: 'status',
        display: true,
        type: 'radio',
        button: true,
        disabled: false,

        dictParams: {},
        dicData: []
      }
    ]
  }
}
export default aformOption
