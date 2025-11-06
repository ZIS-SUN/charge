<template>
  <div class="feedback-container">
    <div class="page-header">
      <el-button @click="router.back()" text>
        <el-icon><ArrowLeft /></el-icon>
        返回
      </el-button>
    </div>

    <div class="feedback-content">
      <div class="content-header">
        <h2>意见反馈</h2>
        <el-button type="primary" @click="showSubmitDialog = true">
          <el-icon><Plus /></el-icon>
          提交反馈
        </el-button>
      </div>

      <div v-if="loading" class="loading-state">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>加载中...</p>
      </div>

      <div v-else-if="!feedbacks.length" class="empty-state">
        <el-empty description="暂无反馈记录" />
      </div>

      <div v-else class="feedbacks-list">
        <el-card
          v-for="feedback in feedbacks"
          :key="feedback.id"
          class="feedback-item"
        >
          <div class="feedback-header">
            <el-tag :type="getStatusType(feedback.status)">
              {{ getStatusText(feedback.status) }}
            </el-tag>
            <span class="feedback-time">{{ formatTime(feedback.createTime) }}</span>
          </div>

          <div class="feedback-content-text">
            {{ feedback.content }}
          </div>

          <div v-if="feedback.reply" class="feedback-reply">
            <div class="reply-header">
              <el-icon><Service /></el-icon>
              <span>管理员回复</span>
            </div>
            <div class="reply-content">{{ feedback.reply }}</div>
            <div class="reply-time">{{ formatTime(feedback.replyTime) }}</div>
          </div>
        </el-card>
      </div>
    </div>

    <!-- 提交反馈对话框 -->
    <el-dialog
      v-model="showSubmitDialog"
      title="提交反馈"
      width="500px"
    >
      <el-form :model="feedbackForm" :rules="rules" ref="feedbackFormRef">
        <el-form-item label="反馈内容" prop="content">
          <el-input
            v-model="feedbackForm.content"
            type="textarea"
            :rows="6"
            placeholder="请详细描述您遇到的问题或建议"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showSubmitDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">
          提交
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { submitFeedback, getMyFeedback } from '@/api/feedback'

const router = useRouter()

const loading = ref(false)
const submitting = ref(false)
const showSubmitDialog = ref(false)
const feedbacks = ref([])
const feedbackFormRef = ref(null)

const feedbackForm = ref({
  content: ''
})

const rules = {
  content: [
    { required: true, message: '请输入反馈内容', trigger: 'blur' },
    { min: 10, message: '反馈内容至少10个字符', trigger: 'blur' }
  ]
}

const formatTime = (time) => {
  if (!time) return ''
  const date = new Date(time)
  return date.toLocaleString('zh-CN')
}

const getStatusType = (status) => {
  const map = {
    'PENDING': 'warning',
    'REPLIED': 'success',
    'CLOSED': 'info'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    'PENDING': '待处理',
    'REPLIED': '已回复',
    'CLOSED': '已关闭'
  }
  return map[status] || '未知'
}

const loadFeedbacks = async () => {
  try {
    loading.value = true
    const res = await getMyFeedback()
    feedbacks.value = res.data
  } catch (error) {
    console.error('加载反馈失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSubmit = async () => {
  try {
    await feedbackFormRef.value.validate()
    submitting.value = true

    await submitFeedback(feedbackForm.value)
    ElMessage.success('反馈提交成功')

    showSubmitDialog.value = false
    feedbackForm.value.content = ''
    loadFeedbacks()
  } catch (error) {
    console.error('提交反馈失败:', error)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  loadFeedbacks()
})
</script>

<style scoped lang="scss">
.feedback-container {
  min-height: 100vh;
  background: var(--bg-secondary);
  padding: 24px;
}

.page-header {
  max-width: 1200px;
  margin: 0 auto 24px;
}

.feedback-content {
  max-width: 1200px;
  margin: 0 auto;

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

  .feedbacks-list {
    display: flex;
    flex-direction: column;
    gap: 16px;

    .feedback-item {
      .feedback-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 16px;

        .feedback-time {
          font-size: 12px;
          color: var(--text-tertiary);
        }
      }

      .feedback-content-text {
        font-size: 14px;
        color: var(--text-primary);
        line-height: 1.6;
        margin-bottom: 16px;
      }

      .feedback-reply {
        background: var(--bg-secondary);
        padding: 16px;
        border-radius: var(--radius-sm);
        border-left: 3px solid var(--primary-color);

        .reply-header {
          display: flex;
          align-items: center;
          font-size: 14px;
          font-weight: 500;
          color: var(--primary-color);
          margin-bottom: 12px;

          .el-icon {
            margin-right: 6px;
          }
        }

        .reply-content {
          font-size: 14px;
          color: var(--text-primary);
          line-height: 1.6;
          margin-bottom: 8px;
        }

        .reply-time {
          font-size: 12px;
          color: var(--text-tertiary);
          text-align: right;
        }
      }
    }
  }
}
</style>
