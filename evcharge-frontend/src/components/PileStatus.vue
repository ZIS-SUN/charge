<template>
  <el-card class="pile-card" :class="statusClass" @click="handleSelect">
    <div class="pile-header">
      <div class="pile-number">
        <el-icon><Charging /></el-icon>
        <span>{{ pile.pileNumber }}</span>
      </div>
      <div class="status-indicator" :class="statusClass"></div>
    </div>

    <div class="pile-info">
      <div class="info-row">
        <span class="label">状态：</span>
        <span class="value" :style="{ color: statusColor }">{{ statusText }}</span>
      </div>
      <div class="info-row">
        <span class="label">功率：</span>
        <span class="value">{{ pile.power }}W</span>
      </div>
    </div>

    <div class="pile-action" v-if="pile.status === 'AVAILABLE'">
      <el-button type="primary" size="small" @click.stop="handleSelect">
        选择此桩
      </el-button>
    </div>
  </el-card>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  pile: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['select'])

const statusMap = {
  AVAILABLE: { text: '空闲', color: '#34C759', class: 'available' },
  CHARGING: { text: '充电中', color: '#FF9500', class: 'charging' },
  MAINTENANCE: { text: '维护中', color: '#A1A1A6', class: 'maintenance' },
  OFFLINE: { text: '离线', color: '#FF3B30', class: 'offline' }
}

const statusConfig = computed(() => statusMap[props.pile.status] || statusMap.OFFLINE)
const statusText = computed(() => statusConfig.value.text)
const statusColor = computed(() => statusConfig.value.color)
const statusClass = computed(() => statusConfig.value.class)

const handleSelect = () => {
  if (props.pile.status === 'AVAILABLE') {
    emit('select', props.pile)
  }
}
</script>

<style scoped lang="scss">
.pile-card {
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;

  &.available {
    border-color: var(--success-color);

    &:hover {
      border-color: var(--success-color);
      box-shadow: 0 0 0 2px rgba(52, 199, 89, 0.2);
    }
  }

  &.charging {
    border-color: var(--warning-color);
    cursor: not-allowed;
  }

  &.maintenance,
  &.offline {
    opacity: 0.6;
    cursor: not-allowed;
  }

  .pile-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;

    .pile-number {
      display: flex;
      align-items: center;
      font-size: 18px;
      font-weight: 600;
      color: var(--text-primary);

      .el-icon {
        margin-right: 8px;
        font-size: 20px;
      }
    }

    .status-indicator {
      width: 12px;
      height: 12px;
      border-radius: 50%;

      &.available {
        background: var(--success-color);
        box-shadow: 0 0 8px rgba(52, 199, 89, 0.5);
      }

      &.charging {
        background: var(--warning-color);
        animation: pulse 2s infinite;
      }

      &.maintenance {
        background: var(--text-tertiary);
      }

      &.offline {
        background: var(--danger-color);
      }
    }
  }

  .pile-info {
    margin-bottom: 16px;

    .info-row {
      display: flex;
      margin-bottom: 8px;
      font-size: 14px;

      .label {
        color: var(--text-secondary);
        min-width: 60px;
      }

      .value {
        color: var(--text-primary);
        font-weight: 500;
      }
    }
  }

  .pile-action {
    display: flex;
    justify-content: center;
  }
}

@keyframes pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.5;
  }
}
</style>
