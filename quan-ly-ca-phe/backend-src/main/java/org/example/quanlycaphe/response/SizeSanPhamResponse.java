package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SizeSanPhamResponse {
    private Integer id;
    private String size;       // S, M, L
    private String tenSize;    // Nhỏ, Vừa, Lớn
    private BigDecimal giaTriGia;  // Chênh lệch giá
    private BigDecimal giaSauCung;
}
