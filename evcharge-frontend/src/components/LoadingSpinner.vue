<template>
  <div class="loading-spinner" :class="{ fullscreen: fullscreen }">
    <div class="spinner-content">
      <div class="spinner">
        <div class="spinner-ring"></div>
        <div class="spinner-ring"></div>
        <div class="spinner-ring"></div>
        <div class="spinner-icon">
          <el-icon><Charging /></el-icon>
        </div>
      </div>
      <p v-if="text" class="loading-text">{{ text }}</p>
    </div>
  </div>
</template>

<script setup>
defineProps({
  text: {
    type: String,
    default: '加载中...'
  },
  fullscreen: {
    type: Boolean,
    default: false
  }
})
</script>

<style scoped lang="scss">
.loading-spinner {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 60px 0;

  &.fullscreen {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: rgba(255, 255, 255, 0.9);
    z-index: 9999;
    padding: 0;
  }

  .spinner-content {
    text-align: center;

    .spinner {
      position: relative;
      width: 80px;
      height: 80px;
      margin: 0 auto 24px;

      .spinner-ring {
        position: absolute;
        width: 100%;
        height: 100%;
        border: 3px solid transparent;
        border-radius: 50%;
        animation: spin 1.5s cubic-bezier(0.5, 0, 0.5, 1) infinite;

        &:nth-child(1) {
          border-top-color: var(--primary-color);
          animation-delay: -0.45s;
        }

        &:nth-child(2) {
          border-right-color: var(--primary-light);
          animation-delay: -0.3s;
        }

        &:nth-child(3) {
          border-bottom-color: var(--success-color);
          animation-delay: -0.15s;
        }
      }

      .spinner-icon {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);

        .el-icon {
          font-size: 32px;
          color: var(--primary-color);
          animation: pulse 2s ease-in-out infinite;
        }
      }
    }

    .loading-text {
      font-size: 14px;
      color: var(--text-secondary);
      margin: 0;
    }
  }
}

@keyframes spin {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

@keyframes pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.5;
  }
}
</style>
