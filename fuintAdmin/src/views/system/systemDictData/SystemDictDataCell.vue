/* * Copyright 2019-2020 YunChaoq */
<template>
  <ContentWrap style="border-radius: 0 0 4px 4px">
    <div class="bg-#d0fae0 text-#0D863C p-4 rounded-t-1">字典数据管理</div>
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
            @click="jumpTo({ path: '/system-systemDictData/form/' })"
            >新增</el-button
          >
        </template>
        <template #search="{ size }"></template>

        <template #menu-left>
          <div class="flex items-center">
            <b class="lh-40px mr-2.5">字典数据</b>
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
            v-if="row.treeLeaf != '1'"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'treeLeaf', '1')"
            >是否最末级-是
          </el-button>
          <el-button
            v-if="row.treeLeaf != '0'"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'treeLeaf', '0')"
            >是否最末级-否
          </el-button>
          <el-button
            v-if="row.status != 0"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'status', 0)"
            >状态-正常
          </el-button>
          <el-button
            v-if="row.status != 1"
            icon="el-icon-check"
            :size="size"
            :type="type"
            plain
            text
            @click.stop="toUpdateStatusNoConfirm(row, 'status', 1)"
            >状态-停用
          </el-button>
          <el-button
            :size="size"
            :type="type"
            icon="el-icon-view"
            plain
            text
            @click="
              jumpTo({ path: '/system-systemDictData/view/' + row.fid, query: { name: row.name } })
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
              jumpTo({ path: '/system-systemDictData/form/' + row.fid, query: { name: row.name } })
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
        <template #dictType-search="{ disabled, size }">
          <system-dict-type-search v-model="crud.query.dictType" placeholder="请选择字典名称" />
        </template>
        <!--   不需要设置其他   表格展示-->
        <template #dictType="scope">
          {{ scope.row.dictType ? scope.row.dictType.name : '' }}
        </template>
        <!-- 需要设置  formslot=true    表单-->
        <template #dictType-form="scope">
          <system-dict-type-search
            v-model="crud.form.dictType"
            :disabled="scope.disabled"
            placeholder="请选择字典名称"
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
import { tableOption } from '@/crud/system/systemDictData-cell'
import { checkPermission } from '@/utils/permission'
import avueMixins from '@/mixins/avue'
import SystemDictTypeSearch from '@/components/system-dict-type-search'

import api from '@/api/system/systemDictData'

export default {
  name: 'SystemDictDataCell',
  components: {
    SystemDictTypeSearch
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
          listBtn: checkPermission('system:dict-data:query'),
          delBtn: checkPermission('system:dict-data:delete'),
          addBtn: checkPermission('system:dict-data:create'),
          editBtn: checkPermission('system:dict-data:update')
        },
        title: '字典数据',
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
      this.$confirm('确定修改当前字典数据-' + fieldName + '：' + label, '确认', {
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
.mod-system-dictData {
}
</style>
