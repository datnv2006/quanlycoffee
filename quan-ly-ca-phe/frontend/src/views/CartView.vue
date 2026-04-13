<template>
  <div class="cart-page">
    <div class="container">
      <h1 class="page-title">Giỏ hàng của bạn</h1>
      
      <div v-if="cartStore.items.length === 0" class="empty-cart">
        <p>Giỏ hàng của bạn đang trống</p>
        <router-link to="/menu" class="btn-primary">Tiếp tục mua sắm</router-link>
      </div>
      
      <div v-else class="cart-content">
        <!-- Danh sách sản phẩm -->
        <div class="cart-items">
          <div v-for="item in cartStore.items" :key="item.id" class="cart-item">
            <div class="item-image">
              <img :src="item.hinhAnh ? '/images/' + item.hinhAnh : '/images/default-product.jpg'" :alt="item.tenSanPham">
            </div>
            <div class="item-info">
              <h3>{{ item.tenSanPham }}</h3>
              <p>Size: {{ item.size }}</p>
              <p v-if="item.toppings">Topping: {{ item.toppings }}</p>
              <p class="item-price">{{ formatPrice(item.gia) }}đ</p>
            </div>
            <div class="item-quantity">
              <button @click="updateQuantity(item.id, item.soLuong - 1)">-</button>
              <span>{{ item.soLuong }}</span>
              <button @click="updateQuantity(item.id, item.soLuong + 1)">+</button>
            </div>
            <div class="item-total">
              {{ formatPrice(item.gia * item.soLuong) }}đ
            </div>
            <button class="remove-btn" @click="removeItem(item.id)">🗑️</button>
          </div>
        </div>
        
        <!-- Tổng kết đơn hàng -->
        <div class="cart-summary">
          <h3>Tổng kết đơn hàng</h3>
          <div class="summary-row">
            <span>Tạm tính:</span>
            <span>{{ formatPrice(cartStore.totalPrice) }}đ</span>
          </div>
          <div class="summary-row">
            <span>Phí vận chuyển:</span>
            <span>0đ</span>
          </div>
          <div class="summary-row total">
            <span>Tổng cộng:</span>
            <span>{{ formatPrice(cartStore.totalPrice) }}đ</span>
          </div>
          <router-link to="/thanh-toan" class="btn-checkout">
            Tiến hành thanh toán
          </router-link>
          <router-link to="/menu" class="btn-continue">
            Tiếp tục mua sắm
          </router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useCartStore } from '@/stores/cartStore'

const router = useRouter()
const cartStore = useCartStore()

const formatPrice = (price) => {
  return new Intl.NumberFormat('vi-VN').format(price)
}

const updateQuantity = (id, newQuantity) => {
  if (newQuantity <= 0) {
    cartStore.removeItem(id)
  } else {
    cartStore.updateQuantity(id, newQuantity)
  }
}

const removeItem = (id) => {
  cartStore.removeItem(id)
}
</script>

<style scoped>
.cart-page {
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

.empty-cart {
  text-align: center;
  padding: 60px;
  background: #f9f6f0;
  border-radius: 16px;
}

.empty-cart p {
  font-size: 1.2rem;
  color: #777;
  margin-bottom: 20px;
}

.cart-content {
  display: grid;
  grid-template-columns: 1fr 350px;
  gap: 30px;
}

.cart-items {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.cart-item {
  display: grid;
  grid-template-columns: 100px 1fr auto auto auto;
  gap: 15px;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #eee;
}

.cart-item:last-child {
  border-bottom: none;
}

.item-image img {
  width: 80px;
  height: 80px;
  object-fit: cover;
  border-radius: 8px;
}

.item-info h3 {
  font-size: 1rem;
  margin-bottom: 5px;
  color: #333;
}

.item-info p {
  font-size: 0.85rem;
  color: #777;
  margin: 3px 0;
}

.item-price {
  font-weight: bold;
  color: #6F4E37;
}

.item-quantity {
  display: flex;
  align-items: center;
  gap: 10px;
}

.item-quantity button {
  width: 30px;
  height: 30px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 6px;
  cursor: pointer;
  font-size: 1rem;
}

.item-quantity span {
  min-width: 30px;
  text-align: center;
  font-weight: bold;
}

.item-total {
  font-weight: bold;
  color: #6F4E37;
  min-width: 100px;
  text-align: right;
}

.remove-btn {
  background: none;
  border: none;
  font-size: 1.2rem;
  cursor: pointer;
  color: #e74c3c;
  padding: 5px;
}

.cart-summary {
  background: #f9f6f0;
  padding: 20px;
  border-radius: 12px;
  height: fit-content;
}

.cart-summary h3 {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ddd;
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

.btn-checkout {
  display: block;
  width: 100%;
  background: #6F4E37;
  color: white;
  text-align: center;
  padding: 12px;
  border-radius: 8px;
  text-decoration: none;
  font-weight: bold;
  margin-top: 20px;
  transition: background 0.3s;
}

.btn-checkout:hover {
  background: #5a3d2b;
}

.btn-continue {
  display: block;
  width: 100%;
  background: transparent;
  color: #6F4E37;
  text-align: center;
  padding: 12px;
  border-radius: 8px;
  text-decoration: none;
  font-weight: bold;
  margin-top: 10px;
  border: 1px solid #6F4E37;
  transition: all 0.3s;
}

.btn-continue:hover {
  background: #6F4E37;
  color: white;
}

@media (max-width: 768px) {
  .cart-content {
    grid-template-columns: 1fr;
  }
  
  .cart-item {
    grid-template-columns: 80px 1fr;
    grid-template-areas: 
      "image info"
      "image quantity"
      "image total"
      "image remove";
  }
  
  .item-image { grid-area: image; }
  .item-info { grid-area: info; }
  .item-quantity { grid-area: quantity; }
  .item-total { grid-area: total; }
  .remove-btn { grid-area: remove; justify-self: end; }
}
</style>