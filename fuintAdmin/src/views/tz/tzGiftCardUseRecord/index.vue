/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-giftCardUseRecord"
    :visible.sync="dialogShow"
    :title="crud.title"
    width="1200px"
  >
    <avue-tabs :option="tab.option" @change="handleTabChange" />
    <avue-crud
      ref="avueCrudComponent"
      v-model="crud.form"
      :page.sync="crud.page"
      :data="crud.data"
      :table-loading="crud.loading"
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
      <template #searchMenu="{ row, size }"> </template>
      <template #search="{ size }"></template>

      <template #menuLeft>
        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          v-if="
            isAuth('platform:giftCard:settlementStatus1Export') && crud.query.settlementStatus === 1
          "
          @click.stop="onExport(0)"
          >待结算导出
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          v-if="
            isAuth('platform:giftCardUseRecord:exportDataDetail') &&
            crud.query.settlementStatus === 2
          "
          @click.stop="onExportDetail"
          >结算明细导出
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          v-if="
            isAuth('platform:giftCard:settlementStatus2Export') && crud.query.settlementStatus === 2
          "
          @click.stop="onExport(1)"
          >已结算导出
        </el-button>
      </template>
      <template #menuRight>
        <el-button
          type="primary"
          icon="el-icon-edit"
          :loading="batchSetSettlementLoading"
          size="small"
          v-if="isAuth('platform:giftCard:settlementStatus1') && crud.query.settlementStatus === 1"
          @click.stop="onBatchSetSettlement(2)"
          >批量设置为已结算
        </el-button>
        <el-button
          type="primary"
          :loading="batchSetSettlementLoading"
          icon="el-icon-edit"
          size="small"
          v-if="isAuth('platform:giftCard:settlementStatus0') && crud.query.settlementStatus === 0"
          @click.stop="onBatchSetSettlement(1)"
          >批量设置为已入账
        </el-button>
      </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, type, size }">
        <!--        <el-button
          v-if="row.type != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 0, '线上订单')"
          >类型-线上订单
        </el-button>
        <el-button
          v-if="row.type != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 1, '小程序收银')"
          >类型-小程序收银
        </el-button>
        <el-button
          v-if="row.type != 2"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 2, '后台收银')"
          >类型-后台收银
        </el-button>
        <el-button
          v-if="row.type != 3"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 3, '用户扫码')"
          >类型-用户扫码
        </el-button>
        <el-button
          v-if="row.status != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '使用状态', 'status', 0, '未使用')"
          >使用状态-未使用
        </el-button>
        <el-button
          v-if="row.status != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '使用状态', 'status', 1, '冻结')"
          >使用状态-冻结
        </el-button>
        <el-button
          v-if="row.status != 2"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '使用状态', 'status', 2, '已使用')"
          >使用状态-已使用
        </el-button>
        <el-button
          v-if="row.settlementStatus != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '结算状态', 'settlementStatus', 0, '未入账')"
          >结算状态-未入账
        </el-button>
        <el-button
          v-if="row.settlementStatus != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '结算状态', 'settlementStatus', 1, '已入帐')"
          >结算状态-已入帐
        </el-button>
        <el-button
          v-if="row.settlementStatus != 2"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '结算状态', 'settlementStatus', 2, '已结算')"
          >结算状态-已结算
        </el-button>
        <el-button
          v-if="row.delFlag != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '是否删除', 'delFlag', 0, '未删除')"
          >是否删除-未删除
        </el-button>
        <el-button
          v-if="row.delFlag != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '是否删除', 'delFlag', 1, '已删除')"
          >是否删除-已删除
        </el-button>
        <el-button
          v-if="row.userType != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '用户类型', 'userType', 0, '心悦')"
          >用户类型-心悦
        </el-button>
        <el-button
          v-if="row.userType != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '用户类型', 'userType', 1, '心悦汇')"
          >用户类型-心悦汇
        </el-button>-->
      </template>
      <!--   需要设置 searchslot=true   搜索-->
      <template #cashierIdSearch="{ disabled, size }">
        <mt-staff-search v-model="crud.query.cashierId" placeholder="请输入自增ID" />
      </template>
      <template #shopIdSearch="{ disabled, size }">
        <mt-store-search v-model="crud.query.storeId" placeholder="请输入自增ID" />
      </template>
      <template #userIdSearch="{ disabled, size }">
        <mt-user-search v-model="crud.query.userId" placeholder="请输入会员ID" />
      </template>
      <template #giftCardIdSearch="{ disabled, size }">
        <tz-gift-card-search v-model="crud.query.giftCardId" placeholder="请输入礼品卡ID" />
      </template>
      <template #merchantIdSearch="{ disabled, size }">
        <mt-merchant-search v-model="crud.query.merchantId" placeholder="请输入自增ID" />
      </template>
      <template #cardMerchantIdSearch="{ disabled, size }">
        <mt-merchant-search v-model="crud.query.cardMerchantId" placeholder="请输入自增ID" />
      </template>
      <template #groupIdSearch="{ disabled, size }">
        <tz-gift-card-group-search v-model="crud.query.groupId" placeholder="请选择分组" />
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

      <template slot-scope="scope" slot="settlementStatus">
        <el-tag v-if="scope.row.settlementStatus == 2" size="small" type="success">已结算 </el-tag>
        <el-tag v-else-if="scope.row.settlementStatus == 0" size="small">未入账 </el-tag>
        <el-tag v-else-if="scope.row.settlementStatus == 1" size="small" type="danger"
          >待结算
        </el-tag>
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #cashierIdForm="scope">
        <mt-staff-search
          v-model="crud.form.cashierId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #shopIdForm="scope">
        <mt-store-search
          v-model="crud.form.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #userIdForm="scope">
        <mt-user-search
          v-model="crud.form.userId"
          :disabled="scope.disabled"
          placeholder="请输入会员ID"
        />
      </template>
      <template #giftCardIdForm="scope">
        <tz-gift-card-search
          v-model="crud.form.giftCardId"
          :disabled="scope.disabled"
          placeholder="请输入礼品卡ID"
        />
      </template>
      <template #merchantIdForm="scope">
        <mt-merchant-search
          v-model="crud.form.merchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #cardMerchantIdForm="scope">
        <mt-merchant-search
          v-model="crud.form.cardMerchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <!-- 需要设置  formslot:true    表单标题-->
      <!--<template #nameLabel="scope">
        <span>姓名&nbsp;&nbsp;</span>
        <el-tooltip class="item" effect="dark" content="文字提示" placement="top-start">
          <i class="el-icon-warning"></i>
        </el-tooltip>
      </template>-->
    </avue-crud>
    <el-dialog
      v-if="crud.importDataForm.visible"
      title="导入"
      :width="'30%'"
      :close-on-click-modal="false"
      :visible="true"
      @close="onCrudImportDialogCLose"
    >
      <el-form
        ref="bindUserDataForm"
        :model="crud.importDataForm.model"
        :rules="crud.importDataForm.rules"
        label-width="120px"
      >
        <el-col :md="24" :xs="24">
          <el-form-item label="导入excel文件">
            <el-upload
              class="upload-demo"
              :action="crud.importDataForm.url"
              multiple
              :limit="1"
              :headers="crud.importDataForm.headers"
              :with-credentials="true"
              accept="xls,xlsx"
              :on-exceed="onCrudImportDataExceed"
              :on-error="onCrudImportDataError"
              :on-success="onCrudImportDataSuccess"
              :file-list="crud.importDataForm.fileList"
            >
              <el-button size="small" type="primary">点击上传</el-button>
              <template #tip>
                <div class="el-upload__tip"
                  ><el-button plain type="text" @click="onCrudImportTemplate">下载模板</el-button
                  >只能上传xls和xlsx文件，且不超过10m</div
                >
                <div v-if="crud.importDataForm.info" class="el-upload__tip">
                  <el-alert :type="crud.importDataForm.infoType || 'success'" :closable="false">
                    <div v-html="crud.importDataForm.info"></div>
                  </el-alert>
                </div>
              </template>
            </el-upload>
          </el-form-item>
        </el-col>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="onCrudImportDialogCLose">关闭</el-button>
        </div>
      </template>
    </el-dialog>
  </component>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCardUseRecord'
