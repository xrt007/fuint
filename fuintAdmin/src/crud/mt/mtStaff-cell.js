/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'
import { config } from '@/config/axios/config'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'id',
    //menuType: 'text',
    //indexLabel: '序号',
    //indexWidth: 60,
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
    //height: 'auto',
    //calcHeight: 110,
    //searchMenuSpan:8,
    dialogDrag: true,
    dialogFullscreen: false,
    //searchLabelWidth: 120,
    dialogWidth: selection ? '60%' : '100%',
    dictDatas: {
      category: {
        dictParams: {
          dictName: 'mt_staff_category',
          dictType: 'mt_staff_category'
        },
        dicData: {
          1: '店长',
          2: '收银员',
          3: '销售人员',
          4: '服务人员'
        }
      },
      auditedStatus: {
        dictParams: {
          dictName: 'mt_staff_audited_status',
          dictType: 'mt_staff_audited_status'
        },
        dicData: {
          A: '审核通过',
          U: '未审核',
          D: '无效'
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
        cell: true,
        overHidden: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        viewDisplay: true,
        width: 140
      },

      {
        label: '商户',
        prop: 'merchantId',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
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
        width: 140,
        dictParams: {},
        dicData: []
      },

      {
        label: '店铺',
        prop: 'storeId',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        formslot: true,
        remote: true,
        filterable: true,
        //allowCreate: true,
        //multiple: true,
        //clearable: false,
        dicUrl: config.base_url + '/mt/store/list?query={{key}}',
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
        label: '用户',
        prop: 'userId',
        hide: false,
        type: 'select',
        search: true,
        cell: true,
        formslot: true,
        remote: true,
        filterable: true,
        //allowCreate: true,
        //multiple: true,
        //clearable: false,
        dicUrl: config.base_url + '/mt/user/list?query={{key}}',
        dicQuery: {},
        dicHeaders: {
          Authorization: getAccessTokenBear(),
          'Content-Type': config.default_headers
        },
        props: {
          label: 'mobile',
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
        label: '员工类别',
        prop: 'category',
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
          dictName: 'mt_staff_category',
          dictType: 'mt_staff_category'
        },
        dicData: [
          {
            value: 1,
            label: '店长'
          },
          {
            value: 2,
            label: '收银员'
          },
          {
            value: 3,
            label: '销售人员'
          },
          {
            value: 4,
            label: '服务人员'
          }
        ]
      },

      {
        label: '手机号码',
        prop: 'mobile',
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
        label: '微信号',
        prop: 'wechat',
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
        label: '创建时间',
        prop: 'createTime',
        hide: true,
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
        viewDisplay: false,
        searchSpan: 12,
        width: 170
      },

      {
        label: '更新时间',
        prop: 'updateTime',
        hide: true,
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
        viewDisplay: false,
        searchSpan: 12,
        width: 170
      },

      {
        label: '审核状态',
        prop: 'auditedStatus',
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
        value: 'A',
        dictParams: {
          dictName: 'mt_staff_audited_status',
          dictType: 'mt_staff_audited_status'
        },
        dicData: [
          {
            value: 'A',
            label: '审核通过'
          },
          {
            value: 'U',
            label: '未审核'
          },
          {
            value: 'D',
            label: '无效'
          }
        ]
      },

      {
        label: '审核时间',
        prop: 'auditedTime',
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
        label: '备注',
        prop: 'description',
        hide: false,
        type: 'textarea',
        search: false,
        cell: true,
        formslot: true,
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
