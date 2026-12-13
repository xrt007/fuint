/**
 * 文档: https://www.quanzhan.co/luch-request/
 * github: https://github.com/lei-mu/luch-request
 * 请求封装
 */
import Request from '../../uni_modules/luch-request/src/lib/luch-request.js';
import guid from '../../uni_modules/vk-uview-ui/libs/function/guid';
import config, {requestConfig, apiUrl} from '@/config';
import store from '@/store';
import { isWechat } from '../app';
import storage from '@/utils/storage'
import { ACCESS_TOKEN, USER_ID } from '@/store/mutation-types'
const merchantNo = config.merchantNo;

const http = new Request();
const timer = new Map(); // 存储loading的定时器
http.setConfig(config => {
  /* 设置全局配置 */
  Object.assign(config, {
    method: 'POST',
    dataType: 'json',
    header: {
      'content-type': 'application/json;charset=utf-8'
    },
    custom: {
      cancelFlag: false
    },
    // #ifndef MP-ALIPAY || APP-PLUS
    responseType: 'text',
    // #endif
    // #ifdef H5 || APP-PLUS || MP-ALIPAY || MP-WEIXIN
    timeout: 60000,
    // #endif
    // #ifdef APP-PLUS
    sslVerify: true,
    // #endif
    // #ifdef H5
    // 跨域请求时是否携带凭证（cookies）仅H5支持（HBuilderX 2.6.15+）
    withCredentials: false,
    // #endif
    // #ifdef APP-PLUS
    firstIpv4: false, // DNS解析时优先使用ipv4 仅 App-Android 支持 (HBuilderX 2.8.0+)
    // #endif
  })
  config.baseURL = apiUrl; /* 根域名不同 */

  config.header = {
    ...config.header
  };
  // 注：如果局部custom与全局custom有同名属性，则后面的属性会覆盖前面的属性，相当于Object.assign(全局，局部)
  config.custom = {
    ...requestConfig,
    guid: '' // 指定定时器的唯一性
  };
  return config;
});

http.interceptors.request.use(
  config => {
    /* 请求之前拦截器。可以使用async await 做异步操作 */
    config.method = (config.method || 'POST').toUpperCase()
    let globalData = getApp().globalData;
    console.log('request url', config.url, globalData.isLanding)
    // 请求前加入当前终端
    config.header['platform'] = store.getters.platform ? String(store.getters.platform) : ''
    // 商户号
    config.header['merchantNo'] = uni.getStorageSync("merchantNo") ? uni.getStorageSync("merchantNo") : merchantNo;
    // 店铺ID
    config.header['storeId'] = uni.getStorageSync("storeId") ? uni.getStorageSync("storeId") : 0;
    config.header['latitude'] = uni.getStorageSync("latitude") ? uni.getStorageSync("latitude") : '';
    config.header['longitude'] = uni.getStorageSync("longitude") ? uni.getStorageSync("longitude") : '';
    config.header['isWechat'] = isWechat() ? 'Y' : 'N';
    if (globalData.isLanding) {
      if (config.url !== 'clientApi/sign/mpWxLogin') {
        // globalData.requestQueue.push(config);
        return new Promise((resolve, reject) => {
          var tmpInterval = setInterval(function () {
            globalData = getApp().globalData;
            // console.log('request url1', config.url, globalData.isLanding)
            if (!globalData.isLanding) {
              let token = storage.get(ACCESS_TOKEN, '');
              // console.log('request url2', config.url, token)
              if (token) {
                config.header['Access-Token'] = token
              }
              clearInterval(tmpInterval)
              resolve(config)
            }
          }, 200);
        })
      }
    } else {
      // 请求前加入Token
      config.header['Access-Token'] = storage.get(ACCESS_TOKEN, '')
    }
    /* if (!token) {
        // 如果token不存在，return Promise.reject(config) 会取消本次请求
        return Promise.reject(config);
    } */

    // 是否显示loading
    const {showLoading, loadingText, loadingMask, loadingTime} = config.custom;
    if (showLoading) {
      const timeGuid = guid();
      config.custom.guid = timeGuid;
      timer.set(
        timeGuid,
        setTimeout(() => {
          timer.size === 1 &&
          uni.showLoading({
            title: loadingText,
            mask: loadingMask
          });
        }, loadingTime)
      );
    }

    return config;
  },
  config => {
    // console.log('request error: ', config) // for debug
    return Promise.reject(config);
  }
);

