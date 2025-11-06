<template>
  <div class="charge-stop-container">
    <div class="result-card">
      <div class="result-header">
        <div class="success-icon">
          <el-icon><SuccessFilled /></el-icon>
        </div>
        <h2>充电完成</h2>
        <p>感谢使用校园充电平台</p>
      </div>

      <div class="result-info">
        <div class="info-row">
          <span class="label">订单编号</span>
          <span class="value">{{ order?.orderNumber }}</span>
        </div>
        <div class="info-row">
          <span class="label">充电桩编号</span>
          <span class="value">{{ order?.pileNumber }}</span>
        </div>
        <div class="info-row">
          <span class="label">充电时长</span>
          <span class="value">{{ formatDuration(order?.duration) }}</span>
        </div>
        <div class="info-row">
          <span class="label">用电量</span>
          <span class="value">{{ order?.electricity }} kWh</span>
        </div>
        <div class="info-row highlight">
          <span class="label">充电费用</span>
          <span class="value price">¥{{ order?.amount?.toFixed(2) }}</span>
        </div>
        <div class="info-row highlight">
          <span class="label">账户余额</span>
          <span class="value balance">¥{{ userStore.userInfo?.balance?.toFixed(2) }}</span>
        </div>
      </div>

      <div class="result-actions">
        <el-button type="primary" size="large" @click="router.push('/home')">
          返回首页
        </el-button>
        <el-button size="large" @click="router.push('/orders')">
          查看订单
        </el-button>
      </div>

      <div class="rating-section">
        <el-divider />
        <p class="rating-title">为本次充电体验评分</p>
        <el-rate
          v-model="rating"
          :texts="['很差', '较差', '一般', '满意', '非常满意']"
          show-text
          @change="handleRating"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getOrderDetail } from '@/api/order'
import { getUserProfile } from '@/api/user'
import { useOrderStore } from '@/store/order'
import { useUserStore } from '@/store/user'

const router = useRouter()
const orderStore = useOrderStore()
const userStore = useUserStore()

const order = ref(null)
const rating = ref(5)

const formatDuration = (seconds) => {
  if (!seconds) return '0分钟'
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  if (hours > 0) {
    return `${hours}小时${minutes}分钟`
  }
  return `${minutes}分钟`
}

const handleRating = (value) => {
  ElMessage.success(`感谢您的${value}星评价！`)
}

const loadOrderDetail = async () => {
  try {
    if (!orderStore.currentOrder?.id) {
      ElMessage.error('未找到订单信息')
      router.push('/home')
      return
    }

    const res = await getOrderDetail(orderStore.currentOrder.id)
    order.value = res.data

    // 更新用户余额
    const userRes = await getUserProfile()
    userStore.setUserInfo(userRes.data)

    // 清除当前订单
    orderStore.clearOrder()
  } catch (error) {
    console.error('加载订单详情失败:', error)
  }
}

onMounted(() => {
  loadOrderDetail()
})
</script>

<style scoped lang="scss">
.charge-stop-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 24px;
}

.result-card {
  width: 100%;
  max-width: 600px;
  padding: 48px;
  background: var(--bg-primary);
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow-lg);
}

.result-header {
  text-align: center;
  margin-bottom: 40px;

  .success-icon {
    width: 80px;
    height: 80px;
    margin: 0 auto 24px;
    border-radius: 50%;
    background: var(--success-color);
    display: flex;
    align-items: center;
    justify-content: center;

    .el-icon {
      font-size: 40px;
      color: white;
    }
  }

  h2 {
    font-size: 28px;
    font-weight: 600;
    color: var(--text-primary);
    margin-bottom: 8px;
  }

  p {
    font-size: 14px;
    color: var(--text-secondary);
  }
}

.result-info {
  margin-bottom: 32px;

  .info-row {
    display: flex;
    justify-content: space-between;
    padding: 16px;
    border-bottom: 1px solid var(--border-light);

    &:last-child {
      border-bottom: none;
    }

    &.highlight {
      background: var(--bg-secondary);
      border-radius: var(--radius-sm);
      margin-top: 8px;
      border-bottom: none;
    }

    .label {
      font-size: 14px;
      color: var(--text-secondary);
    }

    .value {
      font-size: 16px;
      font-weight: 500;
      color: var(--text-primary);

      &.price {
        color: var(--warning-color);
        font-size: 20px;
        font-weight: 600;
      }

      &.balance {
        color: var(--primary-color);
        font-size: 18px;
        font-weight: 600;
      }
    }
  }
}

.result-actions {
  display: flex;
  gap: 16px;
  margin-bottom: 24px;

  .el-button {
    flex: 1;
  }
}

.rating-section {
  text-align: center;

  .rating-title {
    font-size: 14px;
    color: var(--text-secondary);
    margin-bottom: 16px;
  }

  :deep(.el-rate) {
    justify-content: center;
  }
}
</style>