import api from '@/api/tz/tzGiftCardUseRecord'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtStaffSearch from '@/components/mt-staff-search'
import MtStoreSearch from '@/components/mt-store-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardSearch from '@/components/tz-gift-card-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
import TzGiftCardGroupSearch from '../../../components/tz-gift-card-group-search/index.vue'
import {
  changeSettlementStatusBatchGiftCardUseRecord,
  exportDataDetailGiftCardUseRecord,
  exportDataGiftCardUseRecord
} from '../../../api/tz/tzGiftCardUseRecord'

export default {
  components: {
    TzGiftCardGroupSearch,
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
    }
  },
  data() {
    return {
      crud: {
        permission: {
          listBtn: checkPermission('tz:giftCardUseRecord:query'),
          delBtn: false, //checkPermission('tz:giftCardUseRecord:delete'),
          addBtn: false, //checkPermission('tz:giftCardUseRecord:create'),
          editBtn: false //checkPermission('tz:giftCardUseRecord:update')
        },
        title: '礼品卡使用记录',
        importDataForm: {
          url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl
        },
        apiMethod: api,
        tableOption: tableOption
      },
      tab: {
        model: '',
        decimals: 2,
        current: {},
        option: {
          stretch: true,
          column: [
            {
              icon: 'el-icon-info',
              label: '全部',
              prop: -1
            },
            {
              icon: 'el-icon-warning',
              label: '未入账',
              prop: 0
            },
            {
              icon: 'el-icon-question',
              label: '已入账',
              prop: 1
            },
            {
              icon: 'el-icon-question',
              label: '已结算',
              prop: 2
            }
          ]
        }
      },
      dataCardOption: {
        span: 3,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          {
            count: 0,
            title: '扣点总金额'
          },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      batchSetSettlementLoading: false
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
  watch: {
    '$route.params'(val, oldVal) {
      this.crud.params = Object.assign({}, this.crud.params, this.$route.params || {})
      this.onCrudInit()
    }
  },
  created() {
    //  预留 统计接口
    if (this.$route.params && typeof this.$route.params.settlementStatus !== 'undefined') {
      this.tab.model =
        this.$route.params.settlementStatus !== 0 &&
        this.$route.params.settlementStatus !== 1 &&
        this.$route.params.settlementStatus !== 2
          ? -1
          : this.$route.params.settlementStatus
    }
  },
  methods: {
    onCrudBeforeInit() {
      //  增加额外查询参数：this.crud.query
      //  修改默认查询条件参数：this.crud.params
      //  排序：this.crud.sort=['id,desc']
      this.crud.params = Object.assign({}, this.crud.params, this.$route.params || {})
      return true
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
        this.dataCardOption.data = data.totalAmounts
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
    },
    onBatchSetSettlement(status) {
      let self = this
      let params = this.getCrudQueryParam()
      params.settlementStatus = status
      this.batchSetSettlementLoading = true
      const statusText = this.crudTableOption.dictDatas.settlementStatus.dicData[status]
      this.$confirm('警告确定进行批量设置当前查询数据为：' + statusText + '?', '警告,谨慎操作', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          changeSettlementStatusBatchGiftCardUseRecord(params)
            .then(({ data }) => {
              self.batchSetSettlementLoading = false
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 2500,
                onClose: () => {
                  self.onCrudInit()
                }
              })
            })
            .catch(() => {
              self.batchSetSettlementLoading = false
            })
        })
        .catch(() => {
          self.batchSetSettlementLoading = false
        })
    },
    onExport(type) {
      let params = this.getCrudQueryParam()
      params.exportType = type
      exportDataGiftCardUseRecord(params)
    },
    onExportDetail() {
      let params = this.getCrudQueryParam()
      exportDataDetailGiftCardUseRecord(params)
    },
    handleTabChange(column) {
      this.crud.query.settlementStatus = column.prop === -1 ? null : column.prop
      this.tab.current = column
      this.crud.page.pageNo = 1
      this.$nextTick(function () {
        this.onCrudInit()
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-tz-giftCardUseRecord {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
