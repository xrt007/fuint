/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-giftCard"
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
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:setzhuanyong')"
          @click.stop="handleSetZhuanyongFlagShow(0)"
          >批量设置为专用
        </el-button>
        <el-button
          type="primary"
          icon="el-icon-edit"
          size="small"
          plain
          v-if="isAuth('platform:giftCard:setzhuanyong')"
          @click.stop="handleSetZhuanyongFlagShow(1)"
          >批量设置为非专用
        </el-button>
      </template>
      <template #menuRight>
        <!--        <el-button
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
        </el-button>-->
      </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, index, type, size }">
        <!--        <el-button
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
        </el-button>-->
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

    <gift-card-work-flow-submit
      v-if="giftCardWorkFlow.show"
      :params="giftCardWorkFlow.params"
      @change="(flag) => (giftCardWorkFlow.show = flag)"
    />
  </component>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCardWorkFlowCreate'
import api, {
  bindUserGiftCard,
  deleteBatchGiftCard,
  enableBatchGiftCard,
  enableGiftCard,
  exportDataGiftCard,
  qrCodeCreateExcelGiftCard,
  settingGiftCard,
  staticDataGiftCard
} from '@/api/tz/tzGiftCard'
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
import GiftCardWorkFlowSubmit from '../../components/gift-card-work-flow-submit/index.vue'
import { submitTzGiftCardWorkFlow } from '../../../api/tz/tzGiftCardWorkFlow'
export default {
  components: {
    GiftCardWorkFlowSubmit,
    GiftCardUserInfoSet,
    GiftCardGroupSet,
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
    }
  },
  data() {
    return {
      crud: {
        permission: {
          listBtn: checkPermission('tz:giftCard:query'),
          delBtn: false, //checkPermission('tz:giftCard:delete'),
          addBtn: false, // checkPermission('tz:giftCard:create'),
          editBtn: false //checkPermission('tz:giftCard:update')
        },
        title: '礼品卡',
        importDataForm: {
          url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl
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
      loadFlag: false,
      giftCardGroupSetFlag: false,
      giftCardGroupSetParams: false,
      giftCardUserInfoSetFlag: false,
      giftCardUserInfoSetParams: false,
      dataCardOption: {
        span: 4,
        decimals: 2,
        data: []
      },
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
        model: {
          mechantId: null
        },
        userLoading: false,
        fileList: [],
        exportUrl: '',
        info: '',
        infoType: 'success',
        options: []
      },
      giftCardWorkFlow: {
        show: false,
        params: {}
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
        // console.log('giftCard.vue tableOption', this.$store.state.dict.dictMap)
        var res = applyDict(tableOption(this), this.$store.state.dict.dictMap)
        res.column.forEach((item) => {
          if (item.prop == 'putonStatus') {
            item.dicData = item.dicData
              .filter((it) => it.value != -1 && it.value != 0 && it.value != 6 && it.value != 9)
              .concat()
          }
        })
        return res
      }
    }
  },
  created() {},
  methods: {
    onCrudSearchChange(params, done) {
      done()
      if (
        !this.crud.query.cardNoStart &&
        !this.crud.query.cardNoEnd &&
        !this.crud.query.merchantNo
      ) {
        this.$message.error('请至少输入一个查询条件')
        this.loadFlag = false
        return
      } else {
        this.loadFlag = true
      }
      this.$nextTick(function () {
        this.onCrudInit()
      })
    },
    onCrudBeforeInit() {
      //  增加额外查询参数：
      //  修改默认查询条件参数：this.crud.params
      //  排序：this.crud.sort=['id,desc']
      this.crud.query.giftCardType = 1
      return this.loadFlag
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
    handleSetZhuanyongFlagShow(type) {
      let self = this
      if (
        !this.crud.query.cardNoStart &&
        !this.crud.query.cardNoEnd &&
        !this.crud.query.merchantNo
      ) {
        this.$message.error('请至少输入一个查询条件')
        return
      }
      const flag_desc = type ? '非专用' : '专用'
      this.$confirm(`确定进行批量【当前查询条件所有数据】设置【${flag_desc}】操作?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          let params = {
            cardNoStart: this.crud.query.cardNoStart,
            cardNoEnd: this.crud.query.cardNoEnd,
            merchantNo: this.crud.query.merchantNo,
            zhuanyongFlag: type ? 0 : 1,
            type
          }
          if (type == 0) {
            // 专用
            this.giftCardWorkFlow.show = true
            this.giftCardWorkFlow.params = params
          } else {
            // 非专用
            submitTzGiftCardWorkFlow({
              params,
              type: params.type,
              name: '设置非专用'
            })
              .then((data) => {
                this.$message({
                  message: '操作成功',
                  type: 'success',
                  duration: 1500
                })
                self.$router.push({
                  path: '/tz/tzGiftCardWorkFlow/index',
                  params: {
                    refresh: true
                  }
                })
              })
              .catch((e) => {})
          }
        })
        .catch((e) => {
          console.log(e)
        })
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
