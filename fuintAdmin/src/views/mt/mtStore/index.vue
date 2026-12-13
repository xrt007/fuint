/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-mt-store"
    :visible.sync="dialogShow"
    :title="crud.title"
    width="1200px"
  >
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
          v-if="checkPermission('store:add')"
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
      <template #search="{ size }"> </template>

      <template #menuLeft>
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:setgroup')"
          :disabled="crud.selection && crud.selection.length"
          @click.stop="giftCardGroupSetFlagSet"
          >批量设置分组
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:update')"
          :disabled="crud.selection && crud.selection.length"
          @click.stop="handleShopPropSetShow"
          >批量设置属性
        </el-button>
      </template>
      <template #menuRight>
        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          @click.stop="onExport"
          :disabled="crud.selection && crud.selection.length"
          >导出
        </el-button>

        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          v-if="isAuth('platform:giftCardUseRecord:exportDataDetail')"
          @click.stop="onExportDetailOpen"
          :disabled="crud.selection && crud.selection.length"
          >结算明细导出
        </el-button>

        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          @click.stop="onExportConfig"
          :disabled="crud.selection && crud.selection.length"
          >导出店铺配置
        </el-button>

        <el-button
          type="primary"
          icon="el-icon-plus"
          size="small"
          @click.stop="importConfigDataForm.visible = true"
          >导入店铺配置
        </el-button>

        <el-button
          type="primary"
          icon="el-icon-plus"
          size="small"
          @click.stop="importDataForm.visible = true"
          :disabled="crud.selection && crud.selection.length"
          >批量导入店铺
        </el-button>
      </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, type, size }">
        <el-button
          size="mini"
          type="text"
          icon="el-icon-copy-document"
          @click="handleQrCode(row)"
          >二维码</el-button
        >
        <el-button
          v-if="row.status != 'A'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 'A', '上线店铺')"
          >上线店铺
        </el-button>
        <el-button
          v-if="row.status != 'D'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 'D', '下线店铺')"
          >下线店铺
        </el-button>
        <el-button
          type="text"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('store:add')"
          @click.stop="changeGiftCardStatus(row, index)"
          >礼品卡{{ getGiftCardPutonStatus(row) }}
        </el-button>
        <!--        <el-button
          type="text"
          icon="el-icon-edit"
          size="small"
          plain
          @click.stop="changeBindCachierPage(row)"
          >绑定收银员
        </el-button>-->
        <el-button
          type="text"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('store:add') && row && row.giftCardOpenFlag == 1"
          @click.stop="changeGiftCardSettingPage(row)"
          >礼品卡使用设置
        </el-button>
        <el-button
          type="text"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="row.giftCardOpenFlag == 1"
          @click.stop="handleGiftCardSettlement(row)"
          >礼品卡结算
        </el-button>
      </template>
      <!--   需要设置 searchslot=true   搜索-->

      <template slot-scope="{ disabled, size }" slot="giftCardGroupIdSearch">
        <tz-gift-card-group-search
          v-model="crud.query.giftCardGroupId"
          :condition="{ status: 0 }"
        />
      </template>
      <!--   不需要设置其他   表格展示-->
      <template #location="scope">
        <span v-if="scope.row.latitude">
          <p> 经度：{{ scope.row.longitude }} 维度：{{ scope.row.latitude }} </p>
        </span>
        <span v-else>-</span>
      </template>
      <template #description="scope">
        <div v-html="scope.row.description"></div>
      </template>
      <template #merchantId="scope">
        {{ scope.row.merchant ? scope.row.merchant.name : '' }}
      </template>
      <template #giftCardGroupId="scope">
        {{ scope.row.giftCardGroup ? scope.row.giftCardGroup.name : '' }}
      </template>
      <template #status="scope">
        <el-switch
          v-model="scope.row.status"
          v-hasPermi="['store:add']"
          active-value="A"
          inactive-value="N"
          @change="handleStatusChange(scope.row)"
        />
      </template>
      <template #isDefault="scope">
        <el-switch
          v-model="scope.row.isDefault"
          active-value="Y"
          inactive-value="N"
          :disabled="true"
        />
      </template>
      <template slot-scope="scope" slot="giftCardOpenFlag">
        <el-tag v-if="scope.row.giftCardOpenFlag == 1" size="small" type="success">已启用 </el-tag>
        <el-tag v-else size="small" type="danger">未启用 </el-tag>
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #merchantIdForm="scope">
        <mt-merchant-search v-model="crud.form.merchantId" :disabled="scope.disabled" />
      </template>
      <template #giftCardGroupIdForm="scope">
        <tz-gift-card-group-search
          v-model="crud.form.giftCardGroupId"
          :disabled="scope.disabled"
          placeholder="请输入名称"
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
      :title="'礼品卡使用设置--店铺：' + giftCardSettingParams.shopName"
      :width="'50%'"
      :visible.sync="giftCardSettingParams.visible"
      v-if="giftCardSettingParams.visible"
    >
      <GiftCardSettingShop
        :storeId="giftCardSettingParams.storeId"
        :shopIdObjName="giftCardSettingParams.shopName"
        @change="handleGiftCardSettingParamsChange"
      />
    </el-dialog>
    <el-dialog
      title="导出结算明细"
      :width="'50%'"
      :visible.sync="useRecordDetailExport.visible"
      v-if="useRecordDetailExport.visible"
    >
      <el-form>
        <el-form-item label="选择结算日期">
          <el-date-picker
            v-model="useRecordDetailExport.settlementDateRange"
            type="datetimerange"
            :picker-options="useRecordDetailExport.pickerOptions"
            range-separator="至"
            value-format="yyyy-MM-dd HH:mm:ss"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
          />
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="useRecordDetailExport.visible = false" size="mini">取消</el-button>
        <el-button type="primary" size="mini" @click="onExportDetail">确认</el-button>
      </span>
    </el-dialog>
    <gift-card-group-set
      v-if="giftCardGroupSetFlag"
      :params="giftCardGroupSetParams"
      @change="giftCardGroupSetFlagChange"
    />
    <shop-prop-set v-if="shopPropSet.show" :params="shopPropSet.data" @change="shopPropSetChange" />

    <el-dialog
      :title="'导入店铺配置'"
      :width="'60%'"
      :close-on-click-modal="false"
      :visible.sync="importConfigDataForm.visible"
      v-if="importConfigDataForm.visible"
    >
      <el-form
        :model="importConfigDataForm.model"
        :rules="importConfigDataForm.rules"
        ref="bindUserDataForm"
        label-width="120px"
      >
        <el-col :md="24" :xs="24">
          <el-form-item label="导入excel文件">
            <el-upload
              class="upload-demo"
              :action="importConfigDataForm.url"
              multiple
              :limit="1"
              :headers="importConfigDataForm.headers"
              :with-credentials="true"
              accept="xls,xlsx"
              :on-exceed="importConfigImportDataExceed"
              :on-error="importConfigImportDataError"
              :on-success="importConfigImportDataSuccess"
              :file-list="importConfigDataForm.fileList"
            >
              <el-button size="small" type="primary">点击上传</el-button>
              <div slot="tip" class="el-upload__tip">
                <el-button plain type="text" @click="handleConfigImportTemplate"
                  >下载模板</el-button
                >
                只能上传xls和xlsx文件，且不超过10m
              </div>
              <div slot="tip" class="el-upload__tip" v-if="importConfigDataForm.info">
                <el-alert
                  :title="importConfigDataForm.info"
                  :type="importConfigDataForm.infoType || 'success'"
                />
              </div>
            </el-upload>
          </el-form-item>
        </el-col>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="importConfigDataForm.visible = false">关闭</el-button>
      </span>
    </el-dialog>
    <el-dialog
      :title="'导入店铺'"
      :width="'60%'"
      :close-on-click-modal="false"
      :visible.sync="importDataForm.visible"
      v-if="importDataForm.visible"
      @close="importDataFormColse"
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
              :on-exceed="importDataExceed"
              :on-error="importDataError"
              :on-success="importDataSuccess"
              :file-list="importDataForm.fileList"
            >
              <el-button size="small" type="primary">点击上传</el-button>
              <div slot="tip" class="el-upload__tip">
                <el-button plain type="text" @click="handleImportTemplate">下载模板</el-button>
                只能上传xls和xlsx文件，且不超过10m
              </div>
              <div v-if="importDataForm.info" class="el-upload__tip">
                <el-alert :type="importDataForm.infoType || 'success'" :closable="false">
                  <div v-html="importDataForm.info"></div>
                </el-alert>
              </div>
            </el-upload>
          </el-form-item>
        </el-col>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="importDataFormColse">关闭</el-button>
      </span>
    </el-dialog>
    <FuintQrCode :show-dialog="qrCode.show" :qr="qrCode.qr" @closeDialog="closeQrcodeDialog" />
  </component>
