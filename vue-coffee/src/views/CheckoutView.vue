<template>
  <div class="checkout-page">
    <div class="container">
      <h1 class="page-title">Thanh toán</h1>
      
      <div v-if="cartStore.items.length === 0" class="empty-cart">
        <p>Giỏ hàng của bạn đang trống</p>
        <router-link to="/menu" class="btn-primary">Tiếp tục mua sắm</router-link>
      </div>
      
      <div v-else class="checkout-content">
        <!-- Form thông tin -->
        <div class="checkout-form">
          <div class="form-section">
            <h3>Thông tin giao hàng</h3>
            <div class="form-group">
              <label>Họ và tên</label>
              <input type="text" v-model="orderInfo.hoTen" placeholder="Nhập họ và tên">
            </div>
            <div class="form-group">
              <label>Số điện thoại</label>
              <input type="tel" v-model="orderInfo.soDienThoai" placeholder="Nhập số điện thoại">
            </div>
            <div class="form-group">
              <label>Email</label>
              <input type="email" v-model="orderInfo.email" placeholder="Nhập email">
            </div>
            <div class="form-group">
              <label>Địa chỉ</label>
              <input type="text" v-model="orderInfo.diaChi" placeholder="Nhập địa chỉ giao hàng">
            </div>
            <div class="form-group">
              <label>Ghi chú</label>
              <textarea v-model="orderInfo.ghiChu" rows="3" placeholder="Ghi chú thêm..."></textarea>
            </div>
          </div>
          
          <div class="form-section">
            <h3>Phương thức thanh toán</h3>
            <div class="payment-methods">
              <label class="payment-option">
                <input type="radio" value="TIEN_MAT" v-model="orderInfo.phuongThucThanhToan">
                <span>💰 Tiền mặt khi nhận hàng</span>
              </label>
              <label class="payment-option">
                <input type="radio" value="CHUYEN_KHOAN" v-model="orderInfo.phuongThucThanhToan">
                <span>🏦 Chuyển khoản ngân hàng</span>
              </label>
              <label class="payment-option">
                <input type="radio" value="MOMO" v-model="orderInfo.phuongThucThanhToan">
                <span>📱 Ví Momo</span>
              </label>
            </div>
          </div>
          
          <div class="form-section">
            <h3>Mã giảm giá</h3>
            <div class="voucher-input">
              <input type="text" v-model="voucherCode" placeholder="Nhập mã giảm giá">
              <button @click="applyVoucher">Áp dụng</button>
            </div>
            <p v-if="voucherApplied" class="voucher-success">
              Đã áp dụng mã giảm {{ voucherValue }}đ
            </p>
          </div>
        </div>
        
        <!-- Tổng kết đơn hàng -->
        <div class="order-summary">
          <h3>Đơn hàng của bạn</h3>
          <div class="order-items">
            <div v-for="item in cartStore.items" :key="item.id" class="order-item">
              <span>{{ item.tenSanPham }} x{{ item.soLuong }}</span>
              <span>{{ formatPrice(item.gia * item.soLuong) }}đ</span>
            </div>
          </div>
          <div class="summary-row">
            <span>Tạm tính:</span>
            <span>{{ formatPrice(cartStore.totalPrice) }}đ</span>
          </div>
          <div class="summary-row">
            <span>Giảm giá:</span>
            <span>-{{ formatPrice(discount) }}đ</span>
          </div>
          <div class="summary-row total">
            <span>Tổng cộng:</span>
            <span>{{ formatPrice(finalTotal) }}đ</span>
          </div>
          <button class="btn-place-order" @click="placeOrder" :disabled="loading">
            {{ loading ? 'Đang xử lý...' : 'Đặt hàng' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useCartStore } from '@/stores/cartStore'

const router = useRouter()
const cartStore = useCartStore()
const loading = ref(false)
const voucherCode = ref('')
const discount = ref(0)
const voucherApplied = ref(false)
const voucherValue = ref(0)

const orderInfo = ref({
  hoTen: '',
  soDienThoai: '',
  email: '',
  diaChi: '',
  ghiChu: '',
  phuongThucThanhToan: 'TIEN_MAT'
})

const finalTotal = computed(() => {
  return cartStore.totalPrice - discount.value
})

const formatPrice = (price) => {
  return new Intl.NumberFormat('vi-VN').format(price)
}

const applyVoucher = () => {
  if (voucherCode.value === 'GIAM10' && cartStore.totalPrice >= 100000) {
    discount.value = cartStore.totalPrice * 0.1
    voucherValue.value = discount.value
    voucherApplied.value = true
  } else if (voucherCode.value === 'GIAM20K' && cartStore.totalPrice >= 150000) {
    discount.value = 20000
    voucherValue.value = discount.value
    voucherApplied.value = true
  } else {
    alert('Mã giảm giá không hợp lệ hoặc chưa đủ điều kiện')
  }
}

const placeOrder = async () => {
  // Kiểm tra thông tin
  if (!orderInfo.value.hoTen || !orderInfo.value.soDienThoai || !orderInfo.value.diaChi) {
    alert('Vui lòng điền đầy đủ thông tin giao hàng')
    return
  }
  
  loading.value = true
  
  // Tạo đơn hàng (tạm thời lưu localStorage)
  const order = {
    id: Date.now(),
    maDonHang: 'DH' + Date.now(),
    ngayTao: new Date().toLocaleString('vi-VN'),
    khachHang: orderInfo.value,
    items: cartStore.items,
    tongTien: cartStore.totalPrice,
    tienGiam: discount.value,
    thanhTien: finalTotal.value,
    phuongThucThanhToan: orderInfo.value.phuongThucThanhToan,
    trangThai: 'CHO_XU_LY'
  }
  
  // Lưu đơn hàng vào localStorage
  const orders = JSON.parse(localStorage.getItem('orders') || '[]')
  orders.push(order)
  localStorage.setItem('orders', JSON.stringify(orders))
  
  // Xóa giỏ hàng
  cartStore.clearCart()
  
  loading.value = false
  
  // Chuyển đến trang thành công
  router.push(`/dat-hang-thanh-cong/${order.id}`)
}
</script>

<style scoped>
.checkout-page {
  padding: 40px 0;
  min-height: 70vh;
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

.checkout-content {
  display: grid;
  grid-template-columns: 1fr 380px;
  gap: 30px;
}

.checkout-form {
  background: white;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.form-section {
  margin-bottom: 30px;
}

.form-section h3 {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
  color: #333;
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

.payment-methods {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.payment-option {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 10px;
  border: 1px solid #eee;
  border-radius: 8px;
}

.payment-option:hover {
  background: #f9f6f0;
}

.voucher-input {
  display: flex;
  gap: 10px;
}

.voucher-input input {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 8px;
}

.voucher-input button {
  padding: 10px 20px;
  background: #6F4E37;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}

.voucher-success {
  color: green;
  margin-top: 10px;
  font-size: 0.9rem;
}

.order-summary {
  background: #f9f6f0;
  padding: 25px;
  border-radius: 12px;
  height: fit-content;
}

.order-summary h3 {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ddd;
}

.order-items {
  margin-bottom: 20px;
  max-height: 300px;
  overflow-y: auto;
}

.order-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  font-size: 0.9rem;
  border-bottom: 1px solid #eee;
}

.summary-row {
  display: flex;
  justify-content: space-between;
  padding: 10px 0;
  color: #555;
}

.summary-row.total {
  font-weight: bold;
  font-size: 1.2rem;
  color: #333;
  border-top: 1px solid #ddd;
  margin-top: 10px;
  padding-top: 15px;
}

.btn-place-order {
  width: 100%;
  background: #6F4E37;
  color: white;
  padding: 14px;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: bold;
  cursor: pointer;
  margin-top: 20px;
  transition: background 0.3s;
}

.btn-place-order:hover:not(:disabled) {
  background: #5a3d2b;
}

.btn-place-order:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.empty-cart {
  text-align: center;
  padding: 60px;
  background: #f9f6f0;
  border-radius: 16px;
}

@media (max-width: 768px) {
  .checkout-content {
    grid-template-columns: 1fr;
  }
}
</style>