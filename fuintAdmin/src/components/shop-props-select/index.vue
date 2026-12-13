<template>
  <el-cascader
    :props="shopProvinceProps"
    v-model="dataModelData"
    :options="options"
    @change="onChange"
  />
</template>
<script>
import { listByPropTypeShopPropType } from '../../api/tz/tzShopPropType'

export default {
  props: {
    onChange: null,
    multiple: true,
    valueType: {
      type: String,
      default: 'label'
    },
    dataModel: null
  },
  data() {
    return {
      options: [],
      dataModelData: this.dataModel,
      shopProvinceProps: {
        multiple: this.multiple,
        value: this.valueType,
        label: 'label'
      }
    }
  },
  created() {
    listByPropTypeShopPropType({}).then(({ data }) => {
      this.options = data
    })
  },
  methods: {}
}
</script>
