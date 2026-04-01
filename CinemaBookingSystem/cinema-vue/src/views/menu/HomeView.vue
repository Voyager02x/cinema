<template>

<!--  左边区域-->
  <div style="width: 55%;margin: 20px auto;display: flex">
    <div style="flex: 1">
      <div style="display: flex;align-items: center">
        <div style="flex: 1;font-size: 20px;color: #e36415;">🔥 正在热映 （{{data.data1?.length}}部） </div>
        <div style="width: 50px;color: #e36415;cursor: pointer">全部></div>
      </div>
      <div style="margin-top: 20px">
        <el-row :gutter="20">
          <el-col :span="6" v-for="item in data.playingData" style="margin-bottom: 20px;">
            <img :src="item.avatar" alt="" style="width: 100%;height: 260px;
            border-top-left-radius: 5px;border-top-right-radius: 5px" >
            <el-button type="danger" plain style="width: 100%;height: 30px" @click="router.push('/menu/ticket?id=' + item.id)">购票</el-button>
          </el-col>
        </el-row>
      </div>
      <div style="display: flex;align-items: center;margin-top: 20px">
        <div style="flex: 1;font-size: 20px;color: #47afdc;">🎬 即将上映 （{{data.data2?.length}}部） </div>
        <div style="width: 50px;color: #47afdc;cursor: pointer">全部></div>
      </div>
      <div style="margin-top: 20px">
        <el-row :gutter="20">
          <el-col :span="6" v-for="item in data.noPlayData" style="margin-bottom: 20px;">
            <img :src="item.avatar" alt="" style="width: 100%;height: 260px;
            border-top-left-radius: 5px;border-top-right-radius: 5px">
            <div style="font-size: 18px;margin-top: 5px">{{item.name}}</div>
            <div style="font-size: 16px;margin-top: 5px;color: #ffad00;cursor: pointer">{{item.start}} 上映</div>
          </el-col>
        </el-row>
      </div>
    </div>

<!--    右边区域-->
<!--    <div class="card" style="width: 250px;margin-left: 30px;min-height: 500px">-->

<!--    </div>-->
  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  data1:[],
  data2:[],
  playingData:[],
  noPlayData:[]
})

const load = () => {
  request.get('/movies/selectAll').then(res =>{
    if (res.code === '200'){
      data.data1 = res.data.filter(v => v.status === '已上映')
      data.data2 = res.data.filter(v => v.status === '待上映')
      if (data.data1 && data.data1.length > 8){
        data.playingData = data.data1.slice(0,8)
      }else {
        data.playingData = data.data1
      }
      if (data.data2 && data.data2.length > 8){
        data.noPlayData = data.data2.slice(0,8)
      }else{
        data.noPlayData = data.data2
      }
    }else {
      ElMessage.error(res.msg)
    }
  })
}
load()


</script>

