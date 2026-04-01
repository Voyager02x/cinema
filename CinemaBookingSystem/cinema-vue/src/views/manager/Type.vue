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
                <el-table-column prop="name" label="电影类型"/>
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
      <el-dialog title="电影类型信息" v-model="data.formVisible" width="500" destroy-on-close>
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding-right: 40px;padding-top: 20px">
          <el-form-item label="类型" prop="name">
            <el-input v-model="data.form.name" autocomplete="off" placeholder="请填写类型"/>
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
    name:null,
    tableData:[],
    pageNum:1,
    pageSize:10,
    total:0,
    formVisible:false,
    form:{},
    ids:[],
    rules:{
      name:[
        { required: true, message:'请输入类型',trigger:'blur'}
      ],
    }
})

const formRef = ref()

const load = () => {
    request.get('/type/selectPage',{
      params:{
        pageNum:data.pageNum,
        pageSize:data.pageSize,
        name:data.name
      }
    }).then(res =>{
      data.tableData = res.data.list
      data.total = res.data.total
    })
}
load()

const handleAvatarSuccess = (res =>{
  data.form.avatar = res.data
})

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
  
  request.post('/type/add',data.form).then(res => { //新增的对象有id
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
  request.put('/type/update',data.form).then(res => { //更新的对象没id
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
    request.delete('type/deleteById/' +id).then(res =>{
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
    request.delete('/type/deleteBatch',{data:data.ids}).then(res =>{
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