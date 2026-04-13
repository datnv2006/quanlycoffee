<template>
  <div class="auth-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2>Đăng nhập</h2>
          <p>Chào mừng bạn quay trở lại!</p>
        </div>
        
        <form @submit.prevent="handleLogin">
          <div class="form-group">
            <label>Tên đăng nhập</label>
            <input 
              type="text" 
              v-model="form.tenDangNhap" 
              placeholder="Nhập tên đăng nhập"
              required
            >
          </div>
          
          <div class="form-group">
            <label>Mật khẩu</label>
            <input 
              type="password" 
              v-model="form.matKhau" 
              placeholder="Nhập mật khẩu"
              required
            >
          </div>
          
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>
          
          <button type="submit" class="btn-login" :disabled="loading">
            {{ loading ? 'Đang đăng nhập...' : 'Đăng nhập' }}
          </button>
        </form>
        
        <div class="auth-footer">
          <p>Chưa có tài khoản? 
            <router-link to="/auth/dang-ky">Đăng ký ngay</router-link>
          </p>
        </div>
        
        <!-- Demo accounts -->
        <div class="demo-accounts">
          <p>Demo tài khoản:</p>
          <div class="demo-item" @click="fillAdmin">Admin: admin / 123456</div>
          <div class="demo-item" @click="fillUser">User: user / 123456</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'

const router = useRouter()
const authStore = useAuthStore()

const form = ref({
  tenDangNhap: '',
  matKhau: ''
})
const loading = ref(false)
const errorMessage = ref('')

const handleLogin = async () => {
  loading.value = true
  errorMessage.value = ''
  
  const result = await authStore.login(form.value.tenDangNhap, form.value.matKhau)
  
  if (result.success) {
    // Đăng nhập thành công, chuyển về trang chủ
    router.push('/')
  } else {
    errorMessage.value = result.message || 'Đăng nhập thất bại'
  }
  
  loading.value = false
}

const fillAdmin = () => {
  form.value.tenDangNhap = 'admin'
  form.value.matKhau = '123456'
}

const fillUser = () => {
  form.value.tenDangNhap = 'user'
  form.value.matKhau = '123456'
}
</script>

<style scoped>
.auth-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #6F4E37 0%, #2c1810 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.auth-container {
  width: 100%;
  max-width: 450px;
}

.auth-card {
  background: white;
  border-radius: 16px;
  padding: 40px;
  box-shadow: 0 20px 40px rgba(0,0,0,0.1);
}

.auth-header {
  text-align: center;
  margin-bottom: 30px;
}

.auth-header h2 {
  font-size: 1.8rem;
  color: #333;
  margin-bottom: 8px;
}

.auth-header p {
  color: #777;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input {
  width: 100%;
  padding: 12px 15px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-group input:focus {
  outline: none;
  border-color: #6F4E37;
}

.btn-login {
  width: 100%;
  background: #6F4E37;
  color: white;
  padding: 14px;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: bold;
  cursor: pointer;
  transition: background 0.3s;
}

.btn-login:hover:not(:disabled) {
  background: #5a3d2b;
}

.btn-login:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.error-message {
  background: #fee;
  color: #e74c3c;
  padding: 10px;
  border-radius: 8px;
  margin-bottom: 20px;
  text-align: center;
}

.auth-footer {
  text-align: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.auth-footer a {
  color: #6F4E37;
  text-decoration: none;
  font-weight: bold;
}

.auth-footer a:hover {
  text-decoration: underline;
}

.demo-accounts {
  margin-top: 20px;
  padding-top: 15px;
  border-top: 1px solid #eee;
}

.demo-accounts p {
  font-size: 0.85rem;
  color: #999;
  margin-bottom: 10px;
}

.demo-item {
  font-size: 0.8rem;
  color: #6F4E37;
  cursor: pointer;
  padding: 5px 0;
}

.demo-item:hover {
  text-decoration: underline;
}
</style>