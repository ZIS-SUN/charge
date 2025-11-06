<template>
  <div class="rates-container">
    <div class="page-header">
      <h2>费率管理</h2>
      <el-alert
        type="info"
        :closable="false"
        style="max-width: 600px"
      >
        <template #title>费率说明</template>
        设置不同时段的电价，支持峰谷平电价策略
      </el-alert>
    </div>

    <el-card>
      <el-table :data="rates" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="period" label="时段" width="150">
          <template #default="{ row }">
            <el-tag :type="getPeriodType(row.period)">
              {{ getPeriodText(row.period) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="120" />
        <el-table-column prop="endTime" label="结束时间" width="120" />
        <el-table-column prop="pricePerKwh" label="电价(元/度)" width="150">
          <template #default="{ row }">
            <span class="price-value">¥{{ row.pricePerKwh?.toFixed(2) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="说明" min-width="200" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">
              编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 编辑对话框 -->
    <el-dialog
      v-model="showDialog"
      title="编辑费率"
      width="500px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="时段">
          <el-tag :type="getPeriodType(form.period)">
            {{ getPeriodText(form.period) }}
          </el-tag>
        </el-form-item>
        <el-form-item label="时间范围">
          <span>{{ form.startTime }} - {{ form.endTime }}</span>
        </el-form-item>
        <el-form-item label="电价(元/度)" prop="pricePerKwh">
          <el-input-number
            v-model="form.pricePerKwh"
            :min="0.1"
            :max="10"
            :precision="2"
            :step="0.1"
          />
        </el-form-item>
        <el-form-item label="说明" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入说明"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getRates, updateRate } from '@/api/admin'

const loading = ref(false)
const submitting = ref(false)
const showDialog = ref(false)
const formRef = ref(null)
const rates = ref([])

const form = ref({
  id: null,
  period: '',
  startTime: '',
  endTime: '',
  pricePerKwh: 0,
  description: ''
})

const rules = {
  pricePerKwh: [
    { required: true, message: '请输入电价', trigger: 'blur' }
  ]
}

const getPeriodType = (period) => {
  const map = {
    'PEAK': 'danger',
    'FLAT': 'warning',
    'VALLEY': 'success'
  }
  return map[period] || 'info'
}

const getPeriodText = (period) => {
  const map = {
    'PEAK': '高峰时段',
    'FLAT': '平段',
    'VALLEY': '低谷时段'
  }
  return map[period] || '未知'
}

const loadRates = async () => {
  try {
    loading.value = true
    const res = await getRates()
    rates.value = res.data || [
      {
        id: 1,
        period: 'PEAK',
        startTime: '08:00',
        endTime: '11:00',
        pricePerKwh: 1.2,
        description: '早高峰时段'
      },
      {
        id: 2,
        period: 'PEAK',
        startTime: '18:00',
        endTime: '22:00',
        pricePerKwh: 1.2,
        description: '晚高峰时段'
      },
      {
        id: 3,
        period: 'FLAT',
        startTime: '11:00',
        endTime: '18:00',
        pricePerKwh: 0.8,
        description: '平段'
      },
      {
        id: 4,
        period: 'VALLEY',
        startTime: '22:00',
        endTime: '08:00',
        pricePerKwh: 0.5,
        description: '低谷时段'
      }
    ]
  } catch (error) {
    console.error('加载费率列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleEdit = (row) => {
  form.value = { ...row }
  showDialog.value = true
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    submitting.value = true

    await updateRate(form.value.id, {
      pricePerKwh: form.value.pricePerKwh,
      description: form.value.description
    })

    ElMessage.success('修改成功')
    showDialog.value = false
    loadRates()
  } catch (error) {
    console.error('修改失败:', error)
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  form.value = {
    id: null,
    period: '',
    startTime: '',
    endTime: '',
    pricePerKwh: 0,
    description: ''
  }
  formRef.value?.clearValidate()
}

onMounted(() => {
  loadRates()
})
</script>

<style scoped lang="scss">
.rates-container {
  .page-header {
    margin-bottom: 24px;

    h2 {
      font-size: 24px;
      font-weight: 600;
      color: var(--text-primary);
      margin-bottom: 16px;
    }
  }

  .price-value {
    font-size: 16px;
    font-weight: 600;
    color: var(--warning-color);
  }
}
</style>
