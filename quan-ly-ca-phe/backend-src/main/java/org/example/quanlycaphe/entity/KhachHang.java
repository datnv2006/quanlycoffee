package org.example.quanlycaphe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "KhachHang")
public class KhachHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maKhachHang", unique = true, nullable = false)
    private String maKhachHang;

    @Column(name = "soDienThoai", unique = true, nullable = false)
    private String soDienThoai;

    private String hoTen;
    private String email;
    private LocalDate ngaySinh;

    @Column(name = "tongChiTieu")
    private BigDecimal tongChiTieu;

    @Column(name = "tongDiemTichLuy")
    private Integer tongDiemTichLuy;

    @Column(name = "hangThanhVien")
    private String hangThanhVien;  // BRONZE, SILVER, GOLD, PLATINUM

    private LocalDateTime ngayDangKy;
}
