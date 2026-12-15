import { createRouter, createWebHashHistory } from 'vue-router'
import AdminLayout from '@/layout/AdminLayout.vue'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/login/LoginView.vue')
    },
    {
      path: '/',
      component: AdminLayout,
      redirect: '/decoration/skin-studio',
      children: [
        // 视觉装修中心（皮肤 + DIY）
        {
          path: 'decoration/skin-studio',
          name: 'SkinStudio',
          meta: { title: '皮肤主题工坊' },
          component: () => import('@/views/decoration/SkinStudioView.vue')
        },
        {
          path: 'decoration/skin-rules',
          name: 'SkinRules',
          meta: { title: '皮肤投放与排期' },
          component: () => import('@/views/decoration/SkinRulesView.vue')
        },
        {
          path: 'decoration/diy-builder/:id?',
          name: 'DiyBuilder',
          meta: { title: '小程序首页DIY装修' },
          component: () => import('@/views/decoration/DiyBuilderView.vue')
        },
        {
          path: 'decoration/diy-pages',
          name: 'DiyPages',
          meta: { title: '专题与礼品卡微页面' },
          component: () => import('@/views/decoration/DiyPagesView.vue')
        },
        // 礼品卡管理 - 4 项新增双向兑换子菜单
        {
          path: 'giftcard/exchange-workbench',
          name: 'ExchangeWorkbench',
          meta: { title: '卡券兑换工作台' },
          component: () => import('@/views/giftcard/ExchangeWorkbenchView.vue')
        },
        {
          path: 'giftcard/exchange-rules',
          name: 'ExchangeRules',
          meta: { title: '兑换映射规则' },
          component: () => import('@/views/giftcard/ExchangeRulesView.vue')
        },
        {
          path: 'giftcard/exchange-audit',
          name: 'ExchangeAudit',
          meta: { title: '批量兑换审批' },
          component: () => import('@/views/giftcard/ExchangeAuditView.vue')
        },
        {
          path: 'giftcard/exchange-ledger',
          name: 'ExchangeLedger',
          meta: { title: '兑换流水与对账' },
          component: () => import('@/views/giftcard/ExchangeLedgerView.vue')
        },
        // 礼品卡管理 - 原有 15 项业务模块直连桥接
        {
          path: 'giftcard/legacy/:module',
          name: 'GiftCardLegacyHub',
          meta: { title: '礼品卡业务模块' },
          component: () => import('@/views/giftcard/GiftCardModuleHub.vue')
        }
      ]
    }
  ]
})

export default router
