import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

export const sanPhamApi = {
  // Lấy tất cả sản phẩm
  getAll() {
    return axios.get(`${API_URL}/san-pham`)
  },
  
  // Lấy sản phẩm theo id
  getById(id) {
    return axios.get(`${API_URL}/san-pham/${id}`)
  },
  
  // Lấy sản phẩm theo danh mục
  getByDanhMuc(danhMucId) {
    return axios.get(`${API_URL}/san-pham/danh-muc/${danhMucId}`)
  },
  
  // Lấy sản phẩm đang bán
  getDangBan() {
    return axios.get(`${API_URL}/san-pham/dang-ban`)
  },
  
  // Lấy size của sản phẩm
  getSize(sanPhamId) {
    return axios.get(`${API_URL}/size-san-pham/san-pham/${sanPhamId}`)
  },
  
  // Lấy topping gợi ý
  getToppingGoiY() {
    return axios.get(`${API_URL}/topping/goi-y`)
  },
  
  // Tìm kiếm
  timKiem(keyword) {
    return axios.get(`${API_URL}/san-pham/tim-kiem?keyword=${keyword}`)
  },
  
  // Lọc theo giá
  locTheoGia(min, max) {
    return axios.get(`${API_URL}/san-pham/gia?min=${min}&max=${max}`)
  }
}