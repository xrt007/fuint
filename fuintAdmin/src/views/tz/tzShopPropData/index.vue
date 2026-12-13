/* * Copyright 2019-2020 YunChaoq */
<template>
  <component
    :is="isDialog ? 'el-dialog' : 'div'"
    class="app-container mod-tz-shopPropData"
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
        <el-button
          v-if="checkPermission('tz:shopPropData:create')"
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
        </el-button>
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

      <template #menuLeft> </template>
      <template #menuRight> </template>
      <!-- 自定义行菜单按钮-->
      <template #menu="{ row, type, size }">
        <el-button
          v-if="row.isSys != '1'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '系统内置', 'isSys', '1', '是')"
          >系统内置-是
        </el-button>
        <el-button
          v-if="row.isSys != '0'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '系统内置', 'isSys', '0', '否')"
          >系统内置-否
        </el-button>
        <el-button
          v-if="row.adFlag != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '是否开启广告', 'adFlag', 0, '不启用')"
          >是否开启广告-不启用
        </el-button>
        <el-button
          v-if="row.adFlag != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '是否开启广告', 'adFlag', 1, '启用')"
          >是否开启广告-启用
        </el-button>
        <el-button
          v-if="row.indexShow != 0"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '首页显示', 'indexShow', 0, '不显示')"
          >首页显示-不显示
        </el-button>
        <el-button
          v-if="row.indexShow != 1"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '首页显示', 'indexShow', 1, '显示')"
          >首页显示-显示
        </el-button>
        <el-button
          v-if="row.status != '0'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', '0', '正常')"
          >状态-正常
        </el-button>
        <el-button
          v-if="row.status != '1'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', '1', '删除')"
          >状态-删除
        </el-button>
        <el-button
          v-if="row.status != '2'"
          icon="el-icon-check"
          :size="size"
          :type="type"
          @click.stop="toUpdateStatus(row, '状态', 'status', '2', '停用')"
          >状态-停用
        </el-button>
      </template>
      <!--   需要设置 searchslot=true   搜索-->
      <template #propTypeSearch="{ disabled, size }">
        <tz-shop-prop-type-search v-model="crud.query.propType" placeholder="请输入编号" />
      </template>
      <!--   不需要设置其他   表格展示-->
      <template #propType="scope">
        {{ scope.row.propType ? scope.row.propType.id : '' }}
      </template>
      <template #description="scope">
        <div v-html="scope.row.description"></div>
      </template>
      <!-- 需要设置  formslot=true    表单-->
      <template #propTypeForm="scope">
        <tz-shop-prop-type-search
          v-model="crud.form.propType"
          :disabled="scope.disabled"
          placeholder="请输入编号"
        />
      </template>
      <template #descriptionForm="scope">
        <Editor v-model="crud.form.description" height="150px" />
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
import { tableOption } from '@/crud/tz/tzShopPropData'
import api from '@/api/tz/tzShopPropData'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import TzShopPropTypeSearch from '@/components/tz-shop-prop-type-search'
export default {
  components: {
    TzShopPropTypeSearch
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
          listBtn: checkPermission('tz:shopPropData:query'),
          delBtn: checkPermission('tz:shopPropData:delete'),
          addBtn: checkPermission('tz:shopPropData:create'),
          editBtn: checkPermission('tz:shopPropData:update')
        },
        title: '店铺属性内容',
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
      this.$confirm('确定修改当前店铺属性内容-' + fieldName + '：' + label, '确认', {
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
<style lang="scss" scoped>
.mod-tz-shopPropData {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
