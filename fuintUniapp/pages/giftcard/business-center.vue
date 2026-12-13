<template>
	<!-- pages/lch-nrepage/business-center.wxml -->
	<view class="container bck-f3f3f3">
		<view class="business bck-fff" v-if="isAuthInfo">
			<view class="business-adv">
				<image src="/static/icon/default-store.png" class="business-adv-img1">
				</image>
			</view>
			<view class="business-username">
				<text>{{ shopName }}</text>
			</view>
		</view>

		<view class="business-order">
			<view class="business-order-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
				<text class="business-order-text">{{ !shopData.allCountToday ? 0 : shopData.allCountToday }}</text>
				<text class="business-order-text">今日订单量</text>
			</view>
			<view class="business-order-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
				<text class="business-order-text">{{ !shopData.payedToday ? 0 : shopData.payedToday }}</text>
				<text class="business-order-text">今日成交量</text>
			</view>
			<view class="business-order-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
				<text class="business-order-text">{{ !shopData.payedMoneyToday ? 0 : shopData.payedMoneyToday }}</text>
				<text class="business-order-text">今日成交额</text>
			</view>
<!--			<view class="business-order-li" @tap="onJumpOrderList" data-sts="99">
				<text
					class="business-order-text">{{ !shopData.refunedMoneyToday ? 0 : shopData.refunedMoneyToday }}</text>
				<text class="business-order-text">今日退款额</text>
			</view>-->
		</view>

		<view class="business-order-gl">
