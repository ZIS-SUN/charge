<template>
  <div class="user-layout">
    <div class="layout-content" :style="{ paddingBottom: showBottomNav ? '60px' : '0' }">
      <slot></slot>
    </div>
    <BottomNav v-if="showBottomNav" />
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import BottomNav from '@/components/BottomNav.vue'

const route = useRoute()

// 某些页面不显示底部导航
const excludeRoutes = ['/login', '/register', '/charge/start', '/charge/stop']
const showBottomNav = computed(() => {
  return !excludeRoutes.includes(route.path)
})
</script>

<style scoped lang="scss">
.user-layout {
  width: 100%;
  min-height: 100vh;

  .layout-content {
    width: 100%;
    min-height: 100vh;
  }
}
</style>
