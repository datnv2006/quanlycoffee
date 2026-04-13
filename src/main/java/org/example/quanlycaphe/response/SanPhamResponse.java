package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamResponse {
    private Integer id;
    private String maSanPham;
    private String tenSanPham;
    private String moTa;
    private BigDecimal giaGoc;
    private String tenDanhMuc;
    private String hinhAnh;
    private Integer thoiGianPhaChe;
    private Boolean trangThai;
}
