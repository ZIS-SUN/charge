<template>
  <div class="empty-state">
    <div class="empty-icon" :class="iconType">
      <el-icon v-if="iconType === 'default'"><DocumentDelete /></el-icon>
      <el-icon v-else-if="iconType === 'search'"><Search /></el-icon>
      <el-icon v-else-if="iconType === 'data'"><DataLine /></el-icon>
      <el-icon v-else-if="iconType === 'inbox'"><Inbox /></el-icon>
      <el-icon v-else><DocumentDelete /></el-icon>
    </div>
    <h3 class="empty-title">{{ title }}</h3>
    <p class="empty-description">{{ description }}</p>
    <div class="empty-action" v-if="$slots.action">
      <slot name="action"></slot>
    </div>
  </div>
</template>

<script setup>
defineProps({
  title: {
    type: String,
    default: '暂无数据'
  },
  description: {
    type: String,
    default: ''
  },
  iconType: {
    type: String,
    default: 'default', // default, search, data, inbox
    validator: (value) => ['default', 'search', 'data', 'inbox'].includes(value)
  }
})
</script>

<style scoped lang="scss">
.empty-state {
  padding: 80px 40px;
  text-align: center;

  .empty-icon {
    margin-bottom: 24px;

    .el-icon {
      font-size: 80px;
      color: var(--text-tertiary);
    }

    &.default .el-icon {
      color: var(--text-tertiary);
    }

    &.search .el-icon {
      color: #5AC8FA;
    }

    &.data .el-icon {
      color: var(--warning-color);
    }

    &.inbox .el-icon {
      color: var(--primary-color);
    }
  }

  .empty-title {
    font-size: 18px;
    font-weight: 600;
    color: var(--text-primary);
    margin: 0 0 12px 0;
  }

  .empty-description {
    font-size: 14px;
    color: var(--text-secondary);
    margin: 0 0 24px 0;
    line-height: 1.6;
  }

  .empty-action {
    display: flex;
    justify-content: center;
    gap: 12px;
  }
}
</style>
