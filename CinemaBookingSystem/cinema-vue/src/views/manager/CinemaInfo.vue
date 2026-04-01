<template>
  <div class="card" style="width: 50%;padding: 40px 20px;margin: 20px auto">
    <el-form ref="formRef" :model="data.form" label-width="80px" style="padding-right: 40px;padding-top: 20px">
      <div style="width: 100%;display: flex;justify-content: center;margin-bottom: 20px">
        <el-upload
            class="avatar-uploader"
            action="http://localhost:8080/files/upload"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
        >
          <img v-if="data.form.avatar" :src="data.form.avatar" class="avatar" />
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </div>
      <el-form-item label="影院名" prop="name">
        <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入影院名"/>
      </el-form-item>
      <el-form-item label="联系邮箱" prop="email">
        <el-input v-model="data.form.email" autocomplete="off" placeholder="请输入邮箱"/>
      </el-form-item>
      <el-form-item label="联系电话">
        <el-input v-model="data.form.phone" autocomplete="off" placeholder="请输入联系电话"/>
      </el-form-item>
      <el-form-item label="地址">
        <el-input :rows="3" type="textarea" v-model="data.form.address" autocomplete="off" placeholder="请输入个人简介"/>
      </el-form-item>
      <el-form-item label="营业执照">
        <el-upload
            class="avatar-uploader"
            action="http://localhost:8080/files/upload"
            list-type="picture"
            :show-file-list="false"
            :on-success="handleCertificateSuccess"
        >
          <img v-if="data.form.certificate" :src="data.form.certificate" class="certificate" />
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </el-form-item>
      <el-form-item label="负责人" prop="leader">
        <el-input v-model="data.form.leader" autocomplete="off"/>
      </el-form-item>
      <el-form-item label="身份证" prop="code">
        <el-input v-model="data.form.code" autocomplete="off" placeholder="请输入身份证"/>
      </el-form-item>
      <div style="text-align: center;padding: 20px 30px;">
        <el-button @click="updateCinema" type="primary">保存</el-button>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import {reactive, ref} from 'vue'
import request from '@/utils/request'
import { ElMessage } from 'element-plus'

const formRef = ref()

// 正确初始化响应式对象
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-pro-user') || '{}'), // 避免 null
  form: {} // 显式声明 form 字段
})

const handleAvatarSuccess = (res =>{
  data.form.avatar = res.data
})

const handleCertificateSuccess = (res =>{
  data.form.certificate = res.data
})

const load = () => {
  // 1. 使用可选链操作符避免空值错误
  if (!data.user?.cinemaId) {
    ElMessage.error('用户未关联影院，请联系管理员')
    return
  }

  // 2. 确保 cinemaId 是数字（根据后端要求调整）
  const cinemaId = Number(data.user.cinemaId)
  if (isNaN(cinemaId)) {
    ElMessage.error('影院ID格式错误')
    return
  }

  // 3. 发送请求
  request.get(`/cinema/selectById/${cinemaId}`)
      .then(res => {
        // 4. 兼容 code 为字符串或数字类型
        if (res?.code?.toString() === '200') {
          data.form = res.data
        } else {
          ElMessage.error(res?.msg || '未知错误')
        }
      })
      .catch(error => {
        // 5. 处理网络错误及HTTP状态码错误（如401、404）
        console.error('请求失败:', error)
        if (error.response?.status === 404) {
          ElMessage.error('影院不存在')
        } else {
          ElMessage.error('网络错误，请稍后重试')
        }
      })
}

const updateCinema =() => {
  request.put('/cinema/update',data.form).then(res => { //更新的对象没id
    if(res.code === '200'){
      data.formVisible=false
      ElMessage.success('操作成功')
      load() //更新后重新加载
    }else {
      ElMessage.error(res.msg)
    }
  })
}

load()

</script>

<style>
.avatar{
  width: 150px;
  height: 150px;
}
.certificate{
  width: 200px;
  height: 150px;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 120px;
  height: 120px;
  text-align: center;
}
</style>