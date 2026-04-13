package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ChiTietDonHang")
public class ChiTietDonHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "donHangId", nullable = false)
    private DonHang donHang;

    @ManyToOne
    @JoinColumn(name = "sanPhamId", nullable = false)
    private SanPham sanPham;

    @ManyToOne
    @JoinColumn(name = "sizeSanPhamId")
    private SizeSanPham sizeSanPham;  // Thay vì lưu size VARCHAR

    @Column(name = "soLuong")
    private Integer soLuong;

    @Column(name = "giaBan", nullable = false)
    private BigDecimal giaBan;
    @Column(name = "ghiChu")
    private String ghiChu;
}
