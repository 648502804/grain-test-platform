<template>
  <div class="page-container">
    <div class="search-bar">
      <el-button type="primary" @click="showAddDialog">添加分类</el-button>
    </div>

    <el-table :data="tableData" border stripe row-key="id" default-expand-all>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="categoryName" label="分类名称" />
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑分类' : '添加分类'" width="450px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="分类名称"><el-input v-model="form.categoryName" placeholder="请输入分类名称" /></el-form-item>
        <el-form-item label="父分类">
          <el-select v-model="form.parentId" placeholder="无(顶级分类)" clearable style="width: 100%">
            <el-option label="无(顶级分类)" :value="0" />
            <el-option v-for="item in tableData" :key="item.id" :label="item.categoryName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sortOrder" :min="0" style="width: 100%" /></el-form-item>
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
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({ id: null, categoryName: '', parentId: 0, sortOrder: 0, status: 1 })

const loadData = async () => {
  const res = await api.get('/food-categories')
  tableData.value = res.data
}

const showAddDialog = () => { isEdit.value = false; Object.assign(form, { id: null, categoryName: '', parentId: 0, sortOrder: 0, status: 1 }); dialogVisible.value = true }
const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }

const handleSave = async () => {
  if (isEdit.value) { await api.put(`/food-categories/${form.id}`, form) } else { await api.post('/food-categories', form) }
  ElMessage.success('保存成功'); dialogVisible.value = false; loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该分类？', '提示', { type: 'warning' })
  await api.delete(`/food-categories/${row.id}`); ElMessage.success('删除成功'); loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; }
</style>
