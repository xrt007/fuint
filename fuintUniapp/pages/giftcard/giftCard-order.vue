<template>
  <!-- pages/giftcard/giftCard-order.wxml -->
  <view class="container">
    <!-- 统计信息 -->

    <view class="business-order-gl-list" v-if="showType == 1">
      <view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
        <image src="/static/icon/dai1_icon.png" class="business-order-gl-li-img"></image>
        <view>未入账</view>
        <view>
          <text>{{ !giftCardData.unCountedMoneyToday ? 0 : giftCardData.unCountedMoneyToday }}</text>
          元
        </view>
      </view>

      <view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="0">
        <image src="/static/icon/yi1_icon.png" class="business-order-gl-li-img"></image>
        <view>待结算</view>
        <view>
          <text>{{ !giftCardData.countedMoneyToday ? 0 : giftCardData.countedMoneyToday }}</text>
          元
        </view>
      </view>

      <view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="1">
        <image src="/static/icon/jiesuan1_icon.png" class="business-order-gl-li-img"></image>
        <view>已结算</view>
        <view>
          <text>{{ !giftCardData.settledMoneyToday ? 0 : giftCardData.settledMoneyToday }}</text>
          元
        </view>
      </view>
    </view>

    <!-- 头部菜单 -->
    <view class="order-tit" v-if="showType == 1">
      <text @tap="onStsTap" data-sts="-1" :class="sts == -1 ? 'on' : ''">全部</text>
      <text @tap="onStsTap" data-sts="0" :class="sts == 0 ? 'on' : ''">未入账</text>
      <text @tap="onStsTap" data-sts="1" :class="sts == 1 ? 'on' : ''">待结算</text>
      <text @tap="onStsTap" data-sts="2" :class="sts == 2 ? 'on' : ''">已结算</text>
    </view>
    <!-- end 头部菜单 -->
    <view class="main">
      <!-- <view class="empty" wx:if="{{list.length==0}}">这里还没有相关订单~</view> -->
      <!-- 订单列表 -->
      <block v-for="(item, index) in list" :key="index">
        <view class="prod-item" @tap="toOrderDetailPage" :data-id="item.giftCardUseRecordId" :data-type="item.type"
              :data-ordernum="item.orderNumber">
          <!-- 店铺 -->
          <view class="shop-box">
            <view class="shop-icon">
              <image src="/static/icon/shop.png"></image>
            </view>
            <view class="shop-name">{{ item.shop ? item.shop.name : '' }}</view>
          </view>
          <!-- 订单编号 -->
          <view class="order-num clearfix">
            <text>卡号：{{ item.giftCard && item.giftCard.cardNo ? item.giftCard.cardNo : '' }}</text>
            <view class="order-state" v-if="!showType">
              <text
                  :class="'order-sts gray ' + (item.status == 1 ? 'red' : '') + '  ' + (item.status == 2 ? 'gray' : '')">
                {{ ['', '冻结', '已使用'][item.status] }}
              </text>
              <view class="clear-btn" v-if="item.status == 5 || item.status == 6">
                <image src="../../icon/clear-his.png" class="clear-list-btn" @tap="delOrderList"
                       :data-ordernum="item.orderNumber"></image>
              </view>
            </view>
            <view class="order-state" v-else>
              <text v-if="item.status == 1" class="order-sts gray red}}">未完成或取消</text>
              <text
                  v-else
                  :class="
                                    'order-sts gray ' + (item.settlementStatus == 1 ? 'red' : '') + '  ' + (item.settlementStatus == 0 || item.settlementStatus == 2 ? 'gray' : '')
                                "
              >
                {{ ['未入账', '待结算', '已结算'][item.settlementStatus] }}
              </text>
            </view>
          </view>
          <!-- 商品列表 -->
          <view class="total-num">
            <text class="prodcount" v-if="showType">{{
                ['线上订单', '小程序收银', '后台收银', '用户扫码'][item.type]
              }}
            </text>
            <view class="prodprice">
              合计：
              <text class="symbol">￥</text>
              <text class="big-num">{{ wxs.parsePrice(item.amount)[0] }}</text>
              <text class="small-num">.{{ wxs.parsePrice(item.amount)[1] }}</text>
            </view>
          </view>
          <!-- end 商品列表 -->
        </view>
      </block>
    </view>

    <!-- 空 -->
    <view class="empty" v-if="!list.length">
      <view class="empty-icon">
        <image src="/static/icon/empty.png"></image>
      </view>
      <view class="empty-text">这里还没有相关订单~</view>
    </view>
  </view>
  <!-- end 订单列表 -->
</template>
<script module="wxs" lang="wxs" src="@/wxs/number.wxs"></script>
<script>
import {giftCardGiftCardUseRecordPage, giftCardShopCenterInfo} from "../../api/tz/giftCard";

