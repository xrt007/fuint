import { downloadArraybufferFile, downloadFile } from '@/utils/index'
import { checkPermi } from '@/utils/permission'
import { getAccessTokenBear } from '@/utils/auth'
import { applyDict } from '@/utils'

const checkPermission = checkPermi
export default {
  props: {
    value: null,
    isDialog: false
  },
  data() {
    return {
      dataCardOption: {
        span: 4,
        data: []
      },
      dataCardGroupOption: {
        span: 4,
        data: []
      },
      crud: {
        permission: {
          delBtn: true,
          addBtn: true,
          editBtn: true
        },
        // 表格数据
        data: [],
        // 排序规则，默认 id 降序， 支持多字段排序 ['id,desc', 'createTime,asc']
        sort: ['id,desc'],
        page: {
          total: 0, // 总页数
          currentPage: 1, // 当前页数
          pageSize: 10 // 每页显示多少条
        },
        // 请求数据的url
        url: '',
        // 查询数据的参数
        params: {},
        // 待查询的对象
        query: {},
        // 查询数据的中间对象存储
        searchData: {
          userIdObjName: null
        },
        // 等待时间
        time: 50,
        // 是否为新增类型的表单
        isAdd: false,
        // 导出的 Loading
        downloadLoading: false,
        // 表格 Loading 属性
        loading: true,
        // 删除 Loading 属性
        delLoading: false,
        delAllLoading: false,
        // 弹窗属性
        dialog: false,
        // Form 表单 新增编辑
        form: {},
        // 标题
        title: '',
        // 多选内容
        selection: [],
        importDataForm: {
          url: '',
          visible: false,
          model: {},
          fileList: [],
          headers: {
            Authorization: getAccessTokenBear()
          },
          info: '',
          infoType: 'success'
        },
        apiMethod: {},
        tableOption: null,
        tableOptionExtra: {},
        tableOptionDialog: {
          menu: false,
          columnBtn: false,
          refreshBtn: false,
          searchBtn: true,
          searchMenuSpan: 8,
          stripe: false,
          highlightCurrentRow: true,
          selection: false,
          permission: {
            listBtn: false,
            delBtn: false,
            addBtn: false,
            editBtn: false
          }
        }
      }
    }
  },
  computed: {
    crudTableOption: {
      get() {
        // 字典处理相关
        var res = applyDict(this.crud.tableOption(this, {}), this.$store.state.dict.dictDatas)
        res = Object.assign({}, res, this.crud.tableOptionExtra)
        if (this.isDialog) {
          Object.assign(res, this.crud.tableOptionDialog)
        }
        this.onCrudChangeTableOption(res)
        return res
      }
    }
  },
  methods: {
    downloadFile,
    downloadArraybufferFile,
    checkPermi,
    checkPermission,
    onCrudBeforeInit() {
      return true
    },
    onCrudInitAfterDataProcess(data) {
      return data
    },
    onCrudInit() {
      if (!this.onCrudBeforeInit()) {
        this.crud.loading = false
        return
      }
      this.crud.loading = true
      // 请求数据
      this.crud.apiMethod
        .page(this.getCrudQueryParam())
        .then((data) => {
          this.crud.page.total = data.data.total
          this.crud.data = this.onCrudInitAfterDataProcess(data.data.list)
          // time 毫秒后显示表格
          setTimeout(() => {
            this.crud.loading = false
          }, this.time)
        })
        .catch((err) => {
          console.log('onCrudInit', err)
          this.crud.loading = false
        })
    },
    onCrudChangeTableOption: function (config) {
      // 这里预留可以处理初始化option的更改
    },
    onCrudSortChange: function (sorts) {
      console.log('onCrudSortChange', sorts)
    },
    getCrudQueryParam: function () {
      return {
        pageNo: this.crud.page.currentPage,
        pageSize: this.crud.page.pageSize,
        // sort: this.crud.sort,
        ...this.crud.query,
        ...this.crud.params
      }
    },
    // 多选变化
    onCrudSelectionChange(val) {
      this.crud.selection = val
    },
    // 清空自定义数据
    onCrudSearchReset() {
      this.crud.searchData.userIdObjName = ''
    },
    // 查询点击的时候
    onCrudSearchChange(params, done) {
      done()
      this.$nextTick(function () {
        this.onCrudInit()
      })
    },
    /**
     * 刷新回调
     */
    onCrudRefreshChange() {
      this.onCrudInit()
    },
    /**
     * 通用的编辑方法
     */
    async onCrudFormUpdateEvent(row, index, done, loading) {
      const form = await this.onCrudBeforeFormEditEvent(row, index)
      if (!form) {
        loading()
        return
      }
      this.$confirm('确定保存吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          this.crud.apiMethod
            .edit(form)
            .then((data) => {
              this.onCrudEditSuccessNotify(form, data)
              this.onCrudAfterEditMethod(form, data)
              done()
              this.onCrudInit()
            })
            .catch(() => {
              loading()
              this.onCrudAfterEditErrorMethod(row)
            })
        })
        .catch(() => {
          loading()
        })
    },
    /**
     * 通用的新增方法
     */
    async onCrudFormSaveEvent(row, done, loading) {
      const form = await this.onCrudBeforeFormSaveEvent(row)
      if (!form) {
        return
      }
      this.$confirm('确定保存吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          this.crud.apiMethod
            .add(form)
            .then((data) => {
              this.onCrudAddSuccessNotify(form, data)
              this.onCrudAfterAddMethod(form, data)
              done()
              this.onCrudInit()
            })
            .catch(() => {
              this.onCrudAfterAddErrorMethod(row)
              loading()
            })
        })
        .catch(() => {
          loading()
        })
    },
    onCrudAddSuccessNotify(row, res) {
      this.$notify({
        title: res.msg ? res.msg : '新增成功',
        type: 'success',
        duration: 2500
      })
    },
    onCrudEditSuccessNotify(row, res) {
      this.$notify({
        title: res.msg ? res.msg : '编辑成功',
        type: 'success',
        duration: 2500
      })
    },
    onCrudDelSuccessNotify(row, res) {
      this.$notify({
        title: res.msg ? res.msg : '删除成功',
        type: 'success',
        duration: 2500
      })
    },
    notify(title, type) {
      this.$notify({
        title: title,
        type: type,
        duration: 2500
      })
    },
    /**
     * 删除前可以调用 onCrudBeforeDelMethod 做一些操作
     */
    onCrudBeforeDelMethod(row) {
      return true
    },
    /**
     * 通用的删除
     */
    onCrudRowDel(row) {
      if (!this.onCrudBeforeDelMethod(row)) {
        return
      }
      this.$confirm('确定删除当前数据吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.crud.apiMethod
          .del([row[this.crudTableOption.rowKey]])
          .then((res) => {
            this.onCrudDelSuccessNotify(row, res)
            this.onCrudAfterDelMethod(row, res)
            this.onCrudInit()
          })
          .catch(() => {})
      })
    },
    onCrudAfterDelMethod(row, res) {},
    /**
     * 多选删除前
     */
    onCrudBeforeDelAllMethod() {
      return true
    },
    /**
     * 多选删除
     */
    onCrudDelAllMethod() {
      if (!this.onCrudBeforeDelAllMethod()) {
        return
      }
      this.$confirm('确定删除选中的数据吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.crud.delAllLoading = true
        const data = this.crud.selection
        const ids = []
        for (let i = 0; i < data.length; i++) {
          ids.push(data[i][this.crudTableOption.rowKey])
        }
        this.crud.apiMethod
          .del(ids)
          .then(() => {
            this.crud.delAllLoading = false
            this.onCrudInit()
            this.onCrudDelSuccessNotify()
          })
          .catch(() => {
            this.crud.delAllLoading = false
          })
      })
    },
    /**
     * 新增后可以调用该方法
     */
    onCrudAfterAddMethod(row, res) {},
    /**
     * 新增失败后调用该方法
     */
    onCrudAfterAddErrorMethod(row) {},
    /**
     * 编辑后可以调用该方法
     */
    onCrudAfterEditMethod(row, res) {},
    onCrudAfterEditErrorMethod(row) {
      this.notify('编辑出错了，请稍候再试吧')
    },
    /**
     * 提交前可以调用该方法
     */
    async onCrudBeforeFormSaveEvent(row) {
      return row
    },
    async onCrudBeforeFormEditEvent(row, index) {
      return row
    },

    /**
     * 通用导出
     */
    onCrudExport() {
      this.onCrudBeforeInit()
      this.crud.downloadLoading = true
      this.crud.apiMethod
        .download(this.crud.params)
        .then((res) => {
          this.crud.downloadLoading = false
          this.downloadArraybufferFile(
            res,
            this.crud.title + '导出数据-' + this.parseTime(new Date()) + '.xlsx'
          )
        })
        .catch(() => {
          this.crud.downloadLoading = false
        })
    },
    // 导入
    onCrudImportShow(params) {
      this.crud.importDataForm.visible = true
    },
    onCrudImportDataExceed(files, fileList) {
      if (files.length > 2) {
        this.$message.warning('当前限制选择 1 个文件')
        return
      }
      this.crud.importDataForm.fileList = []
    },
    onCrudImportDataError(err, files, fileList) {
      if (err) {
        this.crud.importDataForm.info = err
        this.crud.importDataForm.infoType = 'error'
      }
    },
    onCrudImportDataSuccess(response, files, fileList) {
      this.$nextTick(function () {
        if (response && response.code != 0) {
          this.crud.importDataForm.infoType = 'error'
          this.crud.importDataForm.info = response.msg ? response.msg : '导入失败'
        } else {
          this.crud.importDataForm.infoType = 'success'
          this.crud.importDataForm.info = response.msg ? response.msg : '导入成功'
        }
      })
    },
    onCrudImportTemplate() {
      this.crud.apiMethod
        .importTemplate(this.crud.params)
        .then((res) => {
          this.downloadArraybufferFile(res, this.crud.title + '导出数据模板.xlsx')
        })
        .catch(() => {})
    },
    // 行点选
    onCrudRowClick(val) {
      if (!this.isDialog) {
        this.$emit('change', val)
        this.$emit('onSelect', val)
      }
    },

    onCrudImportDialogCLose() {
      this.crud.importDataForm.visible = false
      this.crud.importDataForm.info = ''
      this.crud.importDataForm.fileList = []
      this.onCrudInit()
    }
  }
}
