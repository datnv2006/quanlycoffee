import { defineStore } from 'pinia'

export const useCartStore = defineStore('cart', {
  state: () => ({
    items: JSON.parse(localStorage.getItem('cart') || '[]')
  }),
  
  getters: {
    totalItems: (state) => {
      return state.items.reduce((sum, item) => sum + item.soLuong, 0)
    },
    
    totalPrice: (state) => {
      return state.items.reduce((sum, item) => sum + (item.gia * item.soLuong), 0)
    }
  },
  
  actions: {
    addItem(product, size, toppings, soLuong) {
      const item = {
        id: Date.now(),
        sanPhamId: product.id,
        tenSanPham: product.tenSanPham,
        hinhAnh: product.hinhAnh,
        size: size?.tenSize || 'M',
        sizeCode: size?.size || 'M',
        toppings: toppings?.map(t => t.tenTopping).join(', ') || '',
        gia: product.giaGoc + (size?.giaTriGia || 0) + (toppings?.reduce((sum, t) => sum + t.giaTopping, 0) || 0),
        soLuong: soLuong
      }
      this.items.push(item)
      this.saveToLocalStorage()
    },
    
    removeItem(id) {
      this.items = this.items.filter(item => item.id !== id)
      this.saveToLocalStorage()
    },
    
    updateQuantity(id, soLuong) {
      const item = this.items.find(item => item.id === id)
      if (item && soLuong > 0) {
        item.soLuong = soLuong
        this.saveToLocalStorage()
      }
    },
    
    clearCart() {
      this.items = []
      this.saveToLocalStorage()
    },
    
    saveToLocalStorage() {
      localStorage.setItem('cart', JSON.stringify(this.items))
    }
  }
})