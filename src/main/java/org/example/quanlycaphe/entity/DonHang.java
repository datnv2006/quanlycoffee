package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "DonHang")
public class DonHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maDonHang")
    private String maDonHang;
    @ManyToOne
    @JoinColumn(name = "khachHangId")
    private KhachHang khachHang;

    @ManyToOne
    @JoinColumn(name = "nguoiTiepNhanId")
    private NguoiDung nguoiTiepNhan;
    @Column(name = "tenKhachHang")
    private String tenKhachHang;
    @Column(name = "soDienThoaiKhach")
    private String soDienThoaiKhach;

    @Column(name = "tongTien")
    private BigDecimal tongTien;
   @Column(name = "tienGiam")
    private BigDecimal tienGiam;
    @Column(name = "thanhTien")
    private BigDecimal thanhTien;
    @Column(name = "diemSuDung")
    private Integer diemSuDung;
    @Column(name = "diemTichDuoc")
    private Integer diemTichDuoc;
    @Column(name = "trangThai")
    private String trangThai;
    @Column(name = "phuongThucThanhToan")
    private String phuongThucThanhToan;
    @Column(name = "loaiDonHang")
    private String loaiDonHang;
    @Column(name = "maVoucher")
    private String maVoucher;
    @Column(name = "ghiChu")
    private String ghiChu;
    @Column(name = "ngayTao")
    private LocalDateTime ngayTao;
    @Column(name = "ngayHoanThanh")
    private LocalDateTime ngayHoanThanh;

}
