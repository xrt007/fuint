import store from "../store";
import * as LoginApi from '@/api/login'
import { ACCESS_TOKEN, USER_ID, MOBILE } from '@/store/mutation-types'
import storage from '@/utils/storage'

export function relogin(app) {
  getLoginBaseToken().then(res=>{
    app.globalData.isLanding = false
    // if (res && res.data) {
    //   store.commit('SET_TOKEN', res.data)
    // }
  }).catch(e=>{
    console.error(e)
    app.globalData.isLanding = false
  })
}
export function getLoginBaseToken() {
  return new Promise((resolve, reject) => {
    uni.getProvider({
      service: 'oauth',
      success: function (res) {
        // console.log('getLoginBaseToken', res.provider)
        uni.login({
          provider: res.provider[0],
          success: function (loginRes) {
            console.log('getLoginBaseToken', loginRes);
            var data = { code: loginRes.code, shareId: (uni.getStorageSync('shareId') ? uni.getStorageSync('shareId') : 0), userInfo:{type: 'base'} }
            LoginApi.mpWxLogin(data, { isPrompt: false })
                .then(response => {
                  const result = response.data
                  // 过期时间30天
                  const expiryTime = 365 * 86400
                  // 保存tokne和userId到缓存
                  if (result && result.token) {
                    storage.set(ACCESS_TOKEN, result.token, expiryTime)
                    // 记录到store全局变量
                    store.commit('SET_TOKEN', result.token)
                  }
                  if (result && result.userId) {
                    storage.set(USER_ID, result.userId, expiryTime);
                    // 记录到store全局变量
                    store.commit('SET_USER_ID', result.userId)
                  }
                  if (result && result.mobile) {
                    storage.set(MOBILE, result.mobile, expiryTime);
                    // 记录到store全局变量
                    store.commit('SET_MOBILE', result.mobile)
                  }
                  if (result && result.staffInfo) {
                    // 记录到store全局变量
                    store.commit('SET_staffInfo', result.staffInfo)
                  }
                  if (result && result.isMerchant) {
                    // 记录到store全局变量
                    store.commit('SET_isMerchant', result.isMerchant)
                  }
                  resolve(response)
                }).catch(reject)
          }
        });
      }
    });
  })
}
