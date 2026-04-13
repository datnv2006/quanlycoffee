<template>
  <div class="product-detail" v-if="product">
    <div class="container">
      <div class="detail-content">
        <!-- Hình ảnh -->
        <div class="detail-image">
          <img :src="product.hinhAnh || 'https://placehold.co/500x500/6F4E37/white?text=Coffee'" :alt="product.tenSanPham">
        </div>
        
        <!-- Thông tin -->
        <div class="detail-info">
          <h1 class="product-title">{{ product.tenSanPham }}</h1>
          <p class="product-desc">{{ product.moTa || 'Cà phê thơm ngon, chất lượng cao' }}</p>
          
          <div class="product-price">
            {{ formatPrice(product.giaGoc) }}đ
          </div>
          
          <!-- Chọn size -->
          <div v-if="sizes.length > 0" class="option-group">
            <label>Chọn size:</label>
            <div class="size-options">
              <button 
                v-for="size in sizes" 
                :key="size.id"
                :class="{ active: selectedSize?.id === size.id }"
                @click="selectedSize = size"
              >
                {{ size.tenSize }} ({{ size.size }})
                <span class="price-diff">{{ formatPriceDiff(size.giaTriGia) }}</span>
              </button>
            </div>
          </div>
          
          <!-- Chọn topping -->
          <div v-if="toppings.length > 0" class="option-group">
            <label>Thêm topping:</label>
            <div class="topping-options">
              <label 
                v-for="topping in toppings" 
                :key="topping.id"
                class="topping-item"
              >
                <input type="checkbox" :value="topping" v-model="selectedToppings">
                <span>{{ topping.tenTopping }}</span>
                <span class="price-add">{{ formatPrice(topping.giaTopping) }}đ</span>
              </label>
            </div>
          </div>
          
          <!-- Số lượng -->
          <div class="quantity-group">
            <label>Số lượng:</label>
            <div class="quantity-control">
              <button @click="decreaseQuantity">-</button>
              <span>{{ quantity }}</span>
              <button @click="increaseQuantity">+</button>
            </div>
          </div>
          
          <!-- Tổng tiền -->
          <div class="total-price">
            <span>Tổng cộng:</span>
            <span class="total-amount">{{ formatPrice(finalPrice) }}đ</span>
          </div>
          
          <!-- Nút thêm vào giỏ -->
          <button class="add-to-cart-btn" @click="addToCart">
            Thêm vào giỏ hàng
          </button>
        </div>
      </div>
      
      <!-- Đánh giá sản phẩm -->
      <div class="reviews-section">
        <h3>Đánh giá sản phẩm</h3>
        <div v-if="reviews.length > 0" class="reviews-list">
          <div v-for="review in reviews" :key="review.id" class="review-item">
            <div class="review-header">
              <strong>{{ review.tenKhachHang || 'Khách hàng' }}</strong>
              <div class="review-stars">
                {{ '★'.repeat(review.soSao) }}{{ '☆'.repeat(5 - review.soSao) }}
              </div>
            </div>
            <p class="review-comment">{{ review.binhLuan }}</p>
            <span class="review-date">{{ formatDate(review.ngayTao) }}</span>
          </div>
        </div>
        <div v-else class="no-reviews">
          Chưa có đánh giá nào cho sản phẩm này.
        </div>
      </div>
    </div>
  </div>
  
  <div v-else class="loading">
    Đang tải...
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { sanPhamApi } from '@/api/sanPhamApi'
import { useCartStore } from '@/stores/cartStore'

const route = useRoute()
const router = useRouter()
const cartStore = useCartStore()

const product = ref(null)
const sizes = ref([])
const toppings = ref([])
const reviews = ref([])
const selectedSize = ref(null)
const selectedToppings = ref([])
const quantity = ref(1)

const finalPrice = computed(() => {
  let price = product.value?.giaGoc || 0
  if (selectedSize.value) {
    price += selectedSize.value.giaTriGia
  }
  if (selectedToppings.value.length > 0) {
    price += selectedToppings.value.reduce((sum, t) => sum + t.giaTopping, 0)
  }
  return price * quantity.value
})

const loadProduct = async () => {
  try {
    const id = route.params.id
    const [productRes, sizeRes, toppingRes] = await Promise.all([
      sanPhamApi.getById(id),
      sanPhamApi.getSize(id),
      sanPhamApi.getToppingGoiY()
    ])
    
    product.value = productRes.data
    sizes.value = sizeRes.data || []
    toppings.value = toppingRes.data || []
    
    if (sizes.value.length > 0) {
      selectedSize.value = sizes.value[0]
    }
  } catch (error) {
    console.error('Lỗi tải sản phẩm:', error)
    router.push('/menu')
  }
}

