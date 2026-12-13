/* * Copyright 2019-2020 YunChaoq */
<template>
  <el-row>
    <el-col :span="12">
      <SystemDictTypeDataIndex @row-click="onDictClick" />
    </el-col>
    <el-col :span="12">
      <SystemDictDataDataIndex :dict="dict" />
    </el-col>
  </el-row>
</template>
<script>
import SystemDictTypeDataIndex from '@/views/system/systemDictType/SystemDictTypeDataIndex.vue'
import SystemDictDataDataIndex from '@/views/system/systemDictData/index.vue'
export default {
  components: { SystemDictDataDataIndex, SystemDictTypeDataIndex },
  data() {
    return {
      dict: {}
    }
  },
  methods: {
    onDictClick(dict) {
      this.dict = dict
    }
  }
}
</script>
<style lang="scss" scoped>
.mod-system-dictType {
}
:deep(.avue-form__group) {
  background: #f5f5f5;
  padding: 10px;
  border-radius: 3px;
  margin-bottom: 3px;
  border: solid 1px #cccccc;
}
</style>
