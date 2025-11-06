import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  // 用户端路由
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/user/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/user/Register.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/user/Home.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/station/:id',
    name: 'StationDetail',
    component: () => import('@/views/user/StationDetail.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/charge/start',
    name: 'ChargeStart',
    component: () => import('@/views/user/ChargeStart.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/charge/stop',
    name: 'ChargeStop',
    component: () => import('@/views/user/ChargeStop.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/orders',
    name: 'Orders',
    component: () => import('@/views/user/Orders.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/wallet',
    name: 'Wallet',
    component: () => import('@/views/user/Wallet.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/feedback',
    name: 'Feedback',
    component: () => import('@/views/user/Feedback.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('@/views/user/Profile.vue'),
    meta: { requiresAuth: true }
  },

  // 管理端路由
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/views/admin/Layout.vue'),
    meta: { requiresAuth: true, isAdmin: true },
    redirect: '/admin/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/admin/Dashboard.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('@/views/admin/Users.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'stations',
        name: 'AdminStations',
        component: () => import('@/views/admin/Stations.vue'),
        meta: { title: '充电站管理' }
      },
      {
        path: 'piles',
        name: 'AdminPiles',
        component: () => import('@/views/admin/Piles.vue'),
        meta: { title: '充电桩管理' }
      },
      {
        path: 'orders',
        name: 'AdminOrders',
        component: () => import('@/views/admin/Orders.vue'),
        meta: { title: '订单管理' }
      },
      {
        path: 'rates',
        name: 'AdminRates',
        component: () => import('@/views/admin/Rates.vue'),
        meta: { title: '费率管理' }
      },
      {
        path: 'feedback',
        name: 'AdminFeedback',
        component: () => import('@/views/admin/Feedback.vue'),
        meta: { title: '反馈管理' }
      }
    ]
  },

  // 404页面 - 必须放在最后
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFound.vue'),
    meta: { requiresAuth: false }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  const token = userStore.token

  if (to.meta.requiresAuth) {
    if (!token) {
      // 未登录，跳转到登录页
      if (to.path.startsWith('/admin')) {
        next('/admin/login')
      } else {
        next('/login')
      }
    } else {
      // 已登录，检查是否需要管理员权限
      if (to.meta.isAdmin && !userStore.isAdmin) {
        next('/home')
      } else {
        next()
      }
    }
  } else {
    // 不需要认证的页面
    if (token && (to.path === '/login' || to.path === '/admin/login')) {
      // 已登录用户访问登录页，跳转到首页
      next(userStore.isAdmin ? '/admin/dashboard' : '/home')
    } else {
      next()
    }
  }
})

export default router
