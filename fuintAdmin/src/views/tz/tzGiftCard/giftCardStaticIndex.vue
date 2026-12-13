<template>
  <div class="mod-home">
    <el-card>
      <div class="realtime-situation">
        <!-- 栏目标题行 -->
        <!--        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">实时概况</span>
          <span class="title-time">更新时间：{{ nowDate }}</span>
        </div>
        &lt;!&ndash; /栏目标题行 &ndash;&gt;
        <el-card v-show="currentUserInfo.roleGiftCardManager">
          <avue-data-panel :option="dataPannelOption" />
        </el-card>-->
        <!-- 实时概况 -->
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">总数据统计</span>
          <span class="title-time">更新时间：{{ nowDate }}</span>
        </div>
        <el-row>
          <el-col :span="24">
            <el-card class="box-card">
              <avue-data-icons :option="dataCardOptionAll" />
            </el-card>
          </el-col>
        </el-row>
        <div class="whole-plate" v-for="(value, key) in staticDataPutonStatus" :key="key">
          <div class="title-line">
            <p class="blue-vertical"></p>
            <span class="title-txt">{{ key }}</span>
          </div>
          <avue-data-display :option="value" />
        </div>
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">当天数据统计</span>
        </div>
        <el-row>
          <el-col :span="24">
            <el-card class="box-card">
              <avue-data-icons :option="dataCardOptionToday" />
            </el-card>
          </el-col>
        </el-row>
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">当月数据统计</span>
        </div>
        <el-row>
          <el-col :span="24">
            <el-card class="box-card">
              <avue-data-icons :option="dataCardOptionMonth" />
            </el-card>
          </el-col>
        </el-row>
        <!--        <el-row>
          <el-col :span="10">
            <el-card class="box-card">
              <avue-data-icons :option="dataCardOption" />
            </el-card>
          </el-col>
          <el-col :span="14">
            &lt;!&ndash; 消费统计图表 &ndash;&gt;
            <el-card v-show="currentUserInfo.roleGiftCardManager" class="box-card">
              <div slot="header" class="clearfix">
                <span><p class="blue-vertical"></p> 消费统计</span>
                <el-button
                  v-if="isAuth('platform:giftCard:staticDownload')"
                  style="float: right; padding: 3px 0; margin-right: 10px"
                  type="text"
                  @click="onDownloadStaticGiftCardRecord"
                  >导出数据</el-button
                >
              </div>
              <div class="title-bar">
                <span>
                  <el-radio-group
                    v-model="giftCardRecordEchart.dateType.value"
                    size="small"
                    @change="handleDateTypeChange"
                  >
                    <el-radio-button
                      v-for="(item, index) in giftCardRecordEchart.dateType.data"
                      :key="index"
                      :label="item.value"
                      >{{ item.label }}</el-radio-button
                    >
                  </el-radio-group>
                </span>
                <avue-date
                  v-model="giftCardRecordEchart.dateGroup"
                  type="daterange"
                  :default="true"
                  :picker-options="pickerOptions"
                  format="yyyy年MM月dd日"
                  value-format="yyyy-MM-dd"
                  :size="'medium'"
                  @change="dateGroupChange"
                />
              </div>
              <div class="avue-echart avue-echart-bar">
                <div id="giftCardRecordEchart" :style="{ width: '100%', height: '300px' }"></div>
              </div>
            </el-card>
            &lt;!&ndash; 入库统计图表 &ndash;&gt;
            <el-card
              v-show="currentUserInfo.roleGiftCardManager || currentUserInfo.roleStoreManager"
              class="box-card"
            >
              <div slot="header" class="clearfix">
                <span><p class="blue-vertical"></p> 入库统计</span>
                <el-button
                  v-if="isAuth('platform:giftCard:staticDownload')"
                  style="float: right; padding: 3px 0; margin-right: 10px"
                  type="text"
                  @click="onDownloadStaticGiftCard($event, 'ruku')"
                  >导出数据</el-button
                >
              </div>
              <div class="title-bar">
                <span>
                  <el-radio-group
                    v-model="giftCardRukuEchart.dateType.value"
                    size="small"
                    @change="handleDateTypeRukuChange"
                  >
                    <el-radio-button
                      v-for="(item, index) in giftCardRukuEchart.dateType.data"
                      :key="index"
                      :label="item.value"
                      >{{ item.label }}</el-radio-button
                    >
                  </el-radio-group>
                </span>
                <avue-date
                  v-model="giftCardRukuEchart.dateGroup"
                  type="daterange"
                  :default="true"
                  :picker-options="pickerOptions"
                  format="yyyy年MM月dd日"
                  value-format="yyyy-MM-dd"
                  :size="'medium'"
                  @change="dateGroupRukuChange"
                />
              </div>
              <div class="avue-echart avue-echart-bar">
                <div id="giftCardRukuEchart" :style="{ width: '100%', height: '300px' }"></div>
              </div>
            </el-card>
            &lt;!&ndash; 出库统计图表 &ndash;&gt;
            <el-card class="box-card">
              <div slot="header" class="clearfix">
                <span><p class="blue-vertical"></p> 出库统计</span>
                <el-button
                  v-if="isAuth('platform:giftCard:staticDownload')"
                  style="float: right; padding: 3px 0; margin-right: 10px"
                  type="text"
                  @click="onDownloadStaticGiftCard($event, 'chuku')"
                  >导出数据</el-button
                >
              </div>
              <div class="title-bar">
                <span>
                  <el-radio-group
                    v-model="giftCardChukuEchart.dateType.value"
                    size="small"
                    @change="handleDateTypeChukuChange"
                  >
                    <el-radio-button
                      v-for="(item, index) in giftCardChukuEchart.dateType.data"
                      :key="index"
                      :label="item.value"
                      >{{ item.label }}</el-radio-button
                    >
                  </el-radio-group>
                </span>
                <avue-date
                  v-model="giftCardChukuEchart.dateGroup"
                  type="daterange"
                  :default="true"
                  :picker-options="pickerOptions"
                  format="yyyy年MM月dd日"
                  value-format="yyyy-MM-dd"
                  :size="'medium'"
                  @change="dateGroupChukuChange"
                />
              </div>
              <div class="avue-echart avue-echart-bar">
                <div id="giftCardChukuEchart" :style="{ width: '100%', height: '300px' }"></div>
              </div>
            </el-card>
            &lt;!&ndash; 开卡统计图表 &ndash;&gt;
            <el-card
              v-show="currentUserInfo.roleGiftCardManager || currentUserInfo.roleSellManager"
              class="box-card"
            >
              <div slot="header" class="clearfix">
                <span><p class="blue-vertical"></p> 开卡统计</span>
                <el-button
                  v-if="isAuth('platform:giftCard:staticDownload')"
                  style="float: right; padding: 3px 0; margin-right: 10px"
                  type="text"
                  @click="onDownloadStaticGiftCard($event, 'kaika')"
                  >导出数据</el-button
                >
              </div>
              <div class="title-bar">
                <span>
                  <el-radio-group
                    v-model="giftCardKaikaEchart.dateType.value"
                    size="small"
                    @change="handleDateTypeKaikaChange"
                  >
                    <el-radio-button
                      v-for="(item, index) in giftCardKaikaEchart.dateType.data"
                      :key="index"
                      :label="item.value"
                      >{{ item.label }}</el-radio-button
                    >
                  </el-radio-group>
                </span>
                <avue-date
                  v-model="giftCardKaikaEchart.dateGroup"
                  type="daterange"
                  :default="true"
                  :picker-options="pickerOptions"
                  format="yyyy年MM月dd日"
                  value-format="yyyy-MM-dd"
                  :size="'medium'"
                  @change="dateGroupKaikaChange"
                />
              </div>
              <div class="avue-echart avue-echart-bar">
                <div id="giftCardKaikaEchart" :style="{ width: '100%', height: '300px' }"></div>
              </div>
            </el-card>
          </el-col>
        </el-row>-->
      </div>
      <!--      <div v-show="currentUserInfo.roleGiftCardManager" class="whole-plate">
        &lt;!&ndash; 栏目标题行 &ndash;&gt;
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">整体看板</span>
        </div>
        &lt;!&ndash; /栏目标题行 &ndash;&gt;
        <avue-data-display :option="dataCardGroupOption" />
      </div>
      <div v-for="(value, key) in giftCardGroupsData" :key="key" class="whole-plate">
        &lt;!&ndash; 栏目标题行 &ndash;&gt;
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">分组看板-{{ key }}</span>
        </div>
        &lt;!&ndash; /栏目标题行 &ndash;&gt;
        <avue-data-display :option="value" />
      </div>
      <div v-for="(value, key) in staticDataPutonStatus" :key="key" class="whole-plate">
        &lt;!&ndash; 栏目标题行 &ndash;&gt;
        <div class="title-line">
          <p class="blue-vertical"></p>
          <span class="title-txt">{{ key }}</span>
        </div>
        &lt;!&ndash; /栏目标题行 &ndash;&gt;
        <avue-data-display :option="value" />
      </div>-->
      <!-- /整体看板 -->
    </el-card>
  </div>
