<template>
    <div>
        <div class="card" style="margin-bottom: 5px;">
            <el-input style="width: 240px;margin-right: 10px;" v-model="data.name" placeholder="请输入电影名称查询" prefix-icon="Search"/>
            <el-select v-model="data.form.status" placeholder="请选择电影状态" style="width: 240px;margin-right: 10px;">
              <el-option label="已上映" value="已上映" />
              <el-option label="待上映" value="待上映" />
              <el-option label="已下架" value="已下架" />
            </el-select>
            <el-button type="primary" @click="load">查 询</el-button>
            <el-button type="warning" @click="reset">重 置</el-button>
        </div>
        <div class="card" style="margin-bottom: 5px;">
            <el-button type="primary" @click="handleAdd">新 增</el-button>
            <el-button type="danger" @click="delBatch">批量删除</el-button>
        </div>
        <div class="card" style="margin-bottom: 5px;">
            <el-table  tooltip-effect="dark widthStyle" :data="data.tableData" @selection-change="handleSelectionChange">
                <el-table-column type="selection" width="55" />
                <!--  这里是扩展栏              -->
                <el-table-column type="expand">
                  <template #default="props">
                    <el-descriptions border>
                      <el-descriptions-item :rowspan=3 :width="150" label="电影封面">
                        <el-image style="width: 150px;height: 200px" v-if="props.row.avatar"
                                  :src="props.row.avatar" :preview-src-list="[props.row.avatar]" preview-teleported/>
                      </el-descriptions-item>
                      <el-descriptions-item label="电影名" :width="230">{{props.row.name}}</el-descriptions-item>
                      <el-descriptions-item label="电影英文名" >{{props.row.engName}}</el-descriptions-item>
                      <el-descriptions-item label="上映时间">{{props.row.start}}</el-descriptions-item>
                      <el-descriptions-item label="电影时长">{{props.row.time}} 分钟</el-descriptions-item>
                      <el-descriptions-item label="电影类型">
                        <el-tag v-for="item in props.row.types" type="info" style="margin-right: 5px;margin-bottom: 5px">{{item}}</el-tag>                      </el-descriptions-item>
                      <el-descriptions-item label="语言类型">{{props.row.language}}</el-descriptions-item>
                      <el-descriptions-item label="电影区域">{{props.row.areaName}}</el-descriptions-item>
                      <el-descriptions-item label="制作公司">{{props.row.employ}}</el-descriptions-item>
                      <el-descriptions-item label="上映状态">
                        <el-tag v-if="props.row.status === '已上映'" type="success">{{ props.row.status }}</el-tag>
                        <el-tag v-if="props.row.status === '待上映' "  type="warning">{{ props.row.status }}</el-tag>
                        <el-tag v-if="props.row.status === '已下架'" type="danger"> {{ props.row.status }}</el-tag>
                      </el-descriptions-item>
                      <el-descriptions-item label="电影简介">
                        {{props.row.content}}
                      </el-descriptions-item>
                    </el-descriptions>
                  </template>
                </el-table-column>
                <el-table-column label="封面" width="80px">
                  <template #default="scope">
                    <!-- 有头像才显示 没有不显示-->
                    <img v-if="scope.row.avatar" :src="scope.row.avatar" style="display: block;width: 40px;height: 40px;border-radius: 6px" />
                  </template>
                </el-table-column>
                <el-table-column prop="name" label="电影名"/>
                <el-table-column prop="engName" label="电影英文名"/>
                <el-table-column prop="start" label="上映时间"/>
                <el-table-column prop="time" label="时长(分钟)" align="center"/>
                <el-table-column prop="types" label="电影类型" width="150">
                  <template v-slot="scope">
                    <el-tag v-for="item in scope.row.types" type="info" style="margin-right: 5px;margin-bottom: 5px">{{item}}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="areaName" label="电影区域" width="100"/>
                <el-table-column prop="content" label="电影简介" show-overflow-tooltip/>
                <el-table-column prop="status" label="上映状态">
                  <template v-slot="scope">
                    <el-tag v-if="scope.row.status === '已上映'" type="success">{{ scope.row.status }}</el-tag>
                    <el-tag v-if="scope.row.status === '待上映' "  type="warning">{{ scope.row.status }}</el-tag>
                    <el-tag v-if="scope.row.status === '已下架'" type="danger"> {{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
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
      <el-dialog title="电影信息" v-model="data.formVisible" width="700" style="padding: 30px 70px;"  destroy-on-close>
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="90px" style="padding-right: 40px;padding-top: 20px">
          <el-form-item label="电影名" prop="name">
            <el-input :disabled="data.form.id" v-model="data.form.name" autocomplete="off" placeholder="请填写电影名"/>
          </el-form-item>
          <el-form-item label="电影英文名" prop="engName">
            <el-input v-model="data.form.engName" autocomplete="off" placeholder="请填写电影英语名"/>
          </el-form-item>
          <el-form-item label="上映时间" prop="start">
            <el-date-picker v-model="data.form.start" type="date" value-format="YYYY-MM-DD"></el-date-picker>
          </el-form-item>
          <el-form-item label="电影时长" prop="time">
            <el-input-number style="width: 120px" :min="30" v-model="data.form.time" autocomplete="off"/>
            <span style="margin-left: 10px">分钟</span>
          </el-form-item>
          <el-form-item label="电影类型" prop="typeId">
            <el-select v-model="data.form.ids" multiple multiple-limit="4" placeholder="请选择电影类型" @change="viewData">
              <el-option v-for="item in data.typeData" :key="item.id" :label="item.name" :value="item.id">
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="语言类型" prop="language">
            <el-select v-model="data.form.language" placeholder="请选择语言类型">
              <el-option label="普通话" value="普通话" />
              <el-option label="粤语" value="粤语" />
              <el-option label="英语" value="英语" />
              <el-option label="法语" value="法语" />
              <el-option label="日语" value="日语" />
              <el-option label="俄语" value="俄语" />
              <el-option label="其他" value="其他" />
            </el-select>
          </el-form-item>
          <el-form-item label="电影简介" prop="content">
            <el-input :rows="5" type="textarea" v-model="data.form.content" autocomplete="off" placeholder="请填写电影简介"/>
          </el-form-item>
          <el-form-item label="电影封面">
            <el-upload
                action="http://localhost:8080/files/upload"
                list-type="picture"
                :on-success="handleAvatarSuccess"
            >
              <el-button type="primary">上传封面</el-button>
            </el-upload>
          </el-form-item>
          <el-form-item label="制作公司" prop="employ">
            <el-input v-model="data.form.employ" autocomplete="off" placeholder="请填写制作公司"/>
          </el-form-item>
          <el-form-item label="制作区域" prop="areaId">
            <el-select v-model="data.form.areaId" placeholder="请选择电影制作区域">
              <el-option v-for="item in data.areaData" :key="item.id" :label="item.name" :value="item.id">

              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="营业状态" prop="status">
            <el-radio-group v-model="data.form.status">
              <el-radio-button label="待上映" value="待上映"/>
              <el-radio-button label="已上映" value="已上映"/>
              <el-radio-button label="已下架" value="已下架"/>
            </el-radio-group>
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
    status:null,
    tableData:[],
    pageNum:1,
    pageSize:10,
    total:0,
    formVisible:false,
    form:{},
    ids:[],
    typeData:[],
    areaData:[],
    rules:{
      name:[
        { required: true, message:'请填写电影名',trigger:'blur'}
      ],
    }
})

const formRef = ref()

const viewData = (id) =>{
  console.log(id)
  console.log(data.form.ids)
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

const load = () => {
    request.get('/movies/selectPage',{
      params:{
        pageNum:data.pageNum,
        pageSize:data.pageSize,
        name:data.name,
        status:data.status
      }
    }).then(res =>{
      if(res.code === '200'){
        data.tableData = res.data?.list || []
        data.total = res.data?.total
      }
    })
}

const handleAvatarSuccess = (res =>{
  data.form.avatar = res.data
})


const reset =() =>{
  data.name = null
  data.status = null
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

  request.post('/movies/add',data.form).then(res => { //新增的对象有id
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
  request.put('/movies/update',data.form).then(res => { //更新的对象没id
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
    request.delete('movies/deleteById/' +id).then(res =>{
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
    request.delete('/movies/deleteBatch',{data:data.ids}).then(res =>{
      if(res.code === '200'){
        ElMessage.success('操作成功')
        load() //删除后重新加载
      }else {
        ElMessage.error(res.msg)
      }
    })
  }).catch()
}

load()
loadType()
loadArea()
</script>
<style>
.widthStyle{
  width: 20%;
}
</style>