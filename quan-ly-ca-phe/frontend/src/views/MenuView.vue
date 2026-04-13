<template>
  <div class="menu-page">
    <div class="container">
      <h1 class="page-title">Menu</h1>
      
      <!-- Danh mục tabs -->
      <div class="category-tabs">
        <button 
          v-for="cat in categories" 
          :key="cat.id"
          :class="{ active: activeCategory === cat.id }"
          @click="activeCategory = cat.id"
        >
          {{ cat.tenDanhMuc }}
        </button>
        <button 
          :class="{ active: activeCategory === null }"
          @click="activeCategory = null"
        >
          Tất cả
        </button>
      </div>
      
      <!-- Loading -->
      <div v-if="loading" class="loading">Đang tải sản phẩm...</div>
      
      <!-- Danh sách sản phẩm -->
      <div v-else class="product-grid">
        <ProductCard 
          v-for="product in filteredProducts" 
          :key="product.id"
          :product="product"
          @click="goToDetail"
          @add-to-cart="openModal"
        />
      </div>
      
      <!-- Modal chi tiết sản phẩm -->
      <ProductModal 
        :visible="showModal"
        :product="selectedProduct"
        :sizes="productSizes"
        :toppings="toppingsList"
        @close="closeModal"
        @added="onAddedToCart"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import ProductCard from '@/components/common/ProductCard.vue'
import ProductModal from '@/components/customer/ProductModal.vue'
import { sanPhamApi } from '@/api/sanPhamApi'

const router = useRouter()

// State
const products = ref([])
const categories = ref([])
const activeCategory = ref(null)
const selectedProduct = ref(null)
const showModal = ref(false)
const productSizes = ref([])
const toppingsList = ref([])
const loading = ref(false)

// Lấy danh mục từ API
const loadCategories = () => {
  categories.value = [
    { id: 1, tenDanhMuc: 'Cà phê' },
    { id: 2, tenDanhMuc: 'Trà' },
    { id: 3, tenDanhMuc: 'Nước ép' },
    { id: 4, tenDanhMuc: 'Bánh ngọt' }
  ]
}

// Lấy sản phẩm từ API
const loadProducts = () => {
  products.value = [
    // Cà phê (danhMucId = 1)
    { id: 1, tenSanPham: 'Cà phê đen đá', moTa: 'Cà phê Robusta đậm vị, thơm lừng', giaGoc: 25000, danhMucId: 1, hinhAnh: 'cafe-den-da.jpg' },
    { id: 2, tenSanPham: 'Cà phê đen nóng', moTa: 'Cà phê phin truyền thống', giaGoc: 25000, danhMucId: 1, hinhAnh: 'cafe-den-nong.jpg' },
    { id: 3, tenSanPham: 'Bạc sỉu', moTa: 'Cà phê sữa nhẹ nhàng, béo ngậy', giaGoc: 30000, danhMucId: 1, hinhAnh: 'bac-siu.jpg' },
    { id: 4, tenSanPham: 'Cappuccino', moTa: 'Cà phê Ý với bọt sữa mịn', giaGoc: 45000, danhMucId: 1, hinhAnh: 'cappuccino.jpg' },
    { id: 5, tenSanPham: 'Latte', moTa: 'Cà phê hòa quyện cùng sữa tươi', giaGoc: 45000, danhMucId: 1, hinhAnh: 'latte.jpg' },
    { id: 6, tenSanPham: 'Mocha', moTa: 'Cà phê socola thơm ngon', giaGoc: 50000, danhMucId: 1, hinhAnh: 'mocha.jpg' },
    
    // Trà (danhMucId = 2)
    { id: 7, tenSanPham: 'Trà đào cam sả', moTa: 'Trà đào kết hợp cam và sả thơm mát', giaGoc: 35000, danhMucId: 2, hinhAnh: 'tra-dao.jpg' },
    { id: 8, tenSanPham: 'Trà xanh', moTa: 'Trà xanh thanh mát, giải nhiệt', giaGoc: 25000, danhMucId: 2, hinhAnh: 'tra-xanh.jpg' },
    { id: 9, tenSanPham: 'Trà vải', moTa: 'Trà vải thơm ngọt tự nhiên', giaGoc: 35000, danhMucId: 2, hinhAnh: 'tra-vai.jpg' },
    
    // Nước ép (danhMucId = 3)
    { id: 10, tenSanPham: 'Nước cam ép', moTa: 'Cam tươi 100%, không đường', giaGoc: 40000, danhMucId: 3, hinhAnh: 'nuoc-cam.jpg' },
    { id: 11, tenSanPham: 'Nước táo ép', moTa: 'Táo tươi ép nguyên chất', giaGoc: 40000, danhMucId: 3, hinhAnh: 'nuoc-tao.jpg' },
    
    // Bánh ngọt (danhMucId = 4)
    { id: 12, tenSanPham: 'Bánh mì que', moTa: 'Bánh mì giòn rụm, thơm bơ', giaGoc: 15000, danhMucId: 4, hinhAnh: 'banh-mi-que.jpg' },
    { id: 13, tenSanPham: 'Bánh flan', moTa: 'Bánh flan mềm mịn, thơm ngon', giaGoc: 20000, danhMucId: 4, hinhAnh: 'banh-flan.jpg' },
    { id: 14, tenSanPham: 'Croissant', moTa: 'Bánh sừng bò Pháp xốp giòn', giaGoc: 25000, danhMucId: 4, hinhAnh: 'croissant.jpg' },
    { id: 15, tenSanPham: 'Tiramisu', moTa: 'Bánh Ý vị cà phê, lớp kem béo', giaGoc: 35000, danhMucId: 4, hinhAnh: 'tiramisu.jpg' }
  ]
}

