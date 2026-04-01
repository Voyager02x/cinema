<template>
  <div class="app-container">
    <!-- 数据表格 -->
    <div class="data-card">
      <el-table
          :data="data.tableData"
          :default-sort="{ prop: 'id', order: 'descending' }"
          stripe
          highlight-current-row
          style="width: 100%"
          :header-cell-style="{background: '#f5f7fa', fontWeight: 600}"
      >
        <el-table-column prop="id" label="订单号" width="120" align="center" sortable />
        <el-table-column label="影院名称" width="120" align="center">
          <template #default="scope">
            {{ scope.row.cinema.name }}
          </template>
        </el-table-column>
        <el-table-column label="影厅名称" width="120" align="center">
          <template #default="scope">
            {{ scope.row.hall.name }}
            <span><el-tag type="danger" size="small">{{ scope.row.hall?.type }}</el-tag></span>
          </template>
        </el-table-column>

        <el-table-column label="电影海报" width="120">
          <template #default="scope">
            <div v-if="scope.row.movie" class="movie-info">
              <img :src="scope.row.movie.avatar" style="width:60px;height:80px">
            </div>
            <span v-else>加载中...</span>
          </template>
        </el-table-column>
        <el-table-column label="电影名称" width="100" align="center">
          <template #default="scope">
            {{ scope.row.movie.name }}
          </template>
        </el-table-column>
        <el-table-column label="电影时长" width="100" align="center">
          <template #default="scope">
            {{ scope.row.movie.time }}分钟
          </template>
        </el-table-column>
        <el-table-column label="开始时间" width="120" align="center">
          <template #default="scope">
            <div>
              {{ formatTime(scope.row.schedule.start) }}
            </div>
          </template>
        </el-table-column>
        <el-table-column label="座位信息" width="120" align="center">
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
        <el-table-column label="金额" width="120" align="center">
          <template #default="scope">
            <span class="amount-text">
              ￥{{ (scope.row.amount || 0).toFixed(2) }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="120" align="center">
          <template #default="scope">
            <el-tag
                :type="scope.row.status === '已取票' ? 'success' : 'danger'"
                effect="dark"
                style="cursor: pointer"
            >
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="下单时间" width="150" align="center">
          <template #default="scope">
            <div class="time-text">
              {{ formatTime(scope.row.createTime) }}
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
            background
            layout="total, sizes, prev, pager, next, jumper"
            :page-sizes="[5, 10, 15, 20]"
            :total="data.total"
            v-model:current-page="data.pageNum"
            v-model:page-size="data.pageSize"
            @size-change="load"
            @current-change="load"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, onMounted } from 'vue';
import { Tickets } from '@element-plus/icons-vue';
import request from '@/utils/request.js';
import { ElMessage } from "element-plus";

// 样式配置
const data = reactive({
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
})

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
    const orderRes = await request.get(`/order/selectByUserId/${user.id}`, {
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

          // 合并数据
          return {
            ...order, // 保留原订单字段
            schedule:{
              start:scheduleRes.data.start
            },
            cinema:{
              name:cinemaRes.data.name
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
</script>

<style scoped>
.app-container {
  padding: 20px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  min-height: 100vh;
}

.data-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
}


.seat-tag {
  margin: 2px;
}

.amount-text {
  color: #e6a23c;
  font-weight: 600;
  font-size: 14px;
}

.time-text {
  color: #909399;
  font-size: 13px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

/* 表格悬停效果 */
.el-table--enable-row-hover .el-table__body tr:hover>td {
  background-color: #f5f7fa !important;
}
</style>