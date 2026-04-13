<template>
  <div class="product-card">
    <div class="product-image" @click="$emit('click', product)">
      <img :src="product.hinhAnh || 'https://placehold.co/300x200/6F4E37/white?text=Coffee'" :alt="product.tenSanPham">
      <button class="quick-view" @click.stop="$emit('quick-view', product)">Xem nhanh</button>
    </div>
    <div class="product-info">
      <h3 class="product-name" @click="$emit('click', product)">{{ product.tenSanPham }}</h3>
      <p class="product-desc">{{ product.moTa || 'Cà phê thơm ngon' }}</p>
      <div class="product-price">
        {{ formatPrice(product.giaGoc) }}đ
      </div>
      <button class="add-to-cart" @click.stop="$emit('add-to-cart', product)">
        Thêm vào giỏ
      </button>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  product: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['click', 'quick-view', 'add-to-cart'])

const formatPrice = (price) => {
  return new Intl.NumberFormat('vi-VN').format(price)
}
</script>