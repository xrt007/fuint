/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-giftCard"
    :visible.sync="dialogShow"
    :title="crud.title"
    width="1200px"
  >
    <el-card class="box-card">
      <avue-data-icons :option="dataCardOption" />
    </el-card>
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
          v-if="checkPermission('tz:giftCard:create')"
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

      <template #menuLeft>
        <!--        <el-button
          type="primary"
          icon="el-icon-plus"
          size="small"
          @click.stop="onRowBatchDel"
          :disabled="!crud.selection || !crud.selection.length"
          >删除
        </el-button>-->
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:ruku')"
          :disabled="crud.selection && crud.selection.length"
          @click.stop="toStoreFormShow"
          >批量入库
        </el-button>
      </template>
      <template #menuRight>
        <el-button
          type="primary"
          icon="el-icon-plus"
          size="small"
          v-if="isAuth('platform:giftCard:import')"
          @click.stop="onImportShow"
          >1.申请制卡
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-plus"
          size="small"
          v-if="isAuth('platform:giftCard:qrdownload')"
          :disabled="crud.selection && crud.selection.length"
          @click.stop="onBatchExportQrcodeExcel"
          >2.批量下载二维码表格，工厂制卡
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-minus"
          size="small"
          v-if="isAuth('platform:giftCard:export')"
          :disabled="crud.selection && crud.selection.length"
          @click.stop="onExport"
          >导出
        </el-button>
      </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, index, type, size }">
        <el-button
          type="primary"
          icon="el-icon-more"
          size="small"
          plain
          @click.stop="toGiftCardDetail(row, index)"
          >使用记录
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:enable') && row.putonStatus == 1"
          @click.stop="changeGiftCardStatus(row, index)"
          >{{ row.putonStatus == '1' ? '禁用' : '启用' }}
        </el-button>
      </template>
      <!--   需要设置 searchslot=true   搜索-->
      <template slot-scope="{ disabled, size }" slot="cardNoStartSearch">
        <el-input type="number" v-model="crud.query.cardNoStart" />
      </template>
      <template slot-scope="{ disabled, size }" slot="cardNoEndSearch">
        <el-input type="number" v-model="crud.query.cardNoEnd" />
      </template>
      <template #shopIdSearch="{ disabled, size }">
        <mt-store-search v-model="crud.query.storeId" placeholder="请输入自增ID" />
      </template>
      <template #storeManagerIdSearch="{ disabled, size }">
        <t-account-search v-model="crud.query.storeManagerId" placeholder="请输入账户名称" />
      </template>
      <template #sellManagerIdSearch="{ disabled, size }">
        <t-account-search v-model="crud.query.sellManagerId" placeholder="请输入账户名称" />
      </template>
      <template #userIdSearch="{ disabled, size }">
        <mt-user-search v-model="crud.query.userId" placeholder="用户名，昵称或手机号" />
      </template>
      <template #groupIdSearch="{ disabled, size }">
        <tz-gift-card-group-search
          v-model="crud.query.groupId"
          :condition="{ status: 0 }"
          placeholder="请输入名称"
        />
      </template>
      <template #merchantIdSearch="{ disabled, size }">
        <mt-merchant-search v-model="crud.query.merchantId" placeholder="请输入自增ID" />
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
      <template slot-scope="scope" slot="putonStatus">
        <el-tag v-if="scope.row.putonStatus == 2" size="small" type="danger">已下架 </el-tag>
        <el-tag v-else-if="scope.row.putonStatus == 0" size="small">已制卡 </el-tag>
        <el-tag v-else-if="scope.row.putonStatus == 1" size="small" type="success">已开卡 </el-tag>
        <el-tag v-else-if="scope.row.putonStatus === -1" size="small" type="danger">未制卡 </el-tag>
        <el-tag v-if="scope.row.putonStatus == 6" size="small" effect="dark" type="success"
          >入库
        </el-tag>
        <el-tag v-if="scope.row.putonStatus == 9" size="small" effect="dark">出库 </el-tag>
        <el-tag v-if="scope.row.putonStatus == 12" size="small" effect="dark" type="warning"
          >换卡
        </el-tag>
      </template>
      <template slot-scope="scope" slot="overdueStatus">
        <el-tag v-if="scope.row.overdueStatus == 1" size="small" type="success">有效 </el-tag>
        <el-tag v-else size="small" type="danger">过期 </el-tag>
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #shopIdForm="scope">
        <mt-store-search
          v-model="crud.form.storeId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #storeManagerIdForm="scope">
        <t-account-search
          v-model="crud.form.storeManagerId"
          :disabled="scope.disabled"
          placeholder="请输入账户名称"
        />
      </template>
      <template #sellManagerIdForm="scope">
        <t-account-search
          v-model="crud.form.sellManagerId"
          :disabled="scope.disabled"
          placeholder="请输入账户名称"
        />
      </template>
      <template #userIdForm="scope">
        <mt-user-search
          v-model="crud.form.userId"
          :disabled="scope.disabled"
          placeholder="请输入会员ID"
        />
      </template>
      <template #groupIdForm="scope">
        <tz-gift-card-group-search
          v-model="crud.form.groupId"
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

    <!--    <el-dialog
      :title="'绑定'"
      :width="'30%'"
      :close-on-click-modal="false"
      :visible.sync="bindUserDataForm.visible"
    >
      <el-form
        :model="bindUserDataForm.model"
        :rules="bindUserDataForm.rules"
        ref="bindUserDataForm"
        @keyup.enter.native="bindUserDataFormSubmit()"
        label-width="80px"
      >
        <el-form-item label="绑定用户">
          <el-select
            v-model="bindUserDataForm.model.userId"
            class="dialog-width100"
            filterable
            remote
            clearable
            reserve-keyword
            span="24"
            placeholder="用户名，昵称或手机号"
            :remote-method="onRemoteQueryUserBind"
            :loading="bindUserDataForm.userLoading"
          >
            <el-option
              v-for="item in bindUserDataForm.userOptions"
              :key="item.userId"
              :label="item.nickName + '_' + (item.userMobile || '') + '_' + (item.realName || '')"
              :value="item.userId"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="bindUserDataForm.visible = false">取消</el-button>
        <el-button type="primary" @click="bindUserDataFormSubmit()">确定</el-button>
      </span>
    </el-dialog>

    <el-dialog
      :title="'充值'"
      :width="'30%'"
      :close-on-click-modal="false"
      :visible.sync="rechargeForm.visible"
    >
      <el-form
        :model="rechargeForm.model"
        :rules="rechargeForm.rules"
        ref="rechargeForm"
        @keyup.enter.native="rechargeFormSubmit()"
        label-width="80px"
      >
        <el-form-item label="当前卡号">
          {{ rechargeForm.row.cardNo }}
        </el-form-item>
        <el-form-item label="充值金额" prop="money">
          <el-select
            v-model="rechargeForm.model.money"
            class="dialog-width100"
            span="24"
            placeholder="选择充值金额"
            :loading="rechargeForm.moneyLoading"
          >
            <el-option
              v-for="item in rechargeMoneyOptions"
              :key="item.dictValue"
              :label="item.dictLabel"
              :value="item.dictValue"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="rechargeForm.visible = false">取消</el-button>
        <el-button type="primary" @click="rechargeFormSubmit()">确定</el-button>
      </span>
    </el-dialog>-->

    <gift-card-group-set
      v-if="giftCardGroupSetFlag"
      :params="giftCardGroupSetParams"
      @change="giftCardGroupSetFlagChange"
    />
    <gift-card-user-info-set
      v-if="giftCardUserInfoSetFlag"
      :params="giftCardUserInfoSetParams"
      @change="giftCardUserInfoSetFlagChange"
    />

    <!-- 申请制卡弹窗 -->
    <el-dialog
      title="申请制卡"
      width="560px"
      :close-on-click-modal="false"
      :visible.sync="createSupplyForm.visible"
    >
      <el-form
        ref="createSupplyFormRef"
        :model="createSupplyForm.model"
        :rules="createSupplyForm.rules"
        label-width="110px"
      >
        <el-form-item label="所属商户" prop="merchantId">
          <el-select
            v-model="createSupplyForm.model.merchantId"
            filterable
            clearable
            placeholder="请选择所属商户"
            style="width: 100%"
          >
            <el-option
              v-for="item in createSupplyForm.options"
              :key="item.id"
              :label="(item.no ? item.no + ' - ' : '') + item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="卡起始编号" prop="startNo">
          <el-input
            v-model.number="createSupplyForm.model.startNo"
            type="number"
            placeholder="请输入数字起始编号，例如 100001"
          />
        </el-form-item>
        <el-form-item label="卡面金额" prop="totalAmount">
          <el-select
            v-model="createSupplyForm.model.totalAmount"
            filterable
            allow-create
            default-first-option
            placeholder="请选择或输入卡面金额"
            style="width: 100%"
          >
            <el-option
              v-for="amt in [100, 200, 500, 1000, 5000, 10000]"
              :key="amt"
              :label="amt + ' 元'"
              :value="amt"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="制卡数量" prop="num">
          <el-input-number
            v-model="createSupplyForm.model.num"
            :min="1"
            :max="50000"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="有效年数" prop="validYear">
          <el-input-number
            v-model="createSupplyForm.model.validYear"
            :min="1"
            :max="50"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="备注信息" prop="remarks">
          <el-input
            v-model="createSupplyForm.model.remarks"
            type="textarea"
            :rows="3"
            placeholder="选填，制卡申请备注"
          />
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="createSupplyForm.visible = false">取消</el-button>
        <el-button
          type="primary"
          :loading="createSupplyForm.submitting"
          @click="onCreateSupplySubmit"
        >提交申请</el-button>
      </span>
    </el-dialog>

    <!-- 入库弹窗-->
    <el-dialog
      title="入库"
      :width="'60%'"
      :close-on-click-modal="false"
      :visible.sync="toStoreForm.visible"
    >
      <el-form
        :model="toStoreForm.model"
        :rules="toStoreForm.rules"
        ref="toStoreForm"
        @keyup.enter.native="doSetStoreManager"
        label-width="80px"
      >
        <el-form-item label="库管用户">
          <el-col :md="24" :xs="24">
            <t-account-search
              v-model="toStoreForm.storeManagerId"
              :condition="{ accountStatus: 1 }"
            />
          </el-col>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="toStoreForm.visible = false">取消</el-button>
        <el-button type="primary" @click="doSetStoreManager">确定</el-button>
      </span>
    </el-dialog>
  </component>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCardCreateIndex'
