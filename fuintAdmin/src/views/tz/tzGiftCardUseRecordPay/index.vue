/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-giftCardUseRecordPay"
    :visible.sync="dialogShow"
    :title="crud.title"
    width="1200px"
  >
    <avue-data-display :option="dataCardOption" />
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
      <template #searchMenu="{ row, size }">
        <!--        <el-button
          v-if="checkPermission('tz:giftCardUseRecordPay:create')"
          type="primary"
          icon="el-icon-plus"
          plain
          size="mini"
          @click.stop="$refs.avueCrudComponent.rowAdd()"
          >新增
        </el-button>
        <el-button
          v-if="crud.selection && crud.selection.length && crud.permission.delBtn"
          type="danger"
          icon="el-icon-plus"
          size="small"
          @click.stop="onCrudDelAllMethod"
          >删除
        </el-button>-->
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
      <template #search="{ size }"></template>

      <template #menuLeft></template>
      <template #menuRight>
        <el-button type="primary" icon="el-icon-plus" size="small" @click.stop="onImportShow"
          >批量导入付款状态
        </el-button>
        <el-button type="primary" icon="el-icon-minus" size="small" @click.stop="onExport"
          >导出
        </el-button>
      </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, type, size }">
        <!--        <el-button
          v-if="row.status != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 0, '未支付')"
          >状态-未支付
        </el-button>
        <el-button
          v-if="row.status != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 1, '已支付')"
          >状态-已支付
        </el-button>-->
        <el-button
          v-if="row.status == 0"
          type="danger"
          icon="el-icon-edit"
          size="small"
          @click="handleSubmitUseRecordPay(row, index)"
          >设置为已付款</el-button
        >
        <el-button
          v-if="row.status == 1"
          type="danger"
          icon="el-icon-edit"
          size="small"
          @click="handleSubmitUseRecordPayNot(row, index)"
          >设置为未付款</el-button
        >
      </template>
      <!--   需要设置 searchslot=true   搜索-->
      <template #shopIdSearch="{ disabled, size }">
        <mt-store-search v-model="crud.query.storeId" placeholder="请输入自增ID" />
      </template>
      <template #giftCardGroupIdSearch="{ disabled, size }">
        <tz-gift-card-group-search v-model="crud.query.giftCardGroupId" placeholder="请输入名称" />
      </template>
      <template #merchantIdSearch="{ disabled, size }">
        <mt-merchant-search v-model="crud.query.merchantId" placeholder="请输入自增ID" />
      </template>
      <!--   不需要设置其他   表格展示-->
      <template #storeId="scope">
        {{ scope.row.shop ? scope.row.shop.id : '' }}
      </template>
      <template #giftCardGroupId="scope">
        {{ scope.row.giftCardGroup ? scope.row.giftCardGroup.name : '' }}
      </template>
      <template #merchantId="scope">
        {{ scope.row.merchant ? scope.row.merchant.name : '' }}
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #shopIdForm="scope">
        <mt-store-search
          v-model="crud.form.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #giftCardGroupIdForm="scope">
        <tz-gift-card-group-search
          v-model="crud.form.giftCardGroupId"
          :disabled="scope.disabled"
          placeholder="请输入名称"
        />
      </template>
      <template #merchantIdForm="scope">
        <mt-merchant-search
          v-model="crud.form.merchantId"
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
      :title="'导入'"
      :width="'60%'"
      :close-on-click-modal="false"
      :visible.sync="importDataForm.visible"
    >
      <el-form
        :model="importDataForm.model"
        :rules="importDataForm.rules"
        ref="bindUserDataForm"
        label-width="120px"
      >
        <el-col :md="24" :xs="24">
          <el-form-item label="导入excel文件">
            <el-upload
              class="upload-demo"
              :action="importDataForm.url"
              multiple
              :limit="1"
              :headers="importDataForm.headers"
              :with-credentials="true"
              accept="xls,xlsx"
              :on-exceed="handleImportDataExceed"
              :on-error="handleImportDataError"
              :on-success="handleImportDataSuccess"
              :file-list="importDataForm.fileList"
            >
              <el-button size="small" type="primary">点击上传</el-button>
              <div slot="tip" class="el-upload__tip">
                <div style="text-align: left; width: 400px; color: red">
                  <div style="width: 400px; height: 40px">
                    当前导入只更新：已付款状态，未付款金额，付款时间
                  </div>
                  <div style="color: red; width: 400px; height: 40px">
                    操作步骤：1. 先点击【导出】按钮,导出对应店铺付款数据
                  </div>
                  <div style="color: red; width: 400px; height: 40px">
                    操作步骤：2. 修改导出excel中对应店铺的付款状态
                  </div>
                </div>
                <div>只能上传xls和xlsx文件，且不超过10m</div>
              </div>
              <div slot="tip" class="el-upload__tip" v-if="importDataForm.info">
                <el-alert
                  :title="importDataForm.info"
                  :type="importDataForm.infoType || 'success'"
                />
              </div>
            </el-upload>
          </el-form-item>
        </el-col>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="importDataForm.visible = false">关闭</el-button>
      </span>
    </el-dialog>
    <el-dialog
      v-if="useRecordPayNot.show"
      :title="'设置未付款:' + useRecordPayNot.data.shopName"
      :width="'30%'"
      :close-on-click-modal="false"
      :visible.sync="useRecordPayNot.show"
    >
      <el-form :model="useRecordPayNot.form" ref="useRecordPayNotForm" label-width="120px">
        <el-col :md="24" :xs="24">
          <el-form-item label="已付款金额" prop="settlementPay">
            <el-input type="number" v-model="useRecordPayNot.form.settlementPay" />
          </el-form-item>
        </el-col>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="useRecordPayNot.show = false">关闭</el-button>
        <el-button @click="handleUseRecordPayNotSubmit">提交</el-button>
      </span>
    </el-dialog>
  </component>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCardUseRecordPay'
