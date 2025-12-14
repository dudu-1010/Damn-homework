<template>
  <div id="app">
    <el-menu
      :default-active="activeIndex"
      class="el-menu-demo"
      mode="horizontal"
      background-color="#545c64"
      text-color="#fff"
      active-text-color="#ffd04b"
      router
    >
      <el-menu-item index="/employee">员工管理</el-menu-item>
      <el-menu-item index="/attendance">考勤管理</el-menu-item>
      <el-menu-item index="/salary">薪酬管理</el-menu-item>
      <el-menu-item index="/system">系统管理</el-menu-item>
    </el-menu>
    
    <!-- 主要内容区域 -->
    <div class="main-container">
      <router-view />
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'

export default {
  name: 'App',
  setup() {
    const activeIndex = ref('/employee')
    
    return {
      activeIndex
    }
  }
}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

.main-container {
  padding: 20px;
}

.el-menu-demo {
  margin-bottom: 20px;
}
</style>