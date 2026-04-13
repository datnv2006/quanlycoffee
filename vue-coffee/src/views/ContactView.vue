<template>
  <div class="contact-page">
    <div class="container">
      <h1 class="page-title">Liên hệ</h1>
      
      <div class="contact-content">
        <!-- Thông tin liên hệ -->
        <div class="contact-info">
          <div class="info-card">
            <div class="info-icon">📍</div>
            <div>
              <h3>Địa chỉ</h3>
              <p>123 Đường Cà Phê, Quận 1, TP. Hồ Chí Minh</p>
            </div>
          </div>
          
          <div class="info-card">
            <div class="info-icon">📞</div>
            <div>
              <h3>Điện thoại</h3>
              <p>Hotline: 1900 1234</p>
              <p>Bàn giao dịch: (028) 1234 5678</p>
            </div>
          </div>
          
          <div class="info-card">
            <div class="info-icon">✉️</div>
            <div>
              <h3>Email</h3>
              <p>info@coffeeshop.com</p>
              <p>support@coffeeshop.com</p>
            </div>
          </div>
          
          <div class="info-card">
            <div class="info-icon">⏰</div>
            <div>
              <h3>Giờ mở cửa</h3>
              <p>Thứ 2 - Thứ 6: 7:00 - 21:00</p>
              <p>Thứ 7 - Chủ nhật: 8:00 - 22:00</p>
            </div>
          </div>
        </div>
        
        <!-- Form liên hệ -->
        <div class="contact-form">
          <h2>Gửi tin nhắn cho chúng tôi</h2>
          <form @submit.prevent="sendMessage">
            <div class="form-group">
              <label>Họ và tên *</label>
              <input type="text" v-model="form.hoTen" required>
            </div>
            <div class="form-group">
              <label>Email *</label>
              <input type="email" v-model="form.email" required>
            </div>
            <div class="form-group">
              <label>Số điện thoại</label>
              <input type="tel" v-model="form.soDienThoai">
            </div>
            <div class="form-group">
              <label>Tiêu đề *</label>
              <input type="text" v-model="form.tieuDe" required>
            </div>
            <div class="form-group">
              <label>Nội dung *</label>
              <textarea v-model="form.noiDung" rows="5" required></textarea>
            </div>
            <button type="submit" class="btn-send">Gửi tin nhắn</button>
          </form>
        </div>
        
        <!-- Bản đồ -->
        <div class="map-section">
          <h2>Bản đồ</h2>
          <div class="map-container">
            <iframe 
              src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3919.123456789!2d106.700000!3d10.800000!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x0%3A0x0!2zMTDCsDQ4JzAwLjAiTiAxMDbCsDQyJzAwLjAiRQ!5e0!3m2!1svi!2s!4v1234567890"
              width="100%" 
              height="300" 
              style="border:0;" 
              allowfullscreen="" 
              loading="lazy"
            ></iframe>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const form = ref({
  hoTen: '',
  email: '',
  soDienThoai: '',
  tieuDe: '',
  noiDung: ''
})

const sendMessage = () => {
  // Tạm thời chỉ hiển thị thông báo
  alert('Cảm ơn bạn đã liên hệ! Chúng tôi sẽ phản hồi trong thời gian sớm nhất.')
  form.value = {
    hoTen: '',
    email: '',
    soDienThoai: '',
    tieuDe: '',
    noiDung: ''
  }
}
</script>

<style scoped>
.contact-page {
  padding: 40px 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.page-title {
  text-align: center;
  font-size: 2rem;
  margin-bottom: 30px;
  color: #333;
}

.contact-info {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 40px;
}

.info-card {
  background: white;
  padding: 20px;
  border-radius: 12px;
  display: flex;
  gap: 15px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.info-icon {
  font-size: 2rem;
}

.info-card h3 {
  color: #6F4E37;
  margin-bottom: 8px;
}

.info-card p {
  color: #666;
  margin: 3px 0;
  font-size: 0.9rem;
}

.contact-form {
  background: white;
  padding: 30px;
  border-radius: 12px;
  margin-bottom: 40px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.contact-form h2 {
  margin-bottom: 20px;
  color: #333;
  border-left: 4px solid #6F4E37;
  padding-left: 15px;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-weight: 500;
  color: #555;
}

.form-group input,
.form-group textarea {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
}

.form-group input:focus,
.form-group textarea:focus {
  outline: none;
  border-color: #6F4E37;
}

.btn-send {
  background: #6F4E37;
  color: white;
  padding: 12px 30px;
  border: none;
  border-radius: 30px;
  font-size: 1rem;
  font-weight: bold;
  cursor: pointer;
  transition: background 0.3s;
}

.btn-send:hover {
  background: #5a3d2b;
}

.map-section h2 {
  margin-bottom: 15px;
  color: #333;
  border-left: 4px solid #6F4E37;
  padding-left: 15px;
}

.map-container {
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}
</style>