<!--			<view class="business-order-gl-header">
				<image src="/static/icon/business-order.png" class="business-order-icon"></image>
				<text>订单管理</text>
			</view>
			<view class="business-order-gl-list">
				<view class="business-order-gl-li" @tap="onJumpOrderList" data-sts="5">
					<image src="/static/icon/yiwancheng.png" class="business-order-gl-li-img"></image>
					<view>已完成</view>
					<view>
						<text>{{ !shopData.finishedTotal ? 0 : shopData.finishedTotal }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpOrderList" data-sts="1">
					<image src="/static/icon/daifukuan.png" class="business-order-gl-li-img"></image>
					<view>待付款</view>
					<view>
						<text>{{ !shopData.unFinishedTotal ? 0 : shopData.unFinishedTotal }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpOrderList" data-sts="2">
					<image src="/static/icon/youhuiquan.png" class="business-order-gl-li-img"></image>
					<view>待发货</view>
					<view>
						<text>{{ !shopData.sendTotal ? 0 : shopData.sendTotal }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpOrderList" data-sts="99">
					<image src="/static/icon/tui1_icon.png" class="business-order-gl-li-img"></image>
					<view>退款金额</view>
					<view>
						<text>{{ !shopData.refunedMoney ? 0 : shopData.refunedMoney }}</text>
						元
					</view>
				</view>
			</view>-->
			<view class="business-order-gl-header">
				<image src="/static/icon/business-order.png" class="business-order-icon"></image>
				<text>礼品卡管理</text>
			</view>
			<view class="business-order-gl-list">
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
					<image src="/static/icon/liushui_icon.png" class="business-order-gl-li-img"></image>
					<view>总流水数</view>
					<view>
						<text>{{ !giftCardData.allCountToday ? 0 : giftCardData.allCountToday }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="0">
					<image src="/static/icon/dairuzhang_icon.png" class="business-order-gl-li-img"></image>
					<view>未入账数</view>
					<view>
						<text>{{ !giftCardData.unCountedToday ? 0 : giftCardData.unCountedToday }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="1">
					<image src="/static/icon/yiruzhang_icon.png" class="business-order-gl-li-img"></image>
					<view>待结算数</view>
					<view>
						<text>{{ !giftCardData.countedToday ? 0 : giftCardData.countedToday }}</text>
						单
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="2">
					<image src="/static/icon/yijiesuan_icon.png" class="business-order-gl-li-img"></image>
					<view>已结算数</view>
					<view>
						<text>{{ !giftCardData.settledToday ? 0 : giftCardData.settledToday }}</text>
						单
					</view>
				</view>
			</view>
			<view class="business-order-gl-list">
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="-1">
					<image src="/static/icon/liushui1_icon.png" class="business-order-gl-li-img"></image>
					<view>总流水金额</view>
					<view>
						<text>{{ !giftCardData.allCountMoneyToday ? 0 : giftCardData.allCountMoneyToday }}</text>
						元
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="0">
					<image src="/static/icon/dai1_icon.png" class="business-order-gl-li-img"></image>
					<view>未入账金额</view>
					<view>
						<text>{{ !giftCardData.unCountedMoneyToday ? 0 : giftCardData.unCountedMoneyToday }}</text>
						元
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="1">
					<image src="/static/icon/yi1_icon.png" class="business-order-gl-li-img"></image>
					<view>待结算金额</view>
					<view>
						<text>{{ !giftCardData.countedMoneyToday ? 0 : giftCardData.countedMoneyToday }}</text>
						元
					</view>
				</view>
				<view class="business-order-gl-li" @tap="onJumpGiftCardUseRecordList" data-sts="2">
					<image src="/static/icon/jiesuan1_icon.png" class="business-order-gl-li-img"></image>
					<view>已结算金额</view>
					<view>
						<text>{{ !giftCardData.settledMoneyToday ? 0 : giftCardData.settledMoneyToday }}</text>
						元
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import {giftCardShopCenterInfo} from "../../api/tz/giftCard";

  export default {
		data() {
			return {
				giftCardData: {
					allCountToday: false,
					unCountedToday: false,
					countedToday: false,
					settledToday: false,
					allCountMoneyToday: false,
					unCountedMoneyToday: false,
					countedMoneyToday: false,
					settledMoneyToday: false
				},
				//订单量 成交量 成交额 退款额
				shopData: {
					allCountToday: false,
					payedToday: false,
					payedMoneyToday: false,
					refunedMoneyToday: false,
					finishedTotal: false,
					unFinishedTotal: false,
					sendTotal: false,
					refunedMoney: false
				},
				//已完成订单 代付款 待发货 售后
				shopLogoUrl: null,
				shopName: ''
			};
		}
		/**
		 * 生命周期函数--监听页面加载
		 */
		,
		onLoad: function(options) {},
		/**
		 * 生命周期函数--监听页面初次渲染完成
		 */
		onReady: function() {
			uni.navigateTo({
				url: '/pages/user/user'
			});
		},
		/**
		 * 生命周期函数--监听页面显示
		 */
		onShow: function() {
			var that = this;
			// 查看是否授权
			if (this.isAuthInfo) {

				// var status = ths.data.status
				uni.showLoading();
        giftCardShopCenterInfo()
          .then(res=>{
            uni.hideLoading();
            that.setData({
              shopData: res.data.shopData,
              //订单量 成交量 成交额 退款额
              giftCardData: res.data.giftCardData, //订单量 成交量 成交额 退款额
              //订单量 成交量 成交额 退款额
              shopName: res.data.shopName,
              shopLogoUrl: res.data.shopLogoUrl ? config.picDomain + res.shopLogoUrl : null
            });
          })

			}

		},
		/**
		 * 生命周期函数--监听页面隐藏
		 */
		onHide: function() {},
		/**
		 * 生命周期函数--监听页面卸载
		 */
		onUnload: function() {},
		/**
		 * 页面相关事件处理函数--监听用户下拉动作
		 */
		onPullDownRefresh: function() {},
		/**
		 * 页面上拉触底事件的处理函数
		 */
		onReachBottom: function() {},
		/**
		 * 用户点击右上角分享
		 */
		onShareAppMessage: function() {},

    computed: {
      isAuthInfo() {
        return !!this.$store.getters.userId
      },
    },
		methods: {
			onGotUserInfo: function(res) {
				http.updateUserInfo();
				uni.navigateBack({
					delta: 1
				});
			},

			onJumpOrderList: function(e) {
				var sts = e.currentTarget.dataset.sts;
				uni.navigateTo({
					url: '/pages/orderList/orderList?sts=' + sts + '&showType=1'
				});
			},

			onJumpGiftCardUseRecordList: function(e) {
				var sts = e.currentTarget.dataset.sts;
				uni.navigateTo({
					url: '/pages/giftcard/giftCard-order?settlementStatus=' + sts +
						'&showType=1&giftCardData=' + this.giftCardData
				});
			},

			bindGiftCardOrder: function() {
				uni.navigateTo({
					url: '/pages/giftcard/giftCard-order?giftCardData=' + this.giftCardData
				});
			}
		}
	};
</script>
<style>
	.business {
		height: 90px;
		background: #e43130;
		border-bottom-left-radius: 80px;
		border-bottom-right-radius: 80px;
		text-align: center;
		margin: 0 auto;
	}

	.business-adv {
		overflow: hidden;
		display: block;
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
		box-shadow: 3px 3px 10px rgba(0, 0, 0, 0.2);
		margin: auto;
	}

	.business-adv-img {
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
	}

	.business-adv-img1 {
		width: 100rpx;
		height: 100rpx;
		border-radius: 0px;
	}

	.business-username {
		color: #fff;
		font-size: 14px;
		margin-top: 10px;
		font-weight: bold;
		clear: both;
	}

	.business-order {
		margin-top: 10px;
		background: #fff;
		overflow: hidden;
	}

	.business-order-li {
		width: 33%;
		float: left;
		text-align: center;
		padding: 15px 0px;
	}

	.business-order-text {
		display: block;
		line-height: 25px;
		font-size: 14px;
		color: #454647;
	}

	.business-order-li .business-order-text:first-child {
		color: #e43130;
		font-weight: bold;
	}

	.container {
		overflow: hidden;
		min-height: 100vh;
	}

	.business-order-gl {
		margin-top: 10px;
		background: #fff;
		overflow: hidden;
	}

	.business-order-gl-header {
		padding: 10px;
		line-height: 25px;
		border-bottom: 1px solid #ededed;
		overflow: hidden;
	}

	.business-order-icon {
		width: 25px;
		height: 25px;
		float: left;
	}

	.business-order-gl-header text {
		float: left;
	}

	.business-order-gl-list {
		padding: 10px 0px;
		overflow: hidden;
		clear: both;
	}

	.business-order-gl-li {
		width: 25%;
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