export default {
  data() {
    return {
      list: [],
      current: 1,
      pages: 0,
      sts: -1,
      showType: 1,
      today: 0,
      params: null,

      giftCardData: {
        unCountedMoneyToday: false,
        countedMoneyToday: false,
        settledMoneyToday: false
      },

      shopData: ''
    };
  }
  /**
   * 生命周期函数--监听页面加载
   */,
  onLoad: function (options) {
    if (options.settlementStatus) {
      this.setData({
        sts: options.settlementStatus,
        showType: options.showType || 0,
        today: options.today || 0,
        params: options
      });
    }
    if (options.giftCardData) {
      this.setData({
        giftCardData: options.giftCardData
      });
    }
  },
  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    this.loadOrderData(this.sts, 1);
    console.log('onshow', this.showType);
    if (this.showType) {
      this.loadStaticData();
    }
  },
  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady: function () {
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
    if (this.current < this.pages) {
      this.loadOrderData(this.sts, this.current + 1);
    }
  },
  /**
   * 用户点击右上角分享
   */
  onShareAppMessage: function () {
  },
  methods: {
    loadStaticData: function () {
      var that = this;
      giftCardShopCenterInfo({allTimeFlag: this.today == 1 ? 0 : 1})
        .then(res=>{
          uni.hideLoading();
          that.setData({
            shopData: res.data.shopData,
            //订单量 成交量 成交额 退款额
            giftCardData: res.data.giftCardData //订单量 成交量 成交额 退款额
          });
        })
    },

    /**
     * 加载订单数据
     */
    loadOrderData: function (sts, current) {
      var that = this;
      uni.showLoading();
      giftCardGiftCardUseRecordPage({
        pageNo: current,
        pageSize: 10,
        showType: this.showType,
        settlementStatus: sts == -1 ? '' : sts
      }).then(res=>{
        var list = [];
        if (current == 1) {
          list = res.data.list;
        } else {
          list = that.list;
          Array.prototype.push.apply(list, res.data.list);
        }
        that.setData({
          list: list,
          pages: res.total,
          current: current+1
        });
        uni.hideLoading();
      })
    },

    /**
     * 状态点击事件
     */
    onStsTap: function (e) {
      var sts = e.currentTarget.dataset.sts;
      this.setData({
        sts: sts
      });
      this.loadOrderData(sts, 1);
    },

    /**
     * 查看订单详情
     */
    toOrderDetailPage: function (e) {
      var data = e.currentTarget.dataset;
      if (data.type == 0) {
        // 线上支付订单
        uni.navigateTo({
          url: '/pages/order-detail/order-detail?orderNum=' + data.ordernum
        });
      } else {
        uni.navigateTo({
          url: '/pages/giftcard/giftCard-order-detail?id=' + data.id + '&showType=' + this.showType
        });
      }
    },

    onJumpGiftCardUseRecordList() {
      console.log('占位：函数 onJumpGiftCardUseRecordList 未声明');
    }
  }
};
</script>
<style>
/* pages/giftcard/giftCard-order.js.wxss */
/* 清除浮动 */
.clearfix:after {
  content: '.';
  display: block;
  height: 0;
  clear: both;
  visibility: hidden;
}

page {
  background-color: #f4f4f4;
  color: #333;
}

/* 头部菜单 */

.order-tit {
  /* position: fixed;
top: 110px; */
  display: flex;
  justify-content: space-around;
  z-index: 999;
  width: 100%;
  height: 100rpx;
  line-height: 100rpx;
  background-color: #fff;
  border-bottom: 2rpx solid #f4f4f4;
}

.order-tit text {
  display: block;
  font-size: 28rpx;
  color: 999;
  width: 100rpx;
  text-align: center;
}

.order-tit text.on {
  border-bottom: 4rpx solid #e43130;
  color: #e43130;
}

/*  end 头部菜单 */

.main {
  /* margin-top: 100rpx; */
}

/* 商品列表 */

.prod-item {
  background-color: #fff;
  margin-bottom: 20rpx;
  font-size: 28rpx;
}

/* 店铺 */
.shop-box {
  padding: 20rpx 0;
  margin: 0 20rpx;
  border-bottom: 1rpx solid #f2f2f2;
}

.shop-icon {
  display: inline-block;
  width: 35rpx;
  height: 35rpx;
  vertical-align: middle;
  margin-right: 15rpx;
}

.shop-icon > image {
  width: 100%;
  height: 100%;
}

.shop-name {
  display: inline-block;
  vertical-align: middle;
  font-size: 30rpx;
}

.prod-item .item-cont .prod-pic image {
  width: 180rpx;
  height: 180rpx;
}

.prod-item .order-num {
  padding: 20rpx 30rpx;
  display: block;
  font-size: 30rpx;
}

.order-num > text {
  float: left;
}

.order-state {
  float: right;
}

.prod-item .item-cont .categories {
  white-space: nowrap;
}

.prod-item .item-cont {
  display: flex;
  align-items: center;
  padding: 20rpx 30rpx;
  border-radius: 10rpx;
  display: -webkit-flex;
  display: -webkit-box;
  display: -moz-box;
  display: -ms-flexbox;
  background: #f7f7f7;
}

