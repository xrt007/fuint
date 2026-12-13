<template>
  <view>
    <view class="container" v-if="show">
      <view class="dd-pay">
        <text class="dd-pay-left">
          <text class="red">*</text>
          消费总额:
        </text>
        <view>
          <input type="digit" placeholder="请输入消费总额" name="totalMoney" :value="totalMoney"
                 @input="bindTotalMoney"/>
        </view>
      </view>
<!--      <view class="dd-pay-sms" v-if="bindMobile">
        <view class="dd-pay-input">
          <input type="number" :placeholder="bindMobile + '手机验证码'" name="validateCode" @input="bindValidateCode"/>
        </view>
        <text class="get-code gray" @tap="getCodeNumber">{{ clearTimer ? '获取验证码' : targetTime }}</text>
      </view>-->
      <view class="dd-pay" v-if="giftCardInfo.giftCardType == 2 && !bindMobile">
        <text class="dd-pay-left">
          <text class="red">*</text>
          密码:
        </text>
        <view>
          <input type="password" placeholder="请输入卡密码" name="cardPass" maxlength="6" @input="bindCardPass"/>
        </view>
      </view>
      <!--<view class='dd-pay-money'>
  <text class='dd-pay-money-left'>绑定手机</text>
  <view>{{bindMobile? bindMobile :''}}</view>
</view>-->
      <view class="dd-pay-money">
        <text class="dd-pay-money-left">卡号</text>
        <view>{{ giftCardInfo ? giftCardInfo.cardNo : '' }}</view>
      </view>
      <view class="dd-pay-money">
        <text class="dd-pay-money-left">礼品卡</text>
        <view>{{ giftCardInfo ? '可用:' + (giftCardInfo.leftAmount || 0) + '元' : '无效的礼品卡或者店铺不支持' }}</view>
        <image src="/static/images/icon/more-new.png" class="dd-pay-money-img"/>
      </view>

      <view class="dd-pay-money">
        <text class="dd-pay-money-left">限额</text>
        <view>
          <text class="dd-sf-money">￥{{ giftCardInfo.limit || 0 }}</text>
        </view>
      </view>
      <view class="dd-pay-money">
        <text class="dd-pay-money-left">礼品卡支付</text>
        <view>
          <text class="dd-sf-money">￥{{ giftCardMoney }}</text>
        </view>
      </view>
      <view class="dd-pay-money" v-if="realName">
        <text class="dd-pay-money-left">真实姓名</text>
        <view>{{ realName }}</view>
      </view>
      <view class="dd-pay-money" v-if="idCard">
        <text class="dd-pay-money-left">身份证号码</text>
        <view>{{ idCard }}</view>
      </view>
      <!--<view class='dd-pay-money'>
<text class='dd-pay-money-left'>实付金额</text>
<view>
  <text class='dd-sf-money'>￥{{shijiMoney}}</text>
</view>
</view>-->
      <button class="btn-pay" @tap="submitOrder" :disabled="btnDisabled" v-if="isAuthInfo == true">收银台</button>
    </view>
    <u-modal v-model="showModalFlag" title="礼品卡扣款成功" @confirm="showModalConfirm" ref="uModal" :async-close="true">
      <view class="slot-content u-flex-col u-col-center">
        <view v-for="(it, index) in showModalContent" :key="index">
          {{it}}
        </view>
      </view>
    </u-modal>

  </view>
</template>

<script>

import {giftCardInfo, giftCardOfflineSubmitOrder, giftCardSimpleCenterInfo} from "../../api/tz/giftCard";

