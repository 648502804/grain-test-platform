<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索操作员姓名/手机号/单位" clearable style="width: 300px" />
      <el-button type="primary" @click="loadData">搜索</el-button>
      <el-button @click="keyword = ''; loadData()">重置</el-button>
      <el-button type="primary" @click="showAddDialog">添加操作员</el-button>
    </div>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="用户ID" width="80" />
      <el-table-column prop="username" label="登录账号" width="120" />
      <el-table-column prop="realName" label="操作员名称" />
      <el-table-column prop="phone" label="操作员手机号" width="140" />
      <el-table-column prop="unitName" label="单位名称" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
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

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑操作员' : '添加操作员'" width="500px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="登录账号"><el-input v-model="form.username" :disabled="isEdit" placeholder="请输入登录账号" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" type="password" :placeholder="isEdit ? '留空则不修改' : '请输入密码'" /></el-form-item>
        <el-form-item label="真实姓名"><el-input v-model="form.realName" placeholder="请输入真实姓名" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model="form.phone" placeholder="请输入手机号" /></el-form-item>
        <el-form-item label="所属单位"><el-input v-model="form.unitName" placeholder="请输入所属单位" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="启用" :value="1" /><el-option label="禁用" :value="0" />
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
const form = reactive({ id: null, username: '', password: '', realName: '', phone: '', unitName: '', status: 1 })

const loadData = async () => {
  const res = await api.get('/operators', { params: { pageNum: pageNum.value, pageSize: pageSize.value, keyword: keyword.value } })
  tableData.value = res.data.records
  total.value = res.data.total
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: null, username: '', password: '', realName: '', phone: '', unitName: '', status: 1 })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(form, { ...row, password: '' })
  dialogVisible.value = true
}

const handleSave = async () => {
  if (isEdit.value) {
    await api.put(`/operators/${form.id}`, form)
  } else {
    await api.post('/operators', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该操作员？', '提示', { type: 'warning' })
  await api.delete(`/operators/${row.id}`)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; flex-wrap: wrap; }
</style>
