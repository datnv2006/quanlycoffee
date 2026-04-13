package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class GioHangResponse {
    private Integer id;
    private Integer khachHangId;
    private String tenKhachHang;
    private Integer sanPhamId;
    private String tenSanPham;
    private String size;
    private String tenSize;
    private Integer soLuong;
    private BigDecimal giaTamThoi;
    private String ghiChu;
    private LocalDateTime ngayThem;
    private List<ToppingTrongGioResponse> danhSachTopping;
}
