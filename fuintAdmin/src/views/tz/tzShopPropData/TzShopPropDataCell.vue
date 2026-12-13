/* * Copyright 2019-2020 YunChaoq */
<template>
  <ContentWrap style="border-radius: 0 0 4px 4px">
    <div class="bg-#d0fae0 text-#0D863C p-4 rounded-t-1">店铺属性内容管理</div>
    <component
      :is="isDialog ? 'el-dialog' : 'div'"
      class="app-container"
      v-model="dialogShow"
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
            @click="jumpTo({ path: '/tz/tz-shop-prop-data-form' })"
            >新增</el-button
          >
        </template>
        <template #search="{ size }"> </template>

        <template #menu-left>
          <div class="flex items-center">
            <b class="lh-40px mr-2.5">店铺属性内容</b>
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
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.isSys != '1'"
            @click.stop="toUpdateStatusNoConfirm(row, 'isSys', '1')"
            >系统内置-是
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.isSys != '0'"
            @click.stop="toUpdateStatusNoConfirm(row, 'isSys', '0')"
            >系统内置-否
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.adFlag != 0"
            @click.stop="toUpdateStatusNoConfirm(row, 'adFlag', 0)"
            >是否开启广告-不启用
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.adFlag != 1"
            @click.stop="toUpdateStatusNoConfirm(row, 'adFlag', 1)"
            >是否开启广告-启用
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.indexShow != 0"
            @click.stop="toUpdateStatusNoConfirm(row, 'indexShow', 0)"
            >首页显示-不显示
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.indexShow != 1"
            @click.stop="toUpdateStatusNoConfirm(row, 'indexShow', 1)"
            >首页显示-显示
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.status != '0'"
            @click.stop="toUpdateStatusNoConfirm(row, 'status', '0')"
            >状态-正常
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.status != '1'"
            @click.stop="toUpdateStatusNoConfirm(row, 'status', '1')"
            >状态-删除
          </el-button>
          <el-button
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            v-if="row.status != '2'"
            @click.stop="toUpdateStatusNoConfirm(row, 'status', '2')"
            >状态-停用
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-view"
            plain
            text
            @click="
              jumpTo({ path: '/tz-tzShopPropData/view/' + row.fid, query: { name: row.name } })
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
              jumpTo({ path: '/tz-tzShopPropData/form/' + row.fid, query: { name: row.name } })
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
        <template #propType-search="{ disabled, size }">
          <tz-shop-prop-type-search v-model="crud.query.propType" placeholder="请选择编号" />
        </template>
        <!--   不需要设置其他   表格展示-->
        <template #propType="scope">
          {{ scope.row.propType ? scope.row.propType.id : '' }}
        </template>
        <template #description="scope">
          <div v-html="scope.row.description"></div>
        </template>
        <!-- 需要设置  formslot=true    表单-->
        <template #propType-form="scope">
          <tz-shop-prop-type-search
            v-model="crud.form.propType"
            :disabled="scope.disabled"
            placeholder="请选择编号"
          />
        </template>
        <template #description-form="scope">
          <Editor v-model="crud.form.description" height="150px" />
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
import { tableOption } from '@/crud/tz/tzShopPropData-cell'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import TzShopPropTypeSearch from '@/components/tz-shop-prop-type-search'

import api from '@/api/tz/tzShopPropData'

export default {
  name: 'TzShopPropDataCell',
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
<style lang="scss">
.mod-tz-shopPropData {
}
</style>