</template>

<script>
import dayjs from 'dayjs'
import qs from 'qs'
import {
  giftCardDownloadStaticDataDateType,
  giftCardGetStaticDataDateType,
  giftCardStaticData,
  giftCardStaticDataGroups,
  giftCardStaticDataPutonStatus,
  giftCardUseRecordDownloadStaticDataDateType,
  giftCardUseRecordGetStaticDataDateType
} from '@/api/tz/giftCardStaticIndex'

export default {
  data() {
    let now = dayjs().format('YYYY-MM-DD')
    return {
      pickerOptions: {
        shortcuts: [
          {
            text: '今日',
            onClick(picker) {
              const end = new Date()
              const start = new Date()
              start.setTime(start.getTime())
              picker.$emit('pick', [start, end])
            }
          },
          {
            text: '昨日',
            onClick(picker) {
              const end = new Date()
              const start = new Date()
              start.setTime(start.getTime() - 3600 * 1000 * 24 * 1)
              picker.$emit('pick', [start, end])
            }
          },
          {
            text: '最近一周',
            onClick(picker) {
              const end = new Date()
              const start = new Date()
              start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
              picker.$emit('pick', [start, end])
            }
          },
          {
            text: '最近一个月',
            onClick(picker) {
              const end = new Date()
              const start = new Date()
              start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
              picker.$emit('pick', [start, end])
            }
          },
          {
            text: '最近三个月',
            onClick(picker) {
              const end = new Date()
              const start = new Date()
              start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
              picker.$emit('pick', [start, end])
            }
          }
        ]
      },
      giftCardRecordEchart: {
        id: 'giftCardRecordEchart',
        dateType: {
          value: 'day',
          data: [
            { label: '按天', value: 'day' },
            { label: '按月', value: 'month' }
          ]
        },
        dateGroup: [now, now],
        data: [],
        config: {
          width: '100%'
        },
        myChart: null
      },

      giftCardRukuEchart: {
        id: 'giftCardRukuEchart',
        dateType: {
          value: 'day',
          data: [
            { label: '按天', value: 'day' },
            { label: '按月', value: 'month' }
          ]
        },
        dateGroup: [now, now],
        data: [],
        config: {
          width: '100%'
        },
        myChart: null
      },

      giftCardChukuEchart: {
        id: 'giftCardChukuEchart',
        dateType: {
          value: 'day',
          data: [
            { label: '按天', value: 'day' },
            { label: '按月', value: 'month' }
          ]
        },
        dateGroup: [now, now],
        data: [],
        config: {
          width: '100%'
        },
        myChart: null
      },

      giftCardKaikaEchart: {
        id: 'giftCardKaikaEchart',
        dateType: {
          value: 'day',
          data: [
            { label: '按天', value: 'day' },
            { label: '按月', value: 'month' }
          ]
        },
        dateGroup: [now, now],
        data: [],
        config: {
          width: '100%'
        },
        myChart: null
      },
      dataPannelOption: {
        span: 8,
        decimals: 2,
        data: []
      },
      dataCardOptionAll: {
        span: 6,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      dataCardOptionToday: {
        span: 6,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      dataCardOptionMonth: {
        span: 6,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      dataCardGroupOption: {
        span: 2,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          // {
          //   count: 0,
          //   title: '扣点总金额',
          // },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      giftCardGroupsOption: {
        span: 2,
        decimals: 2,
        data: [
          {
            count: 0,
            title: '发放总金额'
          },
          {
            count: 0,
            title: '当日发放金额'
          },
          {
            count: 0,
            title: '当月发放金额'
          },
          {
            count: 0,
            title: '已结算金额'
          },
          // {
          //   count: 0,
          //   title: '扣点总金额',
          // },
          {
            count: 0,
            title: '待结算金额'
          }
        ]
      },
      value: [0, 1],
      sumPayActualTotal: 0.0,
      dataForm: {},
      nowActualTotal: [],
      payYesterdayActualTotal: [],
      dataArray: [],
      timeArray: [],
      nowDate: null,
      dataInfo: {},
      rate: [],
      refundRateInfo: [],
      refundRankForActualTotal: [],
      refundRankForCause: [],
      staticDataPutonStatus: {},
      giftCardGroupsData: {},
      merchantId: null
    }
  },
  watch: {
    '$store.state.user': {
      handler: function (val) {
        console.log('$store.state.user', val)
        this.merchantId = val?.merchantId || null
      },
      deep: true
    }
  },
  mounted() {
    this.onGetStaticData()
    this.onGetStaticDataPutonStatus()
    // this.onGetStaticDataGroupStatus()
    this.nowDate = dayjs().format('YYYY年MM月DD日 HH时mm分')
    let self = this
    // this.$nextTick(function () {
    //   setTimeout(function () {
    //     self.giftCardRecordEchart.myChart = self.$echarts.init(
    //       document.getElementById('giftCardRecordEchart')
    //     )
    //     self.giftCardRecordEchartDateChange()
    //     self.giftCardRukuEchart.myChart = self.$echarts.init(
    //       document.getElementById('giftCardRukuEchart')
    //     )
    //     self.giftCardRukuEchartDateChange()
    //     self.giftCardChukuEchart.myChart = self.$echarts.init(
    //       document.getElementById('giftCardChukuEchart')
    //     )
    //     self.giftCardChukuEchartDateChange()
    //     self.giftCardKaikaEchart.myChart = self.$echarts.init(
    //       document.getElementById('giftCardKaikaEchart')
    //     )
    //     self.giftCardKaikaEchartDateChange()
    //   }, 10)
    // })
  },
  methods: {
    dateGroupChange(val) {
      this.giftCardRecordEchartDateChange()
    },
    dateGroupRukuChange(val) {
      this.giftCardRukuEchartDateChange()
    },
    dateGroupChukuChange(val) {
      console.log('dateGroupChukuChange', val)
      this.giftCardChukuEchartDateChange()
    },
    dateGroupKaikaChange(val) {
      console.log('dateGroupKaikaChange', val)
      this.giftCardKaikaEchartDateChange()
    },
    handleDateTypeChange(val) {
      this.giftCardRecordEchartDateChange()
    },
    handleDateTypeRukuChange(val) {
      this.giftCardRukuEchartDateChange()
    },
    handleDateTypeChukuChange(val) {
      this.giftCardChukuEchartDateChange()
    },
    handleDateTypeKaikaChange(val) {
      this.giftCardKaikaEchartDateChange()
    },
    onDownloadStaticGiftCardRecord() {
      var params = this.genParams(this.giftCardRecordEchart)
      giftCardUseRecordDownloadStaticDataDateType(params)
    },
    onDownloadStaticGiftCard(e, dataType) {
      let dataParams = this.giftCardRukuEchart
      switch (dataType) {
        case 'ruku':
          dataParams = this.giftCardRukuEchart
          break
        case 'chuku':
          dataParams = this.giftCardChukuEchart
          break
        case 'kaika':
          dataParams = this.giftCardKaikaEchart
          break
      }
      var params = this.genParams(dataParams)
      params.dataType = dataType
      giftCardDownloadStaticDataDateType(params)
    },

    genParams(data) {
      var val = data.dateGroup
      var params = { dateType: data.dateType.value }
      if (val) {
        var vals = Array.isArray(val) ? val : val.split(',')
        if (vals.length > 1) {
          params.useTime = vals[0] + ' 00:00:00' + ',' + vals[1] + ' 23:59:59'
        } else {
          params.useTime = val + ' 00:00:00' + ',' + val + ' 23:59:59'
        }
      }
      return params
    },
    giftCardRecordEchartDateChange(val) {
      var self = this

      var params = this.genParams(this.giftCardRecordEchart)
      giftCardUseRecordGetStaticDataDateType(params).then(({ data }) => {
        var series1 = []
        var series2 = []
        var xAxisData = []
        if (data) {
          data.sort(function (a, b) {
            return dayjs(a.useTimeStr).isBefore(dayjs(b.useTimeStr)) ? -1 : 1
          })
          data.forEach((item, i) => {
            xAxisData.push(item.useTimeStr)
            series1.push(item.amount || 0)
            series2.push(item.totalNum || 0)
          })
        }
        var dataConfig = {
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'cross',
              crossStyle: {
                color: '#999'
              }
            }
          },
          toolbox: {
            feature: {
              dataView: { show: true, readOnly: false },
              magicType: { show: true, type: ['line', 'bar'] },
              restore: { show: true },
              saveAsImage: { show: true }
            }
          },
          legend: {
            data: ['金额', '数量']
          },
          xAxis: [
            {
              type: 'category',
              data: xAxisData,
              axisPointer: {
                type: 'shadow'
              }
            }
          ],
          yAxis: [
            {
              type: 'value',
              name: '金额',
              axisLabel: {
                formatter: '{value}元'
              }
            },
            {
              type: 'value',
              name: '数量',
              axisLabel: {
                formatter: '{value}单'
              }
            }
          ],
          series: [
            {
              name: '金额',
              type: 'bar',
              data: series1
            },
            {
              name: '数量',
              type: 'line',
              yAxisIndex: 1,
              data: series2
            }
          ]
        }

        // console.log('dataConfig', JSON.stringify(dataConfig))
        // self.giftCardRecordEchart.data = dataConfig
        self.$nextTick(function () {
          self.giftCardRecordEchart.myChart.resize()
          self.giftCardRecordEchart.myChart.setOption(dataConfig, true)
        })
      })
    },
    giftCardRukuEchartDateChange(val) {
      var self = this

      var params = this.genParams(this.giftCardRukuEchart)
      params.dataType = 'ruku'
      giftCardGetStaticDataDateType(params).then(({ data }) => {
        let dataConfig = self.getChartDataConfig(data)
        self.$nextTick(function () {
          self.giftCardRukuEchart.myChart.resize()
          self.giftCardRukuEchart.myChart.setOption(dataConfig, true)
        })
      })
    },
    giftCardChukuEchartDateChange(val) {
      var self = this

      var params = this.genParams(this.giftCardChukuEchart)
      params.dataType = 'chuku'
      giftCardGetStaticDataDateType(params).then(({ data }) => {
        let dataConfig = self.getChartDataConfig(data)
        self.$nextTick(function () {
          self.giftCardChukuEchart.myChart.resize()
          self.giftCardChukuEchart.myChart.setOption(dataConfig, true)
        })
      })
    },
    giftCardKaikaEchartDateChange(val) {
      var self = this

      var params = this.genParams(this.giftCardKaikaEchart)
      params.dataType = 'kaika'
      giftCardGetStaticDataDateType(params).then(({ data }) => {
        let dataConfig = self.getChartDataConfig(data)
        self.$nextTick(function () {
          self.giftCardKaikaEchart.myChart.resize()
          self.giftCardKaikaEchart.myChart.setOption(dataConfig, true)
        })
      })
    },

    getChartDataConfig(data) {
      var series1 = []
      var series2 = []
      var xAxisData = []
      if (data) {
        data.sort(function (a, b) {
          return dayjs(a.useTimeStr).isBefore(dayjs(b.useTimeStr)) ? -1 : 1
        })
        data.forEach((item, i) => {
          xAxisData.push(item.useTimeStr)
          series1.push(item.totalAmount || 0)
          series2.push(item.totalCount || 0)
        })
      }
      var dataConfig = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross',
            crossStyle: {
              color: '#999'
            }
          }
        },
        toolbox: {
          feature: {
            dataView: { show: true, readOnly: false },
            magicType: { show: true, type: ['line', 'bar'] },
            restore: { show: true },
            saveAsImage: { show: true }
          }
        },
        legend: {
          data: ['金额', '数量']
        },
        xAxis: [
          {
            type: 'category',
            data: xAxisData,
            axisPointer: {
              type: 'shadow'
            }
          }
        ],
        yAxis: [
          {
            type: 'value',
            name: '金额',
            axisLabel: {
              formatter: '{value}元'
            }
          },
          {
            type: 'value',
            name: '数量',
            axisLabel: {
              formatter: '{value}单'
            }
          }
        ],
        series: [
          {
            name: '金额',
            type: 'bar',
            data: series1
          },
          {
            name: '数量',
            type: 'line',
            yAxisIndex: 1,
            data: series2
          }
        ]
      }
      return dataConfig
    },
    onGetStaticData() {
      giftCardStaticData({}).then(({ data }) => {
        console.log('onGetStaticData {}', data)
        var dataPannelOption = []
        var allData = data.totalAmounts
          .map((item) => {
            if (item.title.indexOf('卡数') > -1) {
              item.icon = 'iconfont iconqia'
            } else {
              item.icon = 'iconfont iconiconmoney'
            }
            return item
          })
          .filter((item) => {
            if (
              item.title === '已结算金额' ||
              item.title === '待入账金额' ||
              item.title === '已入账金额' ||
              item.title === '扣点总金额'
            ) {
              dataPannelOption.push(item)
              return false
            }
            return true
          })
        this.dataCardOptionAll.data = allData.filter((item) => {
          return item.type === 'leiji'
        })
        this.dataCardOptionToday.data = allData.filter((item) => {
          return item.title.indexOf('今日') === 0 && item.type === 'default'
        })
        this.dataCardOptionMonth.data = allData.filter((item) => {
          return item.title.indexOf('当月') === 0 && item.type === 'default'
        })
        this.dataPannelOption.data = dataPannelOption
        this.dataCardGroupOption.data = data.totalAmountMoneyTypeGroups
      })
    },
    onGetStaticDataPutonStatus() {
      giftCardStaticDataPutonStatus().then(({ data }) => {
        if (data) {
          let tmpData = {}
          for (var key in data) {
            var item = data[key]
            tmpData[key] = {
              ...item,
              span: 6,
              decimals: 2,
              data: item
            }
          }

          this.staticDataPutonStatus = tmpData
        }
      })
    },
    onGetStaticDataGroupStatus() {
      giftCardStaticDataGroups().then(({ data }) => {
        if (data && data.giftCardGroups) {
          let res = {}
          for (var key in data.giftCardGroups) {
            var item = data.giftCardGroups[key]
            res[key] = {
              span: 3,
              decimals: 2,
              data: item,
              fontColor: '#000',
              fontSize: '12px'
            }
          }

          this.giftCardGroupsData = res
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.mod-home {
  // font-size: 1em;
  // line-height: 2em;
  // .strong {
  //   margin: 0;
  //   font-size: 17px;
  //   font-weight: bold;
  //   text-align: center;
  //   margin-bottom: 0.5em;
  // }
  // .content {
  //   font-size: 16px;
  //   padding: 0 30px;
  // }

  // 栏目标题行
  .title-line {
    background: #f8f8f8;
    padding: 12px;
    font-size: 14px;
    line-height: 1em;
  }

  .blue-vertical {
    display: inline-block;
    width: 3px;
    height: 1em;
    background: #155bd4;
    margin-right: 0.5em;
    vertical-align: middle;
  }

  .title-txt {
    color: #000;
    font-weight: bold;
    margin-right: 1em;
    vertical-align: middle;
  }

  .title-time {
    color: #999999;
    vertical-align: middle;
  }

  .realtime {
    display: flex;
    margin-top: 40px;
    margin-left: 20px;
    padding: 0;
  }

  .avue-data-panel {
    padding: 12px;
  }

  .title-bar {
    display: flex;
    flex-wrap: wrap;
    justify-content: space-around;
  }
  .avue-data-panel .item-icon {
    font-size: 52px;
  }
  /**
    实时概况
     */
  .realtime-situation {
    margin-bottom: 40px;
    //左边
    .realtime-left {
      flex: 1;
      width: 50%;
    }

    .pay-amount-text {
      font-weight: bold;
    }

    .pay-amount-num {
      font-size: 24px;
      min-height: 24px;
      font-weight: 700;
      margin: 10px 0;
      line-height: 24px;
    }

    .pay-amount-tips {
      color: #9b9b9b;
    }

    // 图表
    .realtime-chart-box {
      left: -40px !important;
      margin-top: 10px;
    }

    .wrapper__summary:nth-child(2) {
      margin-top: 120px;
    }

    // 右边
    .realtime-right {
      flex: 1;
      width: 50%;
    }

    .realtime .wrapper__summary {
      display: flex;
    }

    .realtime .wrapper__summary .summary__box {
      display: inline-flex;
      flex: 1;
      margin-left: 20px;
    }

    .realtime .wrapper__summary .summary__item {
      position: relative;
      width: 100%;
    }

    //客户数信息
    .customer-number-info {
      margin-left: 60px;
    }

    .text-tit {
      font-weight: 600;
    }

    .text-num {
      font-size: 24px;
      min-height: 24px;
      font-weight: 700;
      margin: 15px 0;
      line-height: 24px;
    }

    .text-tips {
      color: #9b9b9b;
    }

    // 客户数icon
    svg {
      fill: currentColor;
      vertical-align: middle;
    }

    .realtime .wrapper__summary .summary__svg {
      position: absolute;
      left: 0;
      top: 50%;
      transform: translateY(-50%);
    }
  }

  /**
    整体看板
     */
  .whole-plate {
    margin: 20px 0 30px;

    .related-income {
      margin: 30px 0 0 20px;
      display: flex;
      flex-wrap: wrap;
    }

    .related-income-item {
      flex: 1;
    }

    .item-tit {
      margin-bottom: 15px;
    }

    .item-num {
      height: 24px;
      line-height: 24px;
    }

    .item-num-price {
      font-size: 18px;
      font-weight: 700;
    }

    .item-num a {
      color: #155bd4;
      text-decoration: none;
    }

    .integral-plate {
      margin-top: 15px;
    }
  }

  /**
    退款看板
     */
  .refund-plate {
    //  上
    .refund-chart-box {
      display: flex;
      width: 100%;
      margin-top: 15px;

      .successed-refund,
      .refund-rate-box {
        display: flex;
        flex-direction: column;
        background: #fbfbfb;
        flex: 1;
        padding: 20px;
        box-sizing: border-box;
      }

      .successed-refund {
        margin-right: 10px;
      }

      .refund-chart-msg {
        margin-bottom: 25px;
      }

      .msg-tit {
        font-size: 15px;
        margin-bottom: 15px;
      }

      .msg-price {
        margin: 6px 0;
        line-height: 26px;
        padding: 0;
        font-size: 24px;
        font-weight: bold;
        line-height: 1em;
      }

      .msg-txt-p {
        width: 146px;
      }

      .compare {
        color: #9b9b9b;
        display: flex;
        justify-content: space-between;
        font-size: 12px;
        padding: 5px;
      }

      .compare-left {
        margin-right: 10px;
        white-space: nowrap;
      }
    }

    // 下
    .ranking-box {
      margin-top: 10px;
      display: flex;
      width: 100%;

      .ranking-left,
      .ranking-right {
        display: flex;
        flex-direction: column;
        background: #fbfbfb;
        flex: 1;
        padding: 20px;
        box-sizing: border-box;
      }

      .ranking-left {
        margin-right: 10px;
      }

      .ranking-title {
        font-weight: 700;
        color: #333;
        margin-bottom: 10px;
      }

      .table {
        width: 100%;
        border: none;

        tr {
          border: none;
          height: 3em;
          line-height: 3em;
          background: #fbfbfb;
        }

        td {
          border: none;
        }

        .table-tit-item {
          color: #999;
          text-align: left;
        }

        .rank {
          width: 15%;
        }

        .prod {
          width: 50%;
        }

        .ref {
          width: 20%;
        }

        .ranks {
          width: 12%;
        }

        .prods {
          width: 40%;
        }

        .refs {
          width: 20%;
        }

        .prop {
          width: 8%;
          // text-align: center;
        }
      }

      .no-data {
        height: 60px;
        line-height: 60px;
        text-align: center;
        font-size: 14px;
        color: #999;
      }
    }
  }
  :deep(.avue-data-display .count) {
    font-size: 18px;
  }
  :deep(.avue-data-display .title) {
    font-size: 14px;
  }
}
</style>
