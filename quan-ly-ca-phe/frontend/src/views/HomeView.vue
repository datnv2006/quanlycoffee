<template>
  <div class="home-page">
    <!-- Hero Banner -->
    <section class="hero">
      <div class="hero-content">
        <h1>Coffee Shop</h1>
        <p>Thưởng thức hương vị cà phê nguyên bản mỗi ngày</p>
        <router-link to="/menu" class="btn-primary">Xem Menu</router-link>
      </div>
    </section>
    
    <!-- Sản phẩm nổi bật -->
    <section class="featured">
      <div class="container">
        <h2 class="section-title">Sản phẩm nổi bật</h2>
        <div class="product-grid">
          <ProductCard 
            v-for="product in featuredProducts" 
            :key="product.id"
            :product="product"
            @click="goToDetail"
            @add-to-cart="addToCart"
          />
        </div>
      </div>
    </section>
    
    <!-- Dịch vụ -->
    <section class="services">
      <div class="container">
        <h2 class="section-title">Dịch vụ của chúng tôi</h2>
        <div class="services-grid">
          <div class="service-card">
            <div class="service-icon">🏪</div>
            <h3>Mang về</h3>
            <p>Đặt hàng nhanh chóng, nhận tại quầy</p>
          </div>
          <div class="service-card">
            <div class="service-icon">🚚</div>
            <h3>Giao hàng</h3>
            <p>Giao hàng tận nơi trong 30 phút</p>
          </div>
          <div class="service-card">
            <div class="service-icon">⭐</div>
            <h3>Tích điểm</h3>
            <p>Tích điểm đổi quà hấp dẫn</p>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import ProductCard from '@/components/common/ProductCard.vue'

const router = useRouter()

// Dữ liệu mẫu (sau này thay bằng API)
const featuredProducts = ref([
  { id: 1, tenSanPham: 'Cà phê đen đá', moTa: 'Cà phê Robusta đậm vị, thơm lừng', giaGoc: 25000, hinhAnh: null },
  { id: 2, tenSanPham: 'Bạc sỉu', moTa: 'Cà phê sữa nhẹ nhàng, béo ngậy', giaGoc: 30000, hinhAnh: null },
  { id: 3, tenSanPham: 'Cappuccino', moTa: 'Cà phê Ý với lớp bọt sữa mịn', giaGoc: 45000, hinhAnh: null },
  { id: 4, tenSanPham: 'Trà đào cam sả', moTa: 'Trà đào kết hợp cam và sả', giaGoc: 35000, hinhAnh: null }
])

const goToDetail = (product) => {
  router.push(`/san-pham/${product.id}`)
}

const addToCart = (product) => {
  alert(`Đã thêm ${product.tenSanPham} vào giỏ hàng!`)
}
</script>

<style scoped>
.services {
  padding: 60px 0;
  background: #f9f6f0;
}

.services-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
  margin-top: 40px;
}

.service-card {
  text-align: center;
  padding: 30px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.service-icon {
  font-size: 3rem;
  margin-bottom: 15px;
}

.service-card h3 {
  margin-bottom: 10px;
  color: #6F4E37;
}

.service-card p {
  color: #777;
}
</style>