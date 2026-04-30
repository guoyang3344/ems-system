import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '首页', icon: 'HomeFilled' }
      },
      {
        path: 'equipment',
        name: 'Equipment',
        component: () => import('@/views/equipment/index.vue'),
        meta: { title: '设备台账', icon: 'Tools' }
      },
      {
        path: 'maintenance-plan',
        name: 'MaintenancePlan',
        component: () => import('@/views/maintenance-plan/index.vue'),
        meta: { title: '维保计划', icon: 'Calendar' }
      },
      {
        path: 'fault-repair',
        name: 'FaultRepair',
        component: () => import('@/views/fault-repair/index.vue'),
        meta: { title: '故障报修', icon: 'Warning' }
      },
      {
        path: 'spare-part',
        name: 'SparePart',
        component: () => import('@/views/spare-part/index.vue'),
        meta: { title: '备件管理', icon: 'Box' }
      },
      {
        path: 'depreciation-stat',
        name: 'DepreciationStat',
        component: () => import('@/views/depreciation-stat/index.vue'),
        meta: { title: '折旧统计', icon: 'DataLine' }
      },
      {
        path: 'user',
        name: 'User',
        component: () => import('@/views/user/index.vue'),
        meta: { title: '用户管理', icon: 'User' }
      },
      {
        path: 'role',
        name: 'Role',
        component: () => import('@/views/role/index.vue'),
        meta: { title: '角色管理', icon: 'UserFilled' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title ? `${to.meta.title} - 设备资产管理系统` : '设备资产管理系统'
  
  const userStore = useUserStore()
  const token = userStore.token || localStorage.getItem('token')
  
  if (to.path !== '/login' && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/dashboard')
  } else {
    next()
  }
})

export default router
