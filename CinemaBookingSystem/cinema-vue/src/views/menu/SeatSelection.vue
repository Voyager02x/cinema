<template>
  <div class="container">
    <!-- 座位区域 -->
    <div class="seat-map">
      <div class="screen">荧幕中央</div>

      <!-- 座位矩阵 -->
      <div class="seat-grid">
        <div v-for="row in rows" :key="row" class="seat-row">
          <div class="row-label">{{ row }}</div>
          <div
              v-for="col in columns"
              :key="col"
              :class="['seat', getSeatState(row, col)]"
              @click="toggleSeat(row, col)"
          >
            {{ col }}
          </div>
        </div>
      </div>
    </div>

    <!-- 信息面板 -->
    <div class="info-panel">
      <!-- 电影信息 -->
      <div class="movie-info">
        <h2>{{ moviesName }}</h2>
        <img :src="moviesPic" alt="" style="width: 130px;height: 180px;border-radius: 2px" >
        <div class="tags" style="margin-top: 10px">
          <span>动作</span>
          <span>科幻</span>
        </div>
        <div class="detail-item" style="margin-top: 10px;">
          <span class="label">时长：{{moviesTime}}</span>分钟
        </div>
        <div class="detail-item" style="margin-top: 5px;">
          <span class="label">影院：{{cinemaName}}</span>
        </div>
        <div class="detail-item" style="margin-top: 5px;">
          <span class="label">影厅：{{hallsName}}</span>
        </div>
        <div class="detail-item" style="margin-top: 5px;">
          <span class="label">语言：{{moviesLanguage}}</span>
        </div>
        <div class="detail-item" style="margin-top: 5px;">
          <span class="label">场次：{{scheduleData.start}}</span>
        </div>
        <div class="detail-item price" style="margin-top: 5px;">
          <span class="label">票价：￥{{scheduleData.price}}/张</span>
        </div>
      </div>

      <!-- 选座信息 -->
      <div class="selection-info">
        <div class="selected-seats">
          <span class="label">已选座位：</span>
          <span v-for="seat in selectedSeats" :key="seat" class="seat-tag">
            <el-tag type="success" size="small" style="margin: 5px">{{ seat }}</el-tag>
          </span>
        </div>
        <div class="total-price" style="margin-top: 10px">
          <span class="label" style="margin-top: 10px">总费用：</span><span style="color: #b72828;font-weight: bold;font-size: 16px">￥{{ totalPrice.toFixed(2) }}</span>
        </div>
        <el-button
            class="confirm-btn"
            type="info"
            style="margin-top: 10px"
            @click="selectedSeats.clear()"
        >
          取消选座
        </el-button>
        <el-button class="confirm-btn" type="danger" style="margin-top: 10px" @click="confirmSelection">确认选座</el-button>
      </div>
    </div>
  </div>

  <!-- 支付弹窗 -->
  <el-dialog
      v-model="showPayDialog"
      title="支付订单"
      width="30%"
  >
    <div class="payment-content">
      <div>座位：{{ Array.from(selectedSeats).join(', ') }}</div>
      <div style="margin-top: 10px;color: #b72828;font-size: 20px">
        总金额：￥{{ totalPrice.toFixed(2) }}
      </div>
    </div>
    <template #footer>
      <el-button @click="showPayDialog = false">取消</el-button>
      <el-button type="danger" @click="handlePayment">立即支付</el-button>
    </template>
  </el-dialog>

</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import request from "@/utils/request.js";
import {useRoute, useRouter} from "vue-router";
import {ElMessage} from "element-plus";
import { isRef } from 'vue'

const showPayDialog = ref(false)

const route = useRoute();
const router = useRouter()

const scheduleId = ref(route.query.scheduleId)
const scheduleData = ref({});
const moviesName = ref('')// 单独存储电影名称
const moviesTime = ref('')
const moviesLanguage = ref('')
const moviesPic = ref('')
const cinemaName = ref('')
const hallsName = ref('')

// 响应式数据
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-pro-user') || '{}')
})

const load = () => {
  // 获取排片数据
  request.get(`schedule/selectById/${scheduleId.value}`).then(res => {
    scheduleData.value = res.data

    const moviesId = res.data.moviesId
    const cinemaId = res.data.cinemaId
    const hallsId = res.data.hallsId

    request.get(`movies/selectById/${moviesId}`).then(movieRes => {
      moviesName.value = movieRes.data.name
      moviesTime.value = movieRes.data.time
      moviesLanguage.value = movieRes.data.language
      moviesPic.value = movieRes.data.avatar
    })

    request.get(`cinema/selectById/${cinemaId}`).then(cinemaRes => {
      cinemaName.value = cinemaRes.data.name
    })

    request.get(`halls/selectById/${hallsId}`).then(hallsRes => {
      hallsName.value = hallsRes.data.name
    })
    loadSeatStatus(scheduleId.value)
  });
};

const loadSeatStatus = (scheduleId) => {
  request.get(`/seat/sold?scheduleId=${scheduleId}`).then(res => {
    (res?.data || []).forEach(seat => {
      seatStates[getSeatKey(seat.row, seat.col)] = 'SOLD'
    })
  })
}

// 初始化加载
load()

// 调整行列数匹配图片布局
const rows = ['A', 'B', 'C', 'D','E','F']
const columns = ['1', '2', '3', '4', '5', '6', '7', '8']

