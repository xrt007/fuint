let baseApi = process.env.VUE_APP_BASE_API || 'https://card.nmxcvip.com/prod-api/'
if (process.env.NODE_ENV === 'development') {
   baseApi = process.env.VUE_APP_BASE_API || 'http://localhost:18800/'
}
// 生产环境请在打包时自动使用上方默认地址，开发联调请保持指向本地 18800 端口

module.exports = {
   // 系统名称
   name: "兴创会员系统",
   // 必填: 后端api地址, 斜杠/结尾
   apiUrl: baseApi,
   // 必填: 默认商户号，从后台商户列表获取
   merchantNo: "10001",
   requestConfig: {
      showLoading: true, // 是否显示请求中的loading
      loadingText: '加载中...',
      loadingTime: 200, // 在此时间内，请求还没回来的话，就显示加载中动画，单位ms
      originalData: true, // 是否在拦截器中返回服务端的原始数据
      loadingMask: true // 展示loading的时候，是否给一个透明的蒙层，防止触摸穿透
   }
}
