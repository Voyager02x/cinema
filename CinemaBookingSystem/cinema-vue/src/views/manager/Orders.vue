<template>
  <div>
    <div class="card" style="margin-bottom: 5px;">
      <el-input style="width: 240px;margin-right: 10px;" v-model="data.name" placeholder="请输入名称查询" prefix-icon="Search"/>
      <el-button type="primary" @click="load">查 询</el-button>
      <el-button type="warning" @click="reset">重 置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px;">
      <el-button type="primary" @click="handleAdd">新 增</el-button>
      <el-button type="danger" @click="delBatch">批量删除</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px;">
      <el-table :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column prop="id" label="订单号" width="90" align="center" sortable />
        <el-table-column label="影院名称" width="120" align="center">
          <template #default="scope">
            {{ scope.row.cinema.name }}
          </template>
        </el-table-column>
        <el-table-column label="影厅照片" width="80">
          <template #default="scope">
            <div v-if="scope.row.cinema" class="movie-info">
              <img :src="scope.row.cinema.avatar" style="width:60px;height:60px;border-radius: 5px">
            </div>
          </template>
        </el-table-column>
        <el-table-column label="影厅名称" width="100" align="center">
          <template #default="scope">
            {{ scope.row.hall.name }}
            <span><el-tag type="danger" size="small">{{ scope.row.hall?.type }}</el-tag></span>
          </template>
        </el-table-column>

        <el-table-column label="电影海报" width="80">
          <template #default="scope">
            <div v-if="scope.row.movie" class="movie-info">
              <img :src="scope.row.movie.avatar" style="width:60px;height:80px">
            </div>
            <span v-else>加载中...</span>
          </template>
        </el-table-column>
        <el-table-column label="电影名称" width="80" align="center">
          <template #default="scope">
            {{ scope.row.movie.name }}
          </template>
        </el-table-column>
        <el-table-column label="开始时间" width="120" align="center">
          <template #default="scope">
            <div>
              {{ formatTime(scope.row.schedule.start) }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="用户信息" width="80" align="center">
          <template #default="scope">
            <img :src="scope.row.user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'"
                 alt="" style="width: 50px;height: 50px;border-radius: 50%">
            {{ scope.row.user.name }}
          </template>
        </el-table-column>
        <el-table-column label="座位信息" width="100" align="center">
          <template #default="scope">
            <el-tag
                v-for="(seat, index) in scope.row.seatIds.split(',')"
                :key="index"
                type="info"
                class="seat-tag"
            >
              {{ seat }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="金额" width="80" align="center">
          <template #default="scope">
            <span class="amount-text">
              ￥{{ (scope.row.amount || 0).toFixed(2) }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="80" align="center">
          <template #default="scope">
            <el-tag
                :type="scope.row.status === 'PAID' ? 'success' : 'danger'"
                effect="dark"
                style="cursor: pointer"
            >
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="下单时间" width="180" align="center">
          <template #default="scope">
            <div class="time-text">
              {{ formatTime(scope.row.createTime) }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" type="primary" :icon="Edit" circle ></el-button>
            <el-button @click="del(scope.row.id)" type="danger" :icon="Delete" circle></el-button>
          </template>
        </el-table-column>
      </el-table>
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
  </div>
</template>

<script setup>
import {onMounted, reactive, ref} from 'vue';
import { Edit,Delete,Search } from '@element-plus/icons-vue';
import request from '@/utils/request.js';
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  name:null,
  tableData:[],
  pageNum:1,
  pageSize:10,
  total:0,
  form:{}
})

const formRef = ref()


// 时间格式化
const formatTime = (timestamp) => {
  if (!timestamp) return ''
  const date = new Date(timestamp)
  return `${date.getFullYear()}-${(date.getMonth()+1).toString().padStart(2,'0')}-${date.getDate().toString().padStart(2,'0')} ${date.getHours().toString().padStart(2,'0')}:${date.getMinutes().toString().padStart(2,'0')}`
}

// 加载数据
const load = async () => {
  const user = JSON.parse(localStorage.getItem('xm-pro-user') || '{}')
  if (!user?.id) {
    ElMessage.error('请先登录')
    return
  }

  try {
    // 获取订单数据
    const orderRes = await request.get(`/order/selectAll`, {
      params: { pageNum: data.pageNum, pageSize: data.pageSize }
    })

    // 处理每个订单
    data.tableData = await Promise.all(
        orderRes.data.map(async order => {
          // 根据scheduleId获取场次信息
          const scheduleRes = await request.get(`/schedule/selectById/${order.scheduleId}`)
          const moviesId = scheduleRes.data.moviesId // 从场次表获取电影ID
          const cinemaId = scheduleRes.data.cinemaId
          const hallsId = scheduleRes.data.hallsId

          // 根据电影ID获取电影信息
          const movieRes = await request.get(`/movies/selectById/${moviesId}`)
          const cinemaRes = await request.get(`/cinema/selectById/${cinemaId}`)
          const hallRes = await request.get(`/halls/selectById/${hallsId}`)
          const userRes = await request.get(`/user/selectById/${order.userId}`)

          // 合并数据
          return {
            ...order, // 保留原订单字段
            schedule:{
              start:scheduleRes.data.start
            },
            cinema:{
              name:cinemaRes.data.name,
              avatar:cinemaRes.data.avatar
            },
            hall:{
              name:hallRes.data.name,
              type:hallRes.data.type
            },
            movie: {
              name: movieRes.data.name,
              time: movieRes.data.time,
              language: movieRes.data.language,
              avatar: movieRes.data.avatar
            },
            user: {
              name: userRes.data.name,
              avatar:userRes.data.avatar
            }
          }
        })
    )

  } catch (error) {
    ElMessage.error('数据加载失败')
  }
}

onMounted(() => {
  load()
})

const handleAdd =() =>{
  data.formVisible=true
  data.form={}
}

const save = () =>{ //因为要编辑而做两种保存操作
  formRef.value.validate((valid) => {
    if(valid){
      data.form.id ? update() : add()
    }
  })
}


const handleUpdate =(row) =>{
  data.form = JSON.parse(JSON.stringify(row))  //深拷贝一个新的对象用于编辑 这样就不会影响行对象的数据
  data.formVisible = true
}

const handleSelectionChange = (rows) =>{
  //从选出的行数组里面取出所有的id组成一个新的数组
  data.ids = rows.map(row => row.id)
  console.log(data.ids)
}


</script>