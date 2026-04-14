<template>
  <el-container style="height: 100vh">
    <el-aside width="220px" style="background: #1d3a5f">
      <div class="logo">
        <div class="logo-icon"></div>
        <span>新粮生物</span>
      </div>
      <el-menu
        :default-active="$route.path"
        background-color="#1d3a5f"
        text-color="#b0c4de"
        active-text-color="#ffffff"
        router
      >
        <el-menu-item index="/operator">
          <el-icon><Search /></el-icon>
          <span>操作员管理</span>
        </el-menu-item>
        <el-menu-item index="/device">
          <el-icon><Monitor /></el-icon>
          <span>设备管理</span>
        </el-menu-item>
        <el-menu-item index="/project">
          <el-icon><Folder /></el-icon>
          <span>项目管理</span>
        </el-menu-item>
        <el-menu-item index="/test-record">
          <el-icon><Document /></el-icon>
          <span>检测记录管理</span>
        </el-menu-item>
        <el-menu-item index="/message">
          <el-icon><ChatDotRound /></el-icon>
          <span>平台消息</span>
        </el-menu-item>
        <el-menu-item index="/article">
          <el-icon><Reading /></el-icon>
          <span>文章管理</span>
        </el-menu-item>
        <el-menu-item index="/food-category">
          <el-icon><Grid /></el-icon>
          <span>食品分类</span>
        </el-menu-item>
        <el-menu-item index="/settings">
          <el-icon><Setting /></el-icon>
          <span>系统设置</span>
        </el-menu-item>
        <el-menu-item index="/feedback">
          <el-icon><ChatLineSquare /></el-icon>
          <span>用户反馈</span>
        </el-menu-item>
      </el-menu>
      <div class="logout-btn" @click="handleLogout">
        <el-icon><SwitchButton /></el-icon>
        <span>退出登录</span>
      </div>
    </el-aside>
    <el-container>
      <el-header style="background: #fff; display: flex; align-items: center; justify-content: space-between; border-bottom: 1px solid #e8e8e8; padding: 0 24px;">
        <h3 style="font-size: 18px; color: #333">{{ $route.meta.title }}</h3>
        <div style="display: flex; align-items: center; gap: 12px;">
          <el-icon><Bell /></el-icon>
          <el-dropdown>
            <span style="cursor: pointer; display: flex; align-items: center; gap: 6px;">
              <el-avatar :size="32" icon="UserFilled" />
              <span>管理员</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main style="padding: 20px; background: #f0f2f5;">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'

const router = useRouter()
const userStore = useUserStore()

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255,255,255,0.1);
}
.logo-icon {
  width: 32px;
  height: 32px;
  background: #4a90d9;
  border-radius: 6px;
}
.el-menu {
  border-right: none;
}
.el-menu-item {
  height: 48px;
  line-height: 48px;
}
.el-menu-item.is-active {
  background-color: #4a90d9 !important;
  border-radius: 4px;
  margin: 2px 8px;
}
.logout-btn {
  position: absolute;
  bottom: 20px;
  left: 0;
  right: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  color: #b0c4de;
  cursor: pointer;
  padding: 12px;
}
.logout-btn:hover {
  color: #fff;
}
</style>
