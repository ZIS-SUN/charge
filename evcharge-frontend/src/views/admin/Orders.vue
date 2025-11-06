<template>
  <div class="orders-container">
    <div class="page-header">
      <h2>订单管理</h2>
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

    <el-card>
      <el-table :data="orders" v-loading="loading" stripe>
        <el-table-column prop="orderNumber" label="订单编号" width="180" />
        <el-table-column prop="username" label="用户" width="120" />
        <el-table-column prop="stationName" label="充电站" min-width="150" />
        <el-table-column prop="pileNumber" label="充电桩" width="120" />
        <el-table-column prop="electricity" label="用电量(kWh)" width="120" align="center" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="{ row }">
            ¥{{ row.amount?.toFixed(2) || '0.00' }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="160">
          <template #default="{ row }">
            {{ formatTime(row.startTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewDetail(row)">
              详情
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next"
          @current-change="loadOrders"
          @size-change="loadOrders"
        />
      </div>
    </el-card>

    <!-- 订单详情对话框 -->
    <el-dialog v-model="showDetailDialog" title="订单详情" width="500px">
      <div class="detail-content" v-if="currentOrder">
        <div class="detail-row">
          <span class="label">订单编号：</span>
          <span class="value">{{ currentOrder.orderNumber }}</span>
        </div>
        <div class="detail-row">
          <span class="label">用户：</span>
          <span class="value">{{ currentOrder.username }} ({{ currentOrder.phone }})</span>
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
import { getAllOrders } from '@/api/order'

const loading = ref(false)
const statusFilter = ref('')
const orders = ref([])
const showDetailDialog = ref(false)
const currentOrder = ref(null)
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})

const formatTime = (time) => {
  if (!time) return ''
  return new Date(time).toLocaleString('zh-CN')
}

const formatDuration = (seconds) => {
  if (!seconds) return '0分钟'
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  return hours > 0 ? `${hours}小时${minutes}分钟` : `${minutes}分钟`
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
    const res = await getAllOrders({
      page: pagination.value.page - 1,
      size: pagination.value.size,
      status: statusFilter.value || undefined
    })
    orders.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载订单列表失败:', error)
  } finally {
    loading.value = false
  }
}

const viewDetail = (order) => {
  currentOrder.value = order
  showDetailDialog.value = true
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped lang="scss">
.orders-container {
  .page-header {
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
