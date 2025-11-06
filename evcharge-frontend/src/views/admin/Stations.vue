<template>
  <div class="stations-container">
    <div class="page-header">
      <h2>充电站管理</h2>
      <el-button type="primary" @click="showDialog = true">
        <el-icon><Plus /></el-icon>
        新增充电站
      </el-button>
    </div>

    <el-card>
      <el-table :data="stations" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="充电站名称" min-width="150" />
        <el-table-column prop="address" label="地址" min-width="200" />
        <el-table-column prop="totalPiles" label="总桩数" width="100" align="center" />
        <el-table-column prop="availablePiles" label="可用桩数" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="row.availablePiles > 0 ? 'success' : 'info'">
              {{ row.availablePiles || 0 }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'ACTIVE' ? 'success' : 'danger'">
              {{ row.status === 'ACTIVE' ? '运营中' : '维护中' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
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
          @current-change="loadStations"
          @size-change="loadStations"
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="showDialog"
      :title="editId ? '编辑充电站' : '新增充电站'"
      width="500px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="充电站名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入充电站名称" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" type="textarea" :rows="3" placeholder="请输入详细地址" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio value="ACTIVE">运营中</el-radio>
            <el-radio value="MAINTENANCE">维护中</el-radio>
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
import { getStations, createStation, updateStation, deleteStation } from '@/api/station'

const loading = ref(false)
const submitting = ref(false)
const showDialog = ref(false)
const editId = ref(null)
const formRef = ref(null)
const stations = ref([])
const pagination = ref({
  page: 1,
  size: 10,
  total: 0
})

const form = ref({
  name: '',
  address: '',
  status: 'ACTIVE'
})

const rules = {
  name: [
    { required: true, message: '请输入充电站名称', trigger: 'blur' }
  ],
  address: [
    { required: true, message: '请输入地址', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择状态', trigger: 'change' }
  ]
}

const loadStations = async () => {
  try {
    loading.value = true
    const res = await getStations({
      page: pagination.value.page - 1,
      size: pagination.value.size
    })
    stations.value = res.data.content || res.data
    pagination.value.total = res.data.totalElements || res.data.length
  } catch (error) {
    console.error('加载充电站列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleEdit = (row) => {
  editId.value = row.id
  form.value = {
    name: row.name,
    address: row.address,
    status: row.status
  }
  showDialog.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除充电站"${row.name}"吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await deleteStation(row.id)
    ElMessage.success('删除成功')
    loadStations()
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
      await updateStation(editId.value, form.value)
      ElMessage.success('修改成功')
    } else {
      await createStation(form.value)
      ElMessage.success('新增成功')
    }

    showDialog.value = false
    loadStations()
  } catch (error) {
    console.error('提交失败:', error)
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  editId.value = null
  form.value = {
    name: '',
    address: '',
    status: 'ACTIVE'
  }
  formRef.value?.clearValidate()
}

onMounted(() => {
  loadStations()
})
</script>

<style scoped lang="scss">
.stations-container {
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

  .pagination {
    margin-top: 24px;
    display: flex;
    justify-content: center;
  }
}
</style>
