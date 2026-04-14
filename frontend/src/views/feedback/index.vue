<template>
  <div class="page-container">
    <div class="search-bar">
      <el-select v-model="status" placeholder="全部状态" clearable style="width: 150px">
        <el-option label="全部" value="" /><el-option label="待处理" value="pending" /><el-option label="处理中" value="processing" /><el-option label="已解决" value="resolved" />
      </el-select>
      <el-button type="primary" @click="loadData">筛选</el-button>
    </div>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="feedbackType" label="类型" width="100">
        <template #default="{ row }">
          <el-tag :type="row.feedbackType === 'bug' ? 'danger' : 'warning'">{{ row.feedbackType === 'bug' ? '功能异常' : '意见建议' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="content" label="反馈内容" show-overflow-tooltip />
      <el-table-column prop="status" label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="{ pending: 'info', processing: 'warning', resolved: 'success' }[row.status]">
            {{ { pending: '待处理', processing: '处理中', resolved: '已解决' }[row.status] }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="reply" label="回复" show-overflow-tooltip />
      <el-table-column prop="createdAt" label="提交时间" width="170" />
      <el-table-column label="操作" width="100" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleReply(row)">处理</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total"
      layout="total, prev, pager, next, jumper" style="margin-top: 16px; justify-content: flex-end;" @current-change="loadData" />

    <el-dialog v-model="dialogVisible" title="处理反馈" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="反馈内容"><div style="color: #666;">{{ form.content }}</div></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="待处理" value="pending" /><el-option label="处理中" value="processing" /><el-option label="已解决" value="resolved" />
          </el-select>
        </el-form-item>
        <el-form-item label="回复"><el-input v-model="form.reply" type="textarea" :rows="4" placeholder="请输入回复内容" /></el-form-item>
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
import { ElMessage } from 'element-plus'
import api from '../../api'

const tableData = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const status = ref('')
const dialogVisible = ref(false)
const form = reactive({ id: null, content: '', status: '', reply: '' })

const loadData = async () => {
  const res = await api.get('/feedbacks', { params: { pageNum: pageNum.value, pageSize: pageSize.value, status: status.value } })
  tableData.value = res.data.records; total.value = res.data.total
}

const handleReply = (row) => { Object.assign(form, row); dialogVisible.value = true }

const handleSave = async () => {
  await api.put(`/feedbacks/${form.id}`, { status: form.status, reply: form.reply })
  ElMessage.success('保存成功'); dialogVisible.value = false; loadData()
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 20px; border-radius: 8px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 16px; }
</style>
