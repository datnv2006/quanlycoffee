package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChiTietDonHangResponse {
    private Integer id;
    private Integer sanPhamId;
    private String tenSanPham;
    private String size;           // S, M, L
    private String tenSize;        // Nhỏ, Vừa, Lớn
    private Integer soLuong;
    private BigDecimal giaBan;
    private BigDecimal thanhTien;  // soLuong * giaBan
    private String ghiChu;
}