export default {
  components: {
  },
  data() {
    return {
      sn: '',
      show: false,
      giftCardId: '',
      giftCardSn: '',

      giftCardInfo: {
        giftCardType: 0,
        cardNo: '',
        leftAmount: '',
        limit: ''
      },

      totalMoney: '',
      giftCardMoney: 0,
      cardPass: '',
      validateCode: '',
      realName: '',
      idCard: '',
      bindMobile: '',
      limit: 0,
      shijiMoney: 0,
      //是否登录
      //禁用按钮操作,避免重复点击
      btnDisabled: false,

      timeoutIndex: 0,
      clearTimer: true,
      targetTime: 60,
      interval: '',
      showModalFlag: false,
      showModalContent: '',
    };
  },
  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    let self = this
    var giftCardSn = options && options.q ? decodeURIComponent(options.q) : null;
    giftCardSn = giftCardSn ? giftCardSn.substring(giftCardSn.indexOf('scene=') + 6) : '';
    this.giftCardSn = giftCardSn.trim();
    if (giftCardSn) {
      setTimeout(function () {
        self.getUserInfo(giftCardSn)
      }, 0);
    }
    //缺省启用提交按钮
    this.setData({
      btnDisabled: false
    });
  },
  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady: function (options) {
    //console.log("onLoad", options)
  },
  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    var that = this;

    //30秒之后提示，然后退出本页面
    var timeoutIndex = setTimeout(() => {
      uni.switchTab({
        url: '/pages/index/index',
        success: function () {
          console.log('超时，结束本次业务');
          uni.showToast({
            title: '超时，结束本次业务！',
            icon: 'none'
          });
        }
      });
      clearTimeout(timeoutIndex);
    }, 90000);
    this.setData({
      timeoutIndex: timeoutIndex
    });

  },
  /**
   * 生命周期函数--监听页面隐藏
   */
  onHide: function () {
  },
  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload: function () {
  },
  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh: function () {
  },
  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom: function () {
  },
  /**
   * 用户点击右上角分享
   */
  onShareAppMessage: function () {
  },
  computed: {
    isAuthInfo() {
      return !!this.$store.getters.userId
    },
  },
  methods: {

    /**
     *  获取礼品卡信息
     */
    giftCardInfoFun(sn) {
      var ths = this;
      giftCardInfo({
        cardSn: sn
      }).then(resdata=>{
        uni.hideLoading();
        console.log('giftCardInfoFun', resdata)
        if (resdata.code != 200 && resdata.message) {
          uni.showModal({
            content: resdata.message,
            showCancel: false,
            success: function () {
              uni.switchTab({
                url: '/pages/index/index'
              });
            }
          });
          return
        }
        let res = resdata.data
        if (res) {
          var realName = '';
          if (res.realName) {
            realName = res.realName.substring(0, res.realName.length - 1).replace(/.*/g, '*') + res.realName.substring(res.realName.length - 1);
          }
          var idCard = '';
          if (res.idCard) {
            idCard = res.idCard.substring(0, 4) + res.idCard.substring(4, res.idCard.length - 4).replace(/.*/g, '**') + res.idCard.substring(res.idCard.length - 4);
          }
          var bindMobile = '';
          if (res.bindMobile) {
            bindMobile =
              res.bindMobile.substring(0, 3) +
              res.bindMobile.substring(3, res.bindMobile.length - 2).replace(/.*/g, '**') +
              res.bindMobile.substring(res.bindMobile.length - 2);
          }
          ths.setData({
            giftCardInfo: res,
            sn: res.sn,
            realName: realName,
            idCard: idCard,
            bindMobile: bindMobile,
            giftCardId: res.giftCardId
          });
        }
      })
    },

    /*获取输入金额*/
    bindTotalMoney: function (e) {
      var currVal = e.detail.value;
      if (!/^\d{1,8}(\.\d{0,2})?$/.test(currVal)) {
        //不满足条件
        uni.showToast({
          title: '金额仅支持小数点前8位，小数点后2位',
          icon: 'none',
          duration: 2500
        });
        this.setData({
          totalMoney: ''
        });
        return;
      } else {
        this.setData({
          totalMoney: currVal
        });
      }
      var totalMoney = e.detail.value;
      var shijiMoney = 0;
      var giftCardMoney = 0;
      if (this.giftCardInfo) {
        if (totalMoney - this.giftCardInfo.limit > 0) {
          shijiMoney = totalMoney - this.giftCardInfo.limit;
          giftCardMoney = this.giftCardInfo.limit;
        } else {
          shijiMoney = 0;
          giftCardMoney = totalMoney;
        }
      } else {
        shijiMoney = totalMoney;
      }
      this.setData({
        shijiMoney: Number(shijiMoney).toFixed(2),
        giftCardMoney: Number(giftCardMoney).toFixed(2)
      });
    },

    /**
     * 到店付提交订单
     */
    submitOrder: function () {
      //禁用按钮
      this.setData({
        btnDisabled: true
      });
      var that = this;
      if (!this.totalMoney || Number(this.totalMoney) <= 0) {
        uni.showToast({
          title: '请输入正确的消费金额',
          icon: 'none'
        });
        this.setData({
          btnDisabled: false
        });
        return;
      } else if (!this.validateCode && this.bindMobile) {
        uni.showToast({
          title: '请输入手机短信验证码',
          icon: 'none'
        });
        this.setData({
          btnDisabled: false
        });
        return;
      } else if (this.giftCardInfo.giftCardType == 2 && !this.cardPass && !this.bindMobile) {
        uni.showToast({
          title: '请输入密码',
          icon: 'none'
        });
        this.setData({
          btnDisabled: false
        });
        return;
      }
      uni.showLoading({
        mask: true
      });

      //清空数据
      var tmpGiftCardId = this.giftCardId;
      var tmpTotalMoney = Number(this.totalMoney);
      giftCardOfflineSubmitOrder({
        totalMoney: tmpTotalMoney,
        giftCardId: tmpGiftCardId,
        validateCode: this.validateCode,
        cardPass: this.cardPass
      }).then(res=>{
        uni.hideLoading();
        that.setData({
          btnDisabled: false
        });
        if (res.code != 200 && res.message) {
          uni.showModal({
            content: res.message,
            showCancel: false,
          });
          return
        }
        if (that.timeoutIndex) {
          clearTimeout(that.timeoutIndex);
        }
        that.setData({
          totalMoney: '',
          giftCardId: ''
        });
        // uni.showModal({
        //   title: '礼品卡扣款成功',
        //   content: res.data || '',
        //   showCancel: false,
        //   success: function () {
        //     uni.redirectTo({
        //       url: '/pages/giftcard/giftCard-order?settlementStatus=-1&showType=1'
        //     });
        //   }
        // });
        that.showModalFlag = true
        that.showModalContent = res.data ? res.data.split('\n') : ''
      }).catch(e=>{
        uni.showToast({
          title: e.message ||'礼品卡扣款失败',
          icon: 'error'
        });
        that.setData({
          btnDisabled: false
        });
      })

    },
    showModalConfirm() {
      uni.redirectTo({
        url: '/pages/giftcard/giftCard-order?settlementStatus=-1&showType=1'
      });
      this.showModalContent = ''
    },

    getUserInfo(cardSn) {
      var ths = this;
      giftCardSimpleCenterInfo({
        cardSn: cardSn || this.giftCardSn
      }).then(res=>{
        if (res.code != 200 && res.message) {
          uni.showToast({
            title: res.message,
            icon: 'error'
          });
        }
        uni.hideLoading();
        if (res && res.data && res.data.cashierId) {
          ths.setData({
            show: true
          });
          ths.giftCardInfoFun(this.giftCardSn);
        } else {
          setTimeout(function () {
            uni.switchTab({
              url: '/pages/index/index'
            });
          }, 3000);
        }
      })
    },

    // startCount: function () {
    //   const that = this;
    //   const interval = setInterval(() => {
    //     const current = that.targetTime - 1;
    //     if (current <= 0) {
    //       clearInterval(that.interval);
    //       that.setData({
    //         clearTimer: true,
    //         targetTime: 60
    //       });
    //       return;
    //     }
    //     that.setData({
    //       targetTime: current
    //     });
    //   }, 1000);
    //   this.setData({
    //     clearTimer: false,
    //     targetTime: 60,
    //     interval
    //   });
    // },

    // getCodeNumber: function () {
    //   var that = this;
    //   var params = {
    //     url: '/p/sms/send',
    //     method: 'POST',
    //     data: {
    //       mobile: this.giftCardInfo.bindMobile
    //     },
    //     callBack: (res) => {
    //       uni.showToast({
    //         title: '发送成功',
    //         icon: 'none'
    //       });
    //       that.startCount();
    //     }
    //   };
    //   http.request(params);
    // },

    // bindValidateCode: function (e) {
    //   this.setData({
    //     validateCode: e.detail.value
    //   });
    // },

    bindCardPass: function (e) {
      this.setData({
        cardPass: e.detail.value
      });
    }
  }
};
</script>
<style>
page {
  background: #ebebeb;
  color: #5f5f5f;
}

