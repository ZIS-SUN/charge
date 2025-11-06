<template>
  <div class="admin-layout">
    <el-container>
      <el-aside width="250px">
        <div class="logo">
          <el-icon><Platform /></el-icon>
          <span>充电平台管理</span>
        </div>
        <el-menu
          :default-active="currentRoute"
          router
          :unique-opened="true"
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          <el-menu-item index="/admin/users">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/stations">
            <el-icon><Location /></el-icon>
            <span>充电站管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/piles">
            <el-icon><Charging /></el-icon>
            <span>充电桩管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/orders">
            <el-icon><Document /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/rates">
            <el-icon><Money /></el-icon>
            <span>费率管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/feedback">
            <el-icon><ChatDotRound /></el-icon>
            <span>反馈管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <el-container>
        <el-header>
          <div class="header-content">
            <div class="header-left">
              <el-breadcrumb separator="/">
                <el-breadcrumb-item :to="{ path: '/admin/dashboard' }">首页</el-breadcrumb-item>
                <el-breadcrumb-item v-if="currentMeta.title">{{ currentMeta.title }}</el-breadcrumb-item>
              </el-breadcrumb>
            </div>
            <div class="header-right">
              <el-dropdown>
                <div class="user-info">
                  <el-icon><User /></el-icon>
                  <span>{{ userStore.userInfo?.username }}</span>
                </div>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleLogout">
                      <el-icon><SwitchButton /></el-icon>
                      退出登录
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </div>
          </div>
        </el-header>

        <el-main>
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const currentRoute = computed(() => route.path)
const currentMeta = computed(() => route.meta)

const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/admin/login')
  } catch {
    // 用户取消
  }
}
</script>

<style scoped lang="scss">
.admin-layout {
  width: 100%;
  height: 100vh;

  .el-container {
    height: 100%;
  }

  .el-aside {
    background: #1f1f1f;
    color: white;

    .logo {
      height: 60px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 18px;
      font-weight: 600;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);

      .el-icon {
        margin-right: 8px;
        font-size: 24px;
        color: var(--primary-color);
      }
    }

    .el-menu {
      border-right: none;
      background: #1f1f1f;

      :deep(.el-menu-item) {
        color: rgba(255, 255, 255, 0.7);

        &:hover {
          background: rgba(255, 255, 255, 0.1);
          color: white;
        }

        &.is-active {
          background: var(--primary-color);
          color: white;
        }
      }
    }
  }

  .el-header {
    background: white;
    border-bottom: 1px solid var(--border-light);
    padding: 0 24px;
    box-shadow: var(--shadow-sm);

    .header-content {
      height: 100%;
      display: flex;
      justify-content: space-between;
      align-items: center;

      .user-info {
        display: flex;
        align-items: center;
        gap: 8px;
        padding: 8px 16px;
        border-radius: var(--radius-sm);
        cursor: pointer;
        transition: all 0.3s;

        &:hover {
          background: var(--bg-secondary);
        }
      }
    }
  }

  .el-main {
    background: var(--bg-secondary);
    padding: 24px;
    overflow-y: auto;
  }
}
</style>
