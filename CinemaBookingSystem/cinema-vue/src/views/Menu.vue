<template>
  <div class="container">
    <!-- 头部开始 -->
    <div style="height: 60px;display: flex;align-items: center;box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);">
      <div style="width: 400px;display: flex;align-items: center;padding-left: 20px;">
        <h1 style="font-size: 26px;color: #e36415;margin-left: 60px;">影院订票系统</h1>
      </div>
      <div style="flex: 1;">
        <el-menu :default-active="router.currentRoute.value.path" router mode="horizontal">
          <el-menu-item index="/menu/homeview">首页</el-menu-item>
          <el-menu-item index="/menu/movies">电影</el-menu-item>
          <el-menu-item index="/menu/theatre">影院</el-menu-item>
          <el-menu-item index="/menu/order">购票记录</el-menu-item>
        </el-menu>
      </div>
      <div class="top-right">
<!--        <el-button size="large" @click="router.push('/menu/order')">-->
<!--          <el-icon><ShoppingTrolley /></el-icon><span style="color: #333333">查看订单</span>-->
<!--        </el-button>-->
        <el-input style="width: 250px;align-items: center;margin-right: 5px" v-model="data.name" placeholder="输入电影名称查询" prefix-icon="Search"/>
<!--        <el-button type="primary" plain>查 询</el-button>-->
        <el-dropdown style="padding: 0 8px;font-size: 14px;color: black;cursor: pointer;margin-left: 25px">
          <div style="width: fit-content;display: flex;align-items: center;padding-right: 15px;">
            <img :src="data.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt="" style="width: 40px;height: 40px;border-radius: 50%">
            <span style="margin-left: 5px;">{{data.user.name}}</span><el-icon><arrow-down/></el-icon>
          </div>
          <template #dropdown>
            <el-dropdown-item @click="router.push('/menu/person')">个人资料</el-dropdown-item>
            <el-dropdown-item @click="router.push('/menu/password')">修改密码</el-dropdown-item>
            <el-dropdown-item @click="router.push('/menu/amount')">账号余额</el-dropdown-item>
            <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
          </template>
        </el-dropdown>
      </div>
    </div>
    <!-- 头部结束 -->

    <div>
      <!-- 左侧导航菜单开始 -->

      <!-- 左侧导航菜单结束 -->

      <!-- 右侧主题区域开始 -->
      <div>
        <RouterView @updateUser="updateUser" />
      </div>
      <!-- 右侧主题区域结束 -->
    </div>

  </div>
</template>

<script setup>
import router from '@/router';
import {reactive, ref} from 'vue';
import {ElMenu, ElMenuItem} from "element-plus";


const data = reactive({
  user:JSON.parse(localStorage.getItem('xm-pro-user') || '{}')
})

const logout = () =>{
  localStorage.removeItem('xm-pro-user') //清除当前用户的登录数据
  location.href = '/login' //退出到登录页面
}

const updateUser =() =>{
  data.user = JSON.parse(localStorage.getItem('xm-pro-user'))
}



</script>