// Lấy topping từ API
const loadToppings = async () => {
  try {
    const response = await sanPhamApi.getToppingGoiY()
    toppingsList.value = response.data
  } catch (error) {
    console.error('Lỗi tải topping:', error)
    // Dữ liệu mặc định nếu lỗi
    toppingsList.value = [
      { id: 1, tenTopping: 'Trân châu đen', giaTopping: 5000 },
      { id: 2, tenTopping: 'Trân châu trắng', giaTopping: 5000 },
      { id: 3, tenTopping: 'Thạch cà phê', giaTopping: 7000 }
    ]
  }
}

// Lấy size theo sản phẩm
const loadProductSizes = async (productId) => {
  try {
    const response = await sanPhamApi.getSize(productId)
    return response.data
  } catch (error) {
    console.error('Lỗi tải size:', error)
    // Dữ liệu mặc định nếu lỗi
    return [
      { id: 1, size: 'S', tenSize: 'Nhỏ', giaTriGia: -5000 },
      { id: 2, size: 'M', tenSize: 'Vừa', giaTriGia: 0 },
      { id: 3, size: 'L', tenSize: 'Lớn', giaTriGia: 5000 }
    ]
  }
}

const filteredProducts = computed(() => {
  if (activeCategory.value === null) {
    return products.value
  }
  return products.value.filter(p => p.danhMucId === activeCategory.value)
})

const goToDetail = (product) => {
  router.push(`/san-pham/${product.id}`)
}

const openModal = async (product) => {
  selectedProduct.value = product
  productSizes.value = await loadProductSizes(product.id)
  showModal.value = true
}

const closeModal = () => {
  showModal.value = false
  selectedProduct.value = null
}

const onAddedToCart = () => {
  alert('Đã thêm vào giỏ hàng!')
}

onMounted(() => {
  loadCategories()
  loadProducts()
  loadToppings()
})
</script>

<style scoped>
.menu-page {
  padding: 40px 0;
}

.page-title {
  text-align: center;
  font-size: 2.5rem;
  margin-bottom: 30px;
  color: #333;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.category-tabs {
  display: flex;
  justify-content: center;
  gap: 15px;
  margin-bottom: 40px;
  flex-wrap: wrap;
}

.category-tabs button {
  padding: 10px 25px;
  border: 2px solid #6F4E37;
  background: transparent;
  color: #6F4E37;
  border-radius: 30px;
  cursor: pointer;
  font-weight: bold;
  transition: all 0.3s;
}

.category-tabs button:hover,
.category-tabs button.active {
  background: #6F4E37;
  color: white;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 30px;
  padding: 20px 0;
}

.loading {
  text-align: center;
  padding: 60px;
  font-size: 1.2rem;
  color: #6F4E37;
}
</style>