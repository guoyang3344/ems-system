<template>
  <div class="dashboard-container">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #409eff;">
            <el-icon size="32"><Tools /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.equipmentCount }}</div>
            <div class="stat-label">设备总数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #67c23a;">
            <el-icon size="32"><Calendar /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.maintenanceCount }}</div>
            <div class="stat-label">维保计划</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #e6a23c;">
            <el-icon size="32"><Warning /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.faultCount }}</div>
            <div class="stat-label">待处理故障</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #f56c6c;">
            <el-icon size="32"><Box /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.sparePartCount }}</div>
            <div class="stat-label">备件种类</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>设备状态分布</span>
          </template>
          <div ref="pieChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>月度故障统计</span>
          </template>
          <div ref="barChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getEquipmentList } from '@/api/equipment'
import { getMaintenancePlanList } from '@/api/maintenancePlan'
import { getFaultRepairList } from '@/api/faultRepair'
import { getSparePartList } from '@/api/sparePart'

const pieChartRef = ref(null)
const barChartRef = ref(null)

const stats = reactive({
  equipmentCount: 0,
  maintenanceCount: 0,
  faultCount: 0,
  sparePartCount: 0
})

const loadData = async () => {
  try {
    const [equipmentRes, maintenanceRes, faultRes, sparePartRes] = await Promise.all([
      getEquipmentList(),
      getMaintenancePlanList(),
      getFaultRepairList(),
      getSparePartList()
    ])
    stats.equipmentCount = equipmentRes.data?.length || 0
    stats.maintenanceCount = maintenanceRes.data?.length || 0
    const pendingFaults = faultRes.data?.filter(item => item.status === '待处理') || []
    stats.faultCount = pendingFaults.length
    stats.sparePartCount = sparePartRes.data?.length || 0
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

const initPieChart = () => {
  const chart = echarts.init(pieChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        type: 'pie',
        radius: '60%',
        data: [
          { value: stats.equipmentCount, name: '正常', itemStyle: { color: '#67c23a' } },
          { value: Math.floor(stats.equipmentCount * 0.1), name: '维修中', itemStyle: { color: '#e6a23c' } },
          { value: Math.floor(stats.equipmentCount * 0.05), name: '停用', itemStyle: { color: '#909399' } },
          { value: Math.floor(stats.equipmentCount * 0.02), name: '报废', itemStyle: { color: '#f56c6c' } }
        ]
      }
    ]
  }
  chart.setOption(option)
}

const initBarChart = () => {
  const chart = echarts.init(barChartRef.value)
  const option = {
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: ['1月', '2月', '3月', '4月', '5月', '6月']
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        data: [5, 8, 12, 6, 9, 15],
        type: 'bar',
        itemStyle: {
          color: '#409eff'
        }
      }
    ]
  }
  chart.setOption(option)
}

onMounted(async () => {
  await loadData()
  await nextTick()
  initPieChart()
  initBarChart()
})
</script>

<style lang="scss" scoped>
.stat-card {
  display: flex;
  align-items: center;
  .stat-icon {
    width: 80px;
    height: 80px;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #fff;
  }
  .stat-info {
    margin-left: 20px;
    .stat-value {
      font-size: 28px;
      font-weight: bold;
      color: #303133;
    }
    .stat-label {
      font-size: 14px;
      color: #909399;
      margin-top: 5px;
    }
  }
}
</style>
