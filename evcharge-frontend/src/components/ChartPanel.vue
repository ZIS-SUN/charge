<template>
  <el-card class="chart-panel">
    <div class="panel-header" v-if="title || $slots.header">
      <slot name="header">
        <h3>{{ title }}</h3>
      </slot>
      <div class="header-actions" v-if="$slots.actions">
        <slot name="actions"></slot>
      </div>
    </div>
    <div class="panel-body">
      <div v-if="loading" class="loading-state">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>加载中...</p>
      </div>
      <div v-else-if="!hasData" class="empty-state">
        <el-empty :description="emptyText" />
      </div>
      <div v-else class="chart-container" :style="{ height: height }">
        <v-chart :option="option" :autoresize="true" />
      </div>
    </div>
  </el-card>
</template>

<script setup>
import { computed } from 'vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import VChart from 'vue-echarts'

use([CanvasRenderer])

const props = defineProps({
  title: {
    type: String,
    default: ''
  },
  option: {
    type: Object,
    required: true
  },
  loading: {
    type: Boolean,
    default: false
  },
  height: {
    type: String,
    default: '400px'
  },
  emptyText: {
    type: String,
    default: '暂无数据'
  }
})

const hasData = computed(() => {
  // 检查是否有数据
  if (!props.option || !props.option.series) return false
  return props.option.series.some(s => {
    if (Array.isArray(s.data)) {
      return s.data.length > 0
    }
    return false
  })
})
</script>

<style scoped lang="scss">
.chart-panel {
  .panel-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;

    h3 {
      font-size: 18px;
      font-weight: 600;
      color: var(--text-primary);
      margin: 0;
    }
  }

  .panel-body {
    .loading-state,
    .empty-state {
      padding: 60px 0;
      text-align: center;
      color: var(--text-secondary);

      .el-icon {
        font-size: 48px;
        margin-bottom: 16px;
      }

      p {
        font-size: 14px;
        margin: 0;
      }
    }

    .chart-container {
      width: 100%;
    }
  }
}
</style>
