<template>
  <div class="home-container">
    <div class="home-header">
      <div class="header-content">
        <h1>校园充电平台</h1>
        <div class="user-info">
          <span>欢迎，{{ userStore.userInfo?.username }}</span>
          <el-dropdown>
            <span class="user-avatar">
              <el-icon><User /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="router.push('/profile')">
                  <el-icon><User /></el-icon>
                  个人中心
                </el-dropdown-item>
                <el-dropdown-item @click="router.push('/wallet')">
                  <el-icon><Wallet /></el-icon>
                  我的钱包
                </el-dropdown-item>
                <el-dropdown-item @click="router.push('/orders')">
                  <el-icon><Document /></el-icon>
                  我的订单
                </el-dropdown-item>
                <el-dropdown-item @click="router.push('/feedback')">
                  <el-icon><ChatDotRound /></el-icon>
                  意见反馈
                </el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </div>

    <div class="home-banner">
      <div class="banner-content">
        <h2>智能充电 绿色出行</h2>
        <p>为您的电动车提供安全、快捷的充电服务</p>
      </div>
    </div>

    <div class="home-content">
      <div class="content-header">
        <h2>充电站列表</h2>
        <el-button type="primary" @click="loadStations" :loading="loading">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>

      <div v-if="loading && !stations.length" class="loading-state">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>加载中...</p>
      </div>

      <div v-else-if="!stations.length" class="empty-state">
        <el-empty description="暂无充电站数据" />
      </div>

      <div v-else class="station-grid">
        <StationCard
          v-for="station in stations"
          :key="station.id"
          :station="station"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStations } from '@/api/station'
import { useUserStore } from '@/store/user'
import { useStationStore } from '@/store/station'
import StationCard from '@/components/StationCard.vue'

const router = useRouter()
const userStore = useUserStore()
const stationStore = useStationStore()

const loading = ref(false)
const stations = ref([])

const loadStations = async () => {
  try {
    loading.value = true
    const res = await getStations()
    stations.value = res.data
    stationStore.setStations(res.data)
  } catch (error) {
    console.error('加载充电站失败:', error)
  } finally {
    loading.value = false
  }
}

const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/login')
  } catch {
    // 用户取消
  }
}

onMounted(() => {
  loadStations()
})
</script>

<style scoped lang="scss">
.home-container {
  min-height: 100vh;
  background: var(--bg-secondary);
}

.home-header {
  background: var(--bg-primary);
  box-shadow: var(--shadow-sm);
  position: sticky;
  top: 0;
  z-index: 10;

  .header-content {
    max-width: 1200px;
    margin: 0 auto;
    padding: 16px 24px;
    display: flex;
    justify-content: space-between;
    align-items: center;

    h1 {
      font-size: 24px;
      font-weight: 600;
      color: var(--text-primary);
    }

    .user-info {
      display: flex;
      align-items: center;
      gap: 16px;
      font-size: 14px;
      color: var(--text-secondary);

      .user-avatar {
        width: 36px;
        height: 36px;
        border-radius: 50%;
        background: var(--primary-color);
        color: white;
        display: flex;
        align-items: center;
        justify-content: center;
        cursor: pointer;
        transition: all 0.3s ease;

        &:hover {
          background: var(--primary-light);
        }
      }
    }
  }
}

.home-banner {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-dark) 100%);
  color: white;
  padding: 60px 24px;

  .banner-content {
    max-width: 1200px;
    margin: 0 auto;
    text-align: center;

    h2 {
      font-size: 36px;
      font-weight: 600;
      margin-bottom: 16px;
    }

    p {
      font-size: 18px;
      opacity: 0.9;
    }
  }
}

.home-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 32px 24px;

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

  .station-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
    gap: 24px;
  }
}
</style>
