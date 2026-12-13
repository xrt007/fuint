/* * Copyright 2019-2020 YunChaoq */
<template>
  <ContentWrap style="border-radius: 0 0 4px 4px">
    <div class="bg-#d0fae0 text-#0D863C p-4 rounded-t-1">礼品卡管理</div>
    <component
      :is="isDialog ? 'el-dialog' : 'div'"
      v-model="dialogShow"
      class="app-container"
      :title="crud.title"
      width="1200px"
    >
      <avue-crud
        ref="avueCrudComponent"
        v-model="crud.form"
        :page.sync="crud.page"
        :data="crud.data"
        :option="crudTableOption"
        :permission="crud.permission"
        :search.sync="crud.query"
        :before-open="onCrudBeforeOpen"
        @selection-change="onCrudSelectionChange"
        @sort-change="onCrudSortChange"
        @search-change="onCrudSearchChange"
        @refresh-change="onCrudRefreshChange"
        @search-reset="onCrudSearchReset"
        @row-del="onCrudRowDel"
        @row-click="onCrudRowClick"
        @on-load="onCrudInit"
        @row-save="onCrudFormSaveEvent"
        @row-update="onCrudFormUpdateEvent"
      >
        <template #search-menu="{ row, size }">
          <el-button
            :size="size"
            icon="el-icon-plus"
            @click="jumpTo({ path: '/tz-tzGiftCard/form/' })"
            >新增</el-button
          >
        </template>
        <template #search="{ size }"></template>

        <template #menu-left>
          <div class="flex items-center">
            <b class="lh-40px mr-2.5">礼品卡</b>
            <el-button
              v-if="crud.selection && crud.selection.length && crud.permission.delBtn"
              type="danger"
              icon="el-icon-delete"
              @click.stop="onCrudDelAllMethod"
              >删除
            </el-button>
          </div>
        </template>
        <template #menu-right>
          <!--<el-button v-if="crud.permission.addBtn"
                   type="warning"
                   icon="el-icon-plus"
                   size="small"
                   @click.stop="onCrudImportShow">导入
        </el-button>
        <el-button v-if="crud.permission.listBtn"
                   type="warning"
                   icon="el-icon-minus"
                   size="small"
                   @click.stop="onCrudExport">导出
        </el-button>-->
        </template>
        <!-- 自定义行菜单按钮-->
        <template #menu="{ row, type, index, size }">
          <el-button
            v-if="row.giftCardCreateType != '1'"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'giftCardCreateType', '1')"
            >发售类型-晟达·心悦
          </el-button>
          <el-button
            v-if="row.sellChannel != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 1)"
            >发售渠道-渠道1
          </el-button>
          <el-button
            v-if="row.sellChannel != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 2)"
            >发售渠道-渠道2
          </el-button>
          <el-button
            v-if="row.sellChannel != 3"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 3)"
            >发售渠道-渠道3
          </el-button>
          <el-button
            v-if="row.sellChannel != 4"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 4)"
            >发售渠道-渠道4
          </el-button>
          <el-button
            v-if="row.sellChannel != 5"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 5)"
            >发售渠道-渠道5
          </el-button>
          <el-button
            v-if="row.sellChannel != 6"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 6)"
            >发售渠道-渠道6
          </el-button>
          <el-button
            v-if="row.sellChannel != 7"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 7)"
            >发售渠道-渠道7
          </el-button>
          <el-button
            v-if="row.sellChannel != 8"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 8)"
            >发售渠道-渠道8
          </el-button>
          <el-button
            v-if="row.sellChannel != 9"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 9)"
            >发售渠道-渠道9
          </el-button>
          <el-button
            v-if="row.sellChannel != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'sellChannel', 0)"
            >发售渠道-渠道0
          </el-button>
          <el-button
            v-if="row.giftCardType != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'giftCardType', 1)"
            >类型-不记名不挂失
          </el-button>
          <el-button
            v-if="row.giftCardType != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'giftCardType', 2)"
            >类型-积分卡有密码
          </el-button>
          <el-button
            v-if="row.giftCardType != 3"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'giftCardType', 3)"
            >类型-会员卡实名
          </el-button>
          <el-button
            v-if="row.totalAmount != 100"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'totalAmount', 100)"
            >卡面金额-100
          </el-button>
          <el-button
            v-if="row.totalAmount != 500"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'totalAmount', 500)"
            >卡面金额-500
          </el-button>
          <el-button
            v-if="row.totalAmount != 1000"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'totalAmount', 1000)"
            >卡面金额-1000
          </el-button>
          <el-button
            v-if="row.totalAmount != 5000"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'totalAmount', 5000)"
            >卡面金额-5000
          </el-button>
          <el-button
            v-if="row.totalAmount != 10000"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'totalAmount', 10000)"
            >卡面金额-10000
          </el-button>
          <el-button
            v-if="row.validTimeType != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'validTimeType', 1)"
            >生效类型-固定时间
          </el-button>
          <el-button
            v-if="row.suitableProdType != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'suitableProdType', 0)"
            >适用商品类型-全部商品参与
          </el-button>
          <el-button
            v-if="row.suitableProdType != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'suitableProdType', 1)"
            >适用商品类型-指定商品参与
          </el-button>
          <el-button
            v-if="row.suitableProdType != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'suitableProdType', 2)"
            >适用商品类型-指定商品不参与
          </el-button>
          <el-button
            v-if="row.overdueStatus != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'overdueStatus', 0)"
            >礼品卡过期状态-过期
          </el-button>
          <el-button
            v-if="row.overdueStatus != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'overdueStatus', 1)"
            >礼品卡过期状态-未过期
          </el-button>
          <el-button
            v-if="row.putonStatus != -1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', -1)"
            >礼品卡投放状态-未制卡
          </el-button>
          <el-button
            v-if="row.putonStatus != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 0)"
            >礼品卡投放状态-已制卡
          </el-button>
          <el-button
            v-if="row.putonStatus != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 1)"
            >礼品卡投放状态-已投放
          </el-button>
          <el-button
            v-if="row.putonStatus != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 2)"
            >礼品卡投放状态-已下架
          </el-button>
          <el-button
            v-if="row.putonStatus != 3"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 3)"
            >礼品卡投放状态-等待审核
          </el-button>
          <el-button
            v-if="row.putonStatus != 6"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 6)"
            >礼品卡投放状态-入库
          </el-button>
          <el-button
            v-if="row.putonStatus != 9"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 9)"
            >礼品卡投放状态-出库
          </el-button>
          <el-button
            v-if="row.putonStatus != 12"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'putonStatus', 12)"
            >礼品卡投放状态-换卡
          </el-button>
          <el-button
            v-if="row.useStatus != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'useStatus', 0)"
            >使用状态-未使用
          </el-button>
          <el-button
            v-if="row.useStatus != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'useStatus', 1)"
            >使用状态-使用中
          </el-button>
          <el-button
            v-if="row.zhuanyongFlag != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'zhuanyongFlag', 0)"
            >是否专用-否
          </el-button>
          <el-button
            v-if="row.zhuanyongFlag != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'zhuanyongFlag', 1)"
            >是否专用-是
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-view"
            plain
            text
            @click="jumpTo({ path: '/tz-tzGiftCard/view/' + row.fid, query: { name: row.name } })"
            >查看
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-edit"
            plain
            text
            @click="jumpTo({ path: '/tz-tzGiftCard/form/' + row.fid, query: { name: row.name } })"
            >编辑
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-delete"
            plain
            text
            @click.stop="$refs.avueCrudComponent.rowDel(row, index)"
            >删除
          </el-button>
        </template>
        <!--   需要设置 searchslot=true   搜索-->
        <template #storeId-search="{ disabled, size }">
          <mt-store-search v-model="crud.query.storeId" placeholder="请选择自增ID" />
        </template>
        <template #storeManagerId-search="{ disabled, size }">
          <t-account-search v-model="crud.query.storeManagerId" placeholder="请选择账户名称" />
        </template>
        <template #sellManagerId-search="{ disabled, size }">
          <t-account-search v-model="crud.query.sellManagerId" placeholder="请选择账户名称" />
        </template>
        <template #userId-search="{ disabled, size }">
          <mt-user-search v-model="crud.query.userId" placeholder="请选择会员ID" />
        </template>
        <template #groupId-search="{ disabled, size }">
          <tz-gift-card-group-search v-model="crud.query.groupId" placeholder="请选择名称" />
        </template>
        <template #merchantId-search="{ disabled, size }">
          <mt-merchant-search v-model="crud.query.merchantId" placeholder="请选择自增ID" />
        </template>
        <!--   不需要设置其他   表格展示-->
        <template #storeId="scope">
          {{ scope.row.shop ? scope.row.shop.id : '' }}
        </template>
        <template #storeManagerId="scope">
          {{ scope.row.storeManager ? scope.row.storeManager.accountName : '' }}
        </template>
        <template #sellManagerId="scope">
          {{ scope.row.sellManager ? scope.row.sellManager.accountName : '' }}
        </template>
        <template #storeManagerObjUsername="scope">
          {{ scope.row.storeManager ? scope.row.storeManager.accountName : '' }}
        </template>
        <template #sellManagerObjUsername="scope">
          {{ scope.row.sellManager ? scope.row.sellManager.accountName : '' }}
        </template>
        <template #userId="scope">
          {{ scope.row.user ? scope.row.user.id : '' }}
        </template>
        <template #groupId="scope">
          {{ scope.row.group ? scope.row.group.name : '' }}
        </template>
        <template #merchantId="scope">
          {{ scope.row.merchant ? scope.row.merchant.name : '' }}
        </template>
        <!-- 需要设置  formslot=true    表单-->
        <template #storeId-form="scope">
          <mt-store-search
            v-model="crud.form.storeId"
            :disabled="scope.disabled"
            placeholder="请选择自增ID"
          />
        </template>
        <template #storeManagerId-form="scope">
          <t-account-search
            v-model="crud.form.storeManagerId"
            :disabled="scope.disabled"
            placeholder="请选择账户名称"
          />
        </template>
        <template #sellManagerId-form="scope">
          <t-account-search
            v-model="crud.form.sellManagerId"
            :disabled="scope.disabled"
            placeholder="请选择账户名称"
          />
        </template>
        <template #userId-form="scope">
          <mt-user-search
            v-model="crud.form.userId"
            :disabled="scope.disabled"
            placeholder="请选择会员ID"
          />
        </template>
        <template #groupId-form="scope">
          <tz-gift-card-group-search
            v-model="crud.form.groupId"
            :disabled="scope.disabled"
            placeholder="请选择名称"
          />
        </template>
        <template #merchantId-form="scope">
          <mt-merchant-search
            v-model="crud.form.merchantId"
            :disabled="scope.disabled"
            placeholder="请选择自增ID"
          />
        </template>
        <!-- 需要设置  formslot:true    表单标题-->
        <!--<template #name-label="scope">
        <span>姓名&nbsp;&nbsp;</span>
        <el-tooltip class="item" effect="dark" content="文字提示" placement="top-start">
          <i class="el-icon-warning"></i>
        </el-tooltip>
      </template>-->
      </avue-crud>
    </component>
  </ContentWrap>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCard-cell'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtStoreSearch from '@/components/mt-store-search'
