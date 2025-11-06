<template>
  <div class="dashboard-container">
    <h2 class="page-title">数据概览</h2>

    <!-- 统计卡片 -->
    <div class="stats-grid">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon users">
            <el-icon><User /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.totalUsers || 0 }}</div>
            <div class="stat-label">总用户数</div>
          </div>
        </div>
      </el-card>

      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon stations">
            <el-icon><Location /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.totalStations || 0 }}</div>
            <div class="stat-label">充电站数</div>
          </div>
        </div>
      </el-card>

      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon orders">
            <el-icon><Document /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.totalOrders || 0 }}</div>
            <div class="stat-label">总订单数</div>
          </div>
        </div>
      </el-card>

      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon revenue">
            <el-icon><Money /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">¥{{ stats.totalRevenue?.toFixed(2) || '0.00' }}</div>
            <div class="stat-label">总收益</div>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 图表区域 -->
    <div class="charts-grid">
      <el-card class="chart-card">
        <div class="card-header">
          <h3>充电量趋势</h3>
          <el-radio-group v-model="electricityPeriod" size="small" @change="loadChartData">
            <el-radio-button value="week">近7天</el-radio-button>
            <el-radio-button value="month">近30天</el-radio-button>
          </el-radio-group>
        </div>
        <div class="chart-wrapper">
          <v-chart :option="electricityChartOption" autoresize />
        </div>
      </el-card>

      <el-card class="chart-card">
        <div class="card-header">
          <h3>收益统计</h3>
          <el-radio-group v-model="revenuePeriod" size="small" @change="loadChartData">
            <el-radio-button value="week">近7天</el-radio-button>
            <el-radio-button value="month">近30天</el-radio-button>
          </el-radio-group>
        </div>
        <div class="chart-wrapper">
          <v-chart :option="revenueChartOption" autoresize />
        </div>
      </el-card>

      <el-card class="chart-card">
        <div class="card-header">
          <h3>充电桩使用率</h3>
        </div>
        <div class="chart-wrapper">
          <v-chart :option="pileUsageChartOption" autoresize />
        </div>
      </el-card>

      <el-card class="chart-card">
        <div class="card-header">
          <h3>订单状态分布</h3>
        </div>
        <div class="chart-wrapper">
          <v-chart :option="orderStatusChartOption" autoresize />
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { LineChart, BarChart, PieChart } from 'echarts/charts'
import {
  TitleComponent,
  TooltipComponent,
  GridComponent,
  LegendComponent
} from 'echarts/components'
import VChart from 'vue-echarts'
import { getDashboardStats } from '@/api/admin'

use([
  CanvasRenderer,
  LineChart,
  BarChart,
  PieChart,
  TitleComponent,
  TooltipComponent,
  GridComponent,
  LegendComponent
])

const stats = ref({})
const electricityPeriod = ref('week')
const revenuePeriod = ref('week')

// 充电量趋势图表配置
const electricityChartOption = ref({
  tooltip: {
    trigger: 'axis'
  },
  xAxis: {
    type: 'category',
    data: [],
    boundaryGap: false
  },
  yAxis: {
    type: 'value',
    name: '充电量(kWh)'
  },
  series: [{
    name: '充电量',
    type: 'line',
    data: [],
    smooth: true,
    areaStyle: {
      color: {
        type: 'linear',
        x: 0,
        y: 0,
        x2: 0,
        y2: 1,
        colorStops: [{
          offset: 0,
          color: 'rgba(0, 168, 112, 0.3)'
        }, {
          offset: 1,
          color: 'rgba(0, 168, 112, 0.05)'
        }]
      }
    },
    lineStyle: {
      color: '#00A870',
      width: 3
    },
    itemStyle: {
      color: '#00A870'
    }
  }],
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  }
})

// 收益统计图表配置
const revenueChartOption = ref({
  tooltip: {
    trigger: 'axis'
  },
  xAxis: {
    type: 'category',
    data: []
  },
  yAxis: {
    type: 'value',
    name: '收益(元)'
  },
  series: [{
    name: '收益',
    type: 'bar',
    data: [],
    itemStyle: {
      color: {
        type: 'linear',
        x: 0,
        y: 0,
        x2: 0,
        y2: 1,
        colorStops: [{
          offset: 0,
          color: '#FF9500'
        }, {
          offset: 1,
          color: '#FF9500'
        }]
      },
      borderRadius: [8, 8, 0, 0]
    },
    barWidth: '40%'
  }],
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  }
})

// 充电桩使用率图表配置
const pileUsageChartOption = ref({
  tooltip: {
    trigger: 'item',
    formatter: '{b}: {c}个 ({d}%)'
  },
  legend: {
    orient: 'vertical',
    left: 'left'
  },
  series: [{
    name: '充电桩状态',
    type: 'pie',
    radius: ['40%', '70%'],
    center: ['60%', '50%'],
    avoidLabelOverlap: false,
    itemStyle: {
      borderRadius: 10,
      borderColor: '#fff',
      borderWidth: 2
    },
    label: {
      show: false
    },
    emphasis: {
      label: {
        show: true,
        fontSize: 16,
        fontWeight: 'bold'
      }
    },
    labelLine: {
      show: false
    },
    data: [
      { value: 0, name: '空闲', itemStyle: { color: '#34C759' } },
      { value: 0, name: '充电中', itemStyle: { color: '#FF9500' } },
      { value: 0, name: '维护中', itemStyle: { color: '#A1A1A6' } },
      { value: 0, name: '离线', itemStyle: { color: '#FF3B30' } }
    ]
  }]
})

