package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KhachHangResponse {
    private Integer id;
    private String maKhachHang;
    private String soDienThoai;
    private String hoTen;
    private String email;
    private LocalDate ngaySinh;
    private BigDecimal tongChiTieu;
    private Integer tongDiemTichLuy;
    private String hangThanhVien;
    private LocalDateTime ngayDangKy;
}
