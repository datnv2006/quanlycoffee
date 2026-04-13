package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChiTietComboResponse {
    private Integer id;
    private Integer sanPhamId;
    private String tenSanPham;
    private Integer soLuong;
}
