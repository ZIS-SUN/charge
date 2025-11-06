<template>
  <div class="charge-start-container">
    <div class="charge-card">
      <div class="charge-header">
        <div class="status-icon">
          <el-icon class="charging-icon"><Lightning /></el-icon>
        </div>
        <h2>充电进行中</h2>
        <p class="status-text">请勿拔出充电插头</p>
      </div>

      <div class="charge-info">
        <div class="info-card">
          <div class="info-label">充电桩编号</div>
          <div class="info-value">{{ currentOrder?.pileNumber }}</div>
        </div>
        <div class="info-card">
          <div class="info-label">已充电时长</div>
          <div class="info-value time">{{ formattedTime }}</div>
        </div>
        <div class="info-card">
          <div class="info-label">已用电量</div>
          <div class="info-value">{{ currentOrder?.electricity || 0 }} kWh</div>
        </div>
        <div class="info-card">
          <div class="info-label">当前费用</div>
          <div class="info-value price">¥{{ currentOrder?.amount?.toFixed(2) || '0.00' }}</div>
        </div>
      </div>

      <div class="charge-actions">
        <el-button type="danger" size="large" @click="handleStopCharging" :loading="stopping">
          <el-icon><Close /></el-icon>
          结束充电
        </el-button>
        <el-button size="large" @click="refreshOrder">
          <el-icon><Refresh /></el-icon>
          刷新状态
        </el-button>
      </div>

      <div class="charge-tips">
        <el-alert type="info" :closable="false">
          <template #title>
            <div>充电提示</div>
          </template>
          <ul>
            <li>充电过程中请勿离开车辆太远</li>
            <li>如遇异常请立即停止充电并联系管理员</li>
            <li>系统会每30秒自动更新充电状态</li>
          </ul>
        </el-alert>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { stopCharging } from '@/api/order'
import { getOrderDetail } from '@/api/order'
import { useOrderStore } from '@/store/order'

const router = useRouter()
const orderStore = useOrderStore()

const stopping = ref(false)
const currentOrder = ref(null)
const elapsedTime = ref(0)
const timer = ref(null)

const formattedTime = computed(() => {
  const hours = Math.floor(elapsedTime.value / 3600)
  const minutes = Math.floor((elapsedTime.value % 3600) / 60)
  const seconds = elapsedTime.value % 60
  return `${String(hours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`
})

const refreshOrder = async () => {
  try {
    if (!orderStore.currentOrder?.id) {
      ElMessage.error('未找到充电订单')
      router.push('/home')
      return
    }

    const res = await getOrderDetail(orderStore.currentOrder.id)
    currentOrder.value = res.data
    orderStore.setCurrentOrder(res.data)

    // 检查订单状态
    if (res.data.status === 'COMPLETED') {
      ElMessage.info('充电已完成')
      router.push('/charge/stop')
    }
  } catch (error) {
    console.error('刷新订单状态失败:', error)
  }
}

const handleStopCharging = async () => {
  try {
    await ElMessageBox.confirm('确定要结束充电吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    stopping.value = true

    await stopCharging({
      orderId: orderStore.currentOrder.id
    })

    ElMessage.success('充电已结束')
    router.push('/charge/stop')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('结束充电失败:', error)
    }
  } finally {
    stopping.value = false
  }
}

const startTimer = () => {
  timer.value = setInterval(() => {
    elapsedTime.value++
  }, 1000)
}

const stopTimer = () => {
  if (timer.value) {
    clearInterval(timer.value)
    timer.value = null
  }
}

// 定时刷新订单状态（每30秒）
let refreshInterval = null
const startAutoRefresh = () => {
  refreshInterval = setInterval(() => {
    refreshOrder()
  }, 30000)
}

onMounted(() => {
  if (!orderStore.currentOrder) {
    ElMessage.error('未找到充电订单')
    router.push('/home')
    return
  }

  currentOrder.value = orderStore.currentOrder
  startTimer()
  startAutoRefresh()
  refreshOrder()
})

onBeforeUnmount(() => {
  stopTimer()
  if (refreshInterval) {
    clearInterval(refreshInterval)
  }
})
</script>

<style scoped lang="scss">
.charge-start-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 24px;
}

.charge-card {
  width: 100%;
  max-width: 600px;
  padding: 48px;
  background: var(--bg-primary);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
}

.charge-header {
  text-align: center;
  margin-bottom: 40px;

  .status-icon {
    width: 80px;
    height: 80px;
    margin: 0 auto 24px;
    border-radius: 50%;
    background: linear-gradient(135deg, var(--primary-color), var(--primary-light));
    display: flex;
    align-items: center;
    justify-content: center;

    .charging-icon {
      font-size: 40px;
      color: white;
      animation: pulse 2s infinite;
    }
  }

  h2 {
    font-size: 28px;
    font-weight: 600;
    color: var(--text-primary);
    margin-bottom: 8px;
  }

  .status-text {
    font-size: 14px;
    color: var(--text-secondary);
  }
}

.charge-info {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  margin-bottom: 32px;

  .info-card {
    padding: 20px;
    background: var(--bg-secondary);
    border-radius: var(--radius-md);
    text-align: center;

    .info-label {
      font-size: 14px;
      color: var(--text-secondary);
      margin-bottom: 8px;
    }

    .info-value {
      font-size: 24px;
      font-weight: 600;
      color: var(--text-primary);

      &.time {
        color: var(--primary-color);
        font-family: 'Courier New', monospace;
      }

      &.price {
        color: var(--warning-color);
      }
    }
  }
}

.charge-actions {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;

  .el-button {
    flex: 1;
  }
}

.charge-tips {
  :deep(.el-alert) {
    background: var(--bg-secondary);

    ul {
      margin: 8px 0 0 0;
      padding-left: 20px;

      li {
        margin-bottom: 4px;
        font-size: 13px;
        color: var(--text-secondary);
      }
    }
  }
}

@keyframes pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.1);
  }
}
</style>
