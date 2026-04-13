package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Voucher")
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maVoucher", unique = true, nullable = false)
    private String maVoucher;

    @Column(name = "tenVoucher", nullable = false)
    private String tenVoucher;
  @Column(name = "moTa")
    private String moTa;

    @Column(name = "loaiGiam")
    private String loaiGiam;  // PHAN_TRAM, SO_TIEN_CO_DINH

    @Column(name = "giaTriGiam")
    private BigDecimal giaTriGiam;

    @Column(name = "donHangToiThieu")
    private BigDecimal donHangToiThieu;

    @ManyToOne
    @JoinColumn(name = "apDungChoSanPhamId")
    private SanPham apDungChoSanPham;

    @ManyToOne
    @JoinColumn(name = "apDungChoComboId")
    private Combo apDungChoCombo;

    @Column(name = "ngayBatDau")
    private LocalDateTime ngayBatDau;

    @Column(name = "ngayKetThuc")
    private LocalDateTime ngayKetThuc;
    @Column(name = "tongSoLuong")
    private Integer tongSoLuong;
    @Column(name = "soLuongDaDung")
    private Integer soLuongDaDung;
    @Column(name = "trangThai")
    private Boolean trangThai;

    // Helper: tính số tiền giảm
    public BigDecimal tinhTienGiam(BigDecimal tongTien) {
        if (loaiGiam.equals("PHAN_TRAM")) {
            return tongTien.multiply(giaTriGiam.divide(BigDecimal.valueOf(100)));
        } else {
            return giaTriGiam;
        }
    }
    public boolean conHieuLuc() {
        LocalDateTime now = LocalDateTime.now();
        return trangThai &&
                now.isAfter(ngayBatDau) &&
                now.isBefore(ngayKetThuc) &&
                (tongSoLuong == 0 || soLuongDaDung < tongSoLuong);
    }
}
