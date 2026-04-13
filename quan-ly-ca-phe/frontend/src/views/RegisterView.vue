<template>
  <div class="auth-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2>Đăng ký</h2>
          <p>Tạo tài khoản mới</p>
        </div>
        
        <form @submit.prevent="handleRegister">
          <div class="form-group">
            <label>Họ và tên</label>
            <input 
              type="text" 
              v-model="form.hoTen" 
              placeholder="Nhập họ và tên"
              required
            >
          </div>
          
          <div class="form-group">
            <label>Email</label>
            <input 
              type="email" 
              v-model="form.email" 
              placeholder="Nhập email"
              required
            >
          </div>
          
          <div class="form-group">
            <label>Số điện thoại</label>
            <input 
              type="tel" 
              v-model="form.soDienThoai" 
              placeholder="Nhập số điện thoại"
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
          
          <div class="form-group">
            <label>Xác nhận mật khẩu</label>
            <input 
              type="password" 
              v-model="form.xacNhanMatKhau" 
              placeholder="Nhập lại mật khẩu"
              required
            >
          </div>
          
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>
          
          <button type="submit" class="btn-login" :disabled="loading">
            {{ loading ? 'Đang đăng ký...' : 'Đăng ký' }}
          </button>
        </form>
        
        <div class="auth-footer">
          <p>Đã có tài khoản? 
            <router-link to="/auth/dang-nhap">Đăng nhập ngay</router-link>
          </p>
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
  hoTen: '',
  email: '',
  soDienThoai: '',
  matKhau: '',
  xacNhanMatKhau: ''
})
const loading = ref(false)
const errorMessage = ref('')

const handleRegister = async () => {
  // Kiểm tra mật khẩu
  if (form.value.matKhau !== form.value.xacNhanMatKhau) {
    errorMessage.value = 'Mật khẩu xác nhận không khớp'
    return
  }
  
  if (form.value.matKhau.length < 6) {
    errorMessage.value = 'Mật khẩu phải có ít nhất 6 ký tự'
    return
  }
  
  loading.value = true
  errorMessage.value = ''
  
  const result = await authStore.register(
    form.value.hoTen,
    form.value.email,
    form.value.soDienThoai,
    form.value.matKhau
  )
  
  if (result.success) {
    // Đăng ký thành công, chuyển về trang chủ
    router.push('/')
  } else {
    errorMessage.value = result.message || 'Đăng ký thất bại'
  }
  
  loading.value = false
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
</style>