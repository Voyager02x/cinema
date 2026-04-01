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
            <el-table :data="data.tableData" @selection-change="handleSelectionChange" show-overflow-tooltip>
                <el-table-column type="selection" width="55" />
                <el-table-column type="expand">
                  <template #default="props">
                    <el-descriptions border>
                      <el-descriptions-item :rowspan="2" :width="120" label="影院照片">
                        <el-image style="width: 100px;height: 100px" v-if="props.row.avatar"
                                  :src="props.row.avatar" :preview-src-list="[props.row.avatar]" preview-teleported/>
                      </el-descriptions-item>
                      <el-descriptions-item label="影院名称" :width="120">{{props.row.name}}</el-descriptions-item>
                      <el-descriptions-item :width="120" label="营业执照">
                        <el-image style="display: block;width: 70px;height: 40px;" v-if="props.row.certificate"
                                  :src="props.row.certificate"  :preview-src-list="[props.row.certificate]" preview-teleported
                        />
                      </el-descriptions-item>
                      <el-descriptions-item label="联系电话">{{props.row.phone}}</el-descriptions-item>
                      <el-descriptions-item label="邮箱">{{props.row.email}}</el-descriptions-item>
                      <el-descriptions-item label="负责人">{{props.row.leader}}</el-descriptions-item>
                      <el-descriptions-item label="身份证">{{props.row.code}}</el-descriptions-item>
                      <el-descriptions-item label="营业状态">
                        <el-tag v-if="props.row.status === '正常营业'" type="success">{{ props.row.status }}</el-tag>
                        <el-tag v-if="props.row.status === '待审核' "  type="warning">{{ props.row.status }}</el-tag>
                        <el-tag v-if="props.row.status === '拒绝通过'" type="danger"> {{ props.row.status }}</el-tag>
                      </el-descriptions-item>
                      <el-descriptions-item label="影院地址">
                        {{props.row.address}}
                      </el-descriptions-item>
                    </el-descriptions>
                  </template>
                </el-table-column>
                <el-table-column prop="name" label="影院名"/>
                <el-table-column label="头像">
                  <template #default="scope">
                    <!-- 有头像才显示 没有不显示-->
                    <img v-if="scope.row.avatar" :src="scope.row.avatar" style="display: block;width: 40px;height: 40px;border-radius: 50%" />
                  </template>
                </el-table-column>
                <el-table-column prop="phone" label="电话"/>
                <el-table-column prop="email" label="邮箱"/>
                <el-table-column prop="leader" label="负责人"/>
                <el-table-column prop="address" label="地址"/>
                <el-table-column prop="status" label="营业状态">
                  <template v-slot="scope">
                    <el-tag v-if="scope.row.status === '正常营业'" type="success">{{ scope.row.status }}</el-tag>
                    <el-tag v-if="scope.row.status === '待审核' "  type="warning">{{ scope.row.status }}</el-tag>
                    <el-tag v-if="scope.row.status === '拒绝通过'" type="danger"> {{ scope.row.status }}</el-tag>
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
      <el-dialog title="影院信息" v-model="data.formVisible" width="700" style="padding: 30px 70px;"  destroy-on-close>
        <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="90px" style="padding-right: 40px;padding-top: 20px">
          <el-form-item label="影院名" prop="name">
            <el-input :disabled="data.form.id" v-model="data.form.name" autocomplete="off" placeholder="请填写影院名"/>
          </el-form-item>
          <el-form-item label="头像">
            <el-upload
                action="http://localhost:8080/files/upload"
                list-type="picture"
                :on-success="handleAvatarSuccess"
            >
              <el-button type="primary">上传头像</el-button>
            </el-upload>
          </el-form-item>
          <el-form-item label="电话" prop="phone">
            <el-input v-model="data.form.phone" autocomplete="off" placeholder="请填写电话"/>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="data.form.email" autocomplete="off" placeholder="请填写邮箱"/>
          </el-form-item>
          <el-form-item label="地址" prop="address">
            <el-input :rows="3" type="textarea" v-model="data.form.address" autocomplete="off" placeholder="请填写地址"/>
          </el-form-item>
          <el-form-item label="负责人" prop="leader">
            <el-input v-model="data.form.leader" autocomplete="off" placeholder="请填写负责人"/>
          </el-form-item>
          <el-form-item label="身份证" prop="code">
            <el-input v-model="data.form.code" autocomplete="off" placeholder="请填写负责人身份证"/>
          </el-form-item>
          <el-form-item label="营业执照">
            <el-upload
                action="http://localhost:8080/files/upload"
                list-type="picture"
                :on-success="handleCertificateSuccess"
            >
              <el-button type="primary">上传营业执照</el-button>
            </el-upload>
          </el-form-item>
          <el-form-item label="营业状态" prop="status">
            <el-input v-model="data.form.status" autocomplete="off" placeholder="营业状态"/>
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
        { required: true, message:'请填写账号',trigger:'blur'}
      ],
      phone:[
        { required: true, message:'请填写电话',trigger:'blur'}
      ],
      address:[
        { required: true, message:'请填写地址',trigger:'blur'}
      ],
      leader:[
        { required: true, message:'请填写负责人',trigger:'blur'}
      ],
      code:[
        { required: true, message:'请填写负责人身份证',trigger:'blur'}
      ],
    }
})

const formRef = ref()

const load = () => {
    request.get('/cinema/selectPage',{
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

const handleCertificateSuccess = (res =>{
  data.form.certificate = res.data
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
  
  request.post('/cinema/add',data.form).then(res => { //新增的对象有id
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
  request.put('/cinema/update',data.form).then(res => { //更新的对象没id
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
    request.delete('cinema/deleteById/' +id).then(res =>{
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
    request.delete('/cinema/deleteBatch',{data:data.ids}).then(res =>{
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