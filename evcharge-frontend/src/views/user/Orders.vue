<template>
  <div class="orders-container">
    <div class="page-header">
      <el-button @click="router.back()" text>
        <el-icon><ArrowLeft /></el-icon>
        返回
      </el-button>
    </div>

    <div class="orders-content">
      <div class="content-header">
        <h2>我的订单</h2>
        <div class="header-actions">
          <el-select v-model="statusFilter" placeholder="订单状态" @change="loadOrders" clearable>
            <el-option label="全部" value="" />
            <el-option label="充电中" value="CHARGING" />
            <el-option label="已完成" value="COMPLETED" />
            <el-option label="已取消" value="CANCELLED" />
          </el-select>
          <el-button @click="loadOrders" :loading="loading">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>
      </div>

      <div v-if="loading" class="loading-state">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>加载中...</p>
      </div>

      <div v-else-if="!orders.length" class="empty-state">
        <el-empty description="暂无订单记录" />
      </div>

      <div v-else class="orders-list">
        <el-card
          v-for="order in orders"
          :key="order.id"
          class="order-item"
        >
          <div class="order-header">
            <div class="order-number">
              <el-icon><Document /></el-icon>
              <span>{{ order.orderNumber }}</span>
            </div>
            <el-tag :type="getStatusType(order.status)">
              {{ getStatusText(order.status) }}
            </el-tag>
          </div>

          <div class="order-body">
            <div class="order-info">
              <div class="info-row">
                <span class="label">充电站：</span>
                <span class="value">{{ order.stationName }}</span>
              </div>
              <div class="info-row">
                <span class="label">充电桩：</span>
                <span class="value">{{ order.pileNumber }}</span>
              </div>
              <div class="info-row">
                <span class="label">开始时间：</span>
                <span class="value">{{ formatTime(order.startTime) }}</span>
              </div>
              <div class="info-row" v-if="order.endTime">
                <span class="label">结束时间：</span>
                <span class="value">{{ formatTime(order.endTime) }}</span>
              </div>
              <div class="info-row">
                <span class="label">用电量：</span>
                <span class="value">{{ order.electricity || 0 }} kWh</span>
              </div>
            </div>

            <div class="order-amount">
              <div class="amount-label">订单金额</div>
              <div class="amount-value">¥{{ order.amount?.toFixed(2) || '0.00' }}</div>
            </div>
          </div>

          <div class="order-footer">
            <el-button
              v-if="order.status === 'CHARGING'"
              type="danger"
              size="small"
              @click="handleStopCharging(order)"
            >
              结束充电
            </el-button>
            <el-button size="small" @click="viewOrderDetail(order)">
              查看详情
            </el-button>
          </div>
        </el-card>
      </div>

      <div v-if="orders.length > 0" class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @current-change="loadOrders"
          @size-change="loadOrders"
        />
      </div>
    </div>

    <!-- 订单详情对话框 -->
    <el-dialog
      v-model="showDetailDialog"
      title="订单详情"
      width="500px"
    >
      <div class="detail-content" v-if="currentOrder">
        <div class="detail-row">
          <span class="label">订单编号：</span>
          <span class="value">{{ currentOrder.orderNumber }}</span>
        </div>
        <div class="detail-row">
          <span class="label">充电站：</span>
          <span class="value">{{ currentOrder.stationName }}</span>
        </div>
        <div class="detail-row">
          <span class="label">充电桩：</span>
          <span class="value">{{ currentOrder.pileNumber }}</span>
        </div>
        <div class="detail-row">
          <span class="label">开始时间：</span>
          <span class="value">{{ formatTime(currentOrder.startTime) }}</span>
        </div>
        <div class="detail-row" v-if="currentOrder.endTime">
          <span class="label">结束时间：</span>
          <span class="value">{{ formatTime(currentOrder.endTime) }}</span>
        </div>
        <div class="detail-row">
          <span class="label">充电时长：</span>
          <span class="value">{{ formatDuration(currentOrder.duration) }}</span>
        </div>
        <div class="detail-row">
          <span class="label">用电量：</span>
          <span class="value">{{ currentOrder.electricity || 0 }} kWh</span>
        </div>
        <div class="detail-row highlight">
          <span class="label">订单金额：</span>
          <span class="value amount">¥{{ currentOrder.amount?.toFixed(2) || '0.00' }}</span>
        </div>
        <div class="detail-row">
          <span class="label">订单状态：</span>
          <el-tag :type="getStatusType(currentOrder.status)">
            {{ getStatusText(currentOrder.status) }}
          </el-tag>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMyOrders } from '@/api/order'
