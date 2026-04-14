import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/index.vue')
  },
  {
    path: '/',
    component: () => import('../components/Layout.vue'),
    redirect: '/device',
    children: [
      { path: 'operator', name: 'Operator', component: () => import('../views/operator/index.vue'), meta: { title: '操作员管理' } },
      { path: 'device', name: 'Device', component: () => import('../views/device/index.vue'), meta: { title: '设备管理' } },
      { path: 'project', name: 'Project', component: () => import('../views/project/index.vue'), meta: { title: '项目管理' } },
      { path: 'test-record', name: 'TestRecord', component: () => import('../views/testRecord/index.vue'), meta: { title: '检测记录管理' } },
      { path: 'message', name: 'Message', component: () => import('../views/message/index.vue'), meta: { title: '平台消息' } },
      { path: 'article', name: 'Article', component: () => import('../views/article/index.vue'), meta: { title: '文章管理' } },
      { path: 'food-category', name: 'FoodCategory', component: () => import('../views/foodCategory/index.vue'), meta: { title: '食品分类' } },
      { path: 'feedback', name: 'Feedback', component: () => import('../views/feedback/index.vue'), meta: { title: '用户反馈' } },
      { path: 'settings', name: 'Settings', component: () => import('../views/settings/index.vue'), meta: { title: '系统设置' } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router
