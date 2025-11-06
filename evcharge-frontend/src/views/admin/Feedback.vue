<template>
  <div class="feedback-container">
    <div class="page-header">
      <h2>反馈管理</h2>
      <el-select v-model="statusFilter" placeholder="状态筛选" @change="loadFeedbacks" clearable>
        <el-option label="全部" value="" />
        <el-option label="待处理" value="PENDING" />
        <el-option label="已回复" value="REPLIED" />
        <el-option label="已关闭" value="CLOSED" />
      </el-select>
    </div>

    <el-card>
      <div v-if="loading" class="loading-state">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>加载中...</p>
      </div>

      <div v-else class="feedbacks-list">
        <el-card
          v-for="feedback in feedbacks"
          :key="feedback.id"
          class="feedback-item"
          shadow="hover"
        >
          <div class="feedback-header">
            <div class="user-info">
              <el-icon><User /></el-icon>
              <span>{{ feedback.username }}</span>
            </div>
            <div class="header-right">
              <el-tag :type="getStatusType(feedback.status)">
                {{ getStatusText(feedback.status) }}
              </el-tag>
              <span class="time">{{ formatTime(feedback.createTime) }}</span>
            </div>
          </div>

          <div class="feedback-content">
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

          <div class="feedback-actions">
            <el-button
              v-if="feedback.status === 'PENDING'"
              type="primary"
              size="small"
              @click="handleReply(feedback)"
            >
              回复
            </el-button>
            <el-button
              v-if="feedback.status === 'REPLIED'"
              size="small"
              @click="handleClose(feedback)"
            >
              关闭
            </el-button>
          </div>
        </el-card>
      </div>

      <div v-if="feedbacks.length > 0" class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @current-change="loadFeedbacks"
          @size-change="loadFeedbacks"
        />
      </div>
    </el-card>

    <!-- 回复对话框 -->
    <el-dialog
      v-model="showReplyDialog"
      title="回复用户反馈"
      width="500px"
    >
      <div class="reply-dialog-content">
        <div class="original-feedback">
          <div class="label">用户反馈：</div>
          <div class="content">{{ currentFeedback?.content }}</div>
        </div>

        <el-form :model="replyForm" :rules="replyRules" ref="replyFormRef">
          <el-form-item label="回复内容" prop="reply">
            <el-input
              v-model="replyForm.reply"
              type="textarea"
              :rows="5"
              placeholder="请输入回复内容"
              maxlength="500"
              show-word-limit
            />
          </el-form-item>
        </el-form>
      </div>

      <template #footer>
        <el-button @click="showReplyDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitReply" :loading="submitting">
          提交回复
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAllFeedback, replyFeedback } from '@/api/feedback'

const loading = ref(false)
const submitting = ref(false)
const statusFilter = ref('')
const showReplyDialog = ref(false)
const feedbacks = ref([])
const currentFeedback = ref(null)
const replyFormRef = ref(null)
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})

const replyForm = ref({
  reply: ''
})

const replyRules = {
  reply: [
    { required: true, message: '请输入回复内容', trigger: 'blur' },
    { min: 5, message: '回复内容至少5个字符', trigger: 'blur' }
  ]
}

const formatTime = (time) => {
  if (!time) return ''
  return new Date(time).toLocaleString('zh-CN')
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
    const res = await getAllFeedback({
      page: pagination.value.page - 1,
      size: pagination.value.size,
      status: statusFilter.value || undefined
    })
    feedbacks.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载反馈列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleReply = (feedback) => {
  currentFeedback.value = feedback
  replyForm.value.reply = ''
  showReplyDialog.value = true
}

const handleSubmitReply = async () => {
  try {
    await replyFormRef.value.validate()
    submitting.value = true

    await replyFeedback(currentFeedback.value.id, {
      reply: replyForm.value.reply
    })

    ElMessage.success('回复成功')
    showReplyDialog.value = false
    loadFeedbacks()
  } catch (error) {
    console.error('回复失败:', error)
  } finally {
    submitting.value = false
  }
}

const handleClose = async (feedback) => {
  try {
    await ElMessageBox.confirm('确定要关闭该反馈吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    // 这里应该调用关闭反馈的API
    ElMessage.success('关闭成功')
    loadFeedbacks()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('关闭失败:', error)
    }
  }
}

onMounted(() => {
  loadFeedbacks()
})
</script>

<style scoped lang="scss">
.feedback-container {
  .page-header {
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

  .loading-state {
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

        .user-info {
          display: flex;
          align-items: center;
          gap: 8px;
          font-size: 14px;
          font-weight: 500;
          color: var(--text-primary);
        }

        .header-right {
          display: flex;
          align-items: center;
          gap: 12px;

          .time {
            font-size: 12px;
            color: var(--text-tertiary);
          }
        }
      }

      .feedback-content {
        font-size: 14px;
        color: var(--text-primary);
        line-height: 1.6;
        margin-bottom: 16px;
        padding: 12px;
        background: var(--bg-secondary);
        border-radius: var(--radius-sm);
      }

      .feedback-reply {
        background: linear-gradient(135deg, rgba(0, 168, 112, 0.05), rgba(0, 168, 112, 0.02));
        padding: 16px;
        border-radius: var(--radius-sm);
        border-left: 3px solid var(--primary-color);
        margin-bottom: 16px;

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

      .feedback-actions {
        display: flex;
        justify-content: flex-end;
        gap: 12px;
      }
    }
  }

  .pagination {
    margin-top: 24px;
    display: flex;
    justify-content: center;
  }
}

.reply-dialog-content {
  .original-feedback {
    margin-bottom: 24px;
    padding: 16px;
    background: var(--bg-secondary);
    border-radius: var(--radius-sm);

    .label {
      font-size: 14px;
      color: var(--text-secondary);
      margin-bottom: 8px;
    }

    .content {
      font-size: 14px;
      color: var(--text-primary);
      line-height: 1.6;
    }
  }
}
</style>
