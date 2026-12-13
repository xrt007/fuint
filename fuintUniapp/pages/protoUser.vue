<template>
    <view class="protoUser-container" v-html="content">

    </view>
</template>

<script>
import * as ArticleApi from '@/api/article'
export default {
  name: "protoUser",
  components: {
  },
  data() {
    return {
      content: null
    };
  },
  onReachBottom() {

  },
  mounted() {
    let self = this
    ArticleApi.detail(1).then(res=>{
      self.content = res.data && res.data.articleInfo ? res.data.articleInfo.description : ''
    })
  },
  methods: {

  }
};
</script>

<style lang="scss" scoped>

.box span{
  display: inline-block;
  padding:15rpx 0 10rpx 20rpx;
}
.box img{
  height: 110rpx;
}
.btn-search{
  width: 100%;
}

::v-deep .protoUser-container {
}

.ehb-policy {
  padding: 18px;
  font-size: 14px;
  >p {
    line-height: 22px;

  }
}
</style>