import { stopCharging } from '@/api/order'

const router = useRouter()

const loading = ref(false)
const statusFilter = ref('')
const orders = ref([])
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})
const showDetailDialog = ref(false)
const currentOrder = ref(null)

const formatTime = (time) => {
  if (!time) return ''
  const date = new Date(time)
  return date.toLocaleString('zh-CN')
}

const formatDuration = (seconds) => {
  if (!seconds) return '0分钟'
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  if (hours > 0) {
    return `${hours}小时${minutes}分钟`
  }
  return `${minutes}分钟`
}

const getStatusType = (status) => {
  const map = {
    'CHARGING': 'warning',
    'COMPLETED': 'success',
    'CANCELLED': 'info'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    'CHARGING': '充电中',
    'COMPLETED': '已完成',
    'CANCELLED': '已取消'
  }
  return map[status] || '未知'
}

const loadOrders = async () => {
  try {
    loading.value = true
    const res = await getMyOrders({
      page: pagination.value.page - 1,
      size: pagination.value.size,
      status: statusFilter.value || undefined
    })
    orders.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载订单失败:', error)
  } finally {
    loading.value = false
  }
}

const viewOrderDetail = (order) => {
  currentOrder.value = order
  showDetailDialog.value = true
}

const handleStopCharging = async (order) => {
  try {
    await ElMessageBox.confirm('确定要结束充电吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await stopCharging({ orderId: order.id })
    ElMessage.success('充电已结束')
    loadOrders()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('结束充电失败:', error)
    }
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped lang="scss">
.orders-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  padding: 24px;
}

.page-header {
  max-width: 1200px;
  margin: 0 auto 24px;
}

.orders-content {
  max-width: 1200px;
  margin: 0 auto;

  .content-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    h2 {
      font-size: 24px;
      font-weight: 600;
      color: var(--text-primary);
    }

    .header-actions {
      display: flex;
      gap: 12px;
    }
  }

  .loading-state,
  .empty-state {
    padding: 60px 0;
    text-align: center;
    color: var(--text-secondary);

    .el-icon {
      font-size: 48px;
      margin-bottom: 16px;
    }
  }

  .orders-list {
    display: flex;
    flex-direction: column;
    gap: 16px;

    .order-item {
      .order-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding-bottom: 16px;
        border-bottom: 1px solid var(--border-light);
        margin-bottom: 16px;

        .order-number {
          display: flex;
          align-items: center;
          font-size: 14px;
          color: var(--text-secondary);

          .el-icon {
            margin-right: 8px;
          }
        }
      }

      .order-body {
        display: flex;
        gap: 24px;
        margin-bottom: 16px;

        .order-info {
          flex: 1;

          .info-row {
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
            }
          }
        }

        .order-amount {
          min-width: 120px;
          text-align: right;

          .amount-label {
            font-size: 12px;
            color: var(--text-secondary);
            margin-bottom: 8px;
          }

          .amount-value {
            font-size: 24px;
            font-weight: 600;
            color: var(--warning-color);
          }
        }
      }

      .order-footer {
        display: flex;
        justify-content: flex-end;
        gap: 12px;
      }
    }
  }

  .pagination {
    margin-top: 24px;
    display: flex;
    justify-content: center;
  }
}

.detail-content {
  .detail-row {
    display: flex;
    justify-content: space-between;
    padding: 12px 0;
    border-bottom: 1px solid var(--border-light);

    &:last-child {
      border-bottom: none;
    }

    &.highlight {
      background: var(--bg-secondary);
      padding: 16px;
      border-radius: var(--radius-sm);
      margin-top: 8px;
    }

    .label {
      font-size: 14px;
      color: var(--text-secondary);
    }

    .value {
      font-size: 14px;
      font-weight: 500;
      color: var(--text-primary);

      &.amount {
        font-size: 20px;
        font-weight: 600;
        color: var(--warning-color);
      }
    }
  }
}
</style>
