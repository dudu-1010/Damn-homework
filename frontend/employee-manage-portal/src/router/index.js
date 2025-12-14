import { createRouter, createWebHistory } from 'vue-router'
import Employee from '../components/employee.vue'

const routes = [
  {
    path: '/',
    redirect: '/employee'
  },
  {
    path: '/employee',
    name: 'Employee',
    component: Employee
  },
  {
    path: '/attendance',
    name: 'Attendance',
    component: { template: '<div>考勤管理页面开发中...</div>' }
  },
  {
    path: '/salary',
    name: 'Salary',
    component: { template: '<div>薪酬管理页面开发中...</div>' }
  },
  {
    path: '/system',
    name: 'System',
    component: { template: '<div>系统管理页面开发中...</div>' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router