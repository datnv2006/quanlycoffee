package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DanhMucSanPhamResponse {
    private Integer id;
    private String tenDanhMuc;
    private String moTa;
    private Integer thuTuHienThi;
}
