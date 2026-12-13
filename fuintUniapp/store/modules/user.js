import { ACCESS_TOKEN, USER_ID, MOBILE } from '@/store/mutation-types'
import storage from '@/utils/storage'
import * as LoginApi from '@/api/login'

// 登陆成功后执行
const loginSuccess = (commit, { token, userId, mobile }) => {
  // 过期时间30天
  const expiryTime = 365 * 86400
  // 保存tokne和userId到缓存
  storage.set(USER_ID, userId, expiryTime)
  storage.set(ACCESS_TOKEN, token, expiryTime)
  storage.set(MOBILE, mobile, expiryTime)
  // 记录到store全局变量
  commit('SET_TOKEN', token)
  commit('SET_USER_ID', userId)
  commit('SET_MOBILE', mobile)
}

const user = {
  state: {
    // 用户认证token
    token: '',
    // 用户ID
    userId: null,
    mobile: null,
    staffInfo: null,
    isMerchant: false,

  },

  mutations: {
    SET_TOKEN: (state, value) => {
        // 过期时间30天
        const expiryTime = 365 * 86400
        // 保存tokne和userId到缓存
        storage.set(ACCESS_TOKEN, value, expiryTime)
      state.token = value
    },
    SET_USER_ID: (state, value) => {
      state.userId = value
    },
    SET_MOBILE: (state, value) => {
      state.mobile = value
    },
      SET_staffInfo: (state, value) => {
          state.staffInfo = value
      },
      SET_isMerchant: (state, value) => {
      state.isMerchant = value
    }
  },

  actions: {
    // 用户注册
    Register({ commit }, data) {
      return new Promise((resolve, reject) => {
        LoginApi.register(data)
          .then(response => {
            if (response.code === 200) {
                const result = response.data
                loginSuccess(commit, result)
            }
            resolve(response)
          })
          .catch(reject)
      })
    },

    // 用户登录
    Login({ commit }, data) {
      return new Promise((resolve, reject) => {
        LoginApi.login(data)
          .then(response => {
            if (response.code === 200) {
                const result = response.data
                loginSuccess(commit, result)
            }
            resolve(response)
          })
          .catch(reject)
      })
    },

    // 微信小程序快捷登录
    MpWxLogin({ commit }, data) {
      return new Promise((resolve, reject) => {
        LoginApi.mpWxLogin(data, { isPrompt: false })
          .then(response => {
            const result = response.data
            loginSuccess(commit, result)
            resolve(response)
          })
          .catch(reject)
      })
    },

    // 微信公众号授权登录
    MpWxAuthLogin({ commit }, data) {
      return new Promise((resolve, reject) => {
        LoginApi.mpWxAuth(data, { isPrompt: false })
          .then(response => {
            const result = response.data
            loginSuccess(commit, result)
            resolve(response)
          })
          .catch(reject)
      })
    },

    // 退出登录
    Logout({ commit }, data) {
      const store = this
      return new Promise((resolve, reject) => {
        if (store.getters.userId > 0) {
          // 删除缓存中的tokne和userId
          storage.remove(USER_ID)
          storage.remove(ACCESS_TOKEN)
          storage.remove(MOBILE)
          // 记录到store全局变量
          commit('SET_TOKEN', '')
          commit('SET_USER_ID', null)
          commit('SET_MOBILE', null)
          resolve()
        }
      })
    }
  }
}

export default user
