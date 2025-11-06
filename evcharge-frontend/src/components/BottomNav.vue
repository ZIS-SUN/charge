<template>
  <div class="bottom-nav">
    <div class="nav-item" @click="navigate('/home')" :class="{ active: currentPath === '/home' }">
      <el-icon><HomeFilled /></el-icon>
      <span>首页</span>
    </div>
    <div class="nav-item" @click="navigate('/orders')" :class="{ active: currentPath === '/orders' }">
      <el-icon><Document /></el-icon>
      <span>订单</span>
    </div>
    <div class="nav-item" @click="navigate('/wallet')" :class="{ active: currentPath === '/wallet' }">
      <el-icon><Wallet /></el-icon>
      <span>钱包</span>
    </div>
    <div class="nav-item" @click="navigate('/profile')" :class="{ active: currentPath === '/profile' }">
      <el-icon><User /></el-icon>
      <span>我的</span>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const currentPath = computed(() => route.path)

const navigate = (path) => {
  router.push(path)
}
</script>

<style scoped lang="scss">
.bottom-nav {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  background: var(--bg-primary);
  border-top: 1px solid var(--border-light);
  box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.06);
  z-index: 100;
  padding-bottom: env(safe-area-inset-bottom);

  @media (min-width: 768px) {
    display: none; // 桌面端隐藏
  }

  .nav-item {
    flex: 1;
    display: flex;
    flex-direction: column;
    align-items: center;
    padding: 8px 0;
    cursor: pointer;
    transition: all 0.3s ease;

    .el-icon {
      font-size: 24px;
      color: var(--text-secondary);
      margin-bottom: 4px;
      transition: all 0.3s ease;
    }

    span {
      font-size: 12px;
      color: var(--text-secondary);
      transition: all 0.3s ease;
    }

    &.active {
      .el-icon {
        color: var(--primary-color);
        transform: scale(1.1);
      }

      span {
        color: var(--primary-color);
        font-weight: 600;
      }
    }

    &:active {
      background: var(--bg-secondary);
    }
  }
}
</style>
