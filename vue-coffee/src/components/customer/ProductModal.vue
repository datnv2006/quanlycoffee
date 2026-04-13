<template>
  <div v-if="visible" class="modal-overlay" @click.self="close">
    <div class="modal-container">
      <button class="modal-close" @click="close">&times;</button>
      
      <div class="modal-content">
        <!-- Hình ảnh -->
        <div class="modal-image">
          <img :src="product.hinhAnh || 'https://placehold.co/400x400/6F4E37/white?text=Coffee'" :alt="product.tenSanPham">
        </div>
        
        <!-- Thông tin -->
        <div class="modal-info">
          <h2 class="product-title">{{ product.tenSanPham }}</h2>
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
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useCartStore } from '@/stores/cartStore'

const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  product: {
    type: Object,
    required: true
  },
  sizes: {
    type: Array,
    default: () => []
  },
  toppings: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['close', 'added'])

const cartStore = useCartStore()

const selectedSize = ref(null)
const selectedToppings = ref([])
const quantity = ref(1)

// Tính giá cuối cùng
const finalPrice = computed(() => {
  let price = props.product.giaGoc
  if (selectedSize.value) {
    price += selectedSize.value.giaTriGia
  }
  if (selectedToppings.value.length > 0) {
    price += selectedToppings.value.reduce((sum, t) => sum + t.giaTopping, 0)
  }
  return price * quantity.value
})

// Reset khi mở modal
watch(() => props.visible, (newVal) => {
  if (newVal) {
    // Chọn size mặc định đầu tiên
    if (props.sizes.length > 0) {
      selectedSize.value = props.sizes[0]
    }
    selectedToppings.value = []
    quantity.value = 1
  }
})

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

const addToCart = () => {
  cartStore.addItem(
    props.product, 
    selectedSize.value, 
    selectedToppings.value, 
    quantity.value
  )
  emit('added')
  emit('close')
}

const close = () => {
  emit('close')
}
</script>

<style scoped>
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.7);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
}

.modal-container {
  background: white;
  border-radius: 16px;
  width: 90%;
  max-width: 900px;
  max-height: 90vh;
  overflow-y: auto;
  position: relative;
}

.modal-close {
  position: absolute;
  top: 15px;
  right: 20px;
  background: none;
  border: none;
  font-size: 28px;
  cursor: pointer;
  color: #999;
  z-index: 10;
}

.modal-close:hover {
  color: #333;
}

.modal-content {
  display: flex;
  gap: 30px;
  padding: 30px;
}

.modal-image {
  flex: 1;
}

.modal-image img {
  width: 100%;
  border-radius: 12px;
}

.modal-info {
  flex: 1;
}

.product-title {
  font-size: 1.8rem;
  margin-bottom: 10px;
  color: #333;
}

.product-desc {
  color: #777;
  margin-bottom: 20px;
  line-height: 1.6;
}

.product-price {
  font-size: 1.5rem;
  font-weight: bold;
  color: #6F4E37;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.option-group {
  margin-bottom: 20px;
}

.option-group label {
  display: block;
  font-weight: bold;
  margin-bottom: 10px;
  color: #333;
}

.size-options {
  display: flex;
  gap: 10px;
}

.size-options button {
  padding: 8px 16px;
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
  padding: 8px;
  border: 1px solid #eee;
  border-radius: 8px;
}

.topping-item:hover {
  background: #f9f6f0;
}

.price-add {
  margin-left: auto;
  color: #6F4E37;
  font-size: 0.9rem;
}

.quantity-group {
  margin-bottom: 20px;
}

.quantity-control {
  display: flex;
  align-items: center;
  gap: 15px;
}

.quantity-control button {
  width: 35px;
  height: 35px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 8px;
  cursor: pointer;
  font-size: 1.2rem;
}

.quantity-control span {
  font-size: 1.2rem;
  font-weight: bold;
  min-width: 40px;
  text-align: center;
}

.total-price {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 0;
  border-top: 1px solid #eee;
  margin-bottom: 20px;
  font-size: 1.2rem;
  font-weight: bold;
}

.total-amount {
  color: #6F4E37;
  font-size: 1.5rem;
}

.add-to-cart-btn {
  width: 100%;
  background: #6F4E37;
  color: white;
  padding: 14px;
  border: none;
  border-radius: 30px;
  font-size: 1rem;
  font-weight: bold;
  cursor: pointer;
  transition: background 0.3s;
}

.add-to-cart-btn:hover {
  background: #5a3d2b;
}

@media (max-width: 768px) {
  .modal-content {
    flex-direction: column;
    padding: 20px;
  }
  
  .product-title {
    font-size: 1.4rem;
  }
}
</style>