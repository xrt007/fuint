const getters = {
  token: state => state.user.token,
  userId: state => state.user.userId,
  mobile: state => state.user.mobile,
  platform: state => state.app.platform
}

export default getters
