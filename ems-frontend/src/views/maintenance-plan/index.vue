<template>
  <div class="maintenance-plan-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>维保计划</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>新增
          </el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="queryForm" class="search-form">
        <el-form-item label="计划编码">
          <el-input v-model="queryForm.planCode" placeholder="请输入计划编码" clearable />
        </el-form-item>
        <el-form-item label="计划名称">
          <el-input v-model="queryForm.planName" placeholder="请输入计划名称" clearable />
        </el-form-item>
        <el-form-item label="维保类型">
          <el-select v-model="queryForm.maintenanceType" placeholder="请选择维保类型" clearable>
            <el-option label="日常维护" value="日常维护" />
            <el-option label="定期保养" value="定期保养" />
            <el-option label="大修" value="大修" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryForm.status" placeholder="请选择状态" clearable>
            <el-option label="待执行" value="待执行" />
            <el-option label="执行中" value="执行中" />
            <el-option label="已完成" value="已完成" />
            <el-option label="已取消" value="已取消" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" stripe v-loading="loading" border>
        <el-table-column prop="planCode" label="计划编码" width="120" />
        <el-table-column prop="planName" label="计划名称" width="150" />
        <el-table-column prop="maintenanceType" label="维保类型" width="100" />
        <el-table-column prop="cycleDays" label="周期天数" width="100" />
        <el-table-column prop="lastMaintenanceDate" label="上次维保日期" width="130" />
        <el-table-column prop="nextMaintenanceDate" label="下次维保日期" width="130" />
        <el-table-column prop="responsiblePerson" label="负责人" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="pagination.current"
        v-model:page-size="pagination.size"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="loadData"
        @current-change="loadData"
        style="margin-top: 20px; justify-content: flex-end;"
      />
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="700px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="计划编码" prop="planCode">
          <el-input v-model="form.planCode" placeholder="请输入计划编码" />
        </el-form-item>
        <el-form-item label="计划名称" prop="planName">
          <el-input v-model="form.planName" placeholder="请输入计划名称" />
        </el-form-item>
        <el-form-item label="设备ID" prop="equipmentId">
          <el-input-number v-model="form.equipmentId" :min="1" placeholder="请输入设备ID" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="维保类型" prop="maintenanceType">
          <el-select v-model="form.maintenanceType" placeholder="请选择维保类型" style="width: 100%;">
            <el-option label="日常维护" value="日常维护" />
            <el-option label="定期保养" value="定期保养" />
            <el-option label="大修" value="大修" />
          </el-select>
        </el-form-item>
        <el-form-item label="周期天数" prop="cycleDays">
          <el-input-number v-model="form.cycleDays" :min="1" placeholder="请输入周期天数" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="上次维保日期" prop="lastMaintenanceDate">
          <el-date-picker v-model="form.lastMaintenanceDate" type="date" placeholder="请选择上次维保日期" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="下次维保日期" prop="nextMaintenanceDate">
          <el-date-picker v-model="form.nextMaintenanceDate" type="date" placeholder="请选择下次维保日期" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="负责人" prop="responsiblePerson">
          <el-input v-model="form.responsiblePerson" placeholder="请输入负责人" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%;">
            <el-option label="待执行" value="待执行" />
            <el-option label="执行中" value="执行中" />
            <el-option label="已完成" value="已完成" />
            <el-option label="已取消" value="已取消" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMaintenancePlanPage, saveMaintenancePlan, updateMaintenancePlan, deleteMaintenancePlan } from '@/api/maintenancePlan'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const tableData = ref([])

const queryForm = reactive({
  planCode: '',
  planName: '',
  maintenanceType: '',
  status: ''
})

const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

const form = reactive({
  id: null,
  equipmentId: null,
  planCode: '',
  planName: '',
  maintenanceType: '',
  cycleDays: null,
  lastMaintenanceDate: '',
  nextMaintenanceDate: '',
  responsiblePerson: '',
  status: '待执行',
  description: ''
})

const rules = {
  planCode: [{ required: true, message: '请输入计划编码', trigger: 'blur' }],
  planName: [{ required: true, message: '请输入计划名称', trigger: 'blur' }]
}

const dialogTitle = ref('新增维保计划')

const getStatusType = (status) => {
  const map = {
    '待执行': 'info',
    '执行中': 'warning',
    '已完成': 'success',
    '已取消': 'danger'
  }
  return map[status] || 'info'
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {
      current: pagination.current,
      size: pagination.size,
      ...queryForm
    }
    const res = await getMaintenancePlanPage(params)
    tableData.value = res.data.records || []
    pagination.total = res.data.total || 0
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.current = 1
  loadData()
}

const handleReset = () => {
  queryForm.planCode = ''
  queryForm.planName = ''
  queryForm.maintenanceType = ''
  queryForm.status = ''
  handleSearch()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增维保计划'
  Object.keys(form).forEach(key => {
    form[key] = key === 'id' || key === 'equipmentId' || key === 'cycleDays' ? null : key === 'status' ? '待执行' : ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑维保计划'
  Object.keys(form).forEach(key => {
    form[key] = row[key]
  })
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该维保计划吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    await deleteMaintenancePlan(row.id)
    ElMessage.success('删除成功')
    loadData()
  }).catch(() => {})
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitLoading.value = true
  try {
    if (isEdit.value) {
      await updateMaintenancePlan(form)
    } else {
      await saveMaintenancePlan(form)
    }
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功')
    dialogVisible.value = false
    loadData()
  } finally {
    submitLoading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

<style lang="scss" scoped>
.maintenance-plan-container {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
  .search-form {
    margin-bottom: 20px;
  }
}
</style>
