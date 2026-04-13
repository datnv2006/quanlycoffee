package org.example.quanlycaphe.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SizeSanPhamRequest {
    private Integer sanPhamId;
    private String size;
    private String tenSize;
    private BigDecimal giaTriGia;
}
