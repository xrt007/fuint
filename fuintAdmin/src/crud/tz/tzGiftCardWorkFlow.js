/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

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
    header: false,
    height: '500',
    // calcHeight: 20,
    searchMenuSpan: 6,
    searchLabelWidth: 100,
    labelWidth: 100,
    menuWidth: 160,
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
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      // {
      //   label: "流程名",
      //   prop: "type",
      //   hide: false,
      //   type: "select",
      //   search: true,
      //   editDisabled: false,
      //   addDisplay: false,
      //   editDisplay: false,
      //   width: 140,
      //   dicData: [
      //     {
      //       value: 0,
      //       label: "设置专用",
      //     },
      //     {
      //       value: 1,
      //       label: "设置非专用",
      //     },
      //   ],
      // },
      {
        label: '名称',
        prop: 'name',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      {
        label: '分组名称',
        prop: 'groupId',
        hide: false,
        type: 'input',
        search: true,
        searchslot: true,
        formslot: true,
        editDisabled: true,
        addDisplay: true,
        editDisplay: true,
        width: 140,
        formatter: function (row, value, label, column) {
          return row.giftCardGroup
            ? row.giftCardGroup.name +
                '_' +
                (row.giftCardGroup.companyName || '') +
                '_' +
                (row.giftCardGroup.concatMobile || '')
            : '-'
        }
      },
      {
        label: '店铺列表',
        prop: 'shopIds',
        hide: false,
        type: 'input',
        search: false,
        slot: true,
        formslot: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        span: 24,
        width: 240
      },
      {
        label: '礼品卡列表',
        prop: 'giftCardIds',
        hide: true,
        type: 'input',
        search: false,
        slot: true,
        formslot: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        span: 24,
        width: 240
      },
      {
        label: '礼品卡数量',
        prop: 'cardNum',
        hide: false,
        type: 'input',
        search: false,
        slot: true,
        formslot: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 240
      },
      {
        label: '礼品卡金额',
        prop: 'cardMoney',
        hide: false,
        type: 'input',
        search: false,
        slot: true,
        formslot: true,
        editDisabled: false,
        addDisplay: true,
        editDisplay: true,
        width: 240
      },
      {
        label: '状态',
        prop: 'status',
        hide: false,
        type: 'select',
        search: true,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140,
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
        hide: false,
        type: 'input',
        search: false,
        addDisabled: true,
        editDisabled: true,
        addDisplay: false,
        editDisplay: true,
        width: 140
      },
      // {
      //   label: "公司名称",
      //   prop: "companyName",
      //   hide: false,
      //   type: "input",
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: self.crud.searchModel.groupInfo,
      //   editDisplay: self.crud.searchModel.groupInfo,
      //   width: 140,
      // },
      // {
      //   label: "营业执照",
      //   prop: "businessLicensePic",
      //   hide: false,
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: self.crud.searchModel.groupInfo,
      //   editDisplay: self.crud.searchModel.groupInfo,
      //   action: $http.adornUrl("/admin/file/upload/element?result=1"),
      //   headers: { Authorization: Vue.cookie.get("Authorization_vp") },
      //   type: "upload",
      //   listType: "picture-img",
      //   width: 140,
      // },
      // {
      //   label: "联络人",
      //   prop: "concatName",
      //   hide: false,
      //   type: "input",
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: self.crud.searchModel.groupInfo,
      //   editDisplay: self.crud.searchModel.groupInfo,
      //   width: 140,
      // },
      // {
      //   label: "联络电话",
      //   prop: "concatMobile",
      //   hide: false,
      //   type: "input",
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: self.crud.searchModel.groupInfo,
      //   editDisplay: self.crud.searchModel.groupInfo,
      //   width: 140,
      // },

      {
        label: '提交人',
        prop: 'createBy',
        hide: false,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      {
        label: '创建时间',
        prop: 'createDate',
        hide: true,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 170
      },
      {
        label: '更新者',
        prop: 'updateBy',
        hide: true,
        type: 'input',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 140
      },
      {
        label: '更新时间',
        prop: 'updateDate',
        hide: false,
        type: 'datetime',
        valueFormat: 'yyyy-MM-dd HH:mm',
        search: false,
        editDisabled: false,
        addDisplay: false,
        editDisplay: false,
        width: 170
      }
      // {
      //   label: "备注信息",
      //   prop: "remarks",
      //   hide: false,
      //   type: "textarea",
      //   search: false,
      //   editDisabled: false,
      //   addDisplay: true,
      //   editDisplay: true,
      //   width: 140,
      // },
    ]
  }
}
export default tableOption