import api, {
  bindUserGiftCard,
  deleteBatchGiftCard,
  doSetStoreManagerGiftCard,
  enableBatchGiftCard,
  enableGiftCard,
  exportDataGiftCard,
  qrCodeCreateExcelGiftCard,
  settingGiftCard,
  staticDataGiftCard
} from '@/api/tz/tzGiftCard'
import { addGiftCardCreateSupply } from '@/api/tz/tzGiftCardCreateSupply'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtStoreSearch from '@/components/mt-store-search'
import TAccountSearch from '@/components/t-account-search'
import MtUserSearch from '@/components/mt-user-search'
import TzGiftCardGroupSearch from '@/components/tz-gift-card-group-search'
import MtMerchantSearch from '@/components/mt-merchant-search'
import GiftCardGroupSet from '@/views/components/gift-card-group-set'
import GiftCardUserInfoSet from '@/views/components/gift-card-user-info-set'
import { applyDict } from '@/utils'
import { listMerchant } from '@/api/mt/mtMerchant'
export default {
  components: {
    GiftCardUserInfoSet,
    GiftCardGroupSet,
    MtStoreSearch,
    TAccountSearch,
    MtUserSearch,
    TzGiftCardGroupSearch,
    MtMerchantSearch
  },
  mixins: [avueMixins],
  inject: {
    switchGiftCardTab: { default: null }
  },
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
          listBtn: checkPermission('tz:giftCard:query'),
          delBtn: checkPermission('tz:giftCard:delete'),
          addBtn: false, // checkPermission('tz:giftCard:create'),
          editBtn: checkPermission('tz:giftCard:update')
        },
        title: '礼品卡',
        importDataForm: {
          url: process.env.VUE_APP_BASE_API + api.url.importDataUrl
        },
        apiMethod: api,
        query: {
          storeManagerGetTimeRange: null,
          sellManagerGetTimeRange: null,
          createTimeRange: null
        }
        // tableOption: tableOption
      },
      bindUserDataForm: {
        giftCardId: null,
        visible: false,
        model: {
          userId: '',
          changeFlag: false
        },
        userLoading: false
      },
      rechargeForm: {
        giftCardId: null,
        visible: false,
        row: '',
        model: {
          money: '',
          changeFlag: false
        },
        rules: {
          money: [{ required: true, message: '请选择充值金额', trigger: 'blur' }]
        },
        moneyLoading: false
      },
      giftCardGroupSetFlag: false,
      giftCardGroupSetParams: false,
      giftCardUserInfoSetFlag: false,
      giftCardUserInfoSetParams: false,
      dataCardOption: {
        span: 4,
        decimals: 2,
        data: []
      },
      giftCardSetting: {},
      toStoreForm: {
        storeManagerId: null,
        params: null,
        visible: false,
        model: {
          userId: '',
          changeFlag: false
        },
        userLoading: false
      },
      createSupplyForm: {
        visible: false,
        submitting: false,
        model: {
          merchantId: null,
          startNo: null,
          totalAmount: 100,
          num: 10,
          validYear: 3,
          remarks: ''
        },
        rules: {
          merchantId: [{ required: true, message: '请选择所属商户', trigger: 'change' }],
          startNo: [{ required: true, message: '请输入卡起始编号', trigger: 'blur' }],
          totalAmount: [{ required: true, message: '请选择或输入卡面金额', trigger: 'change' }],
          num: [{ required: true, message: '请输入制卡数量', trigger: 'blur' }],
          validYear: [{ required: true, message: '请输入有效年数', trigger: 'blur' }]
        },
        userLoading: false,
        fileList: [],
        exportUrl: '',
        info: '',
        infoType: 'success',
        options: []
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
    },
    rechargeMoneyOptions: {
      get() {
        // console.log('rechargeMoneyOptions', this.$store.state.dict.dictMap)
        return this.$store.state.dict.dictMap
          ? this.$store.state.dict.dictMap['tz_gift_card_total_amount']
          : []
      }
    },
    crudTableOption: {
      get() {
        var res = applyDict(tableOption(this), this.$store.state.dict.dictMap)
        return res
      }
    }
  },
  created() {
    this.onGetStaticData()
    this.onGetGiftCardSetting()
  },
  methods: {
    onGetGiftCardSetting() {
      this.crud.dataListLoading = true
      settingGiftCard({ type: 'giftcard', name: 'GIFG_CARD_SETTING' }).then(({ data }) => {
        if (!data) {
          return
        }
        var res = JSON.parse(data.value)
        if (res) {
          this.giftCardSetting = res.cardDescList
        }
      })
    },
    onCrudBeforeInit() {
      //  增加额外查询参数：
      //  修改默认查询条件参数：this.crud.params
      //  排序：this.crud.sort=['id,desc']
      this.crud.query.giftCardType = 1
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
    },
    bindUserDataFormSubmit(row) {
      bindUserGiftCard({
        giftCardId: this.bindUserDataForm.giftCardId,
        userId: this.bindUserDataForm.model.userId
      }).then(({ data }) => {
        this.$message({
          message: '操作成功',
          type: 'success',
          duration: 1500,
          onClose: () => {
            this.bindUserDataForm.visible = false
            this.onCrudInit()
          }
        })
      })
    },
    changeGiftCardStatusBatch(type) {
      var currParam = this.crud.query
      var self = this
      if ((!currParam.cardNoStart || !currParam.cardNoEnd) && !currParam.cardNo) {
        this.$message({
          message: '批量操作，卡号最小和卡号最大必须填写或者卡号必须填写',
          type: 'error',
          duration: 3500
        })
        return
      }
      this.$confirm('确定批量' + type + '当前查询数据?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          enableBatchGiftCard(
            Object.assign({}, currParam, {
              giftCardType: 1,
              putonStatusUpdate: type == '投放' ? 0 : type == '禁用' ? 1 : 2,
              putonStatus: type == '禁用' ? 2 : 1
            })
          ).then(({ data }) => {
            self.onCrudInit()
            this.$message({
              message: '操作成功',
              type: 'success',
              duration: 1500,
              onClose: () => {}
            })
          })
        })
        .catch(() => {})
    },
    changeGiftCardStatus(row) {
      var self = this
      this.$confirm('确定进行' + (row.putonStatus == '1' ? '禁用' : '启用') + '操作?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          enableGiftCard({
            giftCardId: row.giftCardId,
            putonStatus: row.putonStatus == '1' ? 2 : 1
          }).then(({ data }) => {
            self.onCrudInit()
            this.$message({
              message: '操作成功',
              type: 'success',
              duration: 1500,
              onClose: () => {}
            })
          })
        })
        .catch(() => {})
    },

    // 跳转到详情
    toGiftCardDetail(row) {
      if (this.switchGiftCardTab) {
        this.switchGiftCardTab('useRecord', { refresh: true })
        return
      }
      this.$router.replace({
        path: '/tz/tzGiftCardUseRecord/index',
        params: { giftCardId: row.giftCardId }
      })
    },
    giftCardGroupSetFlagChange(flag) {
      this.giftCardGroupSetFlag = flag
      this.onCrudInit()
    },
    giftCardGroupSetFlagSet() {
      this.giftCardGroupSetFlag = true
      this.giftCardGroupSetParams = { ...this.crud.query }
    },
    giftCardUserInfoSetFlagChange(flag) {
      this.giftCardUserInfoSetFlag = flag
      this.onCrudInit()
    },
    giftCardUserInfoSetFlagSet() {
      this.giftCardUserInfoSetFlag = true
      this.giftCardUserInfoSetParams = { ...this.crud.query }
    },

    onGetStaticData() {
      staticDataGiftCard({
        giftCardType: 1
      })
        .then(({ data }) => {
          var totalAmounts = data.totalAmounts
          totalAmounts = totalAmounts.filter((item) => {
            return (
              item.title.indexOf('制卡') > -1 ||
              item.title.indexOf('出库') > -1 ||
              item.title.indexOf('入库') > -1
            )
          })
          this.dataCardOption.data = totalAmounts.map((item) => {
            if (item.title.indexOf('卡数') > -1) {
              item.icon = 'iconfont iconqia'
            } else {
              item.icon = 'iconfont iconiconmoney'
            }
            return item
          })
          this.dataCardGroupOption.data = data.totalAmountMoneyTypeGroups
        })
        .catch((e) => {
          console.log(e)
        })
    },
    onRowBatchDel(row) {
      if (!this.crud.selection || !this.crud.selection.length) {
        this.$message({
          message: '请先选择一条数据',
          type: 'error',
          duration: 1500
        })
        return
      }
      this.$confirm('确定进行删除操作?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          deleteBatchGiftCard(this.crud.selection.map((item) => item.giftCardId)).then(
            ({ data }) => {
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.onCrudInit()
                }
              })
            }
          )
        })
        .catch(() => {})
    },

    toStoreFormShow() {
      this.$confirm(`确定进行批量【当前查询条件所有数据】入库到库管操作?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.toStoreForm.visible = true
        let queryParams = Object.assign({}, this.crud.query, {
          putonStatus: 0,
          userOptions: null,
          shopOptions: null
        })
        this.toStoreForm.params = queryParams
      })
    },
    doSetStoreManager() {
      if (!this.toStoreForm.storeManagerId) {
        this.$message({
          message: '请先选择库管人员',
          type: 'warning',
          duration: 1500
        })
        return
      }
      doSetStoreManagerGiftCard({
        params: this.toStoreForm.params,
        storeManagerId: this.toStoreForm.storeManagerId
      }).then(() => {
        this.$message({
          message: '操作成功',
          type: 'success',
          duration: 1500,
          onClose: () => {
            this.toStoreForm.visible = false
            this.onCrudInit()
          }
        })
      })
    },
    onImportShow() {
      this.createSupplyForm.visible = true
      this.createSupplyForm.submitting = false
      this.createSupplyForm.model = {
        merchantId: null,
        startNo: null,
        totalAmount: 100,
        num: 10,
        validYear: 3,
        remarks: ''
      }
      this.createSupplyForm.fileList = []
      this.createSupplyForm.info = ''
      let self = this
      listMerchant().then((res) => {
        const list = Array.isArray(res && res.data)
          ? res.data
          : res && res.data && Array.isArray(res.data.data)
          ? res.data.data
          : []
        self.createSupplyForm.options = list
        if (list.length === 1 && !self.createSupplyForm.model.merchantId) {
          self.createSupplyForm.model.merchantId = list[0].id
        }
      })
    },
    onCreateSupplySubmit() {
      this.$refs.createSupplyFormRef.validate((valid) => {
        if (!valid) return
        this.createSupplyForm.submitting = true
        const payload = {
          merchantId: Number(this.createSupplyForm.model.merchantId),
          startNo: Number(this.createSupplyForm.model.startNo),
          totalAmount: Number(this.createSupplyForm.model.totalAmount),
          num: Number(this.createSupplyForm.model.num),
          validYear: Number(this.createSupplyForm.model.validYear),
          remarks: this.createSupplyForm.model.remarks || ''
        }
        addGiftCardCreateSupply(payload)
          .then(() => {
            this.createSupplyForm.submitting = false
            this.$message.success('制卡申请已提交，请前往【制卡申请】审核生成礼品卡')
            this.onImportHide()
          })
          .catch(() => {
            this.createSupplyForm.submitting = false
          })
      })
    },
    onImportHide() {
      this.createSupplyForm.visible = false
      if (this.switchGiftCardTab) {
        this.switchGiftCardTab('supply', { refresh: true })
        return
      }
      this.$router.push({
        path: '/tz/tzGiftCardCreateSupply/index',
        params: { refresh: true }
      })
    },
    onBatchExportQrcodeExcel() {
      let self = this
      this.$confirm('确定进行【批量下载二维码表格】操作?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          var param = { ...this.crud.query }
          qrCodeCreateExcelGiftCard(param)
        })
        .catch(() => {})
    },
    onExport() {
      let self = this
      this.$confirm('确定进行【导出】操作?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          var param = { ...this.crud.query }
          exportDataGiftCard(param)
        })
        .catch(() => {})
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-tz-giftCard {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
