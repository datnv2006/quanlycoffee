package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DanhGiaResponse {
    private Integer id;
    private Integer sanPhamId;
    private String tenSanPham;
    private String tenKhachHang;
    private Integer soSao;
    private String binhLuan;
    private String hinhAnh;
    private LocalDateTime ngayTao;
}
