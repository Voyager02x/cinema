<template>
  <div class="card" style="padding: 40px 20px;width: 70%;display: flex;margin: 20px auto">
    <div style="margin-left: 40px">
      <img :src="moviesData.avatar" alt="" style="width: 300px;height: 450px;border-radius: 2px" >
    </div>
    <div style="width: 600px;margin-left: 50px;min-height: 500px">
      <div style="width: 600px;height: 25px;margin-top: -20px"><h1>{{moviesData.name}}</h1></div>
      <div style="width: 600px;height: 25px"><h2>{{moviesData.engName}}</h2></div>
      <div style="width: 600px;margin-top: 10px" type="info">{{moviesData.areaName }}</div>
      <div style="width: 600px;margin-top: 10px;color: #ffad00;font-size: 18px"><span>上映时间{{moviesData.start}}</span></div>
      <div style="width: 600px;margin-top: 10px;height: 25px;font-size: 18px"><span>{{moviesData.time}} 分钟 / {{moviesData.language}}</span></div>
      <div style="margin-top: 10px">
        <el-tag v-if="moviesData.status === '已上映'" type="success">{{ moviesData.status }}</el-tag>
        <el-tag v-if="moviesData.status === '待上映' "  type="warning">{{ moviesData.status }}</el-tag>
        <el-tag v-if="moviesData.status === '已下架'" type="danger"> {{ moviesData.status }}</el-tag>
      </div>
      <div style="margin-top: 50px;font-size: 16px;height: 170px;width: 600px;display: flex" >
        <div style="width: 75px;color: #e36415">电影简介:</div>
        <div style="flex: 1" >{{moviesData.content}}</div>
      </div>
      <div>
        <el-button type="danger" style="width: 100%;height: 60px"  @click="goToCinemas">前往影院购票</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import request from "@/utils/request.js";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";

const route = useRoute();


// 保持原data结构
const id = ref(route.query.id);
const moviesData = ref({});

// 保持原methods结构
const load = () => {
  request.get(`movies/selectById/${id.value}`).then(res => {
    moviesData.value = res.data;
  });
};

const goToCinemas = () => {
  if (moviesData.value.id) {
    router.push({
      path: '/menu/chooseCinema',
      query: {
        moviesId: moviesData.value.id,  // 使用统一参数名
        movieName: moviesData.value.name // 携带电影名称
      }
    })
  } else {
    ElMessage.error('信息加载失败')
  }
}

// 保持原created周期
onMounted(() => {
  load();
});


</script>

<style scoped>

</style>
