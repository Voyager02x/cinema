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
                <el-table-column type="selection" width="55" />
                <el-table-column prop="name" label="影厅名"/>
                <el-table-column prop="type" label="影厅类型"/>
                <el-table-column prop="cinemaName" label="所属影院">
                  <template #default="{ row }">
                    {{ data.user.cinemaName || '未知影院' }}
                  </template>
                </el-table-column>>
                <el-table-column label="操作" width="120">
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
      <el-dialog title="影厅信息" v-model="data.formVisible" width="500" destroy-on-close>
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding-right: 40px;padding-top: 20px">
          <el-form-item label="影厅名" prop="name">
            <el-input v-model="data.form.name" autocomplete="off" placeholder="请填写影厅名"/>
          </el-form-item>
          <el-form-item label="类型" prop="type">
            <el-input v-model="data.form.type" autocomplete="off" placeholder="请填写类型"/>
          </el-form-item>
        </el-form>
        <template #footer>
      <div class="dialog-footer">
        <el-button @click="data.formVisible= false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </div>
        </template>
      </el-dialog>
    </div>
</template>

<script setup>
import { reactive,ref } from 'vue';
import { Edit,Delete,Search } from '@element-plus/icons-vue';
import request from '@/utils/request.js';
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
    user: JSON.parse(localStorage.getItem('xm-pro-user') || '{}'),
    name:null,
    tableData:[],
    pageNum:1,
    pageSize:10,
    total:0,
    formVisible:false,
    form:{},
    rules:{
      name:[
        { required: true, message:'请输入影厅名',trigger:'blur'}
      ],
      type:[
        { required: true, message:'请输入影厅类型',trigger:'blur'}
      ]
    }
})

const loadCinemaInfo = () => {
  if (!data.user?.cinemaId) return

  request.get(`/cinema/selectById/${data.user.cinemaId}`).then(res => {
    if (res.code === '200') {
      data.user.cinemaName = res.data.name // 存储影院名称
    }
  })
}

// 初始化时调用
loadCinemaInfo()

const formRef = ref()

const load = () => {
  // 从用户信息中获取 cinemaId
  const cinemaId = data.user?.cinemaId
  if (!cinemaId) {
    ElMessage.error('未关联影院')
    return
  }
  request.get('/halls/selectPage',{
      params:{
        pageNum:data.pageNum,
        pageSize:data.pageSize,
        name:data.name,
        cinemaId: cinemaId
      }
    }).then(res =>{
      data.tableData = res.data.list
      data.total = res.data.total
    })
}
load()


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

const add =() =>{
  // 从本地存储获取用户信息
  const user = JSON.parse(localStorage.getItem('xm-pro-user') || '{}')
  if (!user?.cinemaId) {
    ElMessage.error('用户未关联影院')
    return
  }
  // 自动绑定 cinemaId
  data.form.cinemaId = user.cinemaId
  request.post('/halls/add',data.form).then(res => { //新增的对象有id
    if(res.code === '200'){
      data.formVisible=false
      ElMessage.success('操作成功')
      load() //新增后重新加载
    }else {
      ElMessage.error(res.msg)
    }
  })
}

const handleUpdate =(row) =>{
  data.form = JSON.parse(JSON.stringify(row))  //深拷贝一个新的对象用于编辑 这样就不会影响行对象的数据
  data.formVisible = true
}

const update =() => {
  data.form.cinemaId = data.user.cinemaId
  request.put('/halls/update',data.form).then(res => { //更新的对象没id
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
    request.delete('halls/deleteById/' +id).then(res =>{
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
    request.delete('/halls/deleteBatch',{data:data.ids}).then(res =>{
      if(res.code === '200'){
        ElMessage.success('操作成功')
        load() //删除后重新加载
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}

</script>