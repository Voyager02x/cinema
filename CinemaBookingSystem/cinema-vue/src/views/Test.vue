<template>
    <div>
      <el-button type="primary" @click="router.back()">返回主页</el-button>
    </div>

    <div style="margin-bottom: 20px;">
      <h1>这是主页</h1>
    </div>
  
    <div style="margin-bottom: 20px;">
      {{ a }}
      {{ b }}
    </div>
  
    <div style="margin-bottom: 20px;">
      {{ data.a }}
      {{ data.b }}
    </div>
  
    <div style="margin-bottom: 20px;">
      <input v-model="data.a" />
    </div>
  
    <div style="margin-bottom: 20px;">
      <span style="color: red;" v-if="data.name === '佩奇'">小猪佩奇</span>
      <span style="color: blue;" v-if="data.name === '乔治'">小猪乔治</span>
      <span style="color: hotpink;" v-else>小猪多多</span>
    </div>
  
    <div style="display: flex;margin-bottom: 20px;">
      <!-- 给每个被 v-for 循环创建出来的元素添加一个唯一的 key 属性（通过 v-bind:key 指令绑定 -->
      <div v-bind:key="item.id" style="width: 300px;height: 300px;background-color: bisque;text-align: center;line-height: 300px;font-size: 30px;margin-right: 10px;" v-for="item in data.arr">{{ item }}</div>
  
      <div>
        <select style="width: 200px;">
          <option  v-bind:key="item.id" v-for="item in data.fruits">{{item}}</option>
        </select>
      </div>
    </div>
  
    <div style="margin-bottom: 20px;">
      <!-- <button v-on:click="click">点我接受私信</button> -->
      <button @click="click">点我接受私信</button>
    </div>
  
    <div style="margin-bottom: 20px;">
      <div :style="data.box"></div>
      <div>
        <img :src="data.img" alt="">
      </div>
    </div>
  
    <div style="margin: 30px;">
      <el-button @click="clickData" :style="{color:'red'}">Default</el-button>
      <el-button type="primary" plain size="large" loading>Primary</el-button>
      <el-button type="success">Success</el-button>
      <el-button type="info">Info</el-button>
      <el-button type="warning">Warning</el-button>
      <el-button type="danger">Danger</el-button>
    </div>
  
    <div style="margin: 30px;">
      <el-icon :size="20">
      <Edit />
    </el-icon>
  
    <span style="margin-left: 30px;color: #666;">
      <el-icon :size="20" color="#666" style="top: 4px;"><View /></el-icon>100
    </span>
  
    <el-button type="danger" :icon="Delete" circle />
    
    <el-input
      v-model="data.a"
      style="width: 240px"
      placeholder="Type something"
      :prefix-icon="Search"
    />
  
    </div>
  
    
  </template>
  
  <script setup>
  import { reactive, ref,onMounted } from 'vue';
  import { Delete , Search } from '@element-plus/icons-vue';
  import router from '@/router/index.js';
  
  const a = ref(1)
  const b = ref("nihao")
  
  const data = reactive({
    id: router.currentRoute.value.query.id,
    name: router.currentRoute.value.query.name,
    a: 123,
    b: "nihao",
    // name:'多多',
    arr: [7,8,9],
    fruits:['苹果','香蕉','草莓'],
    box:{
      width:'100px',
      height:'100px',
      backgroundColor: 'yellow',
    },
    img:'https://www.runoob.com/wp-content/uploads/2017/01/vue.png',
  })
  
  console.log('获取我传递过来的信息的id' + data.id)
  console.log('获取我传递过来的信息的name' + data.name)

  const clickData = ()=>{
    alert("我的妈呀")
  }
  
  onMounted(()=>{
    console.log("页面加载完成")
  })
  
  const click = ()=>{
    alert("私信+1")
  }
  </script>