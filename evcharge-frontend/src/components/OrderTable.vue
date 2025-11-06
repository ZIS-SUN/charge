<template>
  <div class="order-table">
    <el-table :data="orders" stripe v-loading="loading">
      <el-table-column prop="orderNumber" label="订单编号" width="180" />
      <el-table-column prop="stationName" label="充电站" min-width="150" />
      <el-table-column prop="pileNumber" label="充电桩" width="120" />
      <el-table-column prop="electricity" label="用电量(kWh)" width="120" align="center">
        <template #default="{ row }">
          {{ row.electricity || 0 }}
        </template>
      </el-table-column>
      <el-table-column prop="amount" label="金额" width="120">
        <template #default="{ row }">
          <span class="amount-text">¥{{ row.amount?.toFixed(2) || '0.00' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.status)">
            {{ getStatusText(row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="startTime" label="开始时间" width="180">
        <template #default="{ row }">
          {{ formatTime(row.startTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" fixed="right" v-if="showActions">
        <template #default="{ row }">
          <el-button
            type="primary"
            size="small"
            @click="$emit('view-detail', row)"
          >
            详情
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
defineProps({
  orders: {
    type: Array,
    default: () => []
  },
  loading: {
    type: Boolean,
    default: false
  },
  showActions: {
    type: Boolean,
    default: true
  }
})

defineEmits(['view-detail'])

const formatTime = (time) => {
  if (!time) return ''
  return new Date(time).toLocaleString('zh-CN')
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
</script>

<style scoped lang="scss">
.order-table {
  .amount-text {
    font-weight: 600;
    color: var(--warning-color);
  }
}
</style>
