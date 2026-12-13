/* * Copyright 2019-2020 YunChaoq */
// import Vue from 'vue';
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const tableOption = (self, { isTenant, isPartner, crud }) => {
  const selection = isPc()
  return {
    border: true,
    index: false,
    rowKey: 'id',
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
        label: '分组ID',
        prop: 'groupId',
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
        label: '会员号',
        prop: 'userNo',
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
        label: '头像',
        prop: 'avatar',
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
        label: '称呼',
        prop: 'name',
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
        label: '微信open_id',
        prop: 'openId',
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
        label: '证件号码',
        prop: 'idcard',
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
        label: '等级ID',
        prop: 'gradeId',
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
        label: '会员开始时间',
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
        label: '会员结束时间',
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
        label: '余额',
        prop: 'balance',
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
        label: '积分',
        prop: 'point',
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
        label: '性别 1男；0女',
        prop: 'sex',
        hide: false,
        type: 'radio',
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
        label: '出生日期',
        prop: 'birthday',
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
        label: '车牌号',
        prop: 'carNo',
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
        label: '来源渠道',
        prop: 'source',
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
        label: '密码',
        prop: 'password',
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
        label: 'salt',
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
        label: '地址',
        prop: 'address',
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
        label: '所属商户ID',
        prop: 'merchantId',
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
        label: '所属店铺ID',
        prop: 'storeId',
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
        label: '是否员工',
        prop: 'isStaff',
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
        label: '更新时间',
        prop: 'updateTime',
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
        label: '状态，A',
        prop: 'status',
        hide: false,
        type: 'radio',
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
        label: '备注信息',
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
      },

      {
        label: '最后操作人',
        prop: 'operator',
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
