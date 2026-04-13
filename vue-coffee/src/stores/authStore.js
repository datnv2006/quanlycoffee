import { defineStore } from 'pinia'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    user: JSON.parse(localStorage.getItem('user') || 'null'),
    token: localStorage.getItem('token') || null
  }),
  
  getters: {
    isLoggedIn: (state) => !!state.token,
    isAdmin: (state) => state.user?.vaiTro === 'ADMIN',
    isManager: (state) => state.user?.vaiTro === 'MANAGER',
    isBarista: (state) => state.user?.vaiTro === 'BARISTA',
    isCashier: (state) => state.user?.vaiTro === 'CASHIER',
    isStaff: (state) => ['ADMIN', 'MANAGER', 'BARISTA', 'CASHIER'].includes(state.user?.vaiTro)
  },
  
  actions: {
    // Đăng nhập
    async login(tenDangNhap, matKhau) {
      try {
        // Gọi API đăng nhập (tạm thời dùng mock)
        // Sau này thay bằng API thật
        // const response = await nguoiDungApi.login({ tenDangNhap, matKhau })
        
        // Mock data cho demo
        if (tenDangNhap === 'admin' && matKhau === '123456') {
          const mockUser = {
            id: 1,
            tenDangNhap: 'admin',
            hoTen: 'Quản trị viên',
            email: 'admin@coffee.com',
            vaiTro: 'ADMIN'
          }
          this.user = mockUser
          this.token = 'fake-jwt-token'
          localStorage.setItem('user', JSON.stringify(mockUser))
          localStorage.setItem('token', 'fake-jwt-token')
          return { success: true }
        } else if (tenDangNhap === 'user' && matKhau === '123456') {
          const mockUser = {
            id: 2,
            tenDangNhap: 'user',
            hoTen: 'Nguyễn Văn A',
            email: 'user@coffee.com',
            vaiTro: 'CUSTOMER'
          }
          this.user = mockUser
          this.token = 'fake-jwt-token'
          localStorage.setItem('user', JSON.stringify(mockUser))
          localStorage.setItem('token', 'fake-jwt-token')
          return { success: true }
        }
        
        return { success: false, message: 'Sai tên đăng nhập hoặc mật khẩu' }
      } catch (error) {
        return { success: false, message: error.response?.data?.message || 'Đăng nhập thất bại' }
      }
    },
    
    // Đăng ký
    async register(hoTen, email, soDienThoai, matKhau) {
      try {
        // Gọi API đăng ký (tạm thời dùng mock)
        const mockUser = {
          id: Date.now(),
          tenDangNhap: email.split('@')[0],
          hoTen: hoTen,
          email: email,
          soDienThoai: soDienThoai,
          vaiTro: 'CUSTOMER'
        }
        this.user = mockUser
        this.token = 'fake-jwt-token'
        localStorage.setItem('user', JSON.stringify(mockUser))
        localStorage.setItem('token', 'fake-jwt-token')
        return { success: true }
      } catch (error) {
        return { success: false, message: error.response?.data?.message || 'Đăng ký thất bại' }
      }
    },
    
    // Đăng xuất
    logout() {
      this.user = null
      this.token = null
      localStorage.removeItem('user')
      localStorage.removeItem('token')
    }
  }
})