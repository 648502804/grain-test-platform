<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="query.deviceCode" placeholder="设备编号" clearable style="width: 180px" />
      <el-input v-model="query.deviceModel" placeholder="设备型号" clearable style="width: 180px" />
      <el-input v-model="query.operatorName" placeholder="操作人" clearable style="width: 180px" />
      <el-input v-model="query.boundUnit" placeholder="绑定单位" clearable style="width: 180px" />
      <el-button type="primary" @click="loadData">搜索</el-button>
      <el-button @click="resetQuery">重置</el-button>
      <el-button type="primary" @click="showAddDialog">添加设备</el-button>
    </div>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="deviceCode" label="设备编号" width="160" />
      <el-table-column prop="deviceName" label="设备名称" />
      <el-table-column prop="deviceModel" label="设备型号" width="120" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 'normal' ? 'success' : 'danger'">
            {{ row.status === 'normal' ? '正常' : '异常' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="boundUnit" label="绑定单位" />
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="260" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="success" @click="showBindDialog(row)">绑定操作员</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      v-model:current-page="pageNum"
      v-model:page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next, jumper"
      style="margin-top: 16px; justify-content: flex-end;"
      @current-change="loadData"
    />

    <!-- 添加/编辑设备对话框 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑设备' : '添加设备'" width="500px">
      <el-form :model="deviceForm" label-width="90px">
        <el-form-item label="设备编号">
          <el-input v-model="deviceForm.deviceCode" placeholder="请输入设备编号" />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input v-model="deviceForm.deviceName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="设备型号">
          <el-input v-model="deviceForm.deviceModel" placeholder="请输入设备型号" />
        </el-form-item>
        <el-form-item label="绑定单位">
          <el-input v-model="deviceForm.boundUnit" placeholder="请输入绑定单位" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="deviceForm.status" style="width: 100%">
            <el-option label="正常" value="normal" />
            <el-option label="异常" value="abnormal" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">确定</el-button>
      </template>
    </el-dialog>

    <!-- 绑定操作员对话框 -->
    <el-dialog v-model="bindDialogVisible" title="搜索操作员" width="700px">
      <div style="display: flex; gap: 12px; margin-bottom: 16px;">
        <el-input v-model="operatorKeyword" placeholder="请输入操作员名称" style="width: 300px" />
        <el-button type="primary" @click="searchOperators">搜索</el-button>
      </div>
      <el-table :data="operatorList" border>
        <el-table-column prop="id" label="用户ID" width="80" />
        <el-table-column prop="realName" label="操作员名称" />
        <el-table-column prop="phone" label="操作员手机号" />
        <el-table-column prop="unitName" label="单位名称" />
        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button type="primary" size="small" circle @click="handleBind(row)">
              <el-icon><Check /></el-icon>
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <el-button type="primary" @click="bindDialogVisible = false">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '../../api'

const tableData = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const query = reactive({ deviceCode: '', deviceModel: '', operatorName: '', boundUnit: '' })

const dialogVisible = ref(false)
const isEdit = ref(false)
const deviceForm = reactive({ id: null, deviceCode: '', deviceName: '', deviceModel: '', boundUnit: '', status: 'normal' })

const bindDialogVisible = ref(false)
const currentDeviceId = ref(null)
const operatorKeyword = ref('')
const operatorList = ref([])

const loadData = async () => {
  const res = await api.get('/devices', { params: { pageNum: pageNum.value, pageSize: pageSize.value, ...query } })
  tableData.value = res.data.records
  total.value = res.data.total
}

const resetQuery = () => {
  Object.assign(query, { deviceCode: '', deviceModel: '', operatorName: '', boundUnit: '' })
  loadData()
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(deviceForm, { id: null, deviceCode: '', deviceName: '', deviceModel: '', boundUnit: '', status: 'normal' })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(deviceForm, row)
  dialogVisible.value = true
}

const handleSave = async () => {
  if (isEdit.value) {
    await api.put(`/devices/${deviceForm.id}`, deviceForm)
  } else {
    await api.post('/devices', deviceForm)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该设备？', '提示', { type: 'warning' })
  await api.delete(`/devices/${row.id}`)
  ElMessage.success('删除成功')
  loadData()
}

const showBindDialog = (row) => {
  currentDeviceId.value = row.id
  operatorKeyword.value = ''
  operatorList.value = []
  bindDialogVisible.value = true
}

const searchOperators = async () => {
  const res = await api.get('/operators', { params: { keyword: operatorKeyword.value, pageSize: 50 } })
  operatorList.value = res.data.records
}

const handleBind = async (operator) => {
  await api.post(`/devices/${currentDeviceId.value}/bind`, { operatorId: operator.id })
  ElMessage.success('绑定成功')
}

onMounted(loadData)
</script>

<style scoped>
.page-container {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
}
.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
  flex-wrap: wrap;
}
</style>
