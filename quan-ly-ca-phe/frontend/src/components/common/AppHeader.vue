<template>
  <header class="header">
    <div class="container">
      <div class="logo">
        <router-link to="/">
          <span>Coffee Shop</span>
        </router-link>
      </div>
      
      <nav class="nav-menu">
        <router-link to="/">Trang chủ</router-link>
        <router-link to="/menu">Menu</router-link>
       <router-link to="/khuyen-mai">Khuyến mãi</router-link>  <!-- SỬA TỪ <a> thành router-link -->
       <router-link to="/lien-he">Liên hệ</router-link>     
      </nav>
      
      <div class="header-actions">
        <!-- Hiển thị khi chưa đăng nhập -->
        <template v-if="!authStore.isLoggedIn">
          <router-link to="/auth/dang-nhap" class="btn-login">
            Đăng nhập
          </router-link>
          <router-link to="/auth/dang-ky" class="btn-register">
            Đăng ký
          </router-link>
        </template>
        
        <!-- Hiển thị khi đã đăng nhập -->
        <template v-else>
          <div class="user-menu">
            <span class="user-name">{{ authStore.user?.hoTen }}</span>
            <button class="btn-logout" @click="logout">Đăng xuất</button>
          </div>
        </template>
        
        <button class="cart-btn" @click="goToCart()">
          🛒
          <span class="cart-count">{{ cartStore.totalItems }}</span>
        </button>
      </div>
    </div>
  </header>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'
import { useCartStore } from '@/stores/cartStore'

const router = useRouter()
const authStore = useAuthStore()
const cartStore = useCartStore()

const logout = () => {
  authStore.logout()
  router.push('/auth/dang-nhap')
}
const goToCart = () => {
  router.push('/gio-hang')
}
</script>

<style scoped>
.header {
  background-color: #fff;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
}

.header .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.logo a {
  display: flex;
  align-items: center;
  text-decoration: none;
  gap: 10px;
}

.logo span {
  font-size: 1.5rem;
  font-weight: bold;
  color: #6F4E37;
}

.nav-menu {
  display: flex;
  gap: 30px;
}

.nav-menu a {
  text-decoration: none;
  color: #333;
  font-weight: 500;
  transition: color 0.3s;
}

.nav-menu a:hover,
.nav-menu a.router-link-active {
  color: #6F4E37;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 20px;
}

.btn-login,
.btn-register {
  text-decoration: none;
  padding: 8px 16px;
  border-radius: 25px;
  font-weight: 500;
  transition: all 0.3s;
}

.btn-login {
  color: #6F4E37;
  border: 1px solid #6F4E37;
}

.btn-login:hover {
  background: #6F4E37;
  color: white;
}

.btn-register {
  background: #6F4E37;
  color: white;
}

.btn-register:hover {
  background: #5a3d2b;
}

.user-menu {
  display: flex;
  align-items: center;
  gap: 15px;
}

.user-name {
  font-weight: 500;
  color: #333;
}

.btn-logout {
  background: none;
  border: none;
  color: #e74c3c;
  cursor: pointer;
  font-size: 0.9rem;
}

.btn-logout:hover {
  text-decoration: underline;
}

.cart-btn {
  position: relative;
  background: none;
  border: none;
  cursor: pointer;
  font-size: 1.5rem;
}

.cart-count {
  position: absolute;
  top: -8px;
  right: -12px;
  background: #e74c3c;
  color: white;
  font-size: 0.7rem;
  padding: 2px 6px;
  border-radius: 50%;
}
</style>