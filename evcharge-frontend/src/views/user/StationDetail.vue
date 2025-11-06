<template>
  <div class="station-detail-container">
    <div class="page-header">
      <el-button @click="router.back()" text>
        <el-icon><ArrowLeft /></el-icon>
        返回
      </el-button>
    </div>

    <div class="detail-content">
      <el-card class="station-info-card">
        <div class="station-title">
          <h2>{{ station?.name }}</h2>
          <el-tag :type="statusType" size="large">{{ statusText }}</el-tag>
        </div>
        <div class="station-details">
          <div class="detail-item">
            <el-icon><Location /></el-icon>
            <span>{{ station?.address }}</span>
          </div>
          <div class="detail-item">
            <el-icon><InfoFilled /></el-icon>
            <span>总桩数：{{ station?.totalPiles || 0 }}</span>
          </div>
          <div class="detail-item">
            <el-icon><Checked /></el-icon>
            <span>可用桩数：{{ station?.availablePiles || 0 }}</span>
          </div>
        </div>
      </el-card>

      <div class="piles-section">
        <h3>充电桩列表</h3>
        <div v-if="loading" class="loading-state">
          <el-icon class="is-loading"><Loading /></el-icon>
          <p>加载中...</p>
        </div>
        <div v-else-if="!piles.length" class="empty-state">
          <el-empty description="暂无充电桩数据" />
        </div>
        <div v-else class="piles-grid">
          <PileStatus
            v-for="pile in piles"
            :key="pile.id"
            :pile="pile"
            @select="handleSelectPile"
          />
        </div>
      </div>
    </div>

    <!-- 确认充电对话框 -->
    <el-dialog
      v-model="showConfirmDialog"
      title="确认开始充电"
      width="400px"
    >
      <div class="confirm-content">
        <div class="confirm-item">
          <span class="label">充电站：</span>
          <span class="value">{{ station?.name }}</span>
        </div>
        <div class="confirm-item">
          <span class="label">充电桩：</span>
          <span class="value">{{ selectedPile?.pileNumber }}</span>
        </div>
        <div class="confirm-item">
          <span class="label">功率：</span>
          <span class="value">{{ selectedPile?.power }}W</span>
        </div>
        <div class="confirm-item">
          <span class="label">当前余额：</span>
          <span class="value balance">¥{{ userStore.userInfo?.balance?.toFixed(2) }}</span>
        </div>
        <el-alert
          v-if="(userStore.userInfo?.balance || 0) < 10"
          type="warning"
          :closable="false"
          style="margin-top: 16px"
        >
          余额不足，建议先充值
        </el-alert>
      </div>
      <template #footer>
        <el-button @click="showConfirmDialog = false">取消</el-button>
        <el-button type="primary" @click="confirmStartCharging" :loading="starting">
          确认开始
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getStationDetail, getStationPiles } from '@/api/station'
import { startCharging } from '@/api/order'
import { getUserProfile } from '@/api/user'
import { useUserStore } from '@/store/user'
import { useStationStore } from '@/store/station'
import { useOrderStore } from '@/store/order'
import PileStatus from '@/components/PileStatus.vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const stationStore = useStationStore()
const orderStore = useOrderStore()

const loading = ref(false)
const starting = ref(false)
const station = ref(null)
const piles = ref([])
const selectedPile = ref(null)
const showConfirmDialog = ref(false)

const statusType = computed(() => {
  if (!station.value?.availablePiles) return 'info'
  if (station.value.availablePiles < 3) return 'warning'
  return 'success'
})

const statusText = computed(() => {
  if (!station.value?.availablePiles) return '暂无可用'
  if (station.value.availablePiles < 3) return '即将满载'
  return '充足'
})

const loadStationDetail = async () => {
  try {
    loading.value = true
    const [stationRes, pilesRes] = await Promise.all([
      getStationDetail(route.params.id),
      getStationPiles(route.params.id)
    ])
    station.value = stationRes.data
    piles.value = pilesRes.data
    stationStore.setCurrentStation(stationRes.data)
    stationStore.setPiles(pilesRes.data)
  } catch (error) {
    console.error('加载充电站详情失败:', error)
    ElMessage.error('加载失败')
    router.back()
  } finally {
    loading.value = false
  }
}

const handleSelectPile = (pile) => {
  selectedPile.value = pile
  showConfirmDialog.value = true
}

const confirmStartCharging = async () => {
  try {
    starting.value = true

    // 检查余额
    const profileRes = await getUserProfile()
    userStore.setUserInfo(profileRes.data)

    if (profileRes.data.balance < 5) {
      ElMessage.warning('余额不足，请先充值')
      router.push('/wallet')
      return
    }

    // 开始充电
    const res = await startCharging({
      pileId: selectedPile.value.id
    })

    orderStore.setCurrentOrder(res.data)
    ElMessage.success('充电已开始')
    router.push('/charge/start')
  } catch (error) {
    console.error('开始充电失败:', error)
  } finally {
    starting.value = false
    showConfirmDialog.value = false
  }
}

onMounted(() => {
  loadStationDetail()
})
</script>

<style scoped lang="scss">
.station-detail-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  padding: 24px;
}

.page-header {
  max-width: 1200px;
  margin: 0 auto 24px;
}

.detail-content {
  max-width: 1200px;
  margin: 0 auto;
}

.station-info-card {
  margin-bottom: 32px;

  .station-title {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 24px;

    h2 {
      font-size: 28px;
      font-weight: 600;
      color: var(--text-primary);
    }
  }

  .station-details {
    display: flex;
    flex-direction: column;
    gap: 16px;

    .detail-item {
      display: flex;
      align-items: center;
      font-size: 16px;
      color: var(--text-secondary);

      .el-icon {
        margin-right: 12px;
        color: var(--primary-color);
        font-size: 20px;
      }
    }
  }
}

.piles-section {
  h3 {
    font-size: 20px;
    font-weight: 600;
    color: var(--text-primary);
    margin-bottom: 24px;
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

  .piles-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
    gap: 16px;
  }
}

.confirm-content {
  .confirm-item {
    display: flex;
    justify-content: space-between;
    margin-bottom: 16px;
    font-size: 14px;

    .label {
      color: var(--text-secondary);
    }

    .value {
      color: var(--text-primary);
      font-weight: 500;

      &.balance {
        color: var(--primary-color);
        font-size: 18px;
        font-weight: 600;
      }
    }
  }
}
</style>
