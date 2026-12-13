<template>
  <!-- 定位店铺 -->
  <view class="main-loc">
      <view v-if="storeInfo.name" class="diy-location">
        <view class="inner u-flex u-row-between">
          <view class="location-input" @click="onTargetLocation">
            <text class="store">
               <text class="name">{{ storeInfo.name }}</text>
               <text class="switch">[切换店铺]</text>
               <text class="address"><text class="location-icon iconfont icon-dingwei"></text>{{ storeInfo.address }}</text>
            </text>
          </view>
          <view style="width: 40px;margin-right: 10px;" @click="toScan">
            <image class="image" width="30px" height="30px" src="/static/icon/saoma.png"></image>
          </view>
        </view>
      </view>
  </view>
</template>

<script>
  export default {

    /**
     * 组件的属性列表
     * 用于组件自定义设置
     */
    props: {
      itemStyle: Object,
      storeInfo: Object
    },

    /**
     * 组件的方法列表
     * 更新属性和数据的方法与更新页面数据的方法类似
     */
    methods: {
      /**
       * 跳转到定位页面页面
       */
      onTargetLocation() {
        this.$navTo('pages/location/index')
      },
      toScan: function() {
        var that = this;
        console.log('toScan start')
        uni.scanCode({
          onlyFromCamera: true,
          success(res) {
            console.log('toScan', res)
            var result = res.result;
            if (result && (result.indexOf('https://mal.') > -1 || result.indexOf('http://mal.') > -1)) {
              if (result.indexOf('https://mal.api') > -1 || result.indexOf('http://mal.api') > -1) {
                console.log('navigateTo', 'q='+encodeURIComponent(result))
                uni.navigateTo({
                  url: '/pages/giftcard/daodianfu?q=' + encodeURIComponent(result),
                  success(res) {
                    console.log('navigateTo success', res)
                  },
                  fail(res) {
                    console.log('navigateTo fail', res)
                  },
                });
              // } else if (result.indexOf('https://mal.s') > -1 || result.indexOf('http://mal.s') >
              //   -1) {
              //   uni.redirectTo({
              //     url: '/pages/giftcard/daodianfu-user?q=' + encodeURIComponent(
              //       result)
              //   });
              }
            } else {
              uni.showToast({
                title: '抱歉，暂时不支持当前二维码',
                icon: 'none'
              });
            }
          }
        });
      },
    }

  }
</script>

<style lang="scss" scoped>
.main-loc {
  height: 90rpx;
  /* #ifdef H5 */
  height: 100rpx;
  /* #endif */
  color: #ffffff;
  .diy-location {
    background: linear-gradient(to bottom, $fuint-theme, $fuint-theme);
    padding: 3rpx 10rpx 10rpx 10rpx;
    /* #ifdef H5 */
    padding-top: 15rpx;
    /* #endif */
    position: fixed;
    z-index: 99999;
    width: 100%;
  }

  .inner {
    height: 82rpx;
    overflow: visible;
    &.radius {
      border-radius: 10rpx;
    }
    &.round {
      border-radius: 60rpx;
    }
  }

  .location-input {
    color: #484848;
    padding-left: 10rpx;
  }

  .image {
    width: 40px;
    height: 40px;
  }

  .store {
      .name {
          font-size: 32rpx;
          font-weight: bold;
          color: #ffffff;
      }
      .switch {
          margin-left: 15rpx;
          font-size: 22rpx;
          color: #ffffff;
      }
      .address {
          clear: bold;
          display: block;
          margin-top: 2rpx;
          font-size: 23rpx;
          margin-left: 0rpx;
          color: #ffffff;
          .location-icon {
            margin-right: 4rpx;
            font-size: 24rpx;
            color: #f03c3c;
            font-weight: bold;
          }
      }
  }
}

</style>
