/* * Copyright 2019-2020 YunChaoq */
<template>
  <ContentWrap style="border-radius: 0 0 4px 4px">
    <div class="bg-#d0fae0 text-#0D863C p-4 rounded-t-1">礼品卡使用记录管理</div>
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
            @click="jumpTo({ path: '/tz-tzGiftCardUseRecord/form/' })"
            >新增</el-button
          >
        </template>
        <template #search="{ size }"></template>

        <template #menu-left>
          <div class="flex items-center">
            <b class="lh-40px mr-2.5">礼品卡使用记录</b>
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
            v-if="row.type != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'type', 0)"
            >类型-线上订单
          </el-button>
          <el-button
            v-if="row.type != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'type', 1)"
            >类型-小程序收银
          </el-button>
          <el-button
            v-if="row.type != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'type', 2)"
            >类型-后台收银
          </el-button>
          <el-button
            v-if="row.type != 3"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'type', 3)"
            >类型-用户扫码
          </el-button>
          <el-button
            v-if="row.status != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'status', 0)"
            >使用状态-未使用
          </el-button>
          <el-button
            v-if="row.status != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'status', 1)"
            >使用状态-冻结
          </el-button>
          <el-button
            v-if="row.status != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'status', 2)"
            >使用状态-已使用
          </el-button>
          <el-button
            v-if="row.settlementStatus != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'settlementStatus', 0)"
            >结算状态-未入账
          </el-button>
          <el-button
            v-if="row.settlementStatus != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'settlementStatus', 1)"
            >结算状态-已入帐
          </el-button>
          <el-button
            v-if="row.settlementStatus != 2"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'settlementStatus', 2)"
            >结算状态-已结算
          </el-button>
          <el-button
            v-if="row.delFlag != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'delFlag', 0)"
            >是否删除-未删除
          </el-button>
          <el-button
            v-if="row.delFlag != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'delFlag', 1)"
            >是否删除-已删除
          </el-button>
          <el-button
            v-if="row.userType != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'userType', 0)"
            >用户类型-心悦
          </el-button>
          <el-button
            v-if="row.userType != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'userType', 1)"
            >用户类型-心悦汇
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-view"
            plain
            text
            @click="
              jumpTo({ path: '/tz-tzGiftCardUseRecord/view/' + row.fid, query: { name: row.name } })
            "
            >查看
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-edit"
            plain
            text
            @click="
              jumpTo({ path: '/tz-tzGiftCardUseRecord/form/' + row.fid, query: { name: row.name } })
            "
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
        <template #cashierId-search="{ disabled, size }">
          <mt-staff-search v-model="crud.query.cashierId" placeholder="请选择自增ID" />
        </template>
        <template #storeId-search="{ disabled, size }">
          <mt-store-search v-model="crud.query.storeId" placeholder="请选择自增ID" />
        </template>
        <template #userId-search="{ disabled, size }">
          <mt-user-search v-model="crud.query.userId" placeholder="请选择会员ID" />
        </template>
        <template #giftCardId-search="{ disabled, size }">
          <tz-gift-card-search v-model="crud.query.giftCardId" placeholder="请选择礼品卡ID" />
        </template>
        <template #merchantId-search="{ disabled, size }">
          <mt-merchant-search v-model="crud.query.merchantId" placeholder="请选择自增ID" />
        </template>
        <template #cardMerchantId-search="{ disabled, size }">
          <mt-merchant-search v-model="crud.query.cardMerchantId" placeholder="请选择自增ID" />
        </template>
        <!--   不需要设置其他   表格展示-->
        <template #cashierId="scope">
          {{ scope.row.cashier ? scope.row.cashier.id : '' }}
        </template>
        <template #storeId="scope">
          {{ scope.row.shop ? scope.row.shop.id : '' }}
        </template>
        <template #userId="scope">
          {{ scope.row.user ? scope.row.user.id : '' }}
        </template>
        <template #giftCardId="scope">
          {{ scope.row.giftCard ? scope.row.giftCard.giftCardId : '' }}
        </template>
        <template #merchantId="scope">
          {{ scope.row.merchant ? scope.row.merchant.name : '' }}
        </template>
        <template #cardMerchantId="scope">
          {{ scope.row.cardMerchant ? scope.row.cardMerchant.name : '' }}
        </template>
        <!-- 需要设置  formslot=true    表单-->
        <template #cashierId-form="scope">
          <mt-staff-search
            v-model="crud.form.cashierId"
            :disabled="scope.disabled"
            placeholder="请选择自增ID"
          />
        </template>
        <template #storeId-form="scope">
          <mt-store-search
            v-model="crud.form.storeId"
            :disabled="scope.disabled"
            placeholder="请选择自增ID"
          />
        </template>
        <template #userId-form="scope">
          <mt-user-search
            v-model="crud.form.userId"
            :disabled="scope.disabled"
            placeholder="请选择会员ID"
          />
        </template>
        <template #giftCardId-form="scope">
          <tz-gift-card-search
            v-model="crud.form.giftCardId"
            :disabled="scope.disabled"
            placeholder="请选择礼品卡ID"
          />
        </template>
        <template #merchantId-form="scope">
          <mt-merchant-search
            v-model="crud.form.merchantId"
            :disabled="scope.disabled"
            placeholder="请选择自增ID"
          />
        </template>
        <template #cardMerchantId-form="scope">
          <mt-merchant-search
            v-model="crud.form.cardMerchantId"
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
import { tableOption } from '@/crud/tz/tzGiftCardUseRecord-cell'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtStaffSearch from '@/components/mt-staff-search'
import MtStoreSearch from '@/components/mt-store-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardSearch from '@/components/tz-gift-card-search'
import MtMerchantSearch from '@/components/mt-merchant-search'

import api from '@/api/tz/tzGiftCardUseRecord'

export default {
  name: 'TzGiftCardUseRecordCell',
  components: {
    MtStaffSearch,
    MtStoreSearch,
    MtUserSearch,
    TzGiftCardSearch,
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
          listBtn: checkPermission('tz:giftCardUseRecord:query'),
          delBtn: checkPermission('tz:giftCardUseRecord:delete'),
          addBtn: checkPermission('tz:giftCardUseRecord:create'),
          editBtn: checkPermission('tz:giftCardUseRecord:update')
        },
        title: '礼品卡使用记录',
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
      this.$confirm('确定修改当前礼品卡使用记录-' + fieldName + '：' + label, '确认', {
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
.mod-tz-giftCardUseRecord {
}
</style>
