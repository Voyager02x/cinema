<template>
  <div class="account-page">
    <!-- 余额卡片 -->
    <el-card class="balance-card">
      <div class="balance">
        <div class="label">账户余额</div>
        <div class="amount">¥ {{ (data.balance || 0).toFixed(2) }}</div>
      </div>
      <div class="recent">
        <el-icon><Clock /></el-icon>
        <span>最近充值：¥ {{ (data.recentAmount || 0).toFixed(2) }}</span>
      </div>
    </el-card>

    <!-- 充值操作 -->
    <el-card class="action-card">
      <div class="quick-amount">
        <el-button
            v-for="n in [50, 100, 200, 500]"
            :key="n"
            class="amount-btn"
            @click="amount = n"
        >
          ¥{{ n }}
        </el-button>
      </div>

      <el-input
          v-model.number="amount"
          placeholder="输入其他金额"
          type="number"
          :min="10"
          class="custom-input"
      >
        <template #append>
          <el-button
              type="primary"
              :disabled="!amountValid"
              @click="handleRecharge"
          >
            立即充值
          </el-button>
        </template>
      </el-input>
    </el-card>

    <!-- 充值记录 -->
    <el-card class="record-card">
      <el-table :data="records" height="300">
        <el-table-column prop="date" label="日期" width="150" />
        <el-table-column prop="amount" label="金额" width="120">
          <template #default="{row}">¥ {{ row.amount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template #default="{row}">
            <el-tag :type="row.status === '成功' ? 'success' : 'danger'">
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import {ref, computed, reactive} from 'vue'
import { ElMessage } from 'element-plus'
import request from "@/utils/request.js";

// 响应式数据
const amount = ref(100)

// 响应式数据（保持你要的结构）
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-pro-user') || '{}'),
  balance: 0,
  records: []
})

const recentAmount = computed(() => {
  return data.records.slice(0, 3).reduce((sum, r) => sum + r.amount, 0)
})

const amountValid = computed(() => amount.value > 0)
//
// const handleRecharge = () => {
//   balance.value += amount.value
//   records.value.unshift({
//     date: new Date().toISOString().slice(0, 10),
//     amount: amount.value,
//     status: '成功'
//   })
//   ElMessage.success(`充值成功 ¥${amount.value}`)
//   amount.value = 100
// }

// 初始化加载数据
const loadData = async () => {
  try {
    // 获取余额
    const balanceRes = await request.get(`/user/balance?userId=${data.user.id}`)
    data.balance = Number(balanceRes) || 0

  } catch (error) {
    ElMessage.error('数据加载失败')
  }
}

// 充值操作
const handleRecharge = async () => {
  try {
    // 调用充值接口
    await request.post('/user/recharge', {
      userId: Number(data.user.id),
      amount: amount.value
    }, {
      params: { // 针对@RequestParam的发送方式
        userId: Number(data.user.id),
        amount: amount.value
      },
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded' // 必须设置
      }
    })
    // 重新加载数据
    await loadData()
    ElMessage.success(`充值成功 ¥${amount.value}`)
    amount.value = 100
  } catch (error) {
    ElMessage.error(`充值失败: ${error.response?.data?.message || error.message}`)
  }
}


loadData()

</script>

<style scoped>
.account-page {
  max-width: 800px;
  margin: 20px auto;
  padding: 20px;
}

.balance-card {
  margin-bottom: 20px;
  background: #f8f9fe;
  border: none;
}

.balance {
  text-align: center;
  padding: 30px 0;
}

.label {
  color: #666;
  font-size: 16px;
  margin-bottom: 10px;
}

.amount {
  color: #337ecc;
  font-size: 36px;
  font-weight: bold;
}

.recent {
  text-align: center;
  color: #888;
  padding-top: 15px;
  border-top: 1px solid #eee;
}

.action-card {
  margin: 20px 0;
}

.quick-amount {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}

.amount-btn {
  flex: 1;
  font-size: 16px;
  padding: 15px 0;
}

.custom-input {
  width: 100%;
}

.record-card {
  margin-top: 20px;
}

.el-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.06);
}
</style>