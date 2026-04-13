package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SanPhamRequest {
    private String maSanPham;
    private String tenSanPham;
    private String moTa;
    private BigDecimal giaGoc;
    private Integer danhMucId;
    private String hinhAnh;
    private Integer thoiGianPhaChe;
    private Boolean trangThai;
}
