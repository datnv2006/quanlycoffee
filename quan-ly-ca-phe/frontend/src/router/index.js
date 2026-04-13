import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'
import DefaultLayout from '@/layout/DefaultLayout.vue'
import AuthLayout from '@/layout/AuthLayout.vue'
const routes = [
  {
    path: '/auth',
    component: AuthLayout,
    children: [
      {
        path: 'dang-nhap',
        name: 'Login',
        component: () => import('@/views/LoginView.vue')
      },
      {
        path: 'dang-ky',
        name: 'Register',
        component: () => import('@/views/RegisterView.vue')
      }
    ]
  },
  {
    path: '/',
    component: DefaultLayout,
    children: [
      {
        path: '',
        name: 'Home',
        component: () => import('@/views/HomeView.vue')
      },
      {
        path: 'menu',
        name: 'Menu',
        component: () => import('@/views/MenuView.vue')
      },
      {
        path: 'san-pham/:id',
        name: 'ProductDetail',
        component: () => import('@/views/ProductDetailView.vue')
      },
      {
        path: 'gio-hang',
        name: 'Cart',
        component: () => import('@/views/CartView.vue')
      },
      {
        path: 'thanh-toan',
        name: 'Checkout',
        component: () => import('@/views/CheckoutView.vue')
      },
      {
        path: 'dat-hang-thanh-cong/:id',
        name: 'OrderSuccess',
        component: () => import('@/views/OrderSuccessView.vue')
      },
      // THÊM 2 ROUTE NÀY
      {
        path: 'khuyen-mai',
        name: 'Promotion',
        component: () => import('@/views/PromotionView.vue')
      },
      {
        path: 'lien-he',
        name: 'Contact',
        component: () => import('@/views/ContactView.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
