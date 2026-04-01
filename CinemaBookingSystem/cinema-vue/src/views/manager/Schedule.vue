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

    <!-- 数据表格 -->
    <div class="card">
      <el-table
          :data="data.tableData"
          @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55"/>
        <el-table-column prop="moviesName" label="电影"/>
        <el-table-column prop="hallsName" label="影厅"/>
        <el-table-column prop="cinemaName" label="所属影院"/>
        <el-table-column prop="start" label="开始时间"/>
        <el-table-column prop="end" label="结束时间"/>
        <el-table-column prop="price" label="票价"/>
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button @click="handleUpdate(scope.row)" type="primary" :icon="Edit" circle/>
            <el-button @click="del(scope.row.id)" type="danger" :icon="Delete" circle/>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
          v-model:current-page="data.pageNum"
          v-model:page-size="data.pageSize"
          :page-sizes="[5, 10, 15, 20]"
          :total="data.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="load"
          @current-change="load"
      />
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog
        v-model="data.formVisible"
        :title="data.form.id ? '编辑排片' : '新增排片'"
        width="600px"
        destroy-on-close
    >
      <el-form ref="formRef" :model="data.form" :rules="data.rules" label-width="80px">
        <el-form-item label="电影" prop="moviesId">
          <el-select
              v-model="data.form.moviesId"
              placeholder="请选择电影"
              @change="calcEndTime"
          >
            <el-option
                v-for="item in data.moviesList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="影厅" prop="hallsId">
          <el-select
              v-model="data.form.hallsId"
              placeholder="请选择影厅"
          >
            <el-option
                v-for="item in data.hallsList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="开始时间" prop="startTime">
          <el-date-picker
              v-model="data.form.start"
              type="datetime"
              value-format="YYYY-MM-DD HH:mm"
              @change="calcEndTime"
          />
        </el-form-item>

        <el-form-item label="结束时间">
          <el-input :value="data.form.end" disabled/>
        </el-form-item>

        <el-form-item label="票价" prop="price">
          <el-input-number v-model="data.form.price" :min="0" :precision="2"/>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="data.formVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { Edit, Delete } from '@element-plus/icons-vue'
import request from '@/utils/request'
import { ElMessage, ElMessageBox } from 'element-plus'

// 初始化用户数据
const user = JSON.parse(localStorage.getItem('xm-pro-user') || '{}')
const data = reactive({
  user:JSON.parse(localStorage.getItem('xm-pro-user') || '{}'),
  moviesName: '',      // 搜索关键词
  tableData: [],     // 表格数据
  pageNum: 1,       // 当前页码
  pageSize: 10,     // 每页条数
  total: 0,         // 总数据量
  formVisible: false, // 弹窗显示
  form: {},         // 表单数据
  moviesList: [],    // 所有电影列表
  hallsList: [],     // 当前影院影厅列表
  rules: {          // 表单校验规则
    moviesId: [{ required: true, message: '请选择电影', trigger: 'blur' }],
    hallsId: [{ required: true, message: '请选择影厅', trigger: 'blur' }],
    start: [{ required: true, message: '请选择开始时间', trigger: 'blur' }],
    price: [{ required: true, message: '请输入票价', trigger: 'blur' }]
  }
})

const formRef = ref()

const add = () => {
  data.form.cinemaId = data.user.cinemaId

  request.post('/schedule/add', data.form).then(res => {
    if(res.code === '200'){
      data.formVisible = false
      ElMessage.success('操作成功')
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 加载基础数据
const loadBaseData = async () => {
  // 加载所有电影
  const moviesRes = await request.get('/movies/selectAll')
  data.moviesList = moviesRes.data || []

  // 加载当前影院影厅
  const hallsRes = await request.get('/halls/selectPage', {
    params: {
      cinemaId: user.cinemaId,
      pageNum: 1,
      pageSize: 1000  // 获取足够大的分页数据
    }
  })
  data.hallsList = hallsRes.data?.list || []
}

const load = () => {
  // 从用户信息中获取 cinemaId
  const cinemaId = data.user?.cinemaId
  if (!cinemaId) {
    ElMessage.error('未关联影院')
    return
  }
  request.get('/schedule/selectPage',{
    params:{
      pageNum:data.pageNum,
      pageSize:data.pageSize,
      moviesName:data.name,
      cinemaId: cinemaId
    }
  }).then(res =>{
    data.tableData = res.data.list
    data.total = res.data.total
  })
}

// 计算结束时间
const calcEndTime = () => {
  if (!data.form.moviesId || !data.form.startTime) return

  const movies = data.moviesList.find(m => m.id === data.form.moviesId)
  if (movies?.duration) {
    const start = new Date(data.form.start)
    const end = new Date(start.getTime() + movies.duration * 60 * 1000)
    data.form.end = end.toISOString().replace('T', ' ').substring(0, 19)
  }
}

const reset =() =>{
  data.name = null
  load()
}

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

const update =() => {
  data.form.cinemaId = data.user.cinemaId
  request.put('/schedule/update',data.form).then(res => { //更新的对象没id
    if(res.code === '200'){
      data.formVisible=false
      ElMessage.success('操作成功')
      load() //更新后重新加载
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const del = (id) =>{
  ElMessageBox.confirm('删除数据后无法恢复，您确认要删除吗？','删除确认',{type:'warning'}).then(()=>{
    request.delete('schedule/deleteById/' +id).then(res =>{
      if(res.code === '200'){
        ElMessage.success('操作成功')
        load() //删除后重新加载
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}

const handleSelectionChange = (rows) =>{
  //从选出的行数组里面取出所有的id组成一个新的数组
  data.ids = rows.map(row => row.id)
  console.log(data.ids)
}

const delBatch = () =>{
  if(data.ids.length === 0){
    ElMessage.warning('请选择数据')
    return
  }
  ElMessageBox.confirm('删除数据后无法恢复，您确认要删除吗？','删除确认',{type:'warning'}).then(()=>{
    request.delete('/schedule/deleteBatch',{data:data.ids}).then(res =>{
      if(res.code === '200'){
        ElMessage.success('操作成功')
        load() //删除后重新加载
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}

// 初始化加载
loadBaseData()
load()
</script>

<style>

</style>