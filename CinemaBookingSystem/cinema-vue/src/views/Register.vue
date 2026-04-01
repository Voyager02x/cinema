<template>
  <div class="login-container">
    <div class="login-box">
        <div style="background-color: white;padding: 50px 30px;margin-left: 100px;border-radius: 5px;box-shadow: 0 0 10px rgba(0,0,0,0.2)">
            <el-form :rules="data.rules" ref="formRef" :model="data.form" style="width: 350px;"> 
                <div style="margin-bottom: 30px;font-size: 24px;text-align: center;color: cadetblue;font-weight: bold;">欢 迎 注 册</div>
                <el-form-item prop="username">
                    <el-input size="large" v-model="data.form.username" placeholder="请输入账号" prefix-icon="User"/>
                </el-form-item>
              <el-form-item prop="name">
                <el-input size="large" v-model="data.form.name" placeholder="请输入昵称" prefix-icon="User"/>
              </el-form-item>
                <el-form-item prop="password">
                    <el-input show-password size="large" v-model="data.form.password" placeholder="请输入密码" prefix-icon="Lock"/>
                </el-form-item>
                <el-form-item prop="confirmPassword">
                    <el-input show-password size="large" v-model="data.form.confirmPassword" placeholder="请再次确认密码" prefix-icon="Lock"/>
                </el-form-item>
                <div style="margin-bottom: 20px;">
                    <el-button @click="register" size="large" type="primary" style="width: 100%;">注 册</el-button>
                </div>
                <div style="text-align: right;">已有账号？去 <a style="color: #0066bc;text-decoration: none;" href="/login">登录</a></div>
            </el-form>
        </div>
    </div>
  </div>
</template>

<script setup>
import request from "@/utils/request";
import {User,Lock} from "@element-plus/icons-vue";
import { ElMessage } from "element-plus";
import {reactive, ref} from "vue";

const formRef = ref()

const validatePass = ( rule, value, callback) => {
  if (!value) {
    callback(new Error('请再次确认密码'))
  } else if (value !== data.form.password) {
    callback(new Error("两次输入的密码不一致！"))
  } else {
    callback()
  }
}

const data = reactive({
    form:{},
    rules:{
        username:[
            {required:true,message:'请输入账号',trigger:'blur'}
        ],
        name:[
          {required:true,message:'请输入昵称',trigger:'blur'}
        ],
        password:[
          {required:true,message:'请输入密码',trigger:'blur'}
        ],
        confirmPassword:[
          {validator: validatePass,trigger:'blur'}
        ]
    }
})

const register = () =>{
    formRef.value.validate((valid) =>{
      if(valid){
        request.post('/register',data.form).then(res =>{
            if(res.code === '200'){ //注册成功
                console.log(res.data)
                ElMessage.success('注册成功')
                setTimeout(() =>{
                    location.href = '/login'
                },500)
            }else{
                ElMessage.error(res.msg)
            }
        })
      }
    })
}


</script>

<style scoped>
.login-container{
  height: 100vh;
  overflow: hidden;
  background-image: url("@/assets/bg.png");
  background-size: cover;
  background-position: 0 -40px;
}
.login-box{
    display: flex;
    align-items: center;
    width: 50%;
    height: 100%;
    right: 0;
    position: absolute;
}
</style>