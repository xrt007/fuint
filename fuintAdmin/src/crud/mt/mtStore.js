/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'
import { config } from '@/config/axios/config'

export const tableOption = (self) => {
  let selection = isPc()
  return {
    border: false,
    index: selection,
    rowKey: 'id',
    menuType: 'text',
    indexLabel: '序号',
    stripe: true,
    size: 'mini',
    menuAlign: 'center',
    align: 'center',
    menu: true, // 列表操作列
    columnBtn: false, // 列表字段展示隐藏按钮
    refreshBtn: true, // 刷新按钮
    viewBtn: true, // 查看按钮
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
    labelWidth: 160,
    menuWidth: 260,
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
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '店铺名称',
        prop: 'name',
        hide: false,
        type: 'input',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '店铺LOGO',
        prop: 'logo',
        hide: false,
        search: false,
        editDisabled: false,
        addDisplay: true,
        viewDisplay: true,
        span: 24,
        editDisplay: true,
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
        width: 140
      },

      // {
      //   label: '店铺二维码',
      //   prop: 'qrCode',
      //   hide: false,
      //   type: 'input',
      //   search: false,
      //   overHidden: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   viewDisplay: true,
      //   span: 24,
      //   width: 140
      // },

      {
        label: '是否默认店铺',
        prop: 'isDefault',
        hide: false,
        type: 'radio',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140,
        value: 'Y',
        dictParams: {
          dictName: 'infra_boolean_yn',
          dictType: 'infra_boolean_yn'
        },
        dicData: [
          {
            value: 'Y',
            label: '是'
          },
          {
            value: 'N',
            label: '否'
          }
        ]
      },

      {
        label: '所属商户',
        prop: 'merchantId',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        remote: true,
        filterable: true,
        //allowCreate: true,
        //multiple: true,
        //clearable: false,
        dicUrl: config.base_url + '/mt/merchant/list?query={{key}}',
        dicQuery: {},
        dicHeaders: {
          Authorization: getAccessTokenBear(),
          'Content-Type': config.default_headers
        },
        props: {
          label: 'name',
          value: 'id',
          res: 'data'
        },
        //dicFormatter: (data: any) => {
        //return data.data
        //},
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '联系人姓名',
        prop: 'contact',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '联系电话',
        prop: 'phone',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '店铺坐标',
        prop: 'location',
        hide: true,
        type: 'map',
        search: false,
        overHidden: true,
        editDisabled: false,
        suffixIcon: 'el-icon-location',
        append: 'el-icon-location',
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        // width: 240,
        change: ({ value, column, item, dic }) => {
          if (value) {
            self.crud.form.latitude = value[0]
            self.crud.form.longitude = value[1]
            self.crud.form.address = value[2]
          }
        }
      },
      {
        label: '店铺经度',
        prop: 'latitude',
        hide: true,
        type: 'input',
        search: false,
        formslot: true,
        overHidden: true,
        editDisabled: true,
        addDisabled: true,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '店铺维度',
        prop: 'longitude',
        hide: true,
        type: 'input',
        search: false,
        formslot: true,
        overHidden: true,
        editDisabled: true,
        addDisabled: true,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '店铺详细地址',
        prop: 'address',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '微信支付服务商户AppId',
        prop: 'wxSpAppId',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '微信支付服务商商户号',
        prop: 'wxSpMchId',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '微信支付商户号',
        prop: 'wxMchId',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '微信支付APIv2密钥',
        prop: 'wxApiV2',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '微信支付证书',
        prop: 'wxCertPath',
        hide: true,
        type: 'upload',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140,
        action: process.env.VUE_APP_SERVER_URL + 'backendApi/file/upload',
        headers: { 'Access-Token': getAccessTokenBear() },
        limit: 1,
        propsHttp: {
          res: 'data',
          url: 'fileName',
          name: 'fileName'
        },
        dataType: 'string',
        listType: 'text'
      },

      {
        label: '支付宝appId',
        prop: 'alipayAppId',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '支付宝应用私钥',
        prop: 'alipayPrivateKey',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '支付宝应用公钥',
        prop: 'alipayPublicKey',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      // {
      //   label: '距离',
      //   prop: 'distance',
      //   hide: false,
      //   type: 'input',
      //   search: false,
      //   overHidden: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   viewDisplay: true,
      //   span: 24,
      //   width: 140
      // },

      {
        label: '营业时间',
        prop: 'hours',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '营业执照',
        prop: 'license',
        hide: true,
        type: 'upload',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140,
        action: process.env.VUE_APP_SERVER_URL + 'backendApi/file/upload',
        headers: { 'Access-Token': getAccessTokenBear() },
        limit: 1,
        propsHttp: {
          res: 'data',
          url: 'fileName',
          name: 'fileName'
        },
        dataType: 'string',
        listType: 'picture-card'
      },

      {
        label: '统一社会信用码',
        prop: 'creditCode',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '开户行名称',
        prop: 'bankName',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '开户行联行号',
        prop: 'bankNo',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '银行卡账户名',
        prop: 'bankCardName',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '银行卡卡号',
        prop: 'bankCardNo',
        hide: false,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '备注信息',
        prop: 'description',
        hide: false,
        type: 'textarea',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140
      },

      {
        label: '创建时间',
        prop: 'createTime',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm',
        search: false,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        span: 24,
        searchSpan: 12
        // width: 170,
      },

      {
        label: '更新时间',
        prop: 'updateTime',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm:ss',
        format: 'yyyy-MM-dd HH:mm',
        search: false,
        searchRange: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        span: 24,
        searchSpan: 12
        // width: 170,
      },

      {
        label: '状态',
        prop: 'status',
        hide: false,
        type: 'radio',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        span: 24,
        width: 140,
        value: 'A',
        dictParams: {
          dictName: 'mt_store_status',
          dictType: 'mt_store_status'
        },
        dicData: [
          {
            value: 'A',
            label: '有效/启用'
          },
          {
            value: 'D',
            label: '无效'
          }
        ]
      },

      {
        label: '分组',
        prop: 'giftCardGroupId',
        hide: false,
        type: 'select',
        search: true,
        searchslot: true,
        formslot: true,
        remote: true,
        filterable: true,
        //allowCreate: true,
        //multiple: true,
        //clearable: false,
        dicUrl: config.base_url + '/tz/giftCardGroup/list?query={{key}}',
        dicQuery: {},
        dicHeaders: {
          Authorization: getAccessTokenBear(),
          'Content-Type': config.default_headers
        },
        props: {
          label: 'name',
          value: 'id',
          res: 'data'
        },
        //dicFormatter: (data: any) => {
        //return data.data
        //},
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
        label: '礼品卡启用状态',
        prop: 'giftCardOpenFlag',
        hide: false,
        type: 'select',
        search: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        viewDisplay: true,
        // width: 140,
        value: 1,
        dictParams: {
          dictName: 'mt_store_gift_card_open_flag',
          dictType: 'mt_store_gift_card_open_flag'
        },
        dicData: [
          {
            value: 0,
            label: '未启用'
          },
          {
            value: 1,
            label: '已启用'
          }
        ]
      },

      // {
      //   label: '店铺属性',
      //   prop: 'shopProps',
      //   hide: false,
      //   type: 'input',
      //   search: true,
      //   overHidden: true,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   viewDisplay: true
      //   // width: 140,
      // },
      {
        label: '最后操作人',
        prop: 'operator',
        hide: true,
        type: 'input',
        search: false,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: false,
        span: 24,
        width: 140
      }
    ]
  }
}
export default tableOption
