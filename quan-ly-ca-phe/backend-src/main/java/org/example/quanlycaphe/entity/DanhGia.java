package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "DanhGia")
public class DanhGia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "sanPhamId", nullable = false)
    private SanPham sanPham;

    @ManyToOne
    @JoinColumn(name = "khachHangId")
    private KhachHang khachHang;

    private String tenKhachHang;

    @Column(nullable = false)
    private Integer soSao;

    private String binhLuan;
    private String hinhAnh;
    private LocalDateTime ngayTao;
}