.dd-pay {
  margin: 20rpx 20rpx 20rpx 20rpx;
  background: #fff;
  height: 100rpx;
  line-height: 100rpx;
  border: 2rpx solid #ededed;
  position: relative;
  box-shadow: 2rpx 2rpx 10rpx #ccc;
  border-radius: 10rpx;
}

.dd-pay-left {
  position: absolute;
  top: 0rpx;
  left: 20rpx;
}

.dd-pay view {
  box-sizing: content-box;
  padding-left: 160rpx;
  padding-right: 20rpx;
  padding-top: 20rpx;
}

.dd-pay input {
  height: 56rpx;
  line-height: 56rpx;
  width: 90%;
  text-align: right;
}

.dd-pay-money {
  position: relative;
  line-height: 100rpx;
  height: 100rpx;
  border-bottom: 2rpx solid #ededed;
  background: #fff;
}

.dd-pay-money-left {
  position: absolute;
  top: 0rpx;
  left: 40rpx;
}

.dd-pay-money view {
  box-sizing: content-box;
  padding-left: 160rpx;
  padding-right: 20rpx;
  float: right;
  margin-right: 60rpx;
}

.dd-pay-money input {
  height: 56rpx;
  line-height: 56rpx;
  width: 90%;
  text-align: right;
}

