import { isPc } from '@/utils'

import { checkPermission } from '@/utils/permission'

const isAuth = checkPermission

export default {
  data() {
    return {
      marker: {
        show: false,
        location: null,
        title: null,
        addr: null
      }
    }
  },
  computed: {
    currentUserInfo() {
      return this.$store.state.user.userInfo
    },
    dialogWidthDefault() {
      return isPc() ? '60%' : '100%'
    },
    isMerchant() {
      let res = this.$store.state.user?.userInfo?.merchantId || null
      return res
    }
  },
  methods: {
    onViewMapMarker(location, title, addr) {
      this.marker = {
        show: true,
        location,
        title,
        addr
      }
    },
    onViewMapMarkerChange(show) {
      this.marker.show = show
    },
    handleJumpto(path, query = {}) {
      this.$router.push({ path: path, query })
    },
    jumpTo(conf) {
      this.$router.push(conf)
    },
    isAuth
  }
}
