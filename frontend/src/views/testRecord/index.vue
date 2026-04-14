<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索记录编号/样品名称" clearable style="width: 300px" />
      <el-button type="primary" @click="loadData">搜索</el-button>
      <el-button @click="keyword = ''; loadData()">重置</el-button>
      <el-button type="primary" @click="showAddDialog">添加记录</el-button>
    </div>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="recordCode" label="记录编号" width="150" />
      <el-table-column prop="sampleName" label="样品名称" />
      <el-table-column prop="testItem" label="检测项目" width="120" />
      <el-table-column prop="testResult" label="检测结果" width="120" />
      <el-table-column prop="testValue" label="检测值" width="100" />
      <el-table-column prop="unit" label="单位" width="70" />
      <el-table-column prop="conclusion" label="结论" width="90">
        <template #default="{ row }">
          <el-tag :type="row.conclusion === 'qualified' ? 'success' : 'danger'">
            {{ row.conclusion === 'qualified' ? '合格' : '不合格' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="testTime" label="检测时间" width="170" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total"
      layout="total, prev, pager, next, jumper" style="margin-top: 16px; justify-content: flex-end;" @current-change="loadData" />

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑记录' : '添加记录'" width="600px">
      <el-form :model="form" label-width="90px">
        <el-row :gutter="16">
          <el-col :span="12"><el-form-item label="记录编号"><el-input v-model="form.recordCode" placeholder="请输入" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="样品名称"><el-input v-model="form.sampleName" placeholder="请输入" /></el-form-item></el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12"><el-form-item label="检测项目"><el-input v-model="form.testItem" placeholder="请输入" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="检测结果"><el-input v-model="form.testResult" placeholder="请输入" /></el-form-item></el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12"><el-form-item label="检测值"><el-input-number v-model="form.testValue" :precision="4" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="单位"><el-input v-model="form.unit" placeholder="mg/kg等" /></el-form-item></el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12"><el-form-item label="标准值"><el-input v-model="form.standardValue" placeholder="请输入" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="结论">
            <el-select v-model="form.conclusion" style="width: 100%">
              <el-option label="合格" value="qualified" /><el-option label="不合格" value="unqualified" />
            </el-select>
          </el-form-item></el-col>
        </el-row>
        <el-form-item label="备注"><el-input v-model="form.remark" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">确定</el-button>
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
const keyword = ref('')
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({ id: null, recordCode: '', sampleName: '', testItem: '', testResult: '', testValue: null, unit: '', standardValue: '', conclusion: 'qualified', remark: '' })

const loadData = async () => {
  const res = await api.get('/test-records', { params: { pageNum: pageNum.value, pageSize: pageSize.value, keyword: keyword.value } })
  tableData.value = res.data.records
  total.value = res.data.total
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: null, recordCode: '', sampleName: '', testItem: '', testResult: '', testValue: null, unit: '', standardValue: '', conclusion: 'qualified', remark: '' })
  dialogVisible.value = true
}

const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }

const handleSave = async () => {
  if (isEdit.value) { await api.put(`/test-records/${form.id}`, form) } else { await api.post('/test-records', form) }
  ElMessage.success('保存成功'); dialogVisible.value = false; loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该记录？', '提示', { type: 'warning' })
  await api.delete(`/test-records/${row.id}`); ElMessage.success('删除成功'); loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; flex-wrap: wrap; }
</style>