.dd-sf-money {
  color: rgba(255, 152, 0, 1);
  font-size: 40rpx;
  font-weight: bold;
  position: absolute;
  right: 40rpx;
  top: 0rpx;
}

.dd-sf-lpk {
  position: absolute;
  top: 0rpx;
  right: 40rpx;
}

.dd-pay-money-img {
  width: 30rpx;
  height: 30rpx;
  position: absolute;
  top: 35rpx;
  right: 40rpx;
}

.btn-pay {
  width: 100%;
  margin: 50rpx auto;
  text-align: center;
  background: #f7b44d;
  color: #fff;
  height: 100rpx;
  line-height: 100rpx;
  border-radius: 10rpx;
  font-weight: bold;
  letter-spacing: 2rpx;
}

.btn-get-coupon {
  width: 100%;
  margin: 50rpx auto;
  text-align: center;
  background: #f7b44d;
  color: #fff;
  height: 100rpx;
  line-height: 100rpx;
  border-radius: 10rpx;
  font-weight: bold;
  letter-spacing: 2rpx;
}

.red {
  color: red;
}

.btn-login-syy {
  color: #ff9800;
  width: 80%;
  margin: 40rpx auto;
  text-align: center;
  height: 100rpx;
  line-height: 100rpx;
  border-radius: 10rpx;
  border: 2rpx solid #ccc;
  background: #fff;
}

.dd-pay-sms {
  display: flex;
  position: center;
  margin: 0rpx 20rpx 20rpx 20rpx;
  background: #fff;
  height: 100rpx;
  line-height: 100rpx;
  border: 2rpx solid #ededed;
  box-shadow: 2rpx 2rpx 10rpx #ccc;
  border-radius: 10rpx;
}

.dd-pay-sms input {
  height: 56rpx;
  line-height: 56rpx;
  width: 99%;
  text-align: right;
}

.dd-pay-sms .dd-pay-left1 {
  flex: 1;
  padding-right: 20rpx;
  text-align: right;
}

.dd-pay-sms .dd-pay-input {
  flex: 2;
  padding-top: 20rpx;
}

.dd-pay-sms .get-code {
  padding-left: 20rpx;
  flex: 1;
  color: #999;
  text-align: center;
}

.dd-pay-sms .dd-pay-input input {
  text-align: center;
}

.dd-pay-sms .get-code.gray {
  color: #3eb370;
}

.slot-content {
  margin: 15px;
}
</style>
