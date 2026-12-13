<template>
  <wd-popup v-model="visible" position="bottom" custom-style="border-radius: 32rpx 32rpx 0 0;" @close="close">
    <view v-if="goods" class="sku-sheet safe-bottom">
      <view class="sheet-header">
        <image
          class="thumb"
          :src="resolveImageUrl(matchedSku?.logo || goods.logo, '/static/empty.png')"
          mode="aspectFill"
        />
        <view class="meta">
          <view class="price-text">
            <text class="price-symbol">¥</text>
            <text class="price-big">{{ formatPrice(currentPrice) }}</text>
          </view>
          <text class="stock">库存 {{ currentStock }} 件</text>
          <text class="selected-tip ellipsis-1">
            {{ selectedLabel ? `已选：${selectedLabel}` : '请选择商品规格' }}
          </text>
        </view>
        <view class="close-btn" @click="close">
          <wd-icon name="close" size="18px" color="#64748B" />
        </view>
      </view>

      <scroll-view scroll-y class="spec-scroll">
        <view v-for="group in goods.specList || []" :key="group.specId" class="spec-group">
          <text class="group-title">{{ group.name }}</text>
          <view class="spec-tags">
            <view
              v-for="val in group.valueList"
              :key="val.specValueId"
              class="spec-tag"
              :class="{ active: selectedMap[group.specId] === val.specValueId }"
              @click="selectSpec(group.specId, val.specValueId)"
            >
              {{ val.specValue }}
            </view>
          </view>
        </view>

        <view class="qty-row">
          <text class="group-title">购买数量</text>
          <wd-input-number v-model="buyNum" :min="1" :max="Math.max(1, currentStock)" />
        </view>
      </scroll-view>

      <view class="sheet-actions">
        <button
          v-if="mode !== 'buy'"
          class="action-btn secondary"
          :disabled="currentStock <= 0"
          @click="handleConfirm('cart')"
        >
          加入购物车
        </button>
        <button
          v-if="mode !== 'cart'"
          class="action-btn btn-primary-gradient"
          :disabled="currentStock <= 0"
          @click="handleConfirm('buy')"
        >
          {{ currentStock > 0 ? '立即购买' : '暂时缺货' }}
        </button>
      </view>
    </view>
  </wd-popup>
</template>

<script setup lang="ts">
import { computed, reactive, ref, watch } from 'vue'
import type { GoodsItem, GoodsSku } from '@/types/api'
import { formatPrice, resolveImageUrl } from '@/utils/format'

const props = withDefaults(
  defineProps<{
    modelValue: boolean
    goods: GoodsItem | null
    mode?: 'all' | 'cart' | 'buy'
  }>(),
  { mode: 'all' }
)

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'confirm', payload: { action: 'cart' | 'buy'; skuId: number; buyNum: number }): void
}>()

const visible = computed({
  get: () => props.modelValue,
  set: (v) => emit('update:modelValue', v)
})

const buyNum = ref(1)
const selectedMap = reactive<Record<number, number>>({})

watch(
  () => props.goods,
  (g) => {
    buyNum.value = 1
    Object.keys(selectedMap).forEach((k) => delete selectedMap[Number(k)])
    if (g?.specList?.length) {
      g.specList.forEach((grp) => {
        if (grp.valueList?.length) {
          selectedMap[grp.specId] = grp.valueList[0].specValueId
        }
      })
    }
  },
  { immediate: true }
)

function selectSpec(specId: number, valueId: number) {
  selectedMap[specId] = valueId
}

const matchedSku = computed<GoodsSku | null>(() => {
  const g = props.goods
  if (!g?.skuList?.length) return null
  if (!g.specList?.length) return g.skuList[0]
  const ids = g.specList.map((s) => selectedMap[s.specId]).filter(Boolean)
  const key = ids.join('-')
  return g.skuList.find((sku) => sku.specIds === key) || g.skuList[0]
})

const currentPrice = computed(() => matchedSku.value?.price ?? props.goods?.price ?? 0)
const currentStock = computed(() => matchedSku.value?.stock ?? props.goods?.stock ?? 0)

const selectedLabel = computed(() => {
  if (!props.goods?.specList?.length) return '默认规格'
  return props.goods.specList
    .map((grp) => grp.valueList.find((v) => v.specValueId === selectedMap[grp.specId])?.specValue)
    .filter(Boolean)
    .join(' / ')
})

function close() {
  visible.value = false
}

function handleConfirm(action: 'cart' | 'buy') {
  if (currentStock.value <= 0) {
    uni.showToast({ title: '该规格库存不足', icon: 'none' })
    return
  }
  emit('confirm', {
    action,
    skuId: matchedSku.value?.id || 0,
    buyNum: buyNum.value
  })
  close()
}
</script>

<style lang="scss" scoped>
.sku-sheet {
  background: #ffffff;
  padding: 28rpx 32rpx 24rpx;
}

.sheet-header {
  display: flex;
  align-items: flex-start;
  padding-bottom: 24rpx;
  border-bottom: 1rpx solid #f1f5f9;
}

.thumb {
  width: 164rpx;
  height: 164rpx;
  border-radius: 18rpx;
  background: #f1f5f9;
  flex-shrink: 0;
}

.meta {
  flex: 1;
  min-width: 0;
  padding: 6rpx 20rpx;
  display: flex;
  flex-direction: column;
  gap: 8rpx;
}

.price-big {
  font-size: 40rpx;
}

.stock {
  font-size: 24rpx;
  color: #64748b;
}

.selected-tip {
  font-size: 24rpx;
  color: #0f172a;
}

.close-btn {
  padding: 8rpx;
}

.spec-scroll {
  max-height: 560rpx;
  padding: 20rpx 0;
}

.spec-group {
  margin-bottom: 24rpx;
}

.group-title {
  display: block;
  font-size: 26rpx;
  font-weight: 600;
  color: #0f172a;
  margin-bottom: 16rpx;
}

.spec-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 16rpx;
}

.spec-tag {
  padding: 12rpx 26rpx;
  border-radius: 999rpx;
  font-size: 24rpx;
  background: #f1f5f9;
  color: #334155;
  border: 2rpx solid transparent;

  &.active {
    background: #e6f7f7;
    color: #008b8b;
    border-color: #00acac;
    font-weight: 600;
  }
}

.qty-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-top: 16rpx;
  border-top: 1rpx solid #f1f5f9;

  .group-title {
    margin-bottom: 0;
  }
}

.sheet-actions {
  display: flex;
  gap: 20rpx;
  padding-top: 20rpx;
}

.action-btn {
  flex: 1;
  height: 84rpx;
  line-height: 84rpx;
  font-size: 28rpx;
  border-radius: 999rpx;
  font-weight: 600;

  &.secondary {
    background: #e6f7f7;
    color: #008b8b;
    border: none;
  }
}
</style>