http.interceptors.response.use(
  async response => {
    // console.log("response: ", response)
    /* 请求之后拦截器。可以使用async await 做异步操作  */
    clearTimer(response.config.custom?.guid);
    // let res = response.config.custom && response.config.custom.originalData ? response.data : response;

// console.log("接口请求数据", {
    //   url: res.url,
    //   resolve: response,
    //   header: res.header,
    //   data: res.data,
    //   method: res.method,
    // })

    if (!response.statusCode || response.statusCode != 200) {
      // 返回错误的结果(catch接受数据)
      return Promise.reject({
        statusCode: response.statusCode,
        // errMsg: "数据工厂验证不通过"
        errMsg: 'http状态码错误'
      })
    }

    let httpData = response.data
    if (typeof httpData == "string") {
      try {
        httpData = JSON.parse(httpData)
      } catch {
        httpData = false
      }
    }
    if (httpData === false || typeof httpData !== 'object') {
      // 返回错误的结果(catch接受数据)
      return Promise.reject({
        statusCode: response.statusCode,
        errMsg: "返回数据验证不通过"
      })
    }

    /*********以下只是模板(及共参考)，需要开发者根据各自的接口返回类型修改*********/
    // 判断数据是否请求成功
    // result.code [ 200正常 5000有错误 1001未登录 4003没有权限访问 ]
    // 判断是否需要登录
    if (httpData.code == 1001) {
      // 1001也有可能是后端登录态到期, 所以要清空本地的登录状态
      store.dispatch('Logout')
      // 弹窗告诉用户去登录
      if (loginPopupNum <= 0) {
        loginPopupNum++
        uni.showModal({
          title: '温馨提示',
          content: '此时此刻需要您登录喔~',
          confirmText: "去登录",
          cancelText: "再逛会",
          success: res => {
            loginPopupNum--
            if (res.confirm) {
              uni.navigateTo({
                url: "/pages/login/index"
              })
            }
          }
        })
      }
      // 返回错误的结果(catch接受数据)
      return Promise.reject({
        statusCode: 0,
        errMsg: httpData.message,
        result: httpData
      })
    }
    // 其他错误提示
    else if (httpData.status == 5000) {
      if (res.isPrompt) {
        setTimeout(() => {
          uni.showToast({
            title: httpData.message,
            icon: "none",
            duration: 2500
          }, 10)
        })
      }
      // 返回错误的结果(catch接受数据)
      return Promise.reject({
        statusCode: 0,
        errMsg: httpData.message,
        result: httpData
      })
    } else {
      // 返回正确的结果(then接受数据)
      return Promise.resolve(httpData)
    }


  },
  error => {
    // 请求错误做点什么。可以使用async await 做异步操作
    console.log("error.response: ", error)
    // error.config.custom && clearTimer(error.config.custom.guid);
    let code = 0
    // if (error.config.custom && error.config.custom.cancelFlag) {
    //   return
    // }
    // let vuex_user = store.state.vuex_user;
    // let vuex_token = store.state.vuex_token;
    // if (!vuex_user || !vuex_user.name || !vuex_token) {
    //   uni.showToast({
    //     icon: "none",
    //     title: '会话失效，重新登录'
    //   });
    //   store.commit('$uStore', {
    //     name: 'vuex_token',
    //     value: ''
    //   })
    //   store.commit('$uStore', {
    //     name: 'vuex_user',
    //     value: ''
    //   })
    //   uni.navigateTo({url:'/pages/login/index'})
    //   return
    // }
    if (error.errMsg && error.errMsg.indexOf('abort') > -1) {
      return ;
    }
    try {
      code = error.statusCode
    } catch (e) {
      if (error.toString().indexOf('Error: timeout') !== -1) {
        uni.showToast({
          title: '网络请求超时',
          icon: "none",
        })
        return Promise.reject(error)
      }
      if (error.toString().indexOf('Error: Network Error') !== -1) {
        uni.showToast({
          title: '网络请求错误',
          icon: "none",
        })
        return Promise.reject(error)
      }
    }

    // if (code === 401) {
    //   uni.showToast({
    //     icon: "none",
    //     title: '会话失效，重新登录'
    //   });
    //   store.commit('$uStore', {
    //     name: 'vuex_token',
    //     value: ''
    //   })
    //   store.commit('$uStore', {
    //     name: 'vuex_user',
    //     value: ''
    //   })
    //   uni.navigateTo({url:'/pages/login/index'})
    //   return;
    // }

    var errorMsg;
    if (error.data && error.data.message) {
      errorMsg = error.data.message
    } else {
      errorMsg = "服务器内部错误"
    }
    if (errorMsg) {
      uni.showToast({
        icon: "none",
        title: errorMsg
      })
    }
    return Promise.reject({code: code, message: errorMsg})
  }
);

// 隐藏loading并清除定时器
function clearTimer(guid) {
  timer.size < 2 && uni.hideLoading();
  if (guid) {
    clearTimeout(timer.get(guid));
    timer.delete(guid);
  }
}

// http.postJSON = function (url, data, options = {}) {
//   return http.request({
//     url,
//     data,
//     method: 'POST',
//     header: {
//       'Content-Type': 'application/json'
//     },
//     ...options
//   })
// };

export default http;
