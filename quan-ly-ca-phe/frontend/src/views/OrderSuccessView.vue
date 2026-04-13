<template>
  <div class="success-page">
    <div class="container">
      <div class="success-card">
        <div class="success-icon">✅</div>
        <h1>Đặt hàng thành công!</h1>
        <p>Cảm ơn bạn đã đặt hàng. Chúng tôi sẽ liên hệ xác nhận trong thời gian sớm nhất.</p>
        <div class="order-info">
          <p><strong>Mã đơn hàng:</strong> {{ order?.maDonHang }}</p>
          <p><strong>Tổng tiền:</strong> {{ formatPrice(order?.thanhTien) }}đ</p>
          <p><strong>Phương thức thanh toán:</strong> {{ getPaymentMethod(order?.phuongThucThanhToan) }}</p>
        </div>
        <div class="actions">
          <router-link to="/" class="btn-home">Về trang chủ</router-link>
          <router-link to="/menu" class="btn-menu">Tiếp tục mua sắm</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const order = ref(null)

const formatPrice = (price) => {
  return new Intl.NumberFormat('vi-VN').format(price)
}

const getPaymentMethod = (method) => {
  const methods = {
    'TIEN_MAT': 'Tiền mặt khi nhận hàng',
    'CHUYEN_KHOAN': 'Chuyển khoản ngân hàng',
    'MOMO': 'Ví Momo'
  }
  return methods[method] || method
}

onMounted(() => {
  const orderId = route.params.id
  const orders = JSON.parse(localStorage.getItem('orders') || '[]')
  order.value = orders.find(o => o.id == orderId)
})
</script>

<style scoped>
.success-page {
  min-height: 70vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
}

.container {
  max-width: 600px;
  margin: 0 auto;
  padding: 0 20px;
}

.success-card {
  background: white;
  border-radius: 16px;
  padding: 40px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0,0,0,0.1);
}

.success-icon {
  font-size: 4rem;
  margin-bottom: 20px;
}

.success-card h1 {
  color: #6F4E37;
  margin-bottom: 15px;
}

.success-card p {
  color: #666;
  margin-bottom: 20px;
}

.order-info {
  background: #f9f6f0;
  padding: 15px;
  border-radius: 12px;
  text-align: left;
  margin: 20px 0;
}

.order-info p {
  margin: 8px 0;
}

.actions {
  display: flex;
  gap: 15px;
  justify-content: center;
}

.btn-home, .btn-menu {
  padding: 10px 25px;
  border-radius: 30px;
  text-decoration: none;
  font-weight: bold;
  transition: all 0.3s;
}

.btn-home {
  background: #6F4E37;
  color: white;
}

.btn-home:hover {
  background: #5a3d2b;
}

.btn-menu {
  background: transparent;
  color: #6F4E37;
  border: 1px solid #6F4E37;
}

.btn-menu:hover {
  background: #6F4E37;
  color: white;
}
</style>