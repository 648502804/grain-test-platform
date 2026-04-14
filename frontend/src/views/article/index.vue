<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索文章标题" clearable style="width: 300px" />
      <el-select v-model="status" placeholder="状态" clearable style="width: 120px">
        <el-option label="全部" value="" /><el-option label="草稿" value="draft" /><el-option label="已发布" value="published" />
      </el-select>
      <el-button type="primary" @click="loadData">搜索</el-button>
      <el-button type="primary" @click="showAddDialog">发布文章</el-button>
    </div>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="title" label="文章标题" show-overflow-tooltip />
      <el-table-column prop="author" label="作者" width="100" />
      <el-table-column prop="category" label="分类" width="100" />
      <el-table-column prop="viewCount" label="阅读数" width="80" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 'published' ? 'success' : 'info'">{{ row.status === 'published' ? '已发布' : '草稿' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="publishedAt" label="发布时间" width="170" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total"
      layout="total, prev, pager, next, jumper" style="margin-top: 16px; justify-content: flex-end;" @current-change="loadData" />

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑文章' : '发布文章'" width="700px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题"><el-input v-model="form.title" placeholder="请输入文章标题" /></el-form-item>
        <el-row :gutter="16">
          <el-col :span="12"><el-form-item label="作者"><el-input v-model="form.author" placeholder="请输入作者" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="分类"><el-input v-model="form.category" placeholder="请输入分类" /></el-form-item></el-col>
        </el-row>
        <el-form-item label="内容"><el-input v-model="form.content" type="textarea" :rows="8" placeholder="请输入文章内容" /></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio value="draft">草稿</el-radio><el-radio value="published">发布</el-radio>
          </el-radio-group>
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
const status = ref('')
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({ id: null, title: '', content: '', author: '', category: '', status: 'draft' })

const loadData = async () => {
  const res = await api.get('/articles', { params: { pageNum: pageNum.value, pageSize: pageSize.value, keyword: keyword.value, status: status.value } })
  tableData.value = res.data.records; total.value = res.data.total
}

const showAddDialog = () => { isEdit.value = false; Object.assign(form, { id: null, title: '', content: '', author: '', category: '', status: 'draft' }); dialogVisible.value = true }
const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }

const handleSave = async () => {
  if (isEdit.value) { await api.put(`/articles/${form.id}`, form) } else { await api.post('/articles', form) }
  ElMessage.success('保存成功'); dialogVisible.value = false; loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确定删除该文章？', '提示', { type: 'warning' })
  await api.delete(`/articles/${row.id}`); ElMessage.success('删除成功'); loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; flex-wrap: wrap; }
</style>
