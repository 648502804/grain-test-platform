<template>
  <div class="page-container">
    <el-form :model="form" label-width="100px" style="max-width: 600px;">
      <el-form-item label="公司名称"><el-input v-model="form.company_name" /></el-form-item>
      <el-form-item label="关注微信"><el-input v-model="form.company_wechat" /></el-form-item>
      <el-form-item label="公司邮箱"><el-input v-model="form.company_email" /></el-form-item>
      <el-form-item label="联系电话"><el-input v-model="form.company_phone" /></el-form-item>
      <el-form-item label="详细地址"><el-input v-model="form.company_address" type="textarea" :rows="2" /></el-form-item>
      <el-form-item label="客服时间"><el-input v-model="form.service_hours" /></el-form-item>
      <el-form-item label="用户协议"><el-input v-model="form.user_agreement" type="textarea" :rows="6" /></el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave" :loading="saving">保存设置</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../../api'

const form = reactive({
  company_name: '', company_wechat: '', company_email: '',
  company_phone: '', company_address: '', service_hours: '', user_agreement: ''
})
const saving = ref(false)

const loadData = async () => {
  const res = await api.get('/settings')
  Object.assign(form, res.data)
}

const handleSave = async () => {
  saving.value = true
  try {
    await api.put('/settings', form)
    ElMessage.success('保存成功')
  } finally {
    saving.value = false
  }
}

onMounted(loadData)
</script>

<style scoped>
.page-container { background: #fff; padding: 30px; border-radius: 8px; }
</style>
