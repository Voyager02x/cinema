<template>
    <div class="card" style="width: 50%;padding: 40px 20px;margin: 20px auto">
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding-right: 40px;padding-top: 20px">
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
          <el-form-item label="账号" prop="username">
            <el-input disabled v-model="data.form.username" autocomplete="off" placeholder="请输入账号"/>
          </el-form-item>
          <el-form-item label="名称" prop="name">
            <el-input v-model="data.form.name" autocomplete="off" placeholder="请输入名称"/>
          </el-form-item>
          <el-form-item label="性别">
            <el-radio-group v-model="data.form.sex">
              <el-radio value="男" label="男"></el-radio>
              <el-radio value="女" label="女"></el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="data.form.email" autocomplete="off" placeholder="请输入邮箱"/>
          </el-form-item>
          <el-form-item label="手机号">
            <el-input v-model="data.form.phone" autocomplete="off" placeholder="请输入手机号"/>
          </el-form-item>
          <el-form-item label="个人简介">
            <el-input :rows="3" type="textarea" v-model="data.form.description" autocomplete="off" placeholder="请输入个人简介"/>
          </el-form-item>
          <div style="text-align: center;padding: 20px 30px;">
            <el-button @click="updateUser" type="primary">保存</el-button>
          </div>
        </el-form>
    </div>
</template>

<script setup>
import request from '@/utils/request.js';
import { reactive, ref } from 'vue';
import {ElMessage} from "element-plus";

const formRef = ref()

const data = reactive({
    form:{},
    user:JSON.parse(localStorage.getItem('xm-pro-user')),
    rules:{
      username:[
        { required: true, message:'请输入账号',trigger:'blur'}
      ]
    }
})

const handleAvatarSuccess = (res =>{
  data.form.avatar = res.data
})

if(data.user.role === 'USER'){
  request.get('/user/selectById/' + data.user.id).then(res =>{
    data.form = res.data
  })
}else{
  data.form = data.user
}


const emit = defineEmits(['updateUser'])

const updateUser = () =>{
  request.put('user/update',data.form).then(res =>{
    if (res.code === '200'){
      ElMessage.success('更新成功')
      //更新缓存数据
      localStorage.setItem('xm-pro-user',JSON.stringify(data.form))
      //触发父级从缓存里面拿到最新的数据
      emit('updateUser')
    }else{
      ElMessage.error(res.msg)
    }
  })
}

</script>

<style scoped>
.avatar-uploader .avatar {
  width: 120px;
  height: 120px;
  display: block;
}
</style>

<style>
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 50%;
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