import api from '@/api/tz/tzGiftCardUseRecordPay'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtStoreSearch from '@/components/mt-store-search'
import TzGiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
import { getAccessTokenBear } from '../../../utils/auth'
import {
  exportDataGiftCardUseRecordPay,
  importTemplateGiftCardUseRecordPay,
  useRecordPayNotSubmitGiftCardUseRecordPay,
  useRecordPaySubmitGiftCardUseRecordPay
} from '../../../api/tz/tzGiftCardUseRecordPay'
export default {
  components: {
    MtStoreSearch,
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
    }
  },
  data() {
    return {
      dataCardOption: {
        animation: false,
        span: 8,
        decimals: 4,
        data: []
      },
      dataCardGroupOption: {
        span: 4,
        data: []
      },
      crud: {
        permission: {
          listBtn: checkPermission('tz:giftCardUseRecordPay:query'),
          delBtn: false, //checkPermission('tz:giftCardUseRecordPay:delete'),
          addBtn: false, //checkPermission('tz:giftCardUseRecordPay:create'),
          editBtn: false //checkPermission('tz:giftCardUseRecordPay:update')
        },
        title: '礼品卡付款记录',
        importDataForm: {
          url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl
        },
        apiMethod: api,
        tableOption: tableOption
      },
      common: {},
      importDataForm: {
        url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl,
        visible: false,
        model: {},
        userLoading: false,
        fileList: [],
        headers: {
          'Access-Token': getAccessTokenBear()
        },
        exportUrl: '',
        info: '',
        infoType: 'success'
      },
      useRecordPayNot: {
        show: false,
        data: null,
        form: {
          id: null,
          settlementPay: 0.0
        }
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
    this.onGetStaticData()
  },
  methods: {
    onCrudBeforeInit() {
      //  增加额外查询参数：this.crud.query
      //  修改默认查询条件参数：this.crud.params
      //  排序：this.crud.sort=['id,desc']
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
          ? data.totalAmounts.map((item) => {
              item.icon = 'iconfont icon-iconmoney'
              return item
            })
          : []
        this.dataCardGroupOption.data = data.totalAmountGroups
      })
    },
    toUpdateStatus(item, fieldName, field, status, label) {
      let self = this
      this.$confirm('确定修改当前礼品卡付款记录-' + fieldName + '：' + label, '确认', {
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
    onExport() {
      let params = this.getCrudQueryParam()
      exportDataGiftCardUseRecordPay(params)
    },
    onImportShow(params) {
      this.importDataForm.visible = true
    },
    handleImportDataExceed(files, fileList) {
      if (files.length > 1) {
        this.$message.warning('当前限制选择 1 个文件')
        return
      }
      this.importDataForm.fileList = []
    },
    handleImportDataError(err, files, fileList) {
      if (err) {
        this.importDataForm.info = err
        this.importDataForm.infoType = 'error'
      }
    },
    handleImportDataSuccess(response, files, fileList) {
      this.onSearchChange({ ...this.crud.searchData })
      this.$nextTick(function () {
        this.importDataForm.info = response
        this.importDataForm.infoType = 'success'
      })
    },
    handleSubmitUseRecordPayNot(data) {
      this.useRecordPayNot.data = data
      this.useRecordPayNot.form.id = data.id
      this.useRecordPayNot.show = true
    },
    handleUseRecordPayNotSubmit() {
      useRecordPayNotSubmitGiftCardUseRecordPay(this.useRecordPayNot.form)
        .then(({ data }) => {
          this.useRecordPayNot.show = false
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.onCrudInit()
            }
          })
        })
        .catch(() => {})
    },
    handleSubmitUseRecordPay(data) {
      var params = { id: data.id }
      let statusText = '已付款'
      this.$confirm('警告确定进行批量设置当前查询数据为：' + statusText + '?', '警告,谨慎操作', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          this.handleUseRecordPaySubmit(params)
        })
        .catch(() => {})
    },
    handleUseRecordPaySubmit(data) {
      useRecordPaySubmitGiftCardUseRecordPay(data)
        .then(({ data }) => {
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.onCrudInit()
            }
          })
        })
        .catch(() => {})
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-tz-giftCardUseRecordPay {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
