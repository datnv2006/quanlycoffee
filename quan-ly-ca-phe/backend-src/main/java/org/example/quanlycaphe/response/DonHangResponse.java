package org.example.quanlycaphe.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DonHangResponse {
    private Integer id;
    private String maDonHang;
    private String tenKhachHang;
    private String soDienThoaiKhach;
    private BigDecimal tongTien;
    private BigDecimal tienGiam;
    private BigDecimal thanhTien;
    private Integer diemTichDuoc;
    private String trangThai;
    private String phuongThucThanhToan;
    private String loaiDonHang;
    private String maVoucher;
    private String ghiChu;
    private LocalDateTime ngayTao;
    private LocalDateTime ngayHoanThanh;

}
