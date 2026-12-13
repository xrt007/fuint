/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-giftCardWorkFlow"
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
          v-if="checkPermission('tz:giftCardWorkFlow:create')"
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
      <template #menuRight></template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, type, size }">
        <!--        <el-button
          v-if="row.type != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 0, '设置专用')"
          >类型-设置专用
        </el-button>
        <el-button
          v-if="row.type != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '类型', 'type', 1, '设置非专用')"
          >类型-设置非专用
        </el-button>
        <el-button
          v-if="row.status != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 0, '待审核')"
          >状态-待审核
        </el-button>
        <el-button
          v-if="row.status != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 1, '审核通过')"
          >状态-审核通过
        </el-button>
        <el-button
          v-if="row.status != 2"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', 2, '审核拒绝')"
          >状态-审核拒绝
        </el-button>-->
        <!--        <el-button
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click="$refs.crud.rowView(row, index)"
          >详情</el-button
        >-->
        <el-button
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click="handleToShenhe(row, index)"
          v-if="currentUserInfo.roleGiftCardManager && row.status == 0"
          >审核</el-button
        >
      </template>
      <!--   需要设置 searchslot=true   搜索-->
      <template #merchantIdSearch="{ disabled, size }">
        <mt-merchant-search v-model="crud.query.merchantId" placeholder="请选择商户" />
      </template>
      <template #groupIdSearch="{ disabled, size }">
        <tz-gift-card-group-search v-model="crud.query.groupId" placeholder="请选择分组" />
      </template>
      <!--   不需要设置其他   表格展示-->
      <template #merchantId="scope">
        {{ scope.row.merchant ? scope.row.merchant.name : '' }}
      </template>
      <template slot-scope="scope" slot="shopIds">
        <el-tag v-for="(it, idx) in scope.row.shopList" :key="idx">{{ it.name }}</el-tag>
      </template>
      <template slot-scope="scope" slot="giftCardIds">
        <el-tag v-for="(it, idx) in scope.row.giftCardList" :key="idx">{{ it.cardNo }}</el-tag>
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #merchantIdForm="scope">
        <mt-merchant-search
          v-model="crud.form.merchantId"
          :disabled="scope.disabled"
          placeholder="请输入自增ID"
        />
      </template>
      <template #groupIdForm="{ disabled, size }">
        <tz-gift-card-group-search
          v-model="crud.form.groupId"
          placeholder="请选择分组"
          @change="handleGroupIdChange"
        />
      </template>
      <template slot-scope="scope" slot="shopIdsForm">
        <!--        <el-button type="primary" @click="handleToAddShop">新增店铺</el-button>-->
        <!--        <el-tag v-for="(it, idx) in scope.row.shopList" :key="idx" :closable="true" @close="handleRemoveShop">{{it.shopName}}</el-tag>-->
        <mt-store-search v-model="crud.form.shopIdList" :multiple="true" />
      </template>
      <template slot-scope="scope" slot="giftCardIdsForm">
        <!--        <el-button type="primary" @click="handleToAddGiftCard">新增礼品卡</el-button>-->
        <!--        <el-tag v-for="(it, idx) in scope.row.giftCardList" :key="idx" :closable="true" @close="handleRemoveGiftCard">{{it.cardNo}}</el-tag>-->
        <tz-gift-card-search v-model="crud.form.giftCardIdList" :multiple="true" />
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

    <el-dialog
      :title="'审核'"
      :width="'30%'"
      :close-on-click-modal="false"
      :visible.sync="shenheData.visible"
    >
      <el-form
        :model="shenheData.form"
        :rules="shenheData.rules"
        ref="bindUserDataForm"
        label-width="120px"
      >
        <el-col :md="24" :xs="24">
          <el-form-item label="意见">
            <el-input v-model="shenheData.form.shenheRemarks" />
          </el-form-item>
        </el-col>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="handleSubmitShenhe(true)">同意</el-button>
        <el-button @click="handleSubmitShenhe(false)">驳回</el-button>
        <el-button @click="shenheData.visible = false">关闭</el-button>
      </span>
    </el-dialog>
  </component>
</template>
<script>
import { tableOption } from '@/crud/tz/tzGiftCardWorkFlow'
import api from '@/api/tz/tzGiftCardWorkFlow'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import MtMerchantSearch from '@/components/mt-merchant-search'
import TzGiftCardGroupSearch from '../../../components/tz-gift-card-group-search/index.vue'
import { submitShenheTzGiftCardWorkFlow } from '../../../api/tz/tzGiftCardWorkFlow'
import MtStoreSearch from '../../../components/mt-store-search/index.vue'
import TzGiftCardSearch from '../../../components/tz-gift-card-search/index.vue'
export default {
  components: {
    TzGiftCardSearch,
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
      crud: {
        permission: {
          listBtn: checkPermission('tz:giftCardWorkFlow:query'),
          delBtn: false, //checkPermission('tz:giftCardWorkFlow:delete'),
          addBtn: false, //checkPermission('tz:giftCardWorkFlow:create'),
          editBtn: false //checkPermission('tz:giftCardWorkFlow:update')
        },
        title: '专用卡管理',
        importDataForm: {
          url: process.env.VUE_APP_SERVER_URL + api.url.importDataUrl
        },
        apiMethod: api,
        tableOption: tableOption
      },
      shenheData: {
        visible: false,
        form: {
          giftCardId: '',
          shenheRemarks: ''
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
    //  this.onGetStaticData()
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
        this.dataCardOption.data = []
        this.dataCardGroupOption.data = []
      })
    },

    onCrudInitAfterDataProcess(data) {
      return data
        ? data.map((row) => {
            var sum = 0
            if (row.giftCardList) {
              row.giftCardList.map((it) => (sum += it.totalAmount))
            }
            return {
              ...row,
              cardNum: row.giftCardIdList ? row.giftCardIdList.length : 0,
              cardMoney: sum
            }
          })
        : []
    },
    toUpdateStatus(item, fieldName, field, status, label) {
      let self = this
      this.$confirm('确定修改当前专用卡管理-' + fieldName + '：' + label, '确认', {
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

    handleToShenhe(row) {
      this.shenheData.visible = true
      this.shenheData.form.id = row.id
      this.shenheData.form.shenheRemarks = ''
    },
    handleSubmitShenhe(flag) {
      let self = this
      submitShenheTzGiftCardWorkFlow({
        id: this.shenheData.form.id,
        shenheRemarks: this.shenheData.form.shenheRemarks,
        status: flag ? 1 : 2
      })
        .then((data) => {
          self.shenheData.visible = false
          self.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              self.onCrudInit()
            }
          })
        })
        .catch(() => {})
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-tz-giftCardWorkFlow {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
