<template>
  <div class="depreciation-stat-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>折旧统计</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>新增
          </el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="queryForm" class="search-form">
        <el-form-item label="设备编码">
          <el-input v-model="queryForm.equipmentCode" placeholder="请输入设备编码" clearable />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="queryForm.equipmentName" placeholder="请输入设备名称" clearable />
        </el-form-item>
        <el-form-item label="统计年份">
          <el-input v-model="queryForm.statYear" placeholder="请输入统计年份" clearable />
        </el-form-item>
        <el-form-item label="统计月份">
          <el-input v-model="queryForm.statMonth" placeholder="请输入统计月份" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" stripe v-loading="loading" border>
        <el-table-column prop="equipmentCode" label="设备编码" width="120" />
        <el-table-column prop="equipmentName" label="设备名称" width="150" />
        <el-table-column prop="statYear" label="统计年份" width="100" />
        <el-table-column prop="statMonth" label="统计月份" width="100" />
        <el-table-column prop="originalValue" label="原值" width="120">
          <template #default="{ row }">
            {{ row.originalValue ? `¥${row.originalValue}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="accumulatedDepreciation" label="累计折旧" width="120">
          <template #default="{ row }">
            {{ row.accumulatedDepreciation ? `¥${row.accumulatedDepreciation}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="currentValue" label="当前价值" width="120">
          <template #default="{ row }">
            {{ row.currentValue ? `¥${row.currentValue}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="monthlyDepreciation" label="本月折旧" width="120">
          <template #default="{ row }">
            {{ row.monthlyDepreciation ? `¥${row.monthlyDepreciation}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="yearlyDepreciation" label="本年折旧" width="120">
          <template #default="{ row }">
            {{ row.yearlyDepreciation ? `¥${row.yearlyDepreciation}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="statTime" label="统计时间" width="180" />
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
        <el-form-item label="设备ID" prop="equipmentId">
          <el-input-number v-model="form.equipmentId" :min="1" placeholder="请输入设备ID" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="设备名称" prop="equipmentName">
          <el-input v-model="form.equipmentName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="设备编码" prop="equipmentCode">
          <el-input v-model="form.equipmentCode" placeholder="请输入设备编码" />
        </el-form-item>
        <el-form-item label="统计年份" prop="statYear">
          <el-input v-model="form.statYear" placeholder="如: 2024" />
        </el-form-item>
        <el-form-item label="统计月份" prop="statMonth">
          <el-input v-model="form.statMonth" placeholder="如: 01" />
        </el-form-item>
        <el-form-item label="原值" prop="originalValue">
          <el-input-number v-model="form.originalValue" :min="0" :precision="2" placeholder="请输入原值" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="累计折旧" prop="accumulatedDepreciation">
          <el-input-number v-model="form.accumulatedDepreciation" :min="0" :precision="2" placeholder="请输入累计折旧" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="当前价值" prop="currentValue">
          <el-input-number v-model="form.currentValue" :min="0" :precision="2" placeholder="请输入当前价值" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="本月折旧" prop="monthlyDepreciation">
          <el-input-number v-model="form.monthlyDepreciation" :min="0" :precision="2" placeholder="请输入本月折旧" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="本年折旧" prop="yearlyDepreciation">
          <el-input-number v-model="form.yearlyDepreciation" :min="0" :precision="2" placeholder="请输入本年折旧" style="width: 100%;" />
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
import { getDepreciationStatPage, saveDepreciationStat, updateDepreciationStat, deleteDepreciationStat } from '@/api/depreciationStat'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const tableData = ref([])

const queryForm = reactive({
  equipmentCode: '',
  equipmentName: '',
  statYear: '',
  statMonth: ''
})

const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

const form = reactive({
  id: null,
  equipmentId: null,
  equipmentName: '',
  equipmentCode: '',
  statYear: '',
  statMonth: '',
  originalValue: null,
  accumulatedDepreciation: null,
  currentValue: null,
  monthlyDepreciation: null,
  yearlyDepreciation: null,
  statTime: ''
})

const rules = {
  equipmentId: [{ required: true, message: '请输入设备ID', trigger: 'blur' }],
  equipmentName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
  equipmentCode: [{ required: true, message: '请输入设备编码', trigger: 'blur' }]
}

const dialogTitle = ref('新增折旧统计')

const loadData = async () => {
  loading.value = true
  try {
    const params = {
      current: pagination.current,
      size: pagination.size,
      ...queryForm
    }
    const res = await getDepreciationStatPage(params)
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
  queryForm.equipmentCode = ''
  queryForm.equipmentName = ''
  queryForm.statYear = ''
  queryForm.statMonth = ''
  handleSearch()
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增折旧统计'
  Object.keys(form).forEach(key => {
    form[key] = key === 'id' || key === 'equipmentId' ? null : key === 'originalValue' || key === 'accumulatedDepreciation' || key === 'currentValue' || key === 'monthlyDepreciation' || key === 'yearlyDepreciation' ? null : ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑折旧统计'
  Object.keys(form).forEach(key => {
    form[key] = row[key]
  })
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该折旧统计吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    await deleteDepreciationStat(row.id)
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
      await updateDepreciationStat(form)
    } else {
      await saveDepreciationStat(form)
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
.depreciation-stat-container {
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
