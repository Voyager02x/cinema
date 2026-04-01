<template>
    <div>
        <!-- 头部开始 -->
        <div style="height: 60px;background-color: #1C9399;display: flex;align-items: center;">
            <div style="width: 200px;display: flex;align-items: center;padding-left: 20px;">
                <img style="width: 40px;" src="@/assets/movie.png" alt="">
                <span style="font-size: 22px;color: white;margin-left: 5px;">后台管理系统</span>
            </div>
            <div style="flex: 1;"></div>
            <div class="top-right">
                <el-dropdown style="padding: 0 8px;font-size: 14px;color: white">
                    <div style="width: fit-content;display: flex;align-items: center;padding-right: 15px;cursor: pointer">
                        <img :src="data.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" alt="" style="width: 40px;height: 40px;border-radius: 50%">
                        <span style="margin-left: 5px;">{{data.user.name}}</span><el-icon><arrow-down/></el-icon>
                    </div>
                    <template #dropdown>
                        <el-dropdown-item @click="router.push('/manager/person')">个人资料</el-dropdown-item>
                        <el-dropdown-item @click="router.push('/manager/password')">修改密码</el-dropdown-item>
                        <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
                    </template>
                </el-dropdown>
            </div>
        </div>
        <!-- 头部结束 -->

        <div style="display: flex;">
            <!-- 左侧导航菜单开始 -->
            <div style="width: 200px;border-right: 1px solid #ddd;min-height: calc(100vh - 60px);">
                <el-menu router :default-active="router.currentRoute.value.path" :default-openeds="['1']" style="border: 0;">
                    <el-menu-item index="/manager/home">
                        <el-icon><House /></el-icon>
                        系统首页
                    </el-menu-item>
                    <div v-if="data.user.role === 'ADMIN'">
<!--                      <el-menu-item index="/manager/data">-->
<!--                          <el-icon><DataAnalysis /></el-icon>-->
<!--                          数据统计-->
<!--                      </el-menu-item>-->
                      <el-sub-menu index="2">
                          <template #title>
                              <el-icon><Document /></el-icon>
                              电影管理
                          </template>
                          <el-menu-item index="/manager/type">电影类型</el-menu-item>
                          <el-menu-item index="/manager/area">电影区域</el-menu-item>
                          <el-menu-item index="/manager/movies">电影信息</el-menu-item>
                      </el-sub-menu>
                      <el-sub-menu index="1">
                          <template #title>
                              <el-icon><User /></el-icon>
                              <span>信息管理</span>
                          </template>
                          <el-menu-item index="/manager/admin">管理员信息</el-menu-item>
                          <el-menu-item index="/manager/employee">员工信息</el-menu-item>
                          <el-menu-item index="/manager/user">用户信息</el-menu-item>
                      </el-sub-menu>
                      <el-menu-item index="/manager/cinema">
                          <el-icon><Ticket /></el-icon>
                          影院管理
                      </el-menu-item>
                      <el-menu-item index="/manager/orders">
                        <el-icon><ShoppingCartFull /></el-icon>
                        订单管理
                      </el-menu-item>
                    </div>
                    <div v-if="data.user.role === 'EMP'">
                      <el-menu-item index="/manager/cinemaInfo">
                        <el-icon><Document /></el-icon>
                        影院信息
                      </el-menu-item>
                      <el-sub-menu index="3">
                        <template #title>
                          <el-icon><VideoCameraFilled /></el-icon>
                          排片管理
                        </template>
                        <el-menu-item index="/manager/halls">影厅</el-menu-item>
                        <el-menu-item index="/manager/schedule">排片</el-menu-item>
                      </el-sub-menu>
                      <el-menu-item index="/manager/tickets">
                        <el-icon><ShoppingCartFull /></el-icon>
                        影票管理
                      </el-menu-item>
                    </div>
                </el-menu>
            </div>
            <!-- 左侧导航菜单结束 -->

            <!-- 右侧主题区域开始 -->
            <div style="flex: 1;width: 0;background-color: #f8f8ff;padding: 10px;">
                <RouterView @updateUser="updateUser" />
            </div>
            <!-- 右侧主题区域结束 -->
        </div>

    </div>
</template>

<script setup>
import router from '@/router';
import { reactive } from 'vue';

const data = reactive({
    user:JSON.parse(localStorage.getItem('xm-pro-user')),
})

const logout = () =>{
  localStorage.removeItem('xm-pro-user') //清除当前用户的登录数据
  location.href = '/login' //退出到登录页面
}

const updateUser =() =>{
  data.user = JSON.parse(localStorage.getItem('xm-pro-user'))
}

</script>

<style>
.el-menu .is-active{
    background-color: #e6ecf7;
}
.el-sub-menu__title{
  background-color: white;
}
</style>