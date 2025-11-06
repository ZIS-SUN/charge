<template>
  <el-card class="station-card" @click="goToDetail">
    <div class="card-header">
      <div class="station-name">
        <el-icon class="icon"><Location /></el-icon>
        <span>{{ station.name }}</span>
      </div>
      <el-tag :type="statusType" size="small">{{ statusText }}</el-tag>
    </div>

    <div class="card-body">
      <div class="info-item">
        <span class="label">地址：</span>
        <span class="value">{{ station.address }}</span>
      </div>
      <div class="info-item">
        <span class="label">总桩数：</span>
        <span class="value">{{ station.totalPiles || 0 }}</span>
      </div>
      <div class="info-item">
        <span class="label">可用桩数：</span>
        <span class="value available">{{ station.availablePiles || 0 }}</span>
      </div>
    </div>

    <div class="card-footer">
      <el-button type="primary" size="small" :disabled="!station.availablePiles">
        查看详情
      </el-button>
    </div>
  </el-card>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'

const props = defineProps({
  station: {
    type: Object,
    required: true
  }
})

const router = useRouter()

const statusType = computed(() => {
  if (!props.station.availablePiles) return 'info'
  if (props.station.availablePiles < 3) return 'warning'
  return 'success'
})

const statusText = computed(() => {
  if (!props.station.availablePiles) return '暂无可用'
  if (props.station.availablePiles < 3) return '即将满载'
  return '充足'
})

const goToDetail = () => {
  router.push(`/station/${props.station.id}`)
}
</script>

<style scoped lang="scss">
.station-card {
  cursor: pointer;
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-4px);
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;

    .station-name {
      display: flex;
      align-items: center;
      font-size: 18px;
      font-weight: 600;
      color: var(--text-primary);

      .icon {
        margin-right: 8px;
        color: var(--primary-color);
        font-size: 20px;
      }
    }
  }

  .card-body {
    margin-bottom: 16px;

    .info-item {
      display: flex;
      margin-bottom: 8px;
      font-size: 14px;

      .label {
        color: var(--text-secondary);
        min-width: 80px;
      }

      .value {
        color: var(--text-primary);
        font-weight: 500;

        &.available {
          color: var(--success-color);
          font-size: 16px;
        }
      }
    }
  }

  .card-footer {
    display: flex;
    justify-content: flex-end;
  }
}
</style>