// 动态座位状态（空对象初始化）
const seatStates = reactive({})

const selectedSeats = reactive(new Set())

const getSeatKey = (row, col) => `${row}${col}`

// 计算属性
const totalPrice = computed(() => selectedSeats.size * (scheduleData.value?.price || 0))

// 座位状态逻辑
const getSeatState = (row, col) => {
  const seatKey = getSeatKey(row, col)
  if (selectedSeats.has(seatKey)) return 'selected'
  return seatStates[seatKey] || 'available'
}

const toggleSeat = (row, col) => {
  const seatKey = getSeatKey(row, col)
  if (seatStates[seatKey] === 'SOLD') return

  selectedSeats.has(seatKey) ?
      selectedSeats.delete(seatKey) :
      selectedSeats.add(seatKey)
}

const confirmSelection = () => {
  if (selectedSeats.size === 0) {
    ElMessage.warning('请先选择座位')
    return
  }
  showPayDialog.value = true
}


const handlePayment = async () => {
  try {
    const userId = Number(data.user.id);
    const paymentAmount = selectedSeats.size * scheduleData.value.price;
    const scheduleIdVal = scheduleId.value;
    const scheduleDetailRes = await request.get(`/schedule/selectById/${scheduleIdVal}`);
    const cinemaId = scheduleDetailRes.data.cinemaId;  // 从场次数据中提取影院ID
    console.log(scheduleDetailRes.data.cinemaId)

    const seats = Array.from(selectedSeats).map(seatKey => ({
      row: seatKey.match(/[A-Z]+/)[0],
      col: seatKey.match(/\d+/)[0]
    }));

    // 并发执行支付扣费和座位预订
    const [paymentRes, seatRes] = await Promise.all([
      request.post('/user/deduct', null, {
        params: { userId, amount: paymentAmount },
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' }
      }),
      request.post('/seat/batchInsert', seats, {
        params: { scheduleId: scheduleIdVal }
      })
    ]);

    // 双重确认操作结果
    if (paymentRes.success === true && seatRes.code === '200') {
      const seatIds = seatRes.data;
      const seatIdsParam = seatIds.join(',');
      // 创建订单
      const orderRes = await request.post('/order/create', null, {
        params: {
          userId,
          scheduleId: scheduleIdVal,
          seatIds: seatIdsParam,
          cinemaId: cinemaId,
          amount: paymentAmount
        }
      });
      if (orderRes.code === '200') {

      }
      // 最终成功处理
      ElMessage.success('支付成功');
      selectedSeats.clear();
      showPayDialog.value = false;
      loadSeatStatus(scheduleIdVal);
      load();
      // 延迟跳转到订单页面
      setTimeout(() => {
        router.push('/menu/order');
      }, 2000); // 延迟 2 秒（2000 毫秒）
    } else {
      throw new Error('操作错误，请联系客服');
    }

  } catch (error) {
    ElMessage.error(error.message);
  }
}



</script>

<style scoped>
/* 主要改动点3：样式精确匹配图片 */
.container {
  display: flex;
  max-width: 1200px;
  margin: 20px auto;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.seat-map {
  flex: 1;
  padding: 20px;
}

.screen {
  text-align: center;
  font-size: 20px;
  color: #666;
  margin: 20px 0;
  padding: 10px;
  background: #f5f7fa;
}

.seat-grid {
  width: 100%;
  margin: 100px 150px;
}

.seat-row {
  display: flex;
  align-items: center;
  margin: 12px 0;
}

.row-label {
  width: 30px;
  font-weight: bold;
  color: #333;
}

.seat {
  width: 35px;
  height: 35px;
  margin: 0 10px;
  border-radius: 4px;
  background-color: #fffdff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 14px;
}

/* 选中状态 */
.seat.selected {
  background-color: #67c23a !important;
  box-shadow: 0 2px 6px rgba(103, 194, 58, 0.3);
}

/* 已售状态 */
.seat.SOLD {
  background-color: #f56c6c !important;
  cursor: not-allowed;
}

.info-panel {
  width: 320px;
  padding: 20px;
  border-left: 1px solid #ebeef5;
}

.movie-info h2 {
  margin: 0 0 8px;
  font-size: 22px;
  color: #303133;
}

.subtitle {
  color: #909399;
  margin-bottom: 12px;
}

.tags span {
  display: inline-block;
  padding: 4px 8px;
  margin: 0 5px 5px 0;
  background: #f0f2f5;
  border-radius: 4px;
  font-size: 13px;
}

.detail-item {
  margin: 10px 0;
  font-size: 16px;

  .label {
    color: #909399;
    margin-right: 6px;
  }

  &.price {
    color: #f56c6c;
    font-weight: bold;
  }
}

.selection-info {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.selected-seats {
  margin: 15px 0;

  .seat-tag {
    display: inline-block;
    padding: 4px 8px;
    margin: 4px;
    background: #f0f2f5;
    border-radius: 4px;
  }
}

.total-price {
  font-size: 18px;
  color: #f56c6c;
  margin: 20px 0;

  .label {
    color: #606266;
  }
}

.confirm-btn {
  width: 100%;
  padding: 12px;
  background: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;

  &:hover {
    opacity: 0.9;
  }
}

/* 新增支付弹窗样式 */
.payment-content {
  padding: 10px 20px;
  font-size: 16px;
}

:deep(.el-dialog__title) {
  color: #b72828 !important;
}

</style>