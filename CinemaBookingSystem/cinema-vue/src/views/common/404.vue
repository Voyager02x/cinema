<template>
    <div style="text-align: center;">
        <img src="../../assets/404.png" alt="" style="width: 800px;height: 650px">
        <div><el-button type="primary" style="width: 100px;height: 50px;font-size: 20px;" @click="goHome">返回主页</el-button></div>
    </div>
</template>
<script setup lang="ts">
import router from '@/router';

const goHome = () =>{
    location.href = '/login'
}

</script>