// 订单状态分布图表配置
const orderStatusChartOption = ref({
  tooltip: {
    trigger: 'item',
    formatter: '{b}: {c}个 ({d}%)'
  },
  legend: {
    bottom: '0%',
    left: 'center'
  },
  series: [{
    name: '订单状态',
    type: 'pie',
    radius: '65%',
    center: ['50%', '45%'],
    data: [
      { value: 0, name: '充电中', itemStyle: { color: '#FF9500' } },
      { value: 0, name: '已完成', itemStyle: { color: '#34C759' } },
      { value: 0, name: '已取消', itemStyle: { color: '#A1A1A6' } }
    ],
    emphasis: {
      itemStyle: {
        shadowBlur: 10,
        shadowOffsetX: 0,
        shadowColor: 'rgba(0, 0, 0, 0.5)'
      }
    }
  }]
})

const loadChartData = async () => {
  try {
    const res = await getDashboardStats()
    const data = res.data

    stats.value = {
      totalUsers: data.totalUsers || 128,
      totalStations: data.totalStations || 12,
      totalOrders: data.totalOrders || 1543,
      totalRevenue: data.totalRevenue || 25678.50
    }

    // 模拟充电量数据
    const days = electricityPeriod.value === 'week' ? 7 : 30
    const electricityDates = []
    const electricityData = []
    for (let i = days - 1; i >= 0; i--) {
      const date = new Date()
      date.setDate(date.getDate() - i)
      electricityDates.push(`${date.getMonth() + 1}/${date.getDate()}`)
      electricityData.push(Math.floor(Math.random() * 500 + 200))
    }
    electricityChartOption.value.xAxis.data = electricityDates
    electricityChartOption.value.series[0].data = electricityData

    // 模拟收益数据
    const revenueDays = revenuePeriod.value === 'week' ? 7 : 30
    const revenueDates = []
    const revenueData = []
    for (let i = revenueDays - 1; i >= 0; i--) {
      const date = new Date()
      date.setDate(date.getDate() - i)
      revenueDates.push(`${date.getMonth() + 1}/${date.getDate()}`)
      revenueData.push(Math.floor(Math.random() * 2000 + 500))
    }
    revenueChartOption.value.xAxis.data = revenueDates
    revenueChartOption.value.series[0].data = revenueData

    // 模拟充电桩使用率数据
    pileUsageChartOption.value.series[0].data = [
      { value: data.pileStats?.available || 45, name: '空闲' },
      { value: data.pileStats?.charging || 28, name: '充电中' },
      { value: data.pileStats?.maintenance || 5, name: '维护中' },
      { value: data.pileStats?.offline || 2, name: '离线' }
    ]

    // 模拟订单状态数据
    orderStatusChartOption.value.series[0].data = [
      { value: data.orderStats?.charging || 35, name: '充电中' },
      { value: data.orderStats?.completed || 1420, name: '已完成' },
      { value: data.orderStats?.cancelled || 88, name: '已取消' }
    ]
  } catch (error) {
    console.error('加载仪表盘数据失败:', error)
    // 使用模拟数据
    stats.value = {
      totalUsers: 128,
      totalStations: 12,
      totalOrders: 1543,
      totalRevenue: 25678.50
    }
  }
}

onMounted(() => {
  loadChartData()
})
</script>

<style scoped lang="scss">
.dashboard-container {
  .page-title {
    font-size: 24px;
    font-weight: 600;
    color: var(--text-primary);
    margin-bottom: 24px;
  }

  .stats-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 24px;
    margin-bottom: 24px;

    @media (max-width: 1200px) {
      grid-template-columns: repeat(2, 1fr);
    }

    @media (max-width: 768px) {
      grid-template-columns: 1fr;
    }

    .stat-card {
      .stat-content {
        display: flex;
        align-items: center;

        .stat-icon {
          width: 64px;
          height: 64px;
          border-radius: var(--radius-md);
          display: flex;
          align-items: center;
          justify-content: center;
          margin-right: 16px;

          .el-icon {
            font-size: 32px;
            color: white;
          }

          &.users {
            background: linear-gradient(135deg, #667eea, #764ba2);
          }

          &.stations {
            background: linear-gradient(135deg, #00A870, #008C5E);
          }

          &.orders {
            background: linear-gradient(135deg, #FF9500, #FF7700);
          }

          &.revenue {
            background: linear-gradient(135deg, #FF3B30, #E52520);
          }
        }

        .stat-info {
          flex: 1;

          .stat-value {
            font-size: 28px;
            font-weight: 600;
            color: var(--text-primary);
            margin-bottom: 4px;
          }

          .stat-label {
            font-size: 14px;
            color: var(--text-secondary);
          }
        }
      }
    }
  }

  .charts-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 24px;

    @media (max-width: 1200px) {
      grid-template-columns: 1fr;
    }

    .chart-card {
      .card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;

        h3 {
          font-size: 16px;
          font-weight: 600;
          color: var(--text-primary);
        }
      }

      .chart-wrapper {
        height: 350px;
      }
    }
  }
}
</style>