const increaseQuantity = () => {
  quantity.value++
}

const decreaseQuantity = () => {
  if (quantity.value > 1) {
    quantity.value--
  }
}

const formatPrice = (price) => {
  return new Intl.NumberFormat('vi-VN').format(price)
}

const formatPriceDiff = (price) => {
  if (price > 0) return `+${formatPrice(price)}đ`
  if (price < 0) return `${formatPrice(price)}đ`
  return ''
}

const formatDate = (date) => {
  if (!date) return ''
  return new Date(date).toLocaleDateString('vi-VN')
}

const addToCart = () => {
  cartStore.addItem(
    product.value, 
    selectedSize.value, 
    selectedToppings.value, 
    quantity.value
  )
  alert('Đã thêm vào giỏ hàng!')
}

onMounted(() => {
  loadProduct()
})
</script>

<style scoped>
.product-detail {
  padding: 40px 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.detail-content {
  display: flex;
  gap: 50px;
  margin-bottom: 60px;
}

.detail-image {
  flex: 1;
}

.detail-image img {
  width: 100%;
  border-radius: 16px;
}

.detail-info {
  flex: 1;
}

.product-title {
  font-size: 2rem;
  margin-bottom: 15px;
  color: #333;
}

.product-desc {
  color: #777;
  margin-bottom: 20px;
  line-height: 1.6;
}

.product-price {
  font-size: 1.8rem;
  font-weight: bold;
  color: #6F4E37;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.option-group {
  margin-bottom: 25px;
}

.option-group label {
  display: block;
  font-weight: bold;
  margin-bottom: 10px;
  color: #333;
}

.size-options {
  display: flex;
  gap: 15px;
}

.size-options button {
  padding: 10px 20px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.size-options button.active {
  border-color: #6F4E37;
  background: #6F4E37;
  color: white;
}

.price-diff {
  font-size: 0.8rem;
  margin-left: 5px;
}

.topping-options {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.topping-item {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 10px;
  border: 1px solid #eee;
  border-radius: 8px;
}

.topping-item:hover {
  background: #f9f6f0;
}

.price-add {
  margin-left: auto;
  color: #6F4E37;
}

.quantity-group {
  margin-bottom: 25px;
}

.quantity-control {
  display: flex;
  align-items: center;
  gap: 20px;
}

.quantity-control button {
  width: 40px;
  height: 40px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 8px;
  cursor: pointer;
  font-size: 1.2rem;
}

.quantity-control span {
  font-size: 1.2rem;
  font-weight: bold;
  min-width: 50px;
  text-align: center;
}

.total-price {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 0;
  border-top: 1px solid #eee;
  margin-bottom: 30px;
  font-size: 1.2rem;
  font-weight: bold;
}

.total-amount {
  color: #6F4E37;
  font-size: 1.8rem;
}

.add-to-cart-btn {
  width: 100%;
  background: #6F4E37;
  color: white;
  padding: 15px;
  border: none;
  border-radius: 40px;
  font-size: 1.1rem;
  font-weight: bold;
  cursor: pointer;
  transition: background 0.3s;
}

.add-to-cart-btn:hover {
  background: #5a3d2b;
}

.reviews-section {
  margin-top: 60px;
  padding-top: 30px;
  border-top: 1px solid #eee;
}

.reviews-section h3 {
  font-size: 1.5rem;
  margin-bottom: 20px;
  color: #333;
}

.reviews-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.review-item {
  padding: 15px;
  background: #f9f6f0;
  border-radius: 12px;
}

.review-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.review-stars {
  color: #f39c12;
}

.review-comment {
  color: #555;
  margin-bottom: 8px;
  line-height: 1.5;
}

.review-date {
  font-size: 0.8rem;
  color: #999;
}

.no-reviews {
  text-align: center;
  padding: 40px;
  color: #999;
}

.loading {
  text-align: center;
  padding: 100px;
  font-size: 1.2rem;
  color: #777;
}

@media (max-width: 768px) {
  .detail-content {
    flex-direction: column;
    gap: 30px;
  }
  
  .product-title {
    font-size: 1.5rem;
  }
  
  .size-options {
    flex-wrap: wrap;
  }
}
</style>