import TAccountSearch from '@/components/t-account-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import MtMerchantSearch from '@/components/mt-merchant-search'

import api from '@/api/tz/tzGiftCard'

export default {
  name: 'TzGiftCardCell',
  components: {
    MtStoreSearch,
    TAccountSearch,
    MtUserSearch,
    TzGiftCardGroupSearch,
    MtMerchantSearch
  },
  mixins: [avueMixins],
  model: {
    prop: 'modelValue',
    event: 'update:modelValue'
  }, //  这里植入主要数据处理
  props: {
    modelValue: {
      type: [Boolean, null],
      require: false,
      default: false
    },
    isDialog: {
      type: [Boolean, null],
      require: false,
      default: false
    },
    dataList: {
      type: [Array, null],
      required: true,
      default: null
    }
  },
  data() {
    return {
      crud: {
        permission: {
          listBtn: checkPermission('tz:giftCard:query'),
          delBtn: checkPermission('tz:giftCard:delete'),
          addBtn: checkPermission('tz:giftCard:create'),
          editBtn: checkPermission('tz:giftCard:update')
        },
        title: '礼品卡',
        importDataForm: {
          url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl
        },
        apiMethod: api,
        tableOption: tableOption
      }
    }
  },
  computed: {
    dialogShow: {
      get() {
        return this.modelValue
      },
      set(val) {
        this.$emit('update:modelValue', val)
      }
    }
  },
  created() {
    //  预留 统计接口
    //  this.onGetStaticData()
  },
  methods: {
    onCrudBeforeInit() {
      //  增加额外查询参数：this.crud.query
      //  修改默认查询条件参数：this.crud.params
      //  排序：this.crud.sort=['id,desc']
      return true
    },
    onCrudInitAfterDataProcess(data) {
      let tmpData = data
        ? data.map((it) => {
            it.$cellEdit = true
            return it
          })
        : []
      return tmpData
    },
    //  新增编辑打开前
    onCrudBeforeOpen(done, type) {
      if (['view', 'edit'].includes(type)) {
        //  查看和编辑逻辑
      } else {
        // 新增逻辑
        // 一定要用setTimeout包裹，由于form组件底层一些机制的设计
        setTimeout(() => {
          //  初始化赋值
        }, 0)
      }
      done()
    },
    //  预留 统计接口
    onGetStaticData() {
      api.staticData({}).then(({ data }) => {
        this.dataCardOption.data = []
        this.dataCardGroupOption.data = []
      })
    },
    toUpdateStatus(item, fieldName, field, status, label) {
      let self = this
      this.$confirm('确定修改当前礼品卡-' + fieldName + '：' + label, '确认', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        api
          .editStatus({ id: item.id, [field]: status })
          .then((res) => {
            if (res && res.code == 0) {
              self.$message.success(res.msg || '成功')
              self.onCrudInit()
            } else {
              self.$message.error(res.msg || '失败，请稍后再试')
            }
          })
          .catch((e) => {
            self.$message.error(e.msg || '失败，请稍后再试')
          })
      })
    }
  }
}
</script>
<style lang="scss">
.mod-tz-giftCard {
}
</style>
