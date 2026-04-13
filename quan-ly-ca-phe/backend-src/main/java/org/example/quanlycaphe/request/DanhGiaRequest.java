package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DanhGiaRequest {
    private Integer sanPhamId;
    private Integer khachHangId;      // Có thể null
    private String tenKhachHang;      // Dùng nếu khách không đăng nhập
    private Integer soSao;            // 1-5
    private String binhLuan;
    private String hinhAnh;
}