</template>
<script>
import { tableOption } from '@/crud/mt/mtStore'
import api from '@/api/mt/mtStore'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import TzGiftCardGroupSearch from '../../../components/tz-gift-card-group-search/index.vue'
import MtMerchantSearch from '../../../components/mt-merchant-search/index.vue'
import FuintQrCode from '../../../components/Fuint/QrCode/index.vue'
import {
  configExportStore,
  editStatusStore,
  qrCodeCreateExcelStore,
  shopImportTemplateStore
} from '../../../api/mt/mtStore'
import { getAccessTokenBear } from '../../../utils/auth'
import GiftCardSettingShop from '../../components/giftCardSettingShop.vue'
import GiftCardGroupSet from '../../components/gift-card-group-set/index.vue'
import ShopPropSet from '../../../components/shop-prop-set/index.vue'
import { exportDataDetailGiftCardUseRecord } from '../../../api/tz/tzGiftCardUseRecord'
import { updateStoreStatus } from '../../../api/store'
export default {
  components: {
    ShopPropSet,
    GiftCardGroupSet,
    GiftCardSettingShop,
    FuintQrCode,
    MtMerchantSearch,
    TzGiftCardGroupSearch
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
          listBtn: checkPermission('store:list'),
          delBtn: checkPermission('store:delete'),
          addBtn: checkPermission('store:add'),
          editBtn: checkPermission('store:add')
        },
        title: '店铺',
        importDataForm: {
          url: process.env.VUE_APP_BASE_API + api.url.importDataUrl
        },
        apiMethod: api,
        tableOption: tableOption
      },
      qrCode: {
        show: false,
        qr: null
      },
      giftCardStateForm: {
        storeId: null,
        visible: false,
        model: {},
        userLoading: false
      },
      bindCachierParams: {
        visible: false
      },
      giftCardSettingParams: {
        visible: false
      },
      useRecordDetailExport: {
        visible: false,
        settlementDateRange: [],
        selectData: '',
        _minTime: '',
        _maxTime: '',
        pickerOptions: {
          // 点击时，选择的是开始时间，也就是minDate
          onPick: (time) => {
            // 如果选择了只选择了一个时间
            if (!time.maxDate) {
              let timeRange = 7 * 24 * 60 * 60 * 1000 // 7天
              this.useRecordDetailExport._minTime = time.minDate.getTime() - timeRange // 最小时间
              this.useRecordDetailExport._maxTime = time.minDate.getTime() + timeRange // 最大时间
              // 如果选了两个时间，那就清空本次范围判断数据，以备重选
            } else {
              this.useRecordDetailExport._minTime = null
              this.useRecordDetailExport._maxTime = null
            }
          },
          disabledDate: (time) => {
            // 是否限制的判断条件
            // 返回false表示该日期禁选
            let _minTime = this.useRecordDetailExport._minTime
            let _maxTime = this.useRecordDetailExport._maxTime
            if (_minTime && _maxTime) {
              return time.getTime() < _minTime || time.getTime() > _maxTime
            } else {
              return false
            }
          }
        }
      },
      giftCardGroupSetFlag: false,
      giftCardGroupSetParams: false,
      shopPropSet: {
        show: false,
        data: null
      },
      importConfigDataForm: {
        url: process.env.VUE_APP_SERVER_URL + '/mt/store/configImport',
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
      importDataForm: {
        url: process.env.VUE_APP_SERVER_URL + '/mt/store/shopImport',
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
    // 二维码
    handleQrCode(row) {
      this.qrCode.qr = { type: 'store', id: row.id }
      this.qrCode.show = true
    },
    // 关闭二维码
    closeQrcodeDialog() {
      this.qrCode.show = false
    },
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
        this.dataCardOption.data = []
        this.dataCardGroupOption.data = []
      })
    },
    toUpdateStatus(item, fieldName, field, status, label) {
      let self = this
      this.$confirm('确定修改当前店铺-' + fieldName + '：' + label, '确认', {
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

    giftCardGroupSetFlagSet() {
      this.giftCardGroupSetFlag = true
      var extraParam = this.getCrudQueryParam()
      if (this.crud.selection) {
        extraParam.ids = this.crud.selection.map((item) => item.storeId)
      }
      extraParam.shop = true
      this.giftCardGroupSetParams = extraParam
    },

    giftCardGroupSetFlagChange(flag) {
      this.giftCardGroupSetFlag = flag
      this.onCrudInit()
    },
    shopPropSetChange(flag) {
      this.shopPropSet.show = flag
      this.onCrudInit()
    },
    handleShopPropSetShow() {
      this.shopPropSet.show = true
      var extraParam = this.getCrudQueryParam()
      if (this.crud.selection) {
        extraParam.ids = this.crud.selection.map((item) => item.storeId)
      }
      extraParam.shop = true
      this.shopPropSet.data = extraParam
    },
    onExport() {
      var param = this.getCrudQueryParam()
      api.download(param)
    },

    onExportDetailOpen() {
      this.useRecordDetailExport.visible = true
      this.useRecordDetailExport.settlementDateRange = []
      this.useRecordDetailExport.selectData = ''
    },
    onExportDetail() {
      let settlementDateRange = this.useRecordDetailExport.settlementDateRange
      if (!settlementDateRange || !settlementDateRange.length) {
        this.$notify({
          message: '请选择日期范围'
        })
        return
      }
      var param = {
        settlementDateStart: settlementDateRange[0],
        settlementDateEnd: settlementDateRange[1],
        settlementStatus: 2,
        settlementFlag: true
      }
      this.useRecordDetailExport.visible = false
      this.useRecordDetailExport.settlementDateRange = []
      this.useRecordDetailExport.selectData = ''
      exportDataDetailGiftCardUseRecord(param)
    },

    onExportConfig() {
      var param = this.getCrudQueryParam()
      configExportStore(param)
    },
    getGiftCardPutonStatus(row) {
      // eslint-disable-next-line eqeqeq
      return row.giftCardOpenFlag == '1' ? '禁用' : '启用'
    },
    changeGiftCardStatus(row) {
      this.$confirm('确定进行' + this.getGiftCardPutonStatus(row) + '操作?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          editStatusStore({
            id: row.id,
            giftCardOpenFlag: row.giftCardOpenFlag == '1' ? 0 : 1
          }).then(({ data }) => {
            this.$message({
              message: '操作成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.onCrudInit()
              }
            })
          })
        })
        .catch(() => {})
    },

    changeBindCachierPage(row) {
      // eslint-disable-next-line eqeqeq
      this.bindCachierParams = {
        visible: true,
        storeId: row.storeId,
        shopName: row.shopName
      }
    },
    changeGiftCardSettingPage(row) {
      // eslint-disable-next-line eqeqeq
      this.giftCardSettingParams = {
        visible: true,
        storeId: row.storeId,
        shopName: row.shopName
      }
    },
    handleGiftCardSettingParamsChange() {
      this.giftCardSettingParams.visible = false
    },

    handleGiftCardSettlement(row) {
      this.$router.push({
        name: 'platform-giftCardUseRecord',
        params: {
          shopIdObjName: row.storeId,
          shopName: row.shopName,
          storeId: row.storeId
        }
      })
    },

    importConfigImportDataExceed(files, fileList) {
      if (files.length > 2) {
        this.$message.warning('当前限制选择 1 个文件')
        return
      }
      this.importConfigDataForm.fileList = fileList.slice(-1)
    },
    importConfigImportDataError(err, files, fileList) {
      if (err) {
        console.log('response', err)
        this.importConfigDataForm.info = err
        this.importConfigDataForm.infoType = 'error'
      }
    },
    importConfigImportDataSuccess(response, files, fileList) {
      this.$nextTick(function () {
        console.log('response', response)
        this.importConfigDataForm.info = response
        this.importConfigDataForm.infoType = 'success'
      })
    },
    importDataExceed(files, fileList) {
      if (files.length > 2) {
        this.$message.warning('当前限制选择 1 个文件')
        return
      }
      this.importDataForm.fileList = fileList.slice(-1)
    },
    importDataError(err, files, fileList) {
      if (err) {
        this.importDataForm.info = err
        this.importDataForm.infoType = 'error'
      }
    },
    importDataSuccess(response, files, fileList) {
      this.$nextTick(function () {
        this.importDataForm.info = response
        this.importDataForm.infoType = 'success'
      })
    },

    handleConfigImportTemplate() {
      qrCodeCreateExcelStore()
    },
    handleImportTemplate() {
      shopImportTemplateStore()
    },

    importDataFormColse() {
      this.importDataForm.visible = false
      this.importDataForm.model = {}
      this.importDataForm.fileList = []
    },

    // 状态修改
    handleStatusChange(row) {
      const text = row.status == 'A' ? '启用' : '禁用'
      this.$modal
        .confirm('确认要' + text + '"' + row.name + '"店铺吗？')
        .then(function () {
          return updateStoreStatus(row.id, row.status)
        })
        .then(() => {
          this.$modal.msgSuccess(text + '成功')
        })
        .catch(function () {
          row.status = row.status === 'N' ? 'A' : 'N'
        })
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-mt-store {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
