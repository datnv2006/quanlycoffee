<template>
  <div class="promotion-page">
    <div class="container">
      <h1 class="page-title">Khuyến mãi đặc biệt</h1>
      
      <!-- Banner khuyến mãi chính - BỎ ẢNH -->
      <div class="main-banner">
        <div class="placeholder-banner">
          <h2>🔥 ƯU ĐÃI ĐẶC BIỆT 🔥</h2>
          <p>Giảm giá lên đến 30%</p>
        </div>
      </div>
      
      <!-- Danh sách voucher -->
      <div class="voucher-section">
        <h2>Voucher giảm giá</h2>
        <div class="voucher-grid">
          <div class="voucher-card">
            <div class="voucher-icon">🎁</div>
            <div class="voucher-info">
              <h3>Giảm 10%</h3>
              <p>Áp dụng cho đơn hàng từ 100,000đ</p>
              <div class="voucher-code">Mã: GIAM10</div>
              <button class="copy-btn" @click="copyCode('GIAM10')">Sao chép</button>
            </div>
          </div>
          
          <div class="voucher-card">
            <div class="voucher-icon">🎉</div>
            <div class="voucher-info">
              <h3>Giảm 20,000đ</h3>
              <p>Áp dụng cho đơn hàng từ 150,000đ</p>
              <div class="voucher-code">Mã: GIAM20K</div>
              <button class="copy-btn" @click="copyCode('GIAM20K')">Sao chép</button>
            </div>
          </div>
          
          <div class="voucher-card">
            <div class="voucher-icon">🎊</div>
            <div class="voucher-info">
              <h3>Miễn phí vận chuyển</h3>
              <p>Áp dụng cho đơn hàng từ 200,000đ</p>
              <div class="voucher-code">Mã: FREESHIP</div>
              <button class="copy-btn" @click="copyCode('FREESHIP')">Sao chép</button>
            </div>
          </div>
          
          <div class="voucher-card">
            <div class="voucher-icon">🎈</div>
            <div class="voucher-info">
              <h3>Combo tiết kiệm</h3>
              <p>Mua 2 tặng 1 (áp dụng cho cà phê đen)</p>
              <div class="voucher-code">Mã: BUY2GET1</div>
              <button class="copy-btn" @click="copyCode('BUY2GET1')">Sao chép</button>
            </div>
          </div>
        </div>
      </div>
      
      <!-- Chương trình tích điểm -->
      <div class="point-section">
        <h2>Chương trình tích điểm</h2>
        <div class="point-card">
          <div class="point-item">
            <span class="point-icon">⭐</span>
            <div>
              <h3>Tích điểm thành viên</h3>
              <p>Mỗi 1,000đ = 1 điểm. Tích lũy điểm để đổi quà hấp dẫn</p>
            </div>
          </div>
          <div class="point-item">
            <span class="point-icon">🏆</span>
            <div>
              <h3>Hạng thành viên</h3>
              <p>Bronze: 0-500 điểm | Silver: 501-1500 điểm | Gold: 1501-3000 điểm | Platinum: 3000+ điểm</p>
            </div>
          </div>
          <div class="point-item">
            <span class="point-icon">🎁</span>
            <div>
              <h3>Quà đổi điểm</h3>
              <p>100 điểm = 10,000đ | 200 điểm = 1 ly cà phê | 500 điểm = Combo 2 ly</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- Tin tức khuyến mãi - BỎ ẢNH -->
      <div class="news-section">
        <h2>Tin tức khuyến mãi</h2>
        <div class="news-grid">
          <div class="news-card">
            <div class="placeholder-img">📢</div>
            <div class="news-info">
              <h3>Ưu đãi đặc biệt cuối tuần</h3>
              <p>Giảm 15% tất cả đồ uống từ 18h-21h thứ 7 và Chủ Nhật</p>
              <span class="news-date">Có hiệu lực: 01/01 - 31/12/2025</span>
            </div>
          </div>
          <div class="news-card">
            <div class="placeholder-img">🎫</div>
            <div class="news-info">
              <h3>Thẻ thành viên mới</h3>
              <p>Đăng ký thẻ thành viên nhận ngay 50,000đ và voucher giảm 10%</p>
              <span class="news-date">Có hiệu lực: 01/01 - 31/12/2025</span>
            </div>
          </div>
          <div class="news-card">
            <div class="placeholder-img">☕</div>
            <div class="news-info">
              <h3>Món mới - Cà phê Cold Brew</h3>
              <p>Thử ngay vị cà phê ủ lạnh mới, giảm 20% cho khách hàng đầu tiên</p>
              <span class="news-date">Có hiệu lực: 15/01 - 15/02/2025</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
const copyCode = (code) => {
  navigator.clipboard.writeText(code)
  alert(`Đã sao chép mã ${code}`)
}
</script>

<style scoped>
.promotion-page {
  padding: 40px 0;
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

.main-banner {
  margin-bottom: 50px;
  border-radius: 16px;
  overflow: hidden;
}

.placeholder-banner {
  background: linear-gradient(135deg, #6F4E37, #2c1810);
  color: white;
  text-align: center;
  padding: 60px;
  border-radius: 16px;
}

.placeholder-banner h2 {
  font-size: 2rem;
  margin-bottom: 10px;
}

.voucher-section h2,
.point-section h2,
.news-section h2 {
  font-size: 1.5rem;
  margin-bottom: 20px;
  color: #333;
  border-left: 4px solid #6F4E37;
  padding-left: 15px;
}

.voucher-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  margin-bottom: 50px;
}

.voucher-card {
  background: linear-gradient(135deg, #fff, #f9f6f0);
  border: 1px solid #eee;
  border-radius: 12px;
  padding: 20px;
  display: flex;
  gap: 15px;
  transition: transform 0.3s;
}

.voucher-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 20px rgba(0,0,0,0.1);
}

.voucher-icon {
  font-size: 2.5rem;
}

.voucher-info {
  flex: 1;
}

.voucher-info h3 {
  color: #6F4E37;
  margin-bottom: 5px;
}

.voucher-info p {
  color: #666;
  font-size: 0.85rem;
  margin-bottom: 10px;
}

.voucher-code {
  background: #f0f0f0;
  display: inline-block;
  padding: 4px 10px;
  border-radius: 20px;
  font-size: 0.8rem;
  font-weight: bold;
  margin-right: 10px;
}

.copy-btn {
  background: #6F4E37;
  color: white;
  border: none;
  padding: 4px 12px;
  border-radius: 20px;
  cursor: pointer;
  font-size: 0.8rem;
}

.copy-btn:hover {
  background: #5a3d2b;
}

.point-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 50px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
}

.point-item {
  display: flex;
  gap: 15px;
  padding: 15px;
  border-bottom: 1px solid #eee;
}

.point-item:last-child {
  border-bottom: none;
}

.point-icon {
  font-size: 2rem;
}

.point-item h3 {
  margin-bottom: 5px;
  color: #333;
}

.point-item p {
  color: #666;
  font-size: 0.9rem;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 30px;
}

.news-card {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0,0,0,0.05);
  transition: transform 0.3s;
}

.news-card:hover {
  transform: translateY(-5px);
}

.placeholder-img {
  height: 150px;
  background: #f9f6f0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 4rem;
}

.news-info {
  padding: 15px;
}

.news-info h3 {
  margin-bottom: 10px;
  color: #333;
}

.news-info p {
  color: #666;
  font-size: 0.85rem;
  margin-bottom: 10px;
  line-height: 1.5;
}

.news-date {
  font-size: 0.75rem;
  color: #999;
}
</style>