<template>

  <!--  左边区域-->
  <div style="width: 55%;margin: 20px auto;display: flex">
    <div style="flex: 1">
      <div style="margin-top: 20px">
        <el-row :gutter="20">
          <el-col :span="6" v-for="item in data.cinemaRes" style="margin-bottom: 20px;">
            <div style="font-size: 15px;font-weight: bold;text-align: center">{{item.name}}</div>
            <img :src="item.avatar" alt="" style="width: 100%;height: 200px;
            border-top-left-radius: 5px;border-top-right-radius: 5px" >
            <el-button type="info" plain style="width: 100%;height: 30px" @click="router.push('/menu/cinema?id=' + item.id)">进入影院</el-button>
          </el-col>
        </el-row>
      </div>
    </div>


  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  cinemaRes:[]
})

const load = () => {
  request.get('/cinema/selectAll').then(res =>{
    if (res.code === '200'){
      data.cinemaRes = res.data.filter(v => v.status === '正常营业')
    }else {
      ElMessage.error(res.msg)
    }
  })
}
load()


</script>

