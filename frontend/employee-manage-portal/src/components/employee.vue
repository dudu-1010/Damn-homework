<template>
  <div>
    <!-- 操作按钮区域 -->
    <div style="margin-bottom: 20px">
      <el-button type="primary" @click="handleAdd">新增员工</el-button>
      <el-button type="success" @click="loadData">刷新</el-button>
      <el-input 
        v-model="searchKeyword" 
        placeholder="搜索员工" 
        style="width: 200px; margin-left: 10px"
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button icon="Search" @click="handleSearch" />
        </template>
      </el-input>
    </div>
    
    <!-- 员工表格 -->
    <el-table :data="tableData" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="number" label="员工编号" width="100" />
      <el-table-column prop="name" label="姓名" width="100" />
      <el-table-column prop="department" label="部门" width="120" />
      <el-table-column prop="position" label="职位" width="120" />
      <el-table-column prop="sex" label="性别" width="80" />
      <el-table-column prop="salary" label="薪资" width="120">
        <template #default="scope">
          {{ scope.row.salary ? `¥${scope.row.salary.toLocaleString()}` : '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="birthday" label="生日" width="120" :formatter="formatDate" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column prop="phone" label="电话" width="120" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '在职' : '离职' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="scope">
          <el-button type="warning" size="small" @click="handleEdit(scope.row)">修改</el-button>
          <el-button type="danger" size="small" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 分页 -->
    <div style="margin-top: 20px; text-align: center">
      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="loadData"
        @current-change="loadData"
      />
    </div>
    
    <!-- 新增/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="员工编号" prop="number">
          <el-input v-model="form.number" placeholder="请输入员工编号" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="性别" prop="sex">
          <el-select v-model="form.sex" placeholder="请选择性别">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="部门" prop="department">
          <el-input v-model="form.department" placeholder="请输入部门" />
        </el-form-item>
        <el-form-item label="职位" prop="position">
          <el-input v-model="form.position" placeholder="请输入职位" />
        </el-form-item>
        <el-form-item label="薪资" prop="salary">
          <el-input-number v-model="form.salary" :min="0" :step="1000" />
        </el-form-item>
        <el-form-item label="生日" prop="birthday">
          <el-date-picker
            v-model="form.birthday"
            type="date"
            placeholder="选择生日"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入电话" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { employeeApi } from '../api/api.js'
import { ElMessage, ElMessageBox } from 'element-plus'

export default {
  name: 'Employee',
  setup() {
    const tableData = ref([])
    const loading = ref(false)
    const dialogVisible = ref(false)
    const dialogTitle = ref('')
    const searchKeyword = ref('')
    const currentPage = ref(1)
    const pageSize = ref(10)
    const total = ref(0)
    const formRef = ref()
    
    const form = reactive({
      id: null,
      number: null,
      name: '',
      department: '',
      position: '',
      sex: '',
      salary: null,
      birthday: '',
      email: '',
      phone: ''
    })
    
    const rules = {
      number: [
        { required: true, message: '请输入员工编号', trigger: 'blur' }
      ],
      name: [
        { required: true, message: '请输入姓名', trigger: 'blur' }
      ],
      department: [
        { required: true, message: '请输入部门', trigger: 'blur' }
      ]
    }
    
    const loadData = async () => {
      try {
        loading.value = true
        const response = await employeeApi.listEmployees()
        if (response.data && response.data.code === 200) {
          tableData.value = response.data.data
          total.value = tableData.value.length
        } else {
          ElMessage.error('获取数据失败')
        }
      } catch (error) {
        ElMessage.error('请求失败')
        console.error(error)
      } finally {
        loading.value = false
      }
    }
    
    const formatDate = (row, column) => {
      const date = row[column.property]
      if (!date) return '-'
      return new Date(date).toLocaleDateString()
    }
    
    const handleAdd = () => {
      dialogTitle.value = '新增员工'
      // 重置表单
      Object.keys(form).forEach(key => {
        if (key === 'id') {
          form[key] = null
        } else {
          form[key] = ''
        }
      })
      dialogVisible.value = true
    }
    
    const handleEdit = (row) => {
      dialogTitle.value = '编辑员工'
      // 填充表单数据
      Object.keys(form).forEach(key => {
        form[key] = row[key] || ''
      })
      dialogVisible.value = true
    }
    
    const handleDelete = (id) => {
      ElMessageBox.confirm('确定要删除该员工吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await employeeApi.deleteEmployee(id)
          if (response.data && response.data.code === 200) {
            ElMessage.success('删除成功')
            loadData()
          } else {
            ElMessage.error(response.data?.message || '删除失败')
          }
        } catch (error) {
          ElMessage.error('删除失败')
          console.error(error)
        }
      }).catch(() => {
        // 用户取消删除
      })
    }
    
    const handleSearch = async () => {
      if (!searchKeyword.value.trim()) {
        loadData()
        return
      }
      
      try {
        loading.value = true
        const response = await employeeApi.searchEmployees(searchKeyword.value)
        if (response.data && response.data.code === 200) {
          tableData.value = response.data.data
        } else {
          ElMessage.error('搜索失败')
        }
      } catch (error) {
        ElMessage.error('搜索失败')
        console.error(error)
      } finally {
        loading.value = false
      }
    }
    
    const submitForm = async () => {
      try {
        await formRef.value.validate()
        
        if (form.id) {
          // 更新
          const response = await employeeApi.updateEmployee(form.id, form)
          if (response.data && response.data.code === 200) {
            ElMessage.success('更新成功')
            dialogVisible.value = false
            loadData()
          } else {
            ElMessage.error(response.data?.message || '更新失败')
          }
        } else {
          // 新增
          const response = await employeeApi.addEmployee(form)
          if (response.data && response.data.code === 200) {
            ElMessage.success('添加成功')
            dialogVisible.value = false
            loadData()
          } else {
            ElMessage.error(response.data?.message || '添加失败')
          }
        }
      } catch (error) {
        if (error.name !== 'ValidateError') {
          ElMessage.error('操作失败')
          console.error(error)
        }
      }
    }
    
    onMounted(() => {
      loadData()
    })
    
    return {
      tableData,
      loading,
      dialogVisible,
      dialogTitle,
      searchKeyword,
      currentPage,
      pageSize,
      total,
      form,
      rules,
      formRef,
      loadData,
      formatDate,
      handleAdd,
      handleEdit,
      handleDelete,
      handleSearch,
      submitForm
    }
  }
}
</script>

<style scoped>
.el-input, .el-select, .el-date-picker {
  width: 100%;
}
</style>