<template>
    <div style="width: 60%;margin: 20px auto">
      <div style="border: #eeeeee solid 1px;padding: 15px 30px;border-radius: 6px">
        <div style="display: flex;align-items: center;border-bottom: #eeeeee 1px solid;padding: 10px 0">
          <div style="width: 50px;font-size: 16px">类型：</div>
          <div style="flex: 1">
            <el-row :gutter="10">
              <el-col :span="2">
                <div class="item_style " :class="{'item_active' : !data.typeFlag}" @click="changeTypeFlag(null)">全部</div>
              </el-col>
              <el-col :span="2" v-for="item in data.typeData">
                <div class="item_style" :class="{'item_active' : data.typeFlag === item.id}" @click="changeTypeFlag(item.id)">{{ item.name }}</div>
              </el-col>
            </el-row>
          </div>
        </div>
        <div style="display: flex;align-items: center;border-bottom: #eeeeee 1px solid;padding: 10px 0">
          <div style="width: 50px;font-size: 16px">年代：</div>
          <div style="flex: 1">
            <el-row :gutter="10">
              <el-col :span="2">
                <div class="item_style" :class="{'item_active' : !data.yearFlag}" @click="changeYearFlag(null)">全部</div>
              </el-col>
              <el-col :span="2" v-for="item in data.yearData">
                <div class="item_style" :class="{'item_active' : data.yearFlag === item}" @click="changeYearFlag(item)">{{ item }}</div>
              </el-col>
            </el-row>
          </div>
        </div>
        <div style="display: flex;align-items: center;padding: 10px 0">
          <div style="width: 50px;font-size: 16px">区域：</div>
          <div style="flex: 1">
            <el-row :gutter="10">
              <el-col :span="2">
                <div class="item_style" :class="{'item_active' : !data.areaFlag}" @click="changeAreaFlag(null)">全部</div>
              </el-col>
              <el-col :span="3" v-for="item in data.areaData">
                <div class="item_style" :class="{'item_active' : data.areaFlag === item.id}" @click="changeAreaFlag(item.id)">{{ item.name }}</div>
              </el-col>
            </el-row>
          </div>
        </div>
      </div>
      <div style="margin-top: 50px">
        <el-row :gutter="15">
          <el-col :span="5" v-for="item in data.moviesData" style="margin-bottom: 20px;">
            <img :src="item.avatar" alt="" style="width: 100%;height: 240px;
            border-top-left-radius: 5px;border-top-right-radius: 5px;cursor: pointer" @click="router.push('/menu/ticket?id=' + item.id)">
            <div style="font-size: 16px;margin-top: 5px">{{item.name}}</div>
            <div style="margin-top: 10px;display: flex;align-items: center">
              <div style="flex: 1">
                <el-tag v-if="item.status === '已上映'" type="success">{{ item.status }}</el-tag>
                <el-tag v-if="item.status === '待上映' "  type="warning">{{ item.status }}</el-tag>
                <el-tag v-if="item.status === '已下架'" type="danger"> {{ item.status }}</el-tag>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
<!--      分页-->
      <div style="margin-top: 15px;">
        <el-pagination
            @size-change="load"
            @current-change="load"
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            :page-sizes="[5, 10, 15, 20]"
            background
            layout="total, sizes, prev, pager, next, jumper"
            :total="data.total"
        />
      </div>
    </div>
</template>

<script setup>
import { reactive,ref } from 'vue';
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  typeFlag:null,
  areaFlag:null,
  yearFlag:null,
  typeData:[],
  areaData:[],
  yearData:[],
  pageNum:1,
  pageSize:10,
  total:0,
  moviesData:[]
})

const changeTypeFlag = (id) =>{
  data.typeFlag = id
  load()
}
const changeYearFlag = (year) =>{
  data.yearFlag = year
  load()
}
const changeAreaFlag = (id) =>{
  data.areaFlag = id
  load()
}

const loadType = () =>{
  request.get('/type/selectAll').then(res =>{
    if (res.code === '200'){
      data.typeData = res.data
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const loadArea = () =>{
  request.get('/area/selectAll').then(res =>{
    if (res.code === '200'){
      data.areaData = res.data
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const loadYear = () =>{
  request.get('/getYear').then(res =>{
    if (res.code === '200'){
      data.yearData = res.data
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const load = () => {
  request.get('/movies/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      typeId:data.typeFlag,
      areaId:data.areaFlag,
      year:data.yearFlag
    }
  }).then(res =>{
    if(res.code === '200'){
      data.moviesData = res.data.list
      data.total = res.data.total
    }else {
      ElMessage.error(res.msg)
    }
  })
}

load()
loadType()
loadArea()
loadYear()
</script>

<style scoped>
.item_style{
  padding: 6px 2px;
  border: 1px solid #eeeeee;
  border-radius: 5px;
  text-align: center;
  margin: 5px 0;
  cursor: pointer;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}
.item_active{
  background-color: #ef4238;
  color: white;
  border: none;
}
.el-col-5{
  width: 20%;
  max-width: 20%;
}
</style>