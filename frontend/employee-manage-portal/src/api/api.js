// api.js - 统一 API 调用
import axios from 'axios'

// 创建 axios 实例
const request = axios.create({
  baseURL: 'http://localhost:8080/api',  // 后端 API 地址
  timeout: 10000
})

// 员工相关 API
export const employeeApi = {
  // 获取所有员工
  listEmployees() {
    return request.get('/employees')
  },
  
  // 根据 ID 获取员工
  getEmployeeById(id) {
    return request.get(`/employees/${id}`)
  },
  
  // 添加员工
  addEmployee(employee) {
    return request.post('/employees', employee)
  },
  
  // 更新员工
  updateEmployee(id, employee) {
    return request.put(`/employees/${id}`, employee)
  },
  
  // 删除员工
  deleteEmployee(id) {
    return request.delete(`/employees/${id}`)
  },
  
  // 搜索员工
  searchEmployees(keyword) {
    return request.get('/employees/search', { params: { keyword } })
  },
  
  // 按部门查询
  getByDepartment(department) {
    return request.get(`/employees/department/${department}`)
  },
  
  // 更新薪资
  updateSalary(id, salary) {
    return request.put(`/employees/${id}/salary`, null, { params: { salary } })
  },
  
  // 更新职位
  updatePosition(id, position) {
    return request.put(`/employees/${id}/position`, null, { params: { position } })
  }
}