<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索项目名称/编号" clearable style="width: 300px" />
      <el-button type="primary" @click="loadData">搜索</el-button>
      <el-button @click="keyword = ''; loadData()">重置</el-button>
      <el-button type="primary" @click="showAddDialog">添加项目</el-button>
    </div>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="projectCode" label="项目编号" width="150" />
      <el-table-column prop="projectName" label="项目名称" />
      <el-table-column prop="description" label="描述" show-overflow-tooltip />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 'active' ? 'success' : 'info'">{{ row.status === 'active' ? '启用' : '停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total"
      layout="total, prev, pager, next, jumper" style="margin-top: 16px; justify-content: flex-end;" @current-change="loadData" />

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑项目' : '添加项目'" width="500px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="项目编号"><el-input v-model="form.projectCode" placeholder="请输入项目编号" /></el-form-item>
        <el-form-item label="项目名称"><el-input v-model="form.projectName" placeholder="请输入项目名称" /></el-form-item>
        <el-form-item label="描述"><el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="启用" value="active" /><el-option label="停用" value="inactive" />
          </el-select>
        </el-form-item>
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
const form = reactive({ id: null, projectCode: '', projectName: '', description: '', status: 'active' })

const loadData = async () => {
  const res = await api.get('/projects', { params: { pageNum: pageNum.value, pageSize: pageSize.value, keyword: keyword.value } })
  tableData.value = res.data.records
  total.value = res.data.total
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: null, projectCode: '', projectName: '', description: '', status: 'active' })
  dialogVisible.value = true
}

const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }

const handleSave = async () => {
  if (isEdit.value) { await api.put(`/projects/${form.id}`, form) } else { await api.post('/projects', form) }
  ElMessage.success('保存成功'); dialogVisible.value = false; loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该项目？', '提示', { type: 'warning' })
  await api.delete(`/projects/${row.id}`); ElMessage.success('删除成功'); loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; flex-wrap: wrap; }
</style>
