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
@Table(name = "SanPham")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "maSanPham")
    private String maSanPham;

    @Column(name = "tenSanPham")
    private String tenSanPham;
    @Column(name = "moTa")
    private String moTa;

    @Column(name = "giaGoc")
    private BigDecimal giaGoc;

    @ManyToOne
    @JoinColumn(name = "danhMucId")
    private DanhMucSanPham danhMuc;

    private String hinhAnh;

    @Column(name = "thoiGianPhaChe")
    private Integer thoiGianPhaChe;
    @Column(name = "trangThai")
    private Boolean trangThai;
}
