const {_set} = require("../../utils/util");

/**
 * 变量名正则
 */
const variableNameReg = /^([^\x00-\xff]|[a-zA-Z_$])([^\x00-\xff]|[a-zA-Z0-9_$])*$/
module.exports = {
  components: {},
  data() {
    return {
      styles: {
        btnSearch: {
          width: '100%'
        }
      },
      phonHeight: 755,
      phoneWidth: 390,
    }
  },
  onLoad() {
    let res = this.$u.sys()
    this.phonHeight = res.windowHeight
    this.phoneWidth = res.windowWidth
  },
  methods: {

    /**
     * 2022-10-31 重写setData
     * 2023-05-08 增加微信“简易双向绑定”支持
     * 用于转换后的uniapp的项目能直接使用this.setData()函数
     * @param {Object} obj
     * @param {Object} callback
     */
    setData(obj, callback = null) {
      Object.keys(obj).forEach((key) => {
        _set(this, key, obj[key])

        //处理微信“简易双向绑定”
        if (variableNameReg.test(key) && key.endsWith("Clone")) {
          let propName = key.replace(/Clone$/, "")
          if (this.$options && this.$options.propsData[propName]) {
            this.$emit(`update:${propName}`, obj[key])
          }
        }
      })

      this.$forceUpdate();
      if (typeof callback == 'function') this.$nextTick(callback)
    },

    jumpTo(options = {}, params = {}) {
      let self = this
      if (!this.vuex_user || !this.vuex_user.mobile || !this.vuex_token) {
        // 跳转登录
        uni.showModal({
          title: '提示',
          content: '您未登录，是否登录获取更多服务',
          success(res) {
            if (res.confirm) {
              self.$u.route("/pages/register/register");
            } else if (res.cancel) {// console.log('用户点击取消')
            }
          }
        });
        return
      }
      this.$u.route(options, params);
    },

    previewImage(imageUrl) {
      var images = [];
      images.push(imageUrl);
      uni.previewImage({
        current: 0,
        urls: images,
        /*longPressActions: {  //长按保存图片到相册
          itemList: ['保存图片'],
          success: (data)=> {
            uni.saveImageToPhotosAlbum({ //保存图片到相册
              filePath: payUrl,
              success: function () {
                uni.showToast({icon:'success',title:'保存成功'})
              },
              fail: (err) => {
                uni.showToast({icon:'none',title:'保存失败，请重新尝试'})
              }
            });
          },
          fail: (err)=> {
            console.log(err.errMsg);
          }
        }*/
      });
    },
    callPhone(tel) {
      uni.makePhoneCall({
        phoneNumber: tel || 13269351068
      })
    },

  }
};
