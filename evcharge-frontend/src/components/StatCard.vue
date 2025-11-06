<template>
  <el-card class="stat-card" :class="variant" shadow="hover">
    <div class="stat-content">
      <div class="stat-icon" :class="variant">
        <el-icon>
          <component :is="icon" />
        </el-icon>
      </div>
      <div class="stat-info">
        <div class="stat-value">{{ value }}</div>
        <div class="stat-label">{{ label }}</div>
        <div v-if="trend !== null" class="stat-trend" :class="{ positive: trend > 0, negative: trend < 0 }">
          <el-icon v-if="trend > 0"><CaretTop /></el-icon>
          <el-icon v-else-if="trend < 0"><CaretBottom /></el-icon>
          <span>{{ Math.abs(trend) }}%</span>
        </div>
      </div>
    </div>
  </el-card>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  icon: {
    type: String,
    required: true
  },
  label: {
    type: String,
    required: true
  },
  value: {
    type: [String, Number],
    required: true
  },
  trend: {
    type: Number,
    default: null // 增长趋势百分比，正数表示增长，负数表示下降
  },
  variant: {
    type: String,
    default: 'primary', // primary, success, warning, danger, info
    validator: (value) => ['primary', 'success', 'warning', 'danger', 'info'].includes(value)
  }
})
</script>

<style scoped lang="scss">
.stat-card {
  transition: all 0.3s ease;
  cursor: pointer;

  &:hover {
    transform: translateY(-4px);
    box-shadow: var(--shadow-lg) !important;
  }

  .stat-content {
    display: flex;
    align-items: center;
    gap: 16px;

    .stat-icon {
      width: 64px;
      height: 64px;
      border-radius: var(--radius-md);
      display: flex;
      align-items: center;
      justify-content: center;
      flex-shrink: 0;

      .el-icon {
        font-size: 32px;
        color: white;
      }

      &.primary {
        background: linear-gradient(135deg, var(--primary-color), var(--primary-light));
      }

      &.success {
        background: linear-gradient(135deg, #34C759, #30D158);
      }

      &.warning {
        background: linear-gradient(135deg, #FF9500, #FF9F0A);
      }

      &.danger {
        background: linear-gradient(135deg, #FF3B30, #FF453A);
      }

      &.info {
        background: linear-gradient(135deg, #5AC8FA, #64D2FF);
      }
    }

    .stat-info {
      flex: 1;
      min-width: 0;

      .stat-value {
        font-size: 28px;
        font-weight: 600;
        color: var(--text-primary);
        margin-bottom: 4px;
        line-height: 1;

        @media (max-width: 768px) {
          font-size: 24px;
        }
      }

      .stat-label {
        font-size: 14px;
        color: var(--text-secondary);
        margin-bottom: 8px;
      }

      .stat-trend {
        display: inline-flex;
        align-items: center;
        gap: 4px;
        font-size: 12px;
        font-weight: 500;

        &.positive {
          color: var(--success-color);
        }

        &.negative {
          color: var(--danger-color);
        }

        .el-icon {
          font-size: 14px;
        }
      }
    }
  }

  // 移动端适配
  @media (max-width: 768px) {
    .stat-content {
      .stat-icon {
        width: 48px;
        height: 48px;

        .el-icon {
          font-size: 24px;
        }
      }
    }
  }
}
</style>
