/* * Copyright 2019-2020 YunChaoq */
import Vue from 'vue'
import { getAccessTokenBear } from '@/utils/auth'
import { isPc } from '@/utils'

export const aformOption = (self, { detail = false }) => {
  const selection = isPc()
  return {
    detail: detail,
    menuBtn: !detail,
    column: [
      {
        label: 'ID',
        prop: 'id',
        display: false,
        type: 'input',
        disabled: false
      },

      {
        label: '分组',
        prop: 'groupId',
        display: true,
        type: 'input',
        disabled: false,
        span: 24,
        rules: [{ required: true, message: '请选择分组', trigger: 'blur' }]
      },
      {
        label: '店铺列表',
        prop: 'shopIdList',
        display: true,
        type: 'select',
        disabled: false,
        span: 24,
        rules: [
          {
            required: true,
            message: '请选择店铺列表',
            trigger: 'blur'
          }
        ]
      }
    ]
  }
}
export default aformOption
