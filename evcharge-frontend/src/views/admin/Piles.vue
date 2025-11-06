<template>
  <div class="piles-container">
    <div class="page-header">
      <h2>充电桩管理</h2>
      <el-button type="primary" @click="showDialog = true">
        <el-icon><Plus /></el-icon>
        新增充电桩
      </el-button>
    </div>

    <el-card>
      <div class="filter-bar">
        <el-select v-model="statusFilter" placeholder="状态筛选" @change="loadPiles" clearable>
          <el-option label="全部" value="" />
          <el-option label="空闲" value="AVAILABLE" />
          <el-option label="充电中" value="CHARGING" />
          <el-option label="维护中" value="MAINTENANCE" />
          <el-option label="离线" value="OFFLINE" />
        </el-select>
      </div>

      <el-table :data="piles" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="pileNumber" label="充电桩编号" width="150" />
        <el-table-column prop="stationName" label="所属充电站" min-width="150" />
        <el-table-column prop="power" label="功率(W)" width="100" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="totalOrders" label="总订单数" width="100" align="center" />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-dropdown>
              <el-button size="small">
                修改状态 <el-icon class="el-icon--right"><arrow-down /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="handleStatusChange(row, 'AVAILABLE')">
                    设为空闲
                  </el-dropdown-item>
                  <el-dropdown-item @click="handleStatusChange(row, 'MAINTENANCE')">
                    设为维护
                  </el-dropdown-item>
                  <el-dropdown-item @click="handleStatusChange(row, 'OFFLINE')">
                    设为离线
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
            <el-button type="primary" size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @current-change="loadPiles"
          @size-change="loadPiles"
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="showDialog"
      :title="editId ? '编辑充电桩' : '新增充电桩'"
      width="500px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="充电桩编号" prop="pileNumber">
          <el-input v-model="form.pileNumber" placeholder="请输入充电桩编号" />
        </el-form-item>
        <el-form-item label="所属充电站" prop="stationId">
          <el-select v-model="form.stationId" placeholder="请选择充电站" style="width: 100%">
            <el-option
              v-for="station in stations"
              :key="station.id"
              :label="station.name"
              :value="station.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="功率(W)" prop="power">
          <el-input-number v-model="form.power" :min="1000" :max="10000" :step="100" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio value="AVAILABLE">空闲</el-radio>
            <el-radio value="MAINTENANCE">维护中</el-radio>
            <el-radio value="OFFLINE">离线</el-radio>
          </el-radio-group>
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
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAllPiles, createPile, updatePile, updatePileStatus, deletePile } from '@/api/pile'
import { getStations } from '@/api/station'

const loading = ref(false)
const submitting = ref(false)
const showDialog = ref(false)
const editId = ref(null)
const statusFilter = ref('')
const formRef = ref(null)
const piles = ref([])
const stations = ref([])
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})

const form = ref({
  pileNumber: '',
  stationId: null,
  power: 2200,
  status: 'AVAILABLE'
})

const rules = {
  pileNumber: [
    { required: true, message: '请输入充电桩编号', trigger: 'blur' }
  ],
  stationId: [
    { required: true, message: '请选择充电站', trigger: 'change' }
  ],
  power: [
    { required: true, message: '请输入功率', trigger: 'blur' }
  ]
}

const getStatusType = (status) => {
  const map = {
    'AVAILABLE': 'success',
    'CHARGING': 'warning',
    'MAINTENANCE': 'info',
    'OFFLINE': 'danger'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    'AVAILABLE': '空闲',
    'CHARGING': '充电中',
    'MAINTENANCE': '维护中',
    'OFFLINE': '离线'
  }
  return map[status] || '未知'
}

const loadStations = async () => {
  try {
    const res = await getStations()
    stations.value = res.data
  } catch (error) {
    console.error('加载充电站列表失败:', error)
  }
}

const loadPiles = async () => {
  try {
    loading.value = true
    const res = await getAllPiles({
      page: pagination.value.page - 1,
      size: pagination.value.size,
      status: statusFilter.value || undefined
    })
    piles.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载充电桩列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleEdit = (row) => {
  editId.value = row.id
  form.value = {
    pileNumber: row.pileNumber,
    stationId: row.stationId,
    power: row.power,
    status: row.status
  }
  showDialog.value = true
}

const handleStatusChange = async (row, status) => {
  try {
    await updatePileStatus(row.id, status)
    ElMessage.success('状态修改成功')
    loadPiles()
  } catch (error) {
    console.error('修改状态失败:', error)
  }
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除充电桩"${row.pileNumber}"吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await deletePile(row.id)
    ElMessage.success('删除成功')
    loadPiles()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    submitting.value = true

    if (editId.value) {
      await updatePile(editId.value, form.value)
      ElMessage.success('修改成功')
    } else {
      await createPile(form.value)
      ElMessage.success('新增成功')
    }

    showDialog.value = false
    loadPiles()
  } catch (error) {
    console.error('提交失败:', error)
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  editId.value = null
  form.value = {
    pileNumber: '',
    stationId: null,
    power: 2200,
    status: 'AVAILABLE'
  }
  formRef.value?.clearValidate()
}

onMounted(() => {
  loadStations()
  loadPiles()
})
</script>

<style scoped lang="scss">
.piles-container {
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

  .filter-bar {
    margin-bottom: 16px;
  }

  .pagination {
    margin-top: 24px;
    display: flex;
    justify-content: center;
  }
}
</style>
