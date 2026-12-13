<template>
  <span>
    <template v-for="(dict, index) in options">
      <!-- 默认样式 -->
      <span
        v-if="dict.colorType === 'default' || dict.colorType === '' || dict.colorType === undefined"
        :key="dict.value"
        :index="index"
        :class="dict.cssClass"
        >{{ dict.label }}</span
      >
      <!-- Tag 样式 -->
      <el-tag
        v-else
        :key="dict.value"
        :disable-transitions="true"
        :index="index"
        :type="dict.colorType"
        :class="dict.cssClass"
      >
        {{ dict.label }}
      </el-tag>
    </template>
  </span>
</template>

<script>
export default {
  name: 'DictTag',
  props: {
    type: String,
    value: [Number, String, Boolean, Array]
  },
  computed: {
    options() {
      return this.getDictDatas2(this.type, this.value)
    }
  }
}
</script>
<style scoped>
.el-tag + .el-tag {
  margin-left: 10px;
}
</style>
