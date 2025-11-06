<template>
  <div class="wallet-container">
    <div class="page-header">
      <el-button @click="router.back()" text>
        <el-icon><ArrowLeft /></el-icon>
        返回
      </el-button>
    </div>

    <div class="wallet-content">
      <el-card class="balance-card">
        <div class="balance-header">
          <div class="balance-icon">
            <el-icon><Wallet /></el-icon>
          </div>
          <div class="balance-info">
            <div class="balance-label">账户余额</div>
            <div class="balance-amount">¥{{ balance.toFixed(2) }}</div>
          </div>
        </div>
        <el-button type="primary" size="large" @click="showRechargeDialog = true" class="recharge-btn">
          <el-icon><Plus /></el-icon>
          充值
        </el-button>
      </el-card>

      <div class="records-section">
        <div class="section-header">
          <h3>充值记录</h3>
          <el-button @click="loadRecords" :loading="loading">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>

        <div v-if="loading" class="loading-state">
          <el-icon class="is-loading"><Loading /></el-icon>
          <p>加载中...</p>
        </div>

        <div v-else-if="!records.length" class="empty-state">
          <el-empty description="暂无充值记录" />
        </div>

        <div v-else class="records-list">
          <el-card
            v-for="record in records"
            :key="record.id"
            class="record-item"
          >
            <div class="record-content">
              <div class="record-left">
                <div class="record-icon success">
                  <el-icon><SuccessFilled /></el-icon>
                </div>
                <div class="record-info">
                  <div class="record-title">充值</div>
                  <div class="record-time">{{ formatTime(record.createTime) }}</div>
                </div>
              </div>
              <div class="record-right">
                <div class="record-amount">+¥{{ record.amount.toFixed(2) }}</div>
                <el-tag :type="getStatusType(record.status)" size="small">
                  {{ getStatusText(record.status) }}
                </el-tag>
              </div>
            </div>
          </el-card>
        </div>

        <div v-if="records.length > 0" class="pagination">
          <el-pagination
            v-model:current-page="pagination.page"
            v-model:page-size="pagination.size"
            :total="pagination.total"
            :page-sizes="[10, 20, 50]"
            layout="total, sizes, prev, pager, next, jumper"
            @current-change="loadRecords"
            @size-change="loadRecords"
          />
        </div>
      </div>
    </div>

    <RechargeDialog
      v-model="showRechargeDialog"
      @confirm="handleRecharge"
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { recharge, getRechargeRecords, getUserProfile } from '@/api/user'
import { useUserStore } from '@/store/user'
import RechargeDialog from '@/components/RechargeDialog.vue'

const router = useRouter()
const userStore = useUserStore()

const loading = ref(false)
const showRechargeDialog = ref(false)
const records = ref([])
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})

const balance = computed(() => userStore.userInfo?.balance || 0)

const formatTime = (time) => {
  if (!time) return ''
  const date = new Date(time)
  return date.toLocaleString('zh-CN')
}

const getStatusType = (status) => {
  const map = {
    'SUCCESS': 'success',
    'PENDING': 'warning',
    'FAILED': 'danger'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    'SUCCESS': '成功',
    'PENDING': '处理中',
    'FAILED': '失败'
  }
  return map[status] || '未知'
}

const loadRecords = async () => {
  try {
    loading.value = true
    const res = await getRechargeRecords({
      page: pagination.value.page - 1,
      size: pagination.value.size
    })
    records.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载充值记录失败:', error)
  } finally {
    loading.value = false
  }
}

const handleRecharge = async ({ amount, paymentMethod }) => {
  try {
    await recharge({ amount, paymentMethod })
    ElMessage.success('充值成功')

    // 更新用户余额
    const res = await getUserProfile()
    userStore.setUserInfo(res.data)

    // 刷新充值记录
    loadRecords()
  } catch (error) {
    console.error('充值失败:', error)
  }
}

onMounted(() => {
  loadRecords()
})
</script>

<style scoped lang="scss">
.wallet-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  padding: 24px;
}

.page-header {
  max-width: 1200px;
  margin: 0 auto 24px;
}

.wallet-content {
  max-width: 1200px;
  margin: 0 auto;
}

.balance-card {
  margin-bottom: 32px;
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-dark) 100%);
  color: white;

  :deep(.el-card__body) {
    padding: 32px;
  }

  .balance-header {
    display: flex;
    align-items: center;
    margin-bottom: 24px;

    .balance-icon {
      width: 64px;
      height: 64px;
      border-radius: 50%;
      background: rgba(255, 255, 255, 0.2);
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 24px;

      .el-icon {
        font-size: 32px;
      }
    }

    .balance-info {
      flex: 1;

      .balance-label {
        font-size: 14px;
        opacity: 0.9;
        margin-bottom: 8px;
      }

      .balance-amount {
        font-size: 42px;
        font-weight: 600;
        font-family: 'Courier New', monospace;
      }
    }
  }

  .recharge-btn {
    width: 100%;
    background: white;
    color: var(--primary-color);
    font-weight: 600;

    &:hover {
      background: rgba(255, 255, 255, 0.9);
    }
  }
}

.records-section {
  .section-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    h3 {
      font-size: 20px;
      font-weight: 600;
      color: var(--text-primary);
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

  .records-list {
    display: flex;
    flex-direction: column;
    gap: 16px;

    .record-item {
      .record-content {
        display: flex;
        justify-content: space-between;
        align-items: center;

        .record-left {
          display: flex;
          align-items: center;

          .record-icon {
            width: 48px;
            height: 48px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-right: 16px;

            &.success {
              background: rgba(52, 199, 89, 0.1);
              color: var(--success-color);
            }

            .el-icon {
              font-size: 24px;
            }
          }

          .record-info {
            .record-title {
              font-size: 16px;
              font-weight: 500;
              color: var(--text-primary);
              margin-bottom: 4px;
            }

            .record-time {
              font-size: 12px;
              color: var(--text-secondary);
            }
          }
        }

        .record-right {
          text-align: right;

          .record-amount {
            font-size: 20px;
            font-weight: 600;
            color: var(--success-color);
            margin-bottom: 8px;
          }
        }
      }
    }
  }

  .pagination {
    margin-top: 24px;
    display: flex;
    justify-content: center;
  }
}
</style>
