<template>
  <div class="giftcard-workspace">
    <div class="workspace-header">
      <div class="workspace-title-area">
        <div class="workspace-title">
          <i class="el-icon-bank-card workspace-title-icon" />
          <span>兴创礼品卡管理工作台</span>
        </div>
        <div class="workspace-subtitle">
          发卡申请 · 工厂制卡 · 入库出库 · 开卡启用 · 专用卡/退换卡审批 · 消费结算与打款
        </div>
      </div>
      <div class="workspace-stage-groups">
        <el-button-group v-for="group in tabGroups" :key="group.key" class="stage-btn-group">
          <el-button
            v-for="tab in group.tabs"
            :key="tab.name"
            size="mini"
            :type="activeTab === tab.name ? 'primary' : 'default'"
            :plain="activeTab !== tab.name"
            :icon="tab.icon"
            @click="switchTab(tab.name)"
          >
            {{ tab.label }}
          </el-button>
        </el-button-group>
      </div>
    </div>

    <el-tabs
      v-model="activeTab"
      type="border-card"
      class="workspace-tabs"
      @tab-click="handleTabClick"
    >
      <el-tab-pane
        v-for="tab in allTabs"
        :key="tab.name"
        :name="tab.name"
        :label="tab.label"
      >
        <span slot="label" class="workspace-tab-label">
          <i :class="tab.icon" />
          <span>{{ tab.label }}</span>
        </span>
        <div v-if="activeTab === tab.name" class="workspace-pane-body">
          <component :is="tab.component" :key="tab.name + '-' + tabRefreshKey[tab.name]" />
        </div>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script>
const TAB_GROUPS = [
  {
    key: 'overview',
    label: '概览与主档',
    tabs: [
      {
        name: 'static',
        label: '礼品卡统计',
        icon: 'el-icon-data-analysis',
        component: () => import('@/views/tz/tzGiftCard/giftCardStaticIndex.vue')
      },
      {
        name: 'list',
        label: '礼品卡列表',
        icon: 'el-icon-tickets',
        component: () => import('@/views/tz/tzGiftCard/index.vue')
      },
      {
        name: 'group',
        label: '礼品卡分组',
        icon: 'el-icon-collection-tag',
        component: () => import('@/views/tz/tzGiftCardGroup/index.vue')
      }
    ]
  },
  {
    key: 'lifecycle',
    label: '发卡流转',
    tabs: [
      {
        name: 'create',
        label: '制卡管理',
        icon: 'el-icon-printer',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardCreateIndex.vue')
      },
      {
        name: 'supply',
        label: '制卡申请',
        icon: 'el-icon-document-add',
        component: () => import('@/views/tz/tzGiftCardCreateSupply/index.vue')
      },
      {
        name: 'store',
        label: '库管管理',
        icon: 'el-icon-box',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardStoreManageIndex.vue')
      },
      {
        name: 'sell',
        label: '销售管理',
        icon: 'el-icon-s-goods',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardSellManageIndex.vue')
      }
    ]
  },
  {
    key: 'approval',
    label: '审批售后',
    tabs: [
      {
        name: 'workflowCreate',
        label: '专用卡申请',
        icon: 'el-icon-edit-outline',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardWorkFlowCreate.vue')
      },
      {
        name: 'workflow',
        label: '专用卡审核',
        icon: 'el-icon-s-check',
        component: () => import('@/views/tz/tzGiftCardWorkFlow/index.vue')
      },
      {
        name: 'recyclingCreate',
        label: '退换卡申请',
        icon: 'el-icon-refresh',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardRecyclingCreate.vue')
      },
      {
        name: 'recycling',
        label: '退换卡审核',
        icon: 'el-icon-finished',
        component: () => import('@/views/tz/tzGiftCardRecycling/index.vue')
      }
    ]
  },
  {
    key: 'finance',
    label: '财务与配置',
    tabs: [
      {
        name: 'useRecord',
        label: '消费结算记录',
        icon: 'el-icon-s-order',
        component: () => import('@/views/tz/tzGiftCardUseRecord/index.vue')
      },
      {
        name: 'useRecordPay',
        label: '结算付款记录',
        icon: 'el-icon-wallet',
        component: () => import('@/views/tz/tzGiftCardUseRecordPay/index.vue')
      },
      {
        name: 'recharge',
        label: '充值记录',
        icon: 'el-icon-coin',
        component: () => import('@/views/tz/tzGiftCardRecharge/index.vue')
      },
      {
        name: 'setting',
        label: '礼品卡设置',
        icon: 'el-icon-setting',
        component: () => import('@/views/tz/tzGiftCard/TzGiftCardSetting.vue')
      }
    ]
  }
]

const ALL_TABS = TAB_GROUPS.reduce((acc, g) => acc.concat(g.tabs), [])
const VALID_TAB_NAMES = new Set(ALL_TABS.map((t) => t.name))

export default {
  name: 'GiftCardWorkspace',
  provide() {
    return {
      switchGiftCardTab: this.switchTab
    }
  },
  data() {
    const initialTab =
      this.$route && this.$route.query && VALID_TAB_NAMES.has(this.$route.query.tab)
        ? this.$route.query.tab
        : 'static'
    const refreshMap = {}
    ALL_TABS.forEach((t) => {
      refreshMap[t.name] = 0
    })
    return {
      tabGroups: TAB_GROUPS,
      allTabs: ALL_TABS,
      activeTab: initialTab,
      tabRefreshKey: refreshMap
    }
  },
  watch: {
    '$route.query.tab'(newTab) {
      if (newTab && VALID_TAB_NAMES.has(newTab) && newTab !== this.activeTab) {
        this.activeTab = newTab
      }
    }
  },
  methods: {
    switchTab(tabName, options = {}) {
      if (!VALID_TAB_NAMES.has(tabName)) return
      this.activeTab = tabName
      if (options && options.refresh) {
        this.$set(this.tabRefreshKey, tabName, (this.tabRefreshKey[tabName] || 0) + 1)
      }
      const nextQuery = Object.assign({}, this.$route.query, { tab: tabName })
      if (this.$route.query.tab !== tabName) {
        this.$router.replace({ path: this.$route.path, query: nextQuery }).catch(() => {})
      }
    },
    handleTabClick(tab) {
      this.switchTab(tab.name)
    }
  }
}
</script>

<style lang="scss" scoped>
.giftcard-workspace {
  padding: 12px 16px 20px;
  background: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.workspace-header {
  background: #ffffff;
  border-radius: 6px;
  padding: 14px 18px;
  margin-bottom: 12px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.06);
}

.workspace-title-area {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 10px;
}

.workspace-title {
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: 600;
  color: #1f2d3d;
}

.workspace-title-icon {
  margin-right: 8px;
  font-size: 20px;
  color: #409eff;
}

.workspace-subtitle {
  font-size: 12px;
  color: #909399;
}

.workspace-stage-groups {
  display: flex;
  flex-wrap: wrap;
  gap: 8px 12px;
}

.stage-btn-group {
  display: inline-flex;
  flex-wrap: wrap;
}

.workspace-tabs {
  border-radius: 6px;
  overflow: hidden;

  ::v-deep .el-tabs__header {
    background-color: #fafafa;
  }

  ::v-deep .el-tabs__content {
    padding: 0;
    background: #ffffff;
  }
}

.workspace-tab-label {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.workspace-pane-body {
  ::v-deep .app-container {
    padding: 14px;
  }
}
</style>
