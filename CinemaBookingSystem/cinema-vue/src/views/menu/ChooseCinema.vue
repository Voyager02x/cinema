<template>
  <div class="container">
    <!-- 加载状态 -->
    <div v-if="loading" class="loading">
      <el-icon class="is-loading"><Loading /></el-icon>
      正在加载排片信息...
    </div>

    <!-- 内容区域 -->
    <div v-else>
      <div style="text-align: center">
        <h2 class="movie-name">{{ moviesName }}</h2>
      </div>

      <div class="cinema-list">
        <!-- 遍历分组后的影院数据 -->
        <div
            v-for="(cinema, index) in groupedCinemas"
            :key="index"
            class="cinema-card"
        >
          <!-- 影院头部区域 -->
          <div class="cinema-header">
            <!-- 头像区域 -->
            <img
                :src="cinema.avatar"
                class="cinema-avatar"
            >

            <!-- 影院信息+操作按钮容器 -->
            <div class="cinema-main">
              <!-- 信息区域 -->
              <div class="cinema-info">
                <h3 class="cinema-name">{{ cinema.name }}</h3>
                <div class="cinema-meta">
                  <p class="address">{{ cinema.address }}</p>
                  <p class="phone">{{ cinema.phone }}</p>
                </div>
              </div>

              <!-- 右侧操作按钮 -->
              <div class="action-buttons">
                <el-button
                    type="danger"
                    size="large"
                    @click="handleEnterCinema(cinema.id)"
                >
                  进入影院
                </el-button>
              </div>
            </div>
          </div>

          <!-- 排片列表区域 -->
          <div class="schedule-list">
            <div
                v-for="schedule in cinema.schedules"
                :key="schedule.id"
                class="schedule-item"
            >
              <!-- 时间信息 -->
              <div class="time-info">
                <el-tag type="danger" size="small">{{ schedule.hall?.type }}</el-tag>
                <span class="time-range">
                  {{ formatTime(schedule.start) }} - {{ formatTime(schedule.end) }}
                </span>
                <span class="duration">({{ calculateDuration(schedule.start, schedule.end) }}分钟)</span>
              </div>

              <!-- 购票操作 -->
              <div class="ticket-actions">
                <span class="price">￥{{ schedule.price }}</span>
                <el-button
                    type="primary"
                    size="default"
                    @click="handleBuyTicket(schedule.id)"
                    class="buy-btn"
                >
                  立即购票
                </el-button>
              </div>
            </div>
          </div>
        </div>

        <!-- 空状态 -->
        <div v-if="groupedCinemas.length === 0" class="empty-tip">
          <p>暂无排片信息</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {ref, onMounted} from 'vue'
import {useRoute} from 'vue-router'
import request from '@/utils/request'
import {ElMessage} from 'element-plus'
import dayjs from 'dayjs'
import router from "@/router/index.js";

const route = useRoute()

// 响应式数据
const loading = ref(true)
const moviesName = ref('')
const groupedCinemas = ref([])

// 获取电影ID
const moviesId = ref(route.query.moviesId)


// 进入影院处理
const handleEnterCinema = (cinemaId) => {
  // 实际跳转示例：
  // router.push({ path: '/cinema', query: { id: cinemaId } })
}

// 购票处理
const handleBuyTicket = (schedule) => {
  if(schedule){
    router.push({
      path: '/menu/seatSelection',
      query: {
        scheduleId: schedule
      }
    })
  }else {
    ElMessage.error('信息加载失败')
  }
  // 跳转到座位选择页面，携带场次ID
}

// 时间格式化
const formatTime = (time) => {
  return dayjs(time).format('YYYY-MM-DD HH:mm')
}

// 计算放映时长
const calculateDuration = (start, end) => {
  return dayjs(end).diff(dayjs(start), 'minute') || 0
}

// 影院分组逻辑
const groupCinemas = (schedules) => {
  const cinemaMap = new Map()

  schedules.forEach(schedule => {
    const cinema = schedule.cinema
    if (!cinemaMap.has(cinema.id)) {
      cinemaMap.set(cinema.id, {
        ...cinema,
        schedules: []
      })
    }
    cinemaMap.get(cinema.id).schedules.push({
      ...schedule,
      start: schedule.start,
      end: schedule.end
    })
  })

  return Array.from(cinemaMap.values()).sort((a, b) =>
      a.name.localeCompare(b.name)
  )
}

// 加载排片数据
const loadSchedules = async () => {
  try {
    const {data} = await request.get(`/schedule/selectByMoviesId/${moviesId.value}`)

    const enriched = await Promise.all(
        data.map(async schedule => {
          const [cinemaRes, hallRes] = await Promise.all([
            request.get(`/cinema/selectById/${schedule.cinemaId}`),
            request.get(`/halls/selectById/${schedule.hallsId}`)
          ])
          return {
            ...schedule,
            cinema: cinemaRes.data,
            hall: hallRes.data,
            start: schedule.start,
            end: schedule.end
          }
        })
    )

    groupedCinemas.value = groupCinemas(enriched)
  } catch (error) {
    ElMessage.error('排片数据加载失败')
  } finally {
    loading.value = false
  }
}

// 初始化加载
onMounted(async () => {
  if (!moviesId.value) {
    ElMessage.error('缺少电影ID参数')
    return
  }
  try {
    const movieRes = await request.get(`/movies/selectById/${moviesId.value}`)
    moviesName.value = movieRes.data?.name || '未知电影'
    await loadSchedules()
  } catch (error) {
    loading.value = false
  }
})
</script>

<style scoped>
/* 基础布局 */
.container {
  width: 60%;
  margin: 20px auto;
  min-height: 100vh;
  padding: 15px;
}

/* 影院卡片样式 */
.cinema-card {
  background: #fff;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

/* 头部区域 */
.cinema-header {
  display: flex;
  align-items: flex-start;
  padding: 20px;
  gap: 20px;
}

/* 影院头像 */
.cinema-avatar {
  width: 120px;
  height: 120px;
  border-radius: 4px;
  object-fit: cover;
}

/* 主要信息区域 */
.cinema-main {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

/* 影院信息 */
.cinema-info {
  flex: 1;
}

.cinema-name {
  font-size: 20px;
  margin-bottom: 8px;
  color: #333;
}

.cinema-meta {
  color: #666;
  font-size: 14px;
  line-height: 1.6;
}

/* 操作按钮区域 */
.action-buttons {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-left: 20px;
}

/* 排片列表 */
.schedule-list {
  padding: 15px 20px;
}

.schedule-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #f5f5f5;
}

/* 时间信息 */
.time-info {
  display: flex;
  align-items: center;
  gap: 15px;
}

.time-range {
  color: #333;
  font-weight: 500;
}

.duration {
  color: #999;
  font-size: 13px;
}

/* 购票操作 */
.ticket-actions {
  display: flex;
  align-items: center;
  gap: 20px;
}

.price {
  color: #ff4d4f;
  font-size: 16px;
  font-weight: bold;
  min-width: 80px;
  text-align: right;
}

.buy-btn {
  width: 100px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .container {
    width: 95%;
  }

  .cinema-header {
    flex-direction: column;
  }

  .cinema-main {
    flex-direction: column;
    width: 100%;
  }

  .action-buttons {
    width: 100%;
    margin: 15px 0 0;
  }

  .enter-btn {
    width: 100%;
  }

  .schedule-item {
    flex-direction: column;
    align-items: flex-start;
  }

  .ticket-actions {
    width: 100%;
    justify-content: space-between;
    margin-top: 10px;
  }
}
</style>