.prod-item .order-num .clear-btn {
  display: inline-block;
  width: 32rpx;
  height: 32rpx;
  font-size: 0;
  vertical-align: top;
  margin-left: 42rpx;
  position: relative;
}

.prod-item .order-num .clear-btn::after {
  content: ' ';
  display: block;
  position: absolute;
  left: -10px;
  top: 0rpx;
  width: 1px;
  height: 32rpx;
  background: #ddd;
}

.prod-item .order-num .clear-btn .clear-list-btn {
  width: 100%;
  height: 100%;
  vertical-align: middle;
}

.prod-item .item-cont .prod-pic {
  position: relative;
  font-size: 0;
  display: inline-block;
  width: 160rpx;
  height: 160rpx;
  overflow: hidden;
  background: #fff;
  margin-right: 16rpx;
}

.prod-item .item-cont .prod-pic image {
  width: 100%;
  height: 100%;
}

.spell-group-order {
  position: absolute;
  display: block;
  top: 0;
  left: 0;
  width: 60rpx;
  height: 30rpx;
}

.prod-item .item-cont .prod-info {
  margin-left: 10rpx;
  font-size: 28rpx;
  width: 100%;
  position: relative;
  height: 160rpx;
  -webkit-flex: 1;
  -ms-flex: 1;
  -webkit-box-flex: 1;
  -moz-box-flex: 1;
  flex: 1;
}

.prod-item .item-cont .prod-info .prodname {
  font-size: 30rpx;
  line-height: 36rpx;
  max-height: 86rpx;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  text-overflow: ellipsis;
  word-break: break-all;
}

/* 拼团icon */
.spell-group-icon {
  display: inline-block;
  vertical-align: middle;
  margin-right: 0.6em;
}

.group-text {
  display: block;
  font-size: 23rpx;
  color: #fff;
  background: #e43130;
  padding: 6rpx 10rpx;
}

/* 多个商品 */
.item-cont {
  position: relative;
}

.prod-item .item-cont .prod-info .prod-info-cont {
  display: inline-block;
  width: 80%;
  color: #888888;
  line-height: 40rpx;
  margin-top: 10rpx;
  font-size: 26rpx;
  vertical-align: middle;
  text-overflow: ellipsis;
  overflow: hidden;
  white-space: nowrap;
}

.prod-item .total-num {
  text-align: right;
  padding: 25rpx 30rpx;
  font-size: 30rpx;
}

.prod-item .price-nums .prodprice {
  color: #333;
  position: absolute;
  bottom: 0;
}

.prod-item .price-nums .prodcount {
  position: absolute;
  bottom: 5rpx;
  right: 0;
  color: #999;
  font-family: verdana;
  font-size: 30rpx;
}

.prod-item .total-num .prodprice {
  display: inline-block;
  color: #333;
}

.prod-item .total-num .prodcount {
  margin-right: 20rpx;
}

.prod-item .prod-foot {
  padding: 20rpx 30rpx;
  border-top: 2rpx solid #e6e6e6;
}

.prod-item .prod-foot .total {
  font-size: 25rpx;
  margin-bottom: 20rpx;
  padding-bottom: 20rpx;
  border-bottom: 2rpx solid #e9eaec;
}

.other-button-hover {
  background-color: blue;
}

.button-hover {
  background-color: #e43130;
}

/** 添加自定义button点击态样式类**/

.button-hover {
  background-color: blue;
}

.btn {
  text-align: right;
}

.button {
  display: inline-block;
  margin-left: 10px;
  font-size: 30rpx;
  background: #fff;
  padding: 10rpx 30rpx;
  border-radius: 80rpx;
  border: 2rpx solid #bbb;
}

.button.warn {
  color: #e43130;
  border-color: #e43130;
}

/* end 商品列表 */

.order-state .order-sts.#e43130 {
  color: #e43130;
}

.order-state .order-sts.gray {
  color: #777777;
}

/* .empty {
  font-size: 24rpx;
  margin-top: 100rpx;
  text-align: center;
  color: #999;
  height: 300rpx;
  line-height: 300rpx;
} */
.empty {
  margin-top: 200rpx;
  text-align: cneter;
}

.empty-icon {
  display: block;
  width: 80rpx;
  height: 80rpx;
  margin: 0 auto;
  margin-bottom: 20rpx;
}

.empty-icon > image {
  display: block;
  width: 100%;
  height: 100%;
}

.empty-text {
  font-size: 28rpx;
  text-align: center;
  color: #999;
  line-height: 2em;
}

.business-order-gl-list {
  padding: 10px 0px;
  overflow: hidden;
  clear: both;
  background: #fff;
}

.business-order-gl-li {
  width: 33.3333%;
  float: left;
  text-align: center;
  padding-top: 10px;
}

.business-order-gl-li-img {
  width: 30px;
  height: 30px;
}

.business-order-gl-li view {
  display: block;
  font-size: 14px;
  margin-top: 2px;
}

.business-order-gl-li view text {
  color: #e43130;
}